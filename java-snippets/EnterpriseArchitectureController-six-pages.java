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

    @GetMapping("/enterprise-architecture/cloud-computing")
    public String cloudComputing() {
        return "enterprise-architecture/cloud-computing";
    }

    @GetMapping("/enterprise-architecture/saas-platforms")
    public String saasPlatforms() {
        return "enterprise-architecture/saas-platforms";
    }

    @GetMapping("/enterprise-architecture/microservices-apis")
    public String microservicesApis() {
        return "enterprise-architecture/microservices-apis";
    }

    @GetMapping("/enterprise-architecture/event-driven-integration")
    public String eventDrivenIntegration() {
        return "enterprise-architecture/event-driven-integration";
    }

    @GetMapping("/enterprise-architecture/data-architecture")
    public String dataArchitecture() {
        return "enterprise-architecture/data-architecture";
    }

    @GetMapping("/enterprise-architecture/high-availability-disaster-recovery")
    public String highAvailabilityDisasterRecovery() {
        return "enterprise-architecture/high-availability-disaster-recovery";
    }
}
