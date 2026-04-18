package com.re.session9_bai3.controller;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;


@Controller
public class ThemeController {

    @PostMapping("/change-theme")
    public String changeTheme(@RequestParam("theme") String theme,
                              HttpServletResponse response) {

        Cookie cookie = new Cookie("theme", theme);

        cookie.setMaxAge(60 * 60 * 24 * 30);
        cookie.setPath("/");
        cookie.setHttpOnly(true);
        cookie.setSecure(false);

        response.addCookie(cookie);

        return "redirect:/";
    }
}