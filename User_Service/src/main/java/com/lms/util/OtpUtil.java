package com.lms.util;

import org.springframework.stereotype.Component;

import java.util.Random;

@Component
public class OtpUtil {

    public  Integer paswdGenerator(){
        Random random = new Random();
        Integer otp = 1000 + random.nextInt(9000);
        System.out.println("4-digit OTP: " + otp);

        return otp;
    }
}
