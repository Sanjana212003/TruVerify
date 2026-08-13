package com.truverify.util;

public class MaskUtil {

    public static String maskAadhaar(String aadhaar) {

        if (aadhaar == null || aadhaar.length() < 4)
            return "XXXX-XXXX-XXXX";

        String last4 = aadhaar.substring(aadhaar.length() - 4);

        return "XXXX-XXXX-" + last4;
    }

    public static String maskPan(String pan) {

        if (pan == null || pan.length() < 4)
            return "XXXXX0000X";

        String first2 = pan.substring(0, 2);
        String last2 = pan.substring(pan.length() - 2);

        return first2 + "XXXXX" + last2;
    }
}