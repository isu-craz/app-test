package com.se1020.restaurant.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PageController {

    @GetMapping("/login")
    public String loginPage() {
        return "forward:/html-prototypes/login-portal.html";
    }

    @GetMapping("/waiter-dashboard")
    public String waiterDashboard() {
        return "forward:/html-prototypes/waiter-dashboard.html";
    }

    @GetMapping("/admin-dashboard")
    public String adminDashboard() {
        return "forward:/html-prototypes/admin-table-grid.html";
    }

    @GetMapping({"/customer-dashboard", "/customer-dashboard/{tab}"})
    public String customerDashboard() {
        return "forward:/html-prototypes/customer-booking.html";
    }

}
