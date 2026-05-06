package com.example.ss9_bai3_java_application;

import java.time.Duration;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseCookie;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.CookieValue;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class ThemeController {

    private static final String THEME_COOKIE_NAME = "theme";
    private static final String LIGHT_THEME = "light";
    private static final String DARK_THEME = "dark";
    private static final Duration COOKIE_AGE = Duration.ofDays(30);

    @GetMapping("/")
    public String home(
            @CookieValue(value = THEME_COOKIE_NAME, defaultValue = LIGHT_THEME) String theme,
            Model model) {
        String safeTheme = normalizeTheme(theme);

        model.addAttribute("theme", safeTheme);
        model.addAttribute("darkMode", DARK_THEME.equals(safeTheme));

        return "index";
    }

    @PostMapping("/change-theme")
    public String changeTheme(
            @RequestParam(value = "theme", defaultValue = LIGHT_THEME) String theme,
            HttpServletRequest request,
            HttpServletResponse response) {
        String safeTheme = normalizeTheme(theme);

        ResponseCookie cookie = ResponseCookie.from(THEME_COOKIE_NAME, safeTheme)
                .path("/")
                .maxAge(COOKIE_AGE)
                .httpOnly(true)
                .secure(request.isSecure())
                .sameSite("Lax")
                .build();

        response.addHeader(HttpHeaders.SET_COOKIE, cookie.toString());

        return "redirect:/";
    }

    private String normalizeTheme(String theme) {
        if (DARK_THEME.equalsIgnoreCase(theme)) {
            return DARK_THEME;
        }
        return LIGHT_THEME;
    }
}
