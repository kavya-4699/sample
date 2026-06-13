package com.example.demo;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import java.io.IOException;

import org.springframework.stereotype.Component;
import org.springframework.web.filter.GenericFilterBean;

@Component
public class JwtFilter extends GenericFilterBean {

    @Override
    public void doFilter(
            ServletRequest request,
            ServletResponse response,
            FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest req =
                (HttpServletRequest) request;

        String header =
                req.getHeader("Authorization");

        if(header != null &&
                header.startsWith("Bearer ")) {

            String token =
                    header.substring(7);

            try {
                String user =
                        JwtUtil.validateToken(token);

                System.out.println(
                        "Valid User: " + user);

            } catch(Exception e) {

                System.out.println(
                        "Invalid Token");
            }
        }

        chain.doFilter(request,response);
    }
}