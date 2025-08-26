package com.ration_shop.ration_booking.services;

import com.ration_shop.ration_booking.DTO.BasicInfoDTO;
import com.ration_shop.ration_booking.DTO.SetPasswordDTO;
import com.ration_shop.ration_booking.entities.RationCard;
import com.ration_shop.ration_booking.entities.User;
import com.ration_shop.ration_booking.repository.RationCardRepository;
import com.ration_shop.ration_booking.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.Random;

@Service
public class UserService {

    @Autowired private UserRepository userRepository;
    @Autowired private RationCardRepository rationCardRepository;
//    @Autowired private EmailService emailService;
    @Autowired private SmsService smsService;
    @Autowired private PasswordEncoder passwordEncoder;
    @Autowired private OtpMailService otpMailService;

    /** ---------------- STEP 1: REGISTER ---------------- */
    public User registerStep1(BasicInfoDTO dto) {
        // Validate ration card
        RationCard rationCard = rationCardRepository.findByRationNumber(dto.getRationNumber())
                .orElseThrow(() -> new RuntimeException("Invalid ration number"));

        // Ensure not registered
        if (userRepository.findByRationNumber(dto.getRationNumber()).isPresent()) {
            throw new RuntimeException("Ration Number already registered");
        }
        if (userRepository.findByEmail(dto.getEmail()).isPresent()) {
            throw new RuntimeException("Email already registered");
        }

        User user = new User();
        user.setName(dto.getName());
        user.setEmail(dto.getEmail());
        user.setRationNumber(dto.getRationNumber());
        user.setPhoneNumber(rationCard.getPhoneNumber());
        user.setAadharAuthenticated(false);
        user.setEmailVerified(false);

        // Generate OTP and set expiry
        String otp = generateOtp();
        user.setOtp(otp);
        user.setOtpExpiry(LocalDateTime.now().plusMinutes(5));

        User savedUser = userRepository.save(user);

        // Send OTP via email
        otpMailService.sendOtpEmail(dto.getEmail(), otp);

        return savedUser;
    }

    /** ---------------- STEP 2: VERIFY EMAIL OTP ---------------- */
    public boolean verifyOtp(String email, String otp) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (user.getOtp() == null || user.getOtpExpiry() == null) return false;
        if (user.getOtpExpiry().isBefore(LocalDateTime.now())) return false;
        if (!user.getOtp().equals(otp)) return false;

        // Mark verified & clear OTP
        user.setEmailVerified(true);
        user.setOtp(null);
        user.setOtpExpiry(null);
        userRepository.save(user);

        return true;
    }

    /** ---------------- STEP 3: SET PASSWORD ---------------- */
    public String setPassword(Long userId, SetPasswordDTO dto) {
        Optional<User> userOpt = userRepository.findById(userId);
        if (userOpt.isEmpty()) return "User not found";

        User user = userOpt.get();

        // Hash password for security
        user.setPassword(passwordEncoder.encode(dto.getPassword()));

        userRepository.save(user);
        return "Success";
    }

    /** ---------------- STEP 4: AADHAAR KYC ---------------- */
    public String initiateKyc(String rationNumber, String aadhaarNumber) {
        // Fetch ration card
        RationCard rationCard = rationCardRepository.findByRationNumber(rationNumber)
                .orElseThrow(() -> new RuntimeException("Invalid ration number"));

        // Validate Aadhaar
        if (!rationCard.getAadhaarNumber().equals(aadhaarNumber)) {
            throw new RuntimeException("Aadhaar number does not match");
        }

        // Generate OTP
        String otp = generateOtp();

        // Send OTP to actual phone number
        smsService.sendOtp(rationCard.getPhoneNumber(), otp);

        // Save OTP on user
        User user = userRepository.findByRationNumber(rationNumber)
                .orElseThrow(() -> new RuntimeException("User not found"));
        user.setOtp(otp);
        user.setOtpExpiry(LocalDateTime.now().plusMinutes(5));

        // Assign shop from ration card to user
        user.setShop(rationCard.getRationShop());

        userRepository.save(user);

        // Mask phone number
        String phone = rationCard.getPhoneNumber();
        String masked = phone.substring(phone.length() - 3);
        return "OTP sent to number ending with ..." + masked;
    }



    public boolean completeKyc(String email, String aadhaarNumber, String otp) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        RationCard rationCard = rationCardRepository.findByRationNumber(user.getRationNumber())
                .orElseThrow(() -> new RuntimeException("Ration card not found"));

        if (!rationCard.getAadhaarNumber().equals(aadhaarNumber)) {
            return false;
        }

        if (user.getOtp() == null || user.getOtpExpiry() == null) return false;
        if (user.getOtpExpiry().isBefore(LocalDateTime.now())) return false;
        if (!user.getOtp().equals(otp)) return false;

        user.setAadharAuthenticated(true);
        user.setOtp(null);
        user.setOtpExpiry(null);
        userRepository.save(user);
        return true;
    }
    
    


    /** ---------------- STEP 5: LOGIN ---------------- */
    public String login(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!user.isAadharAuthenticated()) {
            throw new RuntimeException("User not KYC verified");
        }

        String otp = generateOtp();
        otpMailService.sendOtpEmail(user.getEmail(), otp);

        user.setOtp(otp);
        user.setOtpExpiry(LocalDateTime.now().plusMinutes(5));
        userRepository.save(user);

        return "OTP sent to email";
    }

//    public User verifyLoginOtp(String email, String otp) {
//        User user = userRepository.findByEmail(email)
//                .orElseThrow(() -> new RuntimeException("User not found"));
//
//        if (user.getOtp() == null || user.getOtpExpiry() == null) return null;
//        if (user.getOtpExpiry().isBefore(LocalDateTime.now())) return null;
//        if (!user.getOtp().equals(otp)) return null;
//
//        // Clear OTP after success
//        user.setOtp(null);
//        user.setOtpExpiry(null);
//        userRepository.save(user);
//
//        return user;
//    }
//    
//    public String loginWithPassword(String email, String rawPassword) {
//        User user = userRepository.findByEmail(email)
//                .orElseThrow(() -> new RuntimeException("User not found"));
//
//        if (!passwordEncoder.matches(rawPassword, user.getPassword())) {
//            throw new RuntimeException("Invalid password");
//        }
//
//        if (!user.isAadharAuthenticated()) {
//            throw new RuntimeException("User not KYC verified");
//        }
//
//        String otp = generateOtp();
//        otpMailService.sendOtpEmail(user.getEmail(), otp);
//
//        user.setOtp(otp);
//        user.setOtpExpiry(LocalDateTime.now().plusMinutes(5));
//        userRepository.save(user);
//
//        return "Login OTP sent to email " + maskEmail(user.getEmail());
//    }

    private String maskEmail(String email) {
        int atIndex = email.indexOf("@");
        if (atIndex <= 2) return "****" + email.substring(atIndex);
        return email.substring(0, 2) + "****" + email.substring(atIndex);
    }


    /** ---------------- UTIL ---------------- */
    private String generateOtp() {
        Random random = new Random();
        return String.format("%06d", random.nextInt(999999));
    }
    
    private final Map<String, String> loginOtps = new HashMap<>();

//    @Autowired
//    public UserService(OtpMailService otpMailService) {
//        this.otpMailService = otpMailService;
//    }

    // Step 5.1: Login with email + password
 // Step 5.1: Login with email + password
    public String loginWithPassword2(String email, String password) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        // verify password (assuming you use BCrypt)
        if (!new org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder()
                .matches(password, user.getPassword())) {
            throw new RuntimeException("Invalid password");
        }

        // generate OTP
        String otp = String.valueOf((int) (Math.random() * 900000) + 100000);
        user.setOtp(otp);
        user.setOtpExpiry(LocalDateTime.now().plusMinutes(5));

        // ✅ Save OTP in DB
        userRepository.save(user);

        // send OTP by mail
        otpMailService.sendOtpEmail(user.getEmail(), otp);

        return "Login OTP sent to email " + maskEmail(user.getEmail());
    }

    // Step 5.2: Verify login OTP
 // Step 5.2: Verify login OTP
    public User verifyLoginOtp2(String email, String otp) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (user.getOtp() == null || user.getOtpExpiry() == null
                || LocalDateTime.now().isAfter(user.getOtpExpiry())
                || !otp.equals(user.getOtp())) {
            throw new RuntimeException("Invalid or expired OTP");
        }

        // clear OTP after success
        user.setOtp(null);
        user.setOtpExpiry(null);
        userRepository.save(user);

        return user;
    }

    
    
}
