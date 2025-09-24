//package com.rashmita.authenticationservice.controllers;
//import com.rashmita.bankservice.security.repositories.UserRepository;
//import com.rashmita.bankservice.security.services.JwtService;
//import com.rashmita.bankservice.security.services.UserService;
//import lombok.RequiredArgsConstructor;
//import lombok.extern.slf4j.Slf4j;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.http.*;
//import org.springframework.security.core.userdetails.User;
//import org.springframework.security.core.userdetails.UserDetails;
//import org.springframework.security.crypto.password.PasswordEncoder;
//import org.springframework.util.LinkedMultiValueMap;
//import org.springframework.util.MultiValueMap;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RequestParam;
//import org.springframework.web.bind.annotation.RestController;
//import org.springframework.web.client.RestTemplate;
//
//import java.util.Collections;
//import java.util.Map;
//import java.util.UUID;
//
//@RestController
//@RequestMapping("/auth/google")
//@RequiredArgsConstructor
//@Slf4j
//public class GoogleAuthController {
//
//    @Value("${spring.security.oauth2.client.registration.google.client-id}")
//    private String clientId;
//
//    @Value("${spring.security.oauth2.client.registration.google.client-secret}")
//    private String clientSecret;
//
//    @Value("${spring.security.oauth2.client.registration.google.redirect-uri}")
//    private String redirectUri;
//
//    private final RestTemplate restTemplate;
//    private final UserService userService;
//    private final UserRepository userRepository;
//    private final PasswordEncoder passwordEncoder;
//    private final JwtService jwtService;
//
//    @GetMapping("/callback")
//    public ResponseEntity<?> handleGoogleCallback(@RequestParam String code) {
//        try {
//            // Step 1: Exchange code for tokens
//            String tokenEndpoint = "https://oauth2.googleapis.com/token";
//            MultiValueMap<String, String> params = new LinkedMultiValueMap<>();
//            params.add("code", code);
//            params.add("client_id", clientId);
//            params.add("client_secret", clientSecret);
//            params.add("redirect_uri", redirectUri);
//            params.add("grant_type", "authorization_code");
//
//            HttpHeaders headers = new HttpHeaders();
//            headers.setContentType(MediaType.APPLICATION_FORM_URLENCODED);
//            HttpEntity<MultiValueMap<String, String>> request = new HttpEntity<>(params, headers);
//
//            ResponseEntity<Map> tokenResponse = restTemplate.postForEntity(tokenEndpoint, request, Map.class);
//            if (!tokenResponse.getStatusCode().is2xxSuccessful() || !tokenResponse.hasBody()) {
//                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Failed to retrieve access token");
//            }
//
//            String idToken = (String) tokenResponse.getBody().get("id_token");
//            if (idToken == null) {
//                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("ID token not found");
//            }
//
//            // Step 2: Get user info from Google
//            String userInfoUrl = "https://oauth2.googleapis.com/tokeninfo?id_token=" + idToken;
//            ResponseEntity<Map> userInfoResponse = restTemplate.getForEntity(userInfoUrl, Map.class);
//
//            if (!userInfoResponse.getStatusCode().is2xxSuccessful() || !userInfoResponse.hasBody()) {
//                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Failed to retrieve user info");
//            }
//
//            Map<String, Object> userInfo = userInfoResponse.getBody();
//            String email = (String) userInfo.get("email");
//            if (email == null) {
//                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Email not found in user info");
//            }
//
//            // Step 3: Load or create user
//            UserDetails userDetails;
//            try {
//                userDetails = userService.loadUserByUsername(email);
//            } catch (Exception e) {
//                User user = new User();
//                user.setEmail(email);
//                user.setUsername(email);
//                user.setPassword(passwordEncoder.encode(UUID.randomUUID().toString()));
//                user.setRole(Role.USER); // Use correct Role enum
//                userRepository.save(user);
//                userDetails = userService.loadUserByUsername(email);
//            }
//
//            // Step 4: Generate JWT
//            String jwtToken = jwtService.generateToken(userDetails);
//            return ResponseEntity.ok(Collections.singletonMap("token", jwtToken));
//
//        } catch (Exception e) {
//            log.error("Exception in Google OAuth callback", e);
//            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Internal server error");
//        }
//    }
//}
