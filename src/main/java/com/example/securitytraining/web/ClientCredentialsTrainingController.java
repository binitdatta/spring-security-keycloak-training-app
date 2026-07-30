package com.example.securitytraining.web;

import com.example.securitytraining.training.ClientCredentialsDemoService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/training/client-credentials")
public class ClientCredentialsTrainingController {

    private final ClientCredentialsDemoService demoService;

    public ClientCredentialsTrainingController(ClientCredentialsDemoService demoService) {
        this.demoService = demoService;
    }

    @GetMapping
    String page() {
        return "training/client-credentials";
    }

    @PostMapping("/run")
    String run(Model model) {
        try {
            model.addAttribute("demoResult", demoService.execute());
        } catch (Exception exception) {
            model.addAttribute("demoError", exception.getMessage());
        }
        return "training/client-credentials";
    }
}
