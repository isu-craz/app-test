package com.se1020.restaurant.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PageController {

    @GetMapping("/login")
    public String loginPage() {
        return "forward:/html-prototypes/login-portal.html";
    }

    @GetMapping({"/waiter-dashboard", "/waiter-dashboard/{tab}"})
    public String waiterDashboard() {
        return "forward:/html-prototypes/waiter-dashboard.html";
    }

    @GetMapping({"/admin-dashboard", "/admin-dashboard/{tab}"})
    public String adminDashboard() {
        return "forward:/html-prototypes/admin-dashboard.html";
    }

    @GetMapping({"/customer-dashboard", "/customer-dashboard/{tab}"})
    public String customerDashboard() {
        return "forward:/html-prototypes/customer-booking.html";
    }

}
