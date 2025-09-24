//package com.rashmita.bankservice.feignclient;
//import com.rashmita.bankservice.security.dtos.LoginUserDto;
//import com.rashmita.common.model.ServerResponse;
//import org.springframework.cloud.openfeign.FeignClient;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.RequestBody;
//
//@FeignClient(name="authentication-service",url="http://localhost:8084/auth")
//public interface AuthenticationService {
//    @GetMapping("/login")
//    ServerResponse<?> authenticate(@RequestBody LoginUserDto loginUserDto);
//}
