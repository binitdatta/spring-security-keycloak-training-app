package com.example.securitytraining.web;


import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AiFutureCareersController {

    @GetMapping("/ai-future")
    public String aiFutureHome() {
        return "ai-future/index";
    }

    @GetMapping("/ai-future/01-what-is-ai")
    public String whatIsAi() {
        return "ai-future/01-what-is-ai";
    }

    @GetMapping("/ai-future/02-what-is-generative-ai")
    public String whatIsGenerativeAi() {
        return "ai-future/02-what-is-generative-ai";
    }

    @GetMapping("/ai-future/03-what-generative-ai-is-not")
    public String whatGenerativeAiIsNot() {
        return "ai-future/03-what-generative-ai-is-not";
    }

    @GetMapping("/ai-future/04-ai-is-not-human-intelligence")
    public String aiIsNotHumanIntelligence() {
        return "ai-future/04-ai-is-not-human-intelligence";
    }

    @GetMapping("/ai-future/05-ai-and-job-fear")
    public String aiAndJobFear() {
        return "ai-future/05-ai-and-job-fear";
    }

    @GetMapping("/ai-future/06-jobs-vs-tasks")
    public String jobsVsTasks() {
        return "ai-future/06-jobs-vs-tasks";
    }

    @GetMapping("/ai-future/07-llm-basics")
    public String llmBasics() {
        return "ai-future/07-llm-basics";
    }

    @GetMapping("/ai-future/08-prompts-context-tokens")
    public String promptsContextTokens() {
        return "ai-future/08-prompts-context-tokens";
    }

    @GetMapping("/ai-future/09-training-vs-inference")
    public String trainingVsInference() {
        return "ai-future/09-training-vs-inference";
    }

    @GetMapping("/ai-future/10-ai-can-be-wrong")
    public String aiCanBeWrong() {
        return "ai-future/10-ai-can-be-wrong";
    }

    @GetMapping("/ai-future/11-grounding-rag")
    public String groundingRag() {
        return "ai-future/11-grounding-rag";
    }

    @GetMapping("/ai-future/12-ai-human-collaboration")
    public String aiHumanCollaboration() {
        return "ai-future/12-ai-human-collaboration";
    }

    @GetMapping("/ai-future/13-ai-augmented-worker")
    public String aiAugmentedWorker() {
        return "ai-future/13-ai-augmented-worker";
    }

    @GetMapping("/ai-future/14-ai-jobs-nontechnical")
    public String aiJobsNontechnical() {
        return "ai-future/14-ai-jobs-nontechnical";
    }

    @GetMapping("/ai-future/15-ai-jobs-technical")
    public String aiJobsTechnical() {
        return "ai-future/15-ai-jobs-technical";
    }

    @GetMapping("/ai-future/16-domain-expertise")
    public String domainExpertise() {
        return "ai-future/16-domain-expertise";
    }

    @GetMapping("/ai-future/17-imagination")
    public String imagination() {
        return "ai-future/17-imagination";
    }

    @GetMapping("/ai-future/18-build-pocs")
    public String buildPocs() {
        return "ai-future/18-build-pocs";
    }

    @GetMapping("/ai-future/19-what-is-agentic-ai")
    public String whatIsAgenticAi() {
        return "ai-future/19-what-is-agentic-ai";
    }

    @GetMapping("/ai-future/20-chatbot-vs-agent")
    public String chatbotVsAgent() {
        return "ai-future/20-chatbot-vs-agent";
    }

    @GetMapping("/ai-future/21-agent-tools")
    public String agentTools() {
        return "ai-future/21-agent-tools";
    }

    @GetMapping("/ai-future/22-agent-planning")
    public String agentPlanning() {
        return "ai-future/22-agent-planning";
    }

    @GetMapping("/ai-future/23-human-in-the-loop")
    public String humanInTheLoop() {
        return "ai-future/23-human-in-the-loop";
    }

    @GetMapping("/ai-future/24-multi-agent-systems")
    public String multiAgentSystems() {
        return "ai-future/24-multi-agent-systems";
    }

    @GetMapping("/ai-future/25-ai-retail")
    public String aiRetail() {
        return "ai-future/25-ai-retail";
    }

    @GetMapping("/ai-future/26-ai-banking")
    public String aiBanking() {
        return "ai-future/26-ai-banking";
    }

    @GetMapping("/ai-future/27-ai-healthcare")
    public String aiHealthcare() {
        return "ai-future/27-ai-healthcare";
    }

    @GetMapping("/ai-future/28-ai-manufacturing")
    public String aiManufacturing() {
        return "ai-future/28-ai-manufacturing";
    }

    @GetMapping("/ai-future/29-ai-supply-chain")
    public String aiSupplyChain() {
        return "ai-future/29-ai-supply-chain";
    }

    @GetMapping("/ai-future/30-ai-education")
    public String aiEducation() {
        return "ai-future/30-ai-education";
    }

    @GetMapping("/ai-future/31-ai-government")
    public String aiGovernment() {
        return "ai-future/31-ai-government";
    }

    @GetMapping("/ai-future/32-ai-small-business")
    public String aiSmallBusiness() {
        return "ai-future/32-ai-small-business";
    }

    @GetMapping("/ai-future/33-ai-needs-enterprise-systems")
    public String aiNeedsEnterpriseSystems() {
        return "ai-future/33-ai-needs-enterprise-systems";
    }

    @GetMapping("/ai-future/34-ai-and-apis")
    public String aiAndApis() {
        return "ai-future/34-ai-and-apis";
    }

    @GetMapping("/ai-future/35-ai-and-databases")
    public String aiAndDatabases() {
        return "ai-future/35-ai-and-databases";
    }

    @GetMapping("/ai-future/36-ai-and-iam")
    public String aiAndIam() {
        return "ai-future/36-ai-and-iam";
    }

    @GetMapping("/ai-future/37-ai-and-cybersecurity")
    public String aiAndCybersecurity() {
        return "ai-future/37-ai-and-cybersecurity";
    }

    @GetMapping("/ai-future/38-ai-governance")
    public String aiGovernance() {
        return "ai-future/38-ai-governance";
    }

    @GetMapping("/ai-future/39-ai-product-manager")
    public String aiProductManager() {
        return "ai-future/39-ai-product-manager";
    }

    @GetMapping("/ai-future/40-ai-solution-architect")
    public String aiSolutionArchitect() {
        return "ai-future/40-ai-solution-architect";
    }

    @GetMapping("/ai-future/41-ai-security")
    public String aiSecurity() {
        return "ai-future/41-ai-security";
    }

    @GetMapping("/ai-future/42-ai-governance-careers")
    public String aiGovernanceCareers() {
        return "ai-future/42-ai-governance-careers";
    }

    @GetMapping("/ai-future/43-ai-data-careers")
    public String aiDataCareers() {
        return "ai-future/43-ai-data-careers";
    }

    @GetMapping("/ai-future/44-agent-engineering")
    public String agentEngineering() {
        return "ai-future/44-agent-engineering";
    }

    @GetMapping("/ai-future/45-human-ai-design")
    public String humanAiDesign() {
        return "ai-future/45-human-ai-design";
    }

    @GetMapping("/ai-future/46-ai-domain-consultants")
    public String aiDomainConsultants() {
        return "ai-future/46-ai-domain-consultants";
    }

    @GetMapping("/ai-future/47-start-with-problem")
    public String startWithProblem() {
        return "ai-future/47-start-with-problem";
    }

    @GetMapping("/ai-future/48-imagine-solution")
    public String imagineSolution() {
        return "ai-future/48-imagine-solution";
    }

    @GetMapping("/ai-future/49-build-small-poc")
    public String buildSmallPoc() {
        return "ai-future/49-build-small-poc";
    }

    @GetMapping("/ai-future/50-connect-real-systems")
    public String connectRealSystems() {
        return "ai-future/50-connect-real-systems";
    }

    @GetMapping("/ai-future/51-secure-ai")
    public String secureAi() {
        return "ai-future/51-secure-ai";
    }

    @GetMapping("/ai-future/52-measure-value")
    public String measureValue() {
        return "ai-future/52-measure-value";
    }

    @GetMapping("/ai-future/53-scale-responsibly")
    public String scaleResponsibly() {
        return "ai-future/53-scale-responsibly";
    }

    @GetMapping("/ai-future/54-your-ai-journey")
    public String yourAiJourney() {
        return "ai-future/54-your-ai-journey";
    }
}
