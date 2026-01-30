package com.lms.service;

import com.lms.dto.LoginDto;
import com.lms.dto.UserDto;
import com.lms.dto.UserAuthResponse;
import com.lms.entity.User;

import java.util.List;

public interface UserService {

    public List<User> getRegisterData();

    public String saveData(UserDto studentRegisterDto);

    public String mailVerification(String email);

    public Boolean otpVerification(Integer otp, String email);

    public UserAuthResponse validateUser(LoginDto loginDto);


}
