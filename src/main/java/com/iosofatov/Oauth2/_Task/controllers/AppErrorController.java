package com.iosofatov.Oauth2._Task.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AppErrorController {

    @GetMapping("/auth-error")
    public String authError(Model model) {
        model.addAttribute("message", "Ошибка аутентификации. Пожалуйста, войдите в систему.");
        return "error";
    }

    @GetMapping("/access-denied")
    public String accessDenied(Model model) {
        model.addAttribute("message", "У вас недостаточно прав для доступа к этому ресурсу.");
        return "error";
    }


    @GetMapping("/error")
    public String generalError(Model model) {
        model.addAttribute("message", "Произошла ошибка. Пожалуйста, попробуйте позже.");
        return "error";
    }
}

