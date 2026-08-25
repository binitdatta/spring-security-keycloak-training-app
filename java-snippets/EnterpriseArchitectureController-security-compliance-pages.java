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

    @GetMapping("/enterprise-architecture/observability-sre")
    public String observabilitySre() {
        return "enterprise-architecture/observability-sre";
    }

    @GetMapping("/enterprise-architecture/identity-access-management")
    public String identityAccessManagement() {
        return "enterprise-architecture/identity-access-management";
    }

    @GetMapping("/enterprise-architecture/cybersecurity")
    public String cybersecurity() {
        return "enterprise-architecture/cybersecurity";
    }

    @GetMapping("/enterprise-architecture/zero-trust")
    public String zeroTrust() {
        return "enterprise-architecture/zero-trust";
    }

    @GetMapping("/enterprise-architecture/hipaa")
    public String hipaa() {
        return "enterprise-architecture/hipaa";
    }

    @GetMapping("/enterprise-architecture/soc-1-soc-2")
    public String soc1Soc2() {
        return "enterprise-architecture/soc-1-soc-2";
    }

    @GetMapping("/enterprise-architecture/fedramp")
    public String fedramp() {
        return "enterprise-architecture/fedramp";
    }

    @GetMapping("/enterprise-architecture/gdpr")
    public String gdpr() {
        return "enterprise-architecture/gdpr";
    }

    @GetMapping("/enterprise-architecture/pci-dss")
    public String pciDss() {
        return "enterprise-architecture/pci-dss";
    }

    @GetMapping("/enterprise-architecture/ccpa")
    public String ccpa() {
        return "enterprise-architecture/ccpa";
    }
}
