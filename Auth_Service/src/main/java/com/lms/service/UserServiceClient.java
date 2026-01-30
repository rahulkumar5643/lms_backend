package com.lms.service;

import com.lms.dto.LoginDto;
import com.lms.dto.UserAuthResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;


@FeignClient(name = "User-Service", url = "http://localhost:8081")
public interface UserServiceClient {

    @PostMapping("/api/validate-user")
     ResponseEntity<UserAuthResponse> validateUser(@RequestBody LoginDto loginDto);
}
