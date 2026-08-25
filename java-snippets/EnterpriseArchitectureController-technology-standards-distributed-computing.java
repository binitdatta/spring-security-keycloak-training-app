package com.example.securitytraining.web;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class EnterpriseArchitectureController {

    @GetMapping("/enterprise-architecture/overview")
    public String enterpriseArchitectureOverview() {
        return "enterprise-architecture/overview";
    }

    @GetMapping("/enterprise-architecture/principles-governance")
    public String architecturePrinciplesGovernance() {
        return "enterprise-architecture/principles-governance";
    }

    @GetMapping("/enterprise-architecture/business-application-data-technology")
    public String businessApplicationDataTechnologyArchitecture() {
        return "enterprise-architecture/business-application-data-technology";
    }

    @GetMapping("/enterprise-architecture/reference-architectures")
    public String referenceArchitectures() {
        return "enterprise-architecture/reference-architectures";
    }

    @GetMapping("/enterprise-architecture/capability-mapping")
    public String capabilityMapping() {
        return "enterprise-architecture/capability-mapping";
    }

    @GetMapping("/enterprise-architecture/technology-standards")
    public String technologyStandards() {
        return "enterprise-architecture/technology-standards";
    }

    @GetMapping("/enterprise-architecture/distributed-computing")
    public String distributedComputing() {
        return "enterprise-architecture/distributed-computing";
    }
}
