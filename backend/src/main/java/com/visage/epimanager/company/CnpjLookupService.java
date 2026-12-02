package com.visage.epimanager.company;

import com.fasterxml.jackson.databind.JsonNode;
import com.visage.epimanager.common.CnpjValidator;
import com.visage.epimanager.common.ConflictException;
import com.visage.epimanager.common.ResourceNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;

@Service
public class CnpjLookupService {
    private static final String BRASIL_API_URL = "https://brasilapi.com.br/api/cnpj/v1/{cnpj}";
    private final RestClient restClient;

    public CnpjLookupService(RestClient.Builder builder) {
        this.restClient = builder.build();
    }

    public CnpjCompanyData lookup(String rawCnpj) {
        String cnpj = CnpjValidator.normalizeAndValidate(rawCnpj);
        if ("DEMO0000000000".equals(cnpj)) {
            throw new IllegalArgumentException("O identificador de demonstração não pode ser consultado na base de CNPJs.");
        }

        try {
            JsonNode data = restClient.get()
                    .uri(BRASIL_API_URL, cnpj)
                    .retrieve()
                    .body(JsonNode.class);

            if (data == null || data.isNull()) {
                throw new ResourceNotFoundException("CNPJ não encontrado na base de consulta.");
            }

            String legalName = text(data, "razao_social");
            String tradeName = text(data, "nome_fantasia");
            String status = text(data, "descricao_situacao_cadastral");
            if (status.isBlank()) {
                status = statusFromCode(data.path("situacao_cadastral").asInt(0));
            }
            if (legalName.isBlank()) {
                throw new ResourceNotFoundException("A consulta não retornou os dados cadastrais deste CNPJ.");
            }

            return new CnpjCompanyData(
                    cnpj,
                    legalName,
                    tradeName,
                    status,
                    text(data, "municipio"),
                    text(data, "uf"));
        } catch (HttpClientErrorException.NotFound exception) {
            throw new ResourceNotFoundException("CNPJ não encontrado na base de consulta.");
        } catch (ResourceAccessException exception) {
            throw new IllegalStateException("Serviço de consulta de CNPJ temporariamente indisponível. Tente novamente.", exception);
        } catch (RestClientException exception) {
            throw new IllegalStateException("Não foi possível consultar o CNPJ neste momento. Tente novamente.", exception);
        }
    }

    public CnpjCompanyData lookupActiveForRegistration(String rawCnpj) {
        String normalized = CnpjValidator.normalizeAndValidate(rawCnpj);
        if ("DEMO0000000000".equals(normalized)) {
            return null;
        }
        CnpjCompanyData company = lookup(normalized);
        if (!"ATIVA".equalsIgnoreCase(company.status())) {
            throw new ConflictException("O CNPJ informado existe, mas sua situação cadastral é " + company.status() + ". Somente empresas ATIVAS podem realizar o cadastro.");
        }
        return company;
    }

    private static String text(JsonNode data, String field) {
        JsonNode value = data.get(field);
        return value == null || value.isNull() ? "" : value.asText("").trim();
    }

    private static String statusFromCode(int code) {
        return switch (code) {
            case 1 -> "NULA";
            case 2 -> "ATIVA";
            case 3 -> "SUSPENSA";
            case 4 -> "INAPTA";
            case 8 -> "BAIXADA";
            default -> "NÃO INFORMADA";
        };
    }

    public record CnpjCompanyData(
            String cnpj,
            String razaoSocial,
            String nomeFantasia,
            String situacaoCadastral,
            String municipio,
            String uf) {
        public String status() {
            return situacaoCadastral;
        }
    }
}
