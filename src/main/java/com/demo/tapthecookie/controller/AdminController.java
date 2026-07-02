package com.demo.tapthecookie.controller;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.io.ByteArrayInputStream;
import java.io.InvalidClassException;
import java.io.ObjectInputStream;
import java.io.ObjectStreamClass;
import java.io.IOException;
import java.util.Base64;

@Controller
public class AdminController {

    @GetMapping("/admin/session")
    @ResponseBody
    public String deserializeSession(HttpServletRequest request) {
        Cookie[] cookies = request.getCookies();
        if (cookies == null) return "No cookies found";

        for (Cookie cookie : cookies) {
            if ("bytestream".equals(cookie.getName())) {
                try {
                    byte[] data = Base64.getDecoder().decode(cookie.getValue());

                    // Hier ist der FIX!
                    ObjectInputStream ois = new ObjectInputStream(
                            new ByteArrayInputStream(data)
                    ) {
                        @Override
                        protected Class<?> resolveClass(ObjectStreamClass desc)
                                throws IOException, ClassNotFoundException {
                            if (!desc.getName().startsWith("com.demo.tapthecookie")) {
                                throw new InvalidClassException(
                                        "Blocked!",
                                        "Gefährliche Klasse blockiert: " + desc.getName()
                                );
                            }
                            return super.resolveClass(desc);
                        }
                    };

                    Object obj = ois.readObject();
                    return "Deserialized: " + obj.toString();
                } catch (Exception e) {
                    return "Error: " + e.getMessage();
                }
            }
        }
        return "Cookie 'bytestream' not found";
    }
}