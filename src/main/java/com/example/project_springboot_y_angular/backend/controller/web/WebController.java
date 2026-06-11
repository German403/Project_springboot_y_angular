package com.example.project_springboot_y_angular.backend.controller.web;

import com.example.project_springboot_y_angular.backend.model.Product;
import com.example.project_springboot_y_angular.backend.service.ProductService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class WebController {

    private final ProductService productService;

    public WebController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping("/")
    public String Web(Model model) {
        model.addAttribute("mensaje", "Thymeleaf test");

        return "leaf";
    }

    @GetMapping("/productos")
    public String productsList(Model model) {
        model.addAttribute("mensaje", "Listado de productos");
        model.addAttribute("productos", productService.getAllProducts());
        model.addAttribute("productForm", new Product());

        return "products";
    }

//    @PostMapping("/productos")
//    public String createProduct(@ModelAttribute Product product) {
//        productService.addProduct(product);
//        return "redirect:/productos";
//    }
}