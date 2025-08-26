package com.ration_shop.ration_booking.controllers;

import com.ration_shop.ration_booking.DTO.BasicInfoDTO;
import com.ration_shop.ration_booking.DTO.SetPasswordDTO;
import com.ration_shop.ration_booking.entities.User;
import com.ration_shop.ration_booking.repository.UserRepository;
import com.ration_shop.ration_booking.services.UserService;
import jakarta.validation.Valid;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserService userService;
    @Autowired
    private UserRepository userRepository;

    /** STEP 1: Register basic info + send OTP */
    @PostMapping("/register")
    public ResponseEntity<Map<String, Object>> registerUser(@Valid @RequestBody BasicInfoDTO dto) {
        userService.registerStep1(dto);
        Map<String, Object> res = new HashMap<>();
        res.put("success", true);
        res.put("message", "User registered. OTP sent to email: " + dto.getEmail());
        return ResponseEntity.status(HttpStatus.CREATED).body(res);
    }

    /** STEP 1a: Alternative register step1 endpoint */
    @PostMapping("/register/step1")
    public ResponseEntity<Map<String, Object>> registerStep1(@Valid @RequestBody BasicInfoDTO dto) {
        userService.registerStep1(dto);
        Map<String, Object> res = new HashMap<>();
        res.put("success", true);
        res.put("message", "User registered. OTP sent to email.");
        return ResponseEntity.status(HttpStatus.CREATED).body(res);
    }

    /** STEP 2: Verify email OTP */
    @PostMapping("/register/verify-otp")
    public ResponseEntity<?> verifyOtp(@RequestBody Map<String, String> body) {
        String email = body.get("email");
        String otp = body.get("otp");

        boolean verified = userService.verifyOtp(email, otp);

        Map<String, Object> response = new HashMap<>();
        response.put("success", verified);
        response.put("message", verified ? "Email verified successfully" : "Invalid or expired OTP");

        if (verified) {
            User user = userRepository.findByEmail(email)
                    .orElseThrow(() -> new RuntimeException("User not found"));
            response.put("userId", user.getId()); // ✅ return ID
        }

        return ResponseEntity.ok(response);
    }
    /** STEP 3: Set Password */
    @PostMapping("/register/{id}/set-password")
    public ResponseEntity<Map<String, Object>> setPassword(@PathVariable Long id,
                                         @Valid @RequestBody SetPasswordDTO dto) {
        String result = userService.setPassword(id, dto);

        Map<String, Object> res = new HashMap<>();
        if ("User not found".equals(result)) {
            res.put("success", false);
            res.put("message", result);
            return ResponseEntity.badRequest().body(res);
        }

        res.put("success", true);
        res.put("message", "Password set successfully");
        return ResponseEntity.ok(res);
    }


    /** STEP 4.1: Aadhaar KYC - Initiate */
    @PostMapping("/register/kyc/initiate")
    public ResponseEntity<?> initiateKyc(@RequestBody Map<String, String> payload) {
        String rationNumber = payload.get("rationNumber");
        String aadhaarNumber = payload.get("aadhaarNumber");

        if (rationNumber == null || aadhaarNumber == null) {
            return ResponseEntity.badRequest().body("Missing ration or aadhaar number");
        }

        String message = userService.initiateKyc(rationNumber, aadhaarNumber);

        return ResponseEntity.ok(Map.of(
            "success", true,
            "message", message
        ));
    }


    /** STEP 4.2: Aadhaar KYC - Complete */
    @PostMapping("/register/kyc/complete")
    public ResponseEntity<Map<String, Object>> completeKyc(@RequestParam String email,
                                         @RequestParam String aadhaarNumber,
                                         @RequestParam String otp) {
        boolean success = userService.completeKyc(email, aadhaarNumber, otp);

        Map<String, Object> res = new HashMap<>();
        res.put("success", success);
        res.put("message", success ? "KYC completed successfully" : "Invalid Aadhaar or OTP");

        return success ? ResponseEntity.ok(res) : ResponseEntity.badRequest().body(res);
    }

    /** STEP 5.1: Login - Request OTP */
//    @PostMapping("/login")
//    public ResponseEntity<Map<String, Object>> login(@RequestBody Map<String, String> body) {
//        String email = body.get("email");
//        String password = body.get("password");
//
//        try {
//            String msg = userService.loginWithPassword(email, password);
//            Map<String, Object> res = new HashMap<>();
//            res.put("success", true);
//            res.put("message", msg);
//            return ResponseEntity.ok(res);
//        } catch (RuntimeException e) {
//            Map<String, Object> res = new HashMap<>();
//            res.put("success", false);
//            res.put("message", e.getMessage());
//            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(res);
//        }
//    }
//
//
//
//    /** STEP 5.2: Login - Verify OTP */
//    @PostMapping("/login/verify")
//    public ResponseEntity<Map<String, Object>> verifyLoginOtp(@RequestBody Map<String, String> body) {
//        String email = body.get("email");
//        String otp = body.get("otp");
//
//        User user = userService.verifyLoginOtp(email, otp);
//
//        Map<String, Object> res = new HashMap<>();
//        if (user != null) {
//            res.put("success", true);
//            res.put("message", "Login OTP verified");
//            res.put("user", user);
//            return ResponseEntity.ok(res);
//        } else {
//            res.put("success", false);
//            res.put("message", "Invalid login OTP");
//            return ResponseEntity.badRequest().body(res);
//        }
//    
//
//    }
    
    @PostMapping("/login")
    public ResponseEntity<Map<String, Object>> login(@RequestBody Map<String, String> body) {
        String email = body.get("email");
        String password = body.get("password");

        try {
            String msg = userService.loginWithPassword2(email, password);
            return ResponseEntity.ok(Map.of("success", true, "message", msg));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("success", false, "message", e.getMessage()));
        }
    }

    /** STEP 5.2: Login - Verify OTP */
    @PostMapping("/login/verify")
    public ResponseEntity<Map<String, Object>> verifyLoginOtp2(@RequestBody Map<String, String> body) {
        String email = body.get("email");
        String otp = body.get("otp");

        try {
            User user = userService.verifyLoginOtp2(email, otp);
            return ResponseEntity.ok(Map.of("success", true, "message", "Login successful", "user", user));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(Map.of("success", false, "message", e.getMessage()));
        }
    }

}
