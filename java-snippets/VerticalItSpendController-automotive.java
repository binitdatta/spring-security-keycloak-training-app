package com.example.securitytraining.web;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class VerticalItSpendController {

    @GetMapping("/vertical-it-spend/automotive")
    public String automotiveItSpend() {
        return "vertical-it-spend/automotive";
    }
}
