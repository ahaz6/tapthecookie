package com.demo.tapthecookie.config;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * Minimale "Security" ueber einen Session-Check-Interceptor (kein Spring Security
 * Login-Flow). Alle Routen ausser den oeffentlichen erfordern eine HttpSession mit
 * gesetztem "userId".
 */
@Configuration
public class SecurityConfig implements WebMvcConfigurer {

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(new SessionInterceptor());
    }

    static class SessionInterceptor implements HandlerInterceptor {
        @Override
        public boolean preHandle(HttpServletRequest request, HttpServletResponse response,
                                 Object handler) throws Exception {
            String path = request.getRequestURI();

            if (path.equals("/login") || path.equals("/register")
                    || path.startsWith("/css/") || path.startsWith("/h2-console")) {
                return true;
            }

            HttpSession session = request.getSession(false);
            if (session != null && session.getAttribute("userId") != null) {
                return true;
            }

            response.sendRedirect("/login");
            return false;
        }
    }
}
