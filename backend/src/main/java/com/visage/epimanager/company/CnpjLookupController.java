package com.visage.epimanager.company;

import com.visage.epimanager.company.CnpjLookupService.CnpjCompanyData;
import com.visage.epimanager.security.RegistrationRateLimiter;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Tag(name = "Consulta pública")
@RequestMapping("/api/v1/public")
public class CnpjLookupController {
    private final CnpjLookupService cnpjLookupService;
    private final RegistrationRateLimiter rateLimiter;

    public CnpjLookupController(
            CnpjLookupService cnpjLookupService,
            RegistrationRateLimiter rateLimiter) {
        this.cnpjLookupService = cnpjLookupService;
        this.rateLimiter = rateLimiter;
    }

    @Operation(summary = "Consultar dados cadastrais de um CNPJ na BrasilAPI")
    @GetMapping("/cnpj/{cnpj}")
    public CnpjCompanyData lookup(@PathVariable String cnpj, HttpServletRequest request) {
        rateLimiter.check(request.getRemoteAddr());
        return cnpjLookupService.lookup(cnpj);
    }
}
