package com.lms.serviceimpl;

import com.lms.dto.LoginDto;
import com.lms.dto.Role;
import com.lms.dto.UserDto;
import com.lms.dto.UserAuthResponse;;
import com.lms.entity.EmailVerification;
import com.lms.entity.User;
import com.lms.repo.EmailOtpRepo;
import com.lms.repo.UserRepo;
import com.lms.service.UserService;
import com.lms.util.EmailUtil;
import com.lms.util.OtpUtil;
import org.springframework.beans.BeanUtils;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class UserServiceImpl implements UserService {

    private final EmailUtil emailUtil;
    private final EmailOtpRepo emailRepo;
    private final UserRepo studentRepo;
    private final PasswordEncoder passwordEncoder;
    private final OtpUtil otpUtil;

    // ✅ Constructor Injection (ONLY)
    public UserServiceImpl(
            EmailUtil emailUtil,
            EmailOtpRepo emailRepo,
            UserRepo studentRepo,
            PasswordEncoder passwordEncoder, OtpUtil otpUtil) {

        this.emailUtil = emailUtil;
        this.emailRepo = emailRepo;
        this.studentRepo = studentRepo;
        this.passwordEncoder = passwordEncoder;
        this.otpUtil = otpUtil;
    }

    @Override
    public List<User> getRegisterData() {
        return studentRepo.findAll();
    }

    @Override
    public String saveData(UserDto userDto) {

        EmailVerification ev = emailRepo.findByEmail(userDto.getEmail());
        if (ev == null || !ev.getVerified()) {
            return "Please verify your email before registration";
        }

        User user = new User();
        BeanUtils.copyProperties(userDto, user);
        user.setPassword(
                passwordEncoder.encode(userDto.getPassword())
        );

        user.setRole(Role.STUDENT);
        studentRepo.save(user);
        return "Registration successful";
    }

    @Override
    public String mailVerification(String email) {
        User existingStudent = studentRepo.findByEmail(email);
        if (existingStudent != null) {
            return "EMAIL_EXISTS";
        }
        Integer otp = otpUtil.paswdGenerator();
        EmailVerification emailOtp = new EmailVerification();
        emailOtp.setEmail(email);
        emailOtp.setOtp(otp);
        emailOtp.setExpiryTime(LocalDateTime.now().plusMinutes(5));
        emailOtp.setVerified(false);
        emailRepo.save(emailOtp);
        // Send email
        emailUtil.sendMail(
                email,
                "Email Verification Code",
                "Your Email Verification Code is: " + otp
        );
        return "OTP_SENT";
    }

    @Override
    public Boolean otpVerification(Integer enteredOtp, String email) {

        EmailVerification emailVerification = emailRepo.findByEmail(email);
        if (emailVerification == null) {
            return false;
        }

        if (!enteredOtp.equals(emailVerification.getOtp())) {
            return false;
        }

        if (emailVerification.getExpiryTime().isBefore(LocalDateTime.now())) {
            return false;
        }

        emailVerification.setVerified(true);
        emailRepo.save(emailVerification);

        return true;
    }

    @Override
    public UserAuthResponse validateUser(LoginDto loginDto) {
        System.out.println("Validate_user methods is calling ");
        User student = studentRepo.findByEmail(loginDto.getEmail());

        Role role = student.getRole();

        System.out.println("validate_user and user is: "+ role);
        if (student == null) {
            System.out.println("User not found");
            return new UserAuthResponse(false, null, "User not found");
        }

        boolean matches = passwordEncoder.matches(
                loginDto.getPassword(),
                student.getPassword()
        );

        if (!matches) {
            System.out.println("Incorrect Passwords");
            return new UserAuthResponse(false, student.getEmail(), "Incorrect Password");
        }

        System.out.println("LoginSuccess fully");
        return new UserAuthResponse(true, student.getEmail(), "Login Successfully",role);
    }
}
