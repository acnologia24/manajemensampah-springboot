package com.example.manajemensampah.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class LoginController {

    @PostMapping("/login")
    public String prosesLogin(
            @RequestParam String username,
            @RequestParam String password,
            Model model) {

        // akun dummy (untuk tugas)
        if (username.equals("admin") && password.equals("123")) {
            return "redirect:/sampah";
        } else {
            model.addAttribute("error", true);
            return "login";
        }
    }
}
