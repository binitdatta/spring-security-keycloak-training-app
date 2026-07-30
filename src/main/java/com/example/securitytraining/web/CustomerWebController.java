package com.example.securitytraining.web;

import com.example.securitytraining.customer.CustomerNotFoundException;
import com.example.securitytraining.customer.CustomerRequest;
import com.example.securitytraining.customer.CustomerService;
import com.example.securitytraining.customer.CustomerStatus;
import com.example.securitytraining.customer.DuplicateCustomerException;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/customers")
public class CustomerWebController {

    private final CustomerService customerService;

    public CustomerWebController(CustomerService customerService) {
        this.customerService = customerService;
    }

    @GetMapping
    String list(Model model) {
        model.addAttribute("customers", customerService.findAll());
        return "customers/list";
    }

    @GetMapping("/new")
    @PreAuthorize("hasRole('ADMIN')")
    String newCustomer(Model model) {
        model.addAttribute("customer", new CustomerRequest());
        model.addAttribute("pageTitle", "Create Customer");
        model.addAttribute("formAction", "/customers");
        model.addAttribute("statuses", CustomerStatus.values());
        return "customers/form";
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    String create(@Valid @ModelAttribute("customer") CustomerRequest customer,
                  BindingResult bindingResult,
                  Model model,
                  RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            prepareForm(model, "Create Customer", "/customers");
            return "customers/form";
        }
        try {
            customerService.create(customer);
        } catch (DuplicateCustomerException exception) {
            bindingResult.reject("duplicate", exception.getMessage());
            prepareForm(model, "Create Customer", "/customers");
            return "customers/form";
        }
        redirectAttributes.addFlashAttribute("successMessage", "Customer created successfully.");
        return "redirect:/customers";
    }

    @GetMapping("/{id}/edit")
    @PreAuthorize("hasRole('ADMIN')")
    String edit(@PathVariable Long id, Model model) {
        model.addAttribute("customer", CustomerRequest.from(customerService.getEntity(id)));
        model.addAttribute("customerId", id);
        model.addAttribute("pageTitle", "Edit Customer");
        model.addAttribute("formAction", "/customers/" + id);
        model.addAttribute("statuses", CustomerStatus.values());
        return "customers/form";
    }

    @PostMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    String update(@PathVariable Long id,
                  @Valid @ModelAttribute("customer") CustomerRequest customer,
                  BindingResult bindingResult,
                  Model model,
                  RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("customerId", id);
            prepareForm(model, "Edit Customer", "/customers/" + id);
            return "customers/form";
        }
        try {
            customerService.update(id, customer);
        } catch (DuplicateCustomerException exception) {
            bindingResult.reject("duplicate", exception.getMessage());
            model.addAttribute("customerId", id);
            prepareForm(model, "Edit Customer", "/customers/" + id);
            return "customers/form";
        }
        redirectAttributes.addFlashAttribute("successMessage", "Customer updated successfully.");
        return "redirect:/customers";
    }

    @PostMapping("/{id}/delete")
    @PreAuthorize("hasRole('ADMIN')")
    String delete(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        customerService.delete(id);
        redirectAttributes.addFlashAttribute("successMessage", "Customer deleted successfully.");
        return "redirect:/customers";
    }

    private void prepareForm(Model model, String pageTitle, String formAction) {
        model.addAttribute("pageTitle", pageTitle);
        model.addAttribute("formAction", formAction);
        model.addAttribute("statuses", CustomerStatus.values());
    }
}
