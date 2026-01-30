package com.lms.controller;

import com.lms.dto.LoginDto;
import com.lms.dto.UserDto;
import com.lms.dto.UserAuthResponse;
import com.lms.entity.User;
import com.lms.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = {
        "http://localhost:5500",
        "http://127.0.0.1:5500"
})
@RestController
@RequestMapping("/api")
public class StudentController {

   @Autowired
   private UserService studentService;

   @GetMapping("/get-register")
   public ResponseEntity<List<User>> getregisterUser() {

       List<User>  getAllData =  studentService.getRegisterData();

       return new ResponseEntity<>(getAllData,HttpStatus.OK);
   }

    @PostMapping("/validate-user")
    public ResponseEntity<UserAuthResponse> validateUser(
            @RequestBody LoginDto loginDto) {

       System.out.println("validate_User methods is calling");
        UserAuthResponse status = studentService.validateUser(loginDto);
        System.out.println("validate_user calling fron the controller: "+status.getRole());
        if (status.isSuccess()) {
            System.out.println("User valid");
            return ResponseEntity.ok(status);
        }
        System.out.println("User Unvalid");
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                .body(status);
    }


    @PostMapping("/register")
    public ResponseEntity<String> registerUser(@RequestBody UserDto studentRegisterDto) {

       String status =  studentService.saveData(studentRegisterDto);

        return new ResponseEntity<>(status,HttpStatus.OK);
    }

    @PostMapping("/mailsend")
    public ResponseEntity<String> mailSend(@RequestParam String email) {

        String result = studentService.mailVerification(email);

        if ("OTP_SENT".equals(result)) {
            System.out.println("email send success fully");
            return ResponseEntity.ok("Email Send Successfully");
        }

        if("EMAIL_EXISTS".equals(result)){
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body("Email Already Exists");
        }

        return ResponseEntity
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body("Somethings went wrong");
    }



    @PostMapping("/otp-verified")
    public ResponseEntity<String> otpVerification(@RequestParam Integer otp, @RequestParam String email){

        Boolean status = studentService.otpVerification(otp,email);
        System.out.println(otp);
        System.out.println(email);
        System.out.println(status);
        if(status){
            System.out.println("otp is verified....");
            return new ResponseEntity<>("otp verified",HttpStatus.OK);
        }else{

            System.out.println("otp is not verified....");
            return new ResponseEntity<>("otp not verified",HttpStatus.BAD_REQUEST);
        }


    }
}
