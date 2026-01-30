package com.lms.controller;

import com.lms.dto.AuthResponseDto;
import com.lms.dto.LoginDto;
import com.lms.dto.UserAuthResponse;
import com.lms.service.UserServiceClient;
import com.lms.util.JwtUtil;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final UserServiceClient userServiceClient;

    public AuthController(UserServiceClient userServiceClient) {
        this.userServiceClient = userServiceClient;
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponseDto> login(@RequestBody LoginDto loginDto) {

        System.out.println("login controller");
        ResponseEntity<UserAuthResponse> response =
                userServiceClient.validateUser(loginDto);

        System.out.println("response: "+ response);
        UserAuthResponse authResponse = response.getBody();
        System.out.println("auth response: "+ authResponse);

        if (authResponse == null || !authResponse.isSuccess()) {
            System.out.println("invalid credintial");
            return new ResponseEntity<>(new AuthResponseDto("Invalid Credential"),HttpStatus.UNAUTHORIZED);


        }

        // ✅ Generate JWT using email from response body
        String token = JwtUtil.generateToken(authResponse.getEmail());
        System.out.println(token);
        return new ResponseEntity<>(new AuthResponseDto(token,authResponse.getRole()),HttpStatus.OK);
    }

}
