package com.truverify.util;

public class NotificationTemplateUtil {

    public static String getKycSuccessMessage(String customerName) {

        return "Dear " + customerName + ",\n\n" +

                "We are pleased to inform you that your Know Your Customer (KYC) verification has been completed successfully with TruVerify Bank.\n\n" +

                "Your account has been verified and is now eligible to access banking services securely.\n\n" +

                "The attached verification document is secured using AES-256 encryption and password protection.\n\n" +

                "PDF Password Format:\n" +
                "First 4 letters of Username + DDMM of DOB + Last 4 characters of PAN\n\n" +

                "If you did not initiate this request or notice any discrepancy, please contact the bank immediately.\n\n" +

                "Thank you for choosing TruVerify Bank.\n\n" +

                "Regards,\n" +
                "TruVerify Bank";
    }

    public static String getMonthlyStatementMessage(String customerName) {

        return "Dear " + customerName + ",\n\n" +

                "Your scheduled account statement has been generated successfully.\n\n" +

                "The statement document is protected using AES-256 encryption and password protection for enhanced security.\n\n" +

                "PDF Password Format:\n" +
                "First 4 letters of Username + DDMM of DOB + Last 4 characters of PAN\n\n" +

                "Please review the statement and contact the bank if any discrepancy is observed.\n\n" +

                "Regards,\n" +
                "TruVerify Bank";
    }
}