package com.demo.tapthecookie.controller;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.io.ByteArrayInputStream;
import java.io.ObjectInputStream;
import java.util.Base64;

@Controller
public class AdminController {

    /**
     * ⚠️ ACHTUNG: Dieser Endpoint ist ABSICHTLICH UNSICHER.
     * Er demonstriert eine Insecure Deserialization Schwachstelle (OWASP A08:2021).
     * NIEMALS in Produktion verwenden!
     */
    @GetMapping("/admin/session")
    @ResponseBody
    public String deserializeSession(HttpServletRequest request) {
        Cookie[] cookies = request.getCookies();
        if (cookies == null) return "No cookies found";

        for (Cookie cookie : cookies) {
            if ("bytestream".equals(cookie.getName())) {
                try {
                    byte[] data = Base64.getDecoder().decode(cookie.getValue());
                    ObjectInputStream ois = new ObjectInputStream(
                        new ByteArrayInputStream(data)
                    );
                    Object obj = ois.readObject();   // ← SCHWACHSTELLE
                    return "Deserialized: " + obj.toString();
                } catch (Exception e) {
                    return "Error: " + e.getMessage();
                }
            }
        }
        return "Cookie 'bytestream' not found";
    }
}
