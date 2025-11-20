package com.banking.util;

import java.text.NumberFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public class FormatUtil {
    private static final NumberFormat currencyFormatter = 
        NumberFormat.getCurrencyInstance(new Locale("en", "IN"));
    
    private static final DateTimeFormatter dateTimeFormatter = 
        DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
    
    private static final DateTimeFormatter dateFormatter = 
        DateTimeFormatter.ofPattern("dd-MM-yyyy");
    
    public static String formatCurrency(double amount) {
        return currencyFormatter.format(amount);
    }
    
    public static String formatDateTime(LocalDateTime dateTime) {
        return dateTime.format(dateTimeFormatter);
    }
    
    public static String formatDate(LocalDateTime dateTime) {
        return dateTime.format(dateFormatter);
    }
    
    public static String formatAccountNumber(String accountNumber) {
        if (accountNumber == null || accountNumber.length() < 8) {
            return accountNumber;
        }
        // Format: XXXX-XXXX-XXXX
        StringBuilder formatted = new StringBuilder();
        for (int i = 0; i < accountNumber.length(); i++) {
            if (i > 0 && i % 4 == 0) {
                formatted.append("-");
            }
            formatted.append(accountNumber.charAt(i));
        }
        return formatted.toString();
    }
    
    public static String maskPAN(String pan) {
        if (pan == null || pan.length() != 10) {
            return pan;
        }
        return pan.substring(0, 2) + "XXX" + pan.substring(5);
    }
    
    public static String centerAlign(String text, int width) {
        if (text.length() >= width) {
            return text;
        }
        int padding = (width - text.length()) / 2;
        return " ".repeat(padding) + text + " ".repeat(width - text.length() - padding);
    }
    
    public static void printLine(char character, int length) {
        System.out.println(String.valueOf(character).repeat(length));
    }
    
    public static void printHeader(String header) {
        int width = 60;
        printLine('=', width);
        System.out.println(centerAlign(header, width));
        printLine('=', width);
    }
}
