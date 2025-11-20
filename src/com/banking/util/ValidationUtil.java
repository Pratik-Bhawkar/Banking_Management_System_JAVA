package com.banking.util;

import java.util.regex.Pattern;

public class ValidationUtil {
    private static final Pattern EMAIL_PATTERN = 
        Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");
    
    private static final Pattern PHONE_PATTERN = 
        Pattern.compile("^[6-9]\\d{9}$"); // Indian phone number
    
    private static final Pattern PAN_PATTERN = 
        Pattern.compile("^[A-Z]{5}[0-9]{4}[A-Z]{1}$"); // Indian PAN format
    
    public static boolean isValidEmail(String email) {
        return email != null && EMAIL_PATTERN.matcher(email).matches();
    }
    
    public static boolean isValidPhone(String phone) {
        return phone != null && PHONE_PATTERN.matcher(phone).matches();
    }
    
    public static boolean isValidPAN(String pan) {
        return pan != null && PAN_PATTERN.matcher(pan.toUpperCase()).matches();
    }
    
    public static boolean isValidName(String name) {
        return name != null && !name.trim().isEmpty() && name.length() >= 2;
    }
    
    public static boolean isValidAmount(double amount) {
        return amount > 0 && amount <= 10_00_00_000; // Max 10 crore
    }
    
    public static boolean isValidAddress(String address) {
        return address != null && !address.trim().isEmpty() && address.length() >= 10;
    }
    
    public static String sanitize(String input) {
        return input == null ? "" : input.trim();
    }
}
