package com.lms.repo;

import com.lms.entity.EmailVerification;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmailOtpRepo extends JpaRepository<EmailVerification,Long> {

    public EmailVerification findByEmail(String email);
}
