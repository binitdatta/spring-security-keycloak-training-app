package com.example.securitytraining.web;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class VerticalItSpendController {

    @GetMapping("/vertical-it-spend/apparel")
    public String apparelItSpend() {
        return "vertical-it-spend/apparel";
    }

    @GetMapping("/vertical-it-spend/automotive")
    public String automotiveItSpend() {
        return "vertical-it-spend/automotive";
    }

    @GetMapping("/vertical-it-spend/coal-mining")
    public String coalMiningItSpend() {
        return "vertical-it-spend/coal-mining";
    }

    @GetMapping("/vertical-it-spend/consumer-electronics")
    public String consumerElectronicsItSpend() {
        return "vertical-it-spend/consumer-electronics";
    }

    @GetMapping("/vertical-it-spend/crude-oil")
    public String crudeOilItSpend() {
        return "vertical-it-spend/crude-oil";
    }

    @GetMapping("/vertical-it-spend/ecommerce")
    public String ecommerceItSpend() {
        return "vertical-it-spend/ecommerce";
    }

    @GetMapping("/vertical-it-spend/federal-government")
    public String federalGovernmentItSpend() {
        return "vertical-it-spend/federal-government";
    }

    @GetMapping("/vertical-it-spend/grocery-supermarket")
    public String grocerySupermarketItSpend() {
        return "vertical-it-spend/grocery-supermarket";
    }

    @GetMapping("/vertical-it-spend/health-insurance")
    public String healthInsuranceItSpend() {
        return "vertical-it-spend/health-insurance";
    }

    @GetMapping("/vertical-it-spend/hospital-chain")
    public String hospitalChainItSpend() {
        return "vertical-it-spend/hospital-chain";
    }

    @GetMapping("/vertical-it-spend/insurance")
    public String insuranceItSpend() {
        return "vertical-it-spend/insurance";
    }

    @GetMapping("/vertical-it-spend/nationwide-bank")
    public String nationwideBankItSpend() {
        return "vertical-it-spend/nationwide-bank";
    }

    @GetMapping("/vertical-it-spend/pharmaceutical-retail")
    public String pharmaceuticalRetailItSpend() {
        return "vertical-it-spend/pharmaceutical-retail";
    }

    @GetMapping("/vertical-it-spend/streaming-platform")
    public String streamingPlatformItSpend() {
        return "vertical-it-spend/streaming-platform";
    }

    @GetMapping("/vertical-it-spend/telecom-carrier")
    public String telecomCarrierItSpend() {
        return "vertical-it-spend/telecom-carrier";
    }

    @GetMapping("/vertical-it-spend/test-taking-organization")
    public String testTakingOrganizationItSpend() {
        return "vertical-it-spend/test-taking-organization";
    }



    @GetMapping("/vertical-it-spend/banking")
    public String bankingItSpend() {
        return "vertical-it-spend/banking";
    }


}
