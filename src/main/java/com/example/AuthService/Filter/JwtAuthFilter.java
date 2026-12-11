//package com.example.AuthService.Filter;
//
//
//
//import com.example.AuthService.Service.JwtService;
//import com.example.AuthService.Service.UserDetailServiceImpl;
//import jakarta.servlet.*;
//import jakarta.servlet.http.*;
//import lombok.RequiredArgsConstructor;
//import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
//import org.springframework.security.core.context.SecurityContextHolder;
//import org.springframework.security.core.userdetails.UserDetails;
//import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
//import org.springframework.stereotype.Component;
//import org.springframework.web.filter.OncePerRequestFilter;
//
//import java.io.IOException;
//
//@Component
//@RequiredArgsConstructor
//public class JwtAuthFilter extends OncePerRequestFilter {
//
//    private final JwtService jwtService;
//    private final UserDetailServiceImpl userDetailService;
//
//    @Override
//    protected void doFilterInternal(HttpServletRequest request,
//                                    HttpServletResponse response,
//                                    FilterChain chain) throws ServletException, IOException {
//
//        String token = readToken(request);
//
//        if (token != null && SecurityContextHolder.getContext().getAuthentication() == null) {
//            try {
//                String email = jwtService.extractEmail(token);
//                if (email != null) {
//                    UserDetails user = userDetailService.loadUserByUsername(email);
//                    if (jwtService.isTokenValid(token, user.getUsername())) {
//                        var auth = new UsernamePasswordAuthenticationToken(
//                                user, null, user.getAuthorities());
//                        auth.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
//                        SecurityContextHolder.getContext().setAuthentication(auth);
//                    }
//                }
//            } catch (Exception ex) {
//                // invalid/expired token — leave context empty → downstream gets 401/403
//            }
//        }
//        chain.doFilter(request, response);
//    }
//
//    private String readToken(HttpServletRequest request) {
//        String header = request.getHeader("Authorization");
//        if (header != null && header.startsWith("Bearer ")) {
//            return header.substring(7);
//        }
//        if (request.getCookies() != null) {
//            for (Cookie c : request.getCookies()) {
//                if ("jwtToken".equals(c.getName())) return c.getValue();
//            }
//        }
//        return null;
//    }
//
//    @Override
//    protected boolean shouldNotFilter(HttpServletRequest request) {
//        String path = request.getServletPath();
//        return path.startsWith("/auth/signup")
//                || path.startsWith("/auth/signin")
//                || path.startsWith("/swagger-ui")
//                || path.startsWith("/v3/api-docs")
//                || path.startsWith("/actuator");
//    }
//}