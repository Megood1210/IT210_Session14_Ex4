package com.session14.bai4.controller;

import com.session14.bai4.repository.ProductRepository;
import com.session14.bai4.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequiredArgsConstructor
public class OrderController {
    private final OrderService service;
    private final ProductRepository productRepo;

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("products", productRepo.findAll());
        return "index";
    }

    @PostMapping("/buy")
    public String buy(@RequestParam Long productId, @RequestParam int quantity, Model model) {
        String msg = service.checkout(productId, quantity);
        model.addAttribute("message", msg);

        return "redirect:/";
    }
}