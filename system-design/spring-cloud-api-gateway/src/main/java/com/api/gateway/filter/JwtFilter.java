//package com.api.gateway.filter;
//
//import jakarta.servlet.ServletException;
//import org.springframework.stereotype.Component;
//import org.springframework.web.filter.OncePerRequestFilter;
//
//import java.io.IOException;
//
//@Component
//public class JwtFilter extends OncePerRequestFilter {
//
//
//    @Override
//    protected void doFilterInternal(jakarta.servlet.http.HttpServletRequest request, jakarta.servlet.http.HttpServletResponse response, jakarta.servlet.FilterChain filterChain) throws ServletException, IOException {
//
//        String authHeader=request.getHeader("Authorization");
//        if(authHeader!=null && authHeader.startsWith("Bearer")){
//            String token = authHeader.substring(7);
//
//        }
//    }
//}
