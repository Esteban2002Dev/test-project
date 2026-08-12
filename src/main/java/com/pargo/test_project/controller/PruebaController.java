package com.pargo.test_project.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

// Used for monolithic applications
// @Controller

// Indica que esta clase es un controlador REST
// Combina @Controller y @ResponseBody
@RestController
@RequestMapping("/api/prueba")
public class PruebaController {

    @GetMapping("/greetings")
    public String greetings() {
        return "Hola desde el controlador REST";
    }
}
