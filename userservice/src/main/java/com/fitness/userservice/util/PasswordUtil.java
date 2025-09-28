package com.fitness.userservice.util;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;


public class PasswordUtil {
    
    private static final PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    
    public static String hashPassword(String password){
       return passwordEncoder.encode(password);
    }
    public static boolean matchPassword(String password,String hash){
        return passwordEncoder.matches(password, hash);
    }
}
