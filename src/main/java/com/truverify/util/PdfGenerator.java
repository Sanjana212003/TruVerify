package com.truverify.util;

import com.itextpdf.text.*;
import com.itextpdf.text.pdf.*;

import java.io.File;
import java.io.FileOutputStream;
import java.text.SimpleDateFormat;
import java.util.Date;

public class PdfGenerator {

    public static File generateSecurePdf(
            String username,
            String aadhaar,
            String pan,
            String dob // yyyy-MM-dd
    ) {

        File file = null;

        try {

            String path = System.getProperty("java.io.tmpdir")
                    + "KYC_SECURE_" + username + ".pdf";

            file = new File(path);

            Document doc = new Document(PageSize.A4, 50, 50, 50, 50);
            PdfWriter writer = PdfWriter.getInstance(doc, new FileOutputStream(file));

            // 🔐 PASSWORD GENERATION
            String password = generatePassword(username, dob, pan);
            System.out.println("PDF PASSWORD: " + password);

            // 🔐 AES-256 ENCRYPTION (PDF LEVEL)
            writer.setEncryption(
                    password.getBytes(),
                    null,
                    PdfWriter.ALLOW_PRINTING,
                    PdfWriter.ENCRYPTION_AES_256
            );

            doc.open();

            // ===== ORIGINAL CONTENT START  =====

            Font titleFont = new Font(Font.FontFamily.HELVETICA, 16, Font.BOLD);
            Font normalFont = new Font(Font.FontFamily.HELVETICA, 12);
            Font boldFont = new Font(Font.FontFamily.HELVETICA, 12, Font.BOLD);

            // HEADER
            Paragraph header = new Paragraph("TruVerify Bank", titleFont);
            header.setAlignment(Element.ALIGN_CENTER);
            doc.add(header);

            Paragraph subHeader = new Paragraph("KYC Verification Confirmation", boldFont);
            subHeader.setAlignment(Element.ALIGN_CENTER);
            doc.add(subHeader);

            doc.add(new Paragraph(" "));

            // DATE
            String currentDate = new SimpleDateFormat("dd MMM yyyy").format(new Date());
            Paragraph date = new Paragraph("Date: " + currentDate, normalFont);
            date.setAlignment(Element.ALIGN_RIGHT);
            doc.add(date);

            doc.add(new Paragraph(" "));

            // GREETING
            Paragraph greeting = new Paragraph("Dear " + username + ",", normalFont);
            greeting.setAlignment(Element.ALIGN_LEFT);
            doc.add(greeting);

            doc.add(new Paragraph(" "));

            // BODY
            Paragraph body = new Paragraph();
            body.setAlignment(Element.ALIGN_JUSTIFIED);

            body.add(new Phrase(
                    "We are pleased to inform you that your Know Your Customer (KYC) verification " +
                    "has been successfully completed with TruVerify Bank. "
                    + "\n\n",
                    normalFont
            ));

            body.add(new Phrase(
                    "As part of the verification process, the following details were reviewed and validated: \n\n",
                    normalFont
            ));

            body.add(new Phrase(
                    "• Aadhaar Number: " + MaskUtil.maskAadhaar(aadhaar) + "\n",
                    normalFont
            ));

            body.add(new Phrase(
                    "• PAN Number: " + MaskUtil.maskPan(pan) + "\n\n",
                    normalFont
            ));

            body.add(new Phrase(
                    "Your account is now fully verified and you may continue to access all banking services securely. "
                    + "If you did not initiate this request or notice any discrepancy, please contact our support team immediately.\n\n",
                    normalFont
            ));

            body.add(new Phrase(
                    "We thank you for choosing TruVerify Bank.\n\n",
                    normalFont
            ));

            doc.add(body);

            // CLOSING
            Paragraph closing = new Paragraph("Sincerely,\nTruVerify Team", boldFont);
            closing.setAlignment(Element.ALIGN_LEFT);
            doc.add(closing);

            doc.add(new Paragraph(" "));

            // FOOTER
            Paragraph footer = new Paragraph(
                    "This is a system-generated document and does not require a signature.",
                    new Font(Font.FontFamily.HELVETICA, 10, Font.ITALIC)
            );
            footer.setAlignment(Element.ALIGN_CENTER);
            doc.add(footer);

            // ===== ORIGINAL CONTENT END =====

            doc.close();

            System.out.println("SECURE PDF GENERATED WITH ORIGINAL FORMAT");

        } catch (Exception e) {
            e.printStackTrace();
        }

        return file;
    }
    
    public static File generateBankStatementPdf(
            String username,
            String accountNumber,
            String pan,
            String dob
    ) {

        File file = null;

        try {

            String path = System.getProperty("java.io.tmpdir")
                    + "BANK_STATEMENT_" + username + ".pdf";

            file = new File(path);

            Document doc = new Document(PageSize.A4, 50, 50, 50, 50);

            PdfWriter writer = PdfWriter.getInstance(
                    doc,
                    new FileOutputStream(file)
            );

            // 🔐 PASSWORD
            String password = generatePassword(
                    username,
                    dob,
                    pan
            );

            writer.setEncryption(
                    password.getBytes(),
                    null,
                    PdfWriter.ALLOW_PRINTING,
                    PdfWriter.ENCRYPTION_AES_256
            );

            doc.open();

            // ===== HEADER =====

            Font titleFont =
                    new Font(Font.FontFamily.HELVETICA, 16, Font.BOLD);

            Font normalFont =
                    new Font(Font.FontFamily.HELVETICA, 12);

            Font boldFont =
                    new Font(Font.FontFamily.HELVETICA, 12, Font.BOLD);

            Paragraph header =
                    new Paragraph(
                            "TruVerify Bank",
                            titleFont
                    );

            header.setAlignment(Element.ALIGN_CENTER);

            doc.add(header);

            Paragraph statementTitle =
                    new Paragraph(
                            "Monthly Bank Statement",
                            boldFont
                    );

            statementTitle.setAlignment(Element.ALIGN_CENTER);

            doc.add(statementTitle);

            doc.add(new Paragraph(" "));

            // ===== DATE =====

            String currentDate =
                    new SimpleDateFormat("dd MMM yyyy")
                            .format(new Date());

            Paragraph date =
                    new Paragraph(
                            "Statement Date: " + currentDate,
                            normalFont
                    );

            date.setAlignment(Element.ALIGN_RIGHT);

            doc.add(date);

            doc.add(new Paragraph(" "));

            // ===== CUSTOMER DETAILS =====

            doc.add(new Paragraph(
                    "Customer Name: " + username,
                    normalFont
            ));

            doc.add(new Paragraph(
                    "Account Number: XXXX"
                            + accountNumber.substring(
                                    accountNumber.length() - 4
                            ),
                    normalFont
            ));

            doc.add(new Paragraph(
                    "PAN: " + MaskUtil.maskPan(pan),
                    normalFont
            ));

            doc.add(new Paragraph(" "));

            // ===== SUMMARY =====

            Paragraph summaryTitle =
                    new Paragraph(
                            "Account Summary",
                            boldFont
                    );

            doc.add(summaryTitle);

            doc.add(new Paragraph(
                    "Opening Balance: ₹ 50,000",
                    normalFont
            ));

            doc.add(new Paragraph(
                    "Total Credits: ₹ 25,000",
                    normalFont
            ));

            doc.add(new Paragraph(
                    "Total Debits: ₹ 12,000",
                    normalFont
            ));

            doc.add(new Paragraph(
                    "Closing Balance: ₹ 63,000",
                    normalFont
            ));

            doc.add(new Paragraph(" "));

            // ===== NOTE =====

            Paragraph note =
                    new Paragraph(
                            "This is a system-generated bank statement.",
                            new Font(
                                    Font.FontFamily.HELVETICA,
                                    10,
                                    Font.ITALIC
                            )
                    );

            note.setAlignment(Element.ALIGN_CENTER);

            doc.add(note);

            doc.close();

            System.out.println(
                    "BANK STATEMENT PDF GENERATED"
            );

        } catch (Exception e) {
            e.printStackTrace();
        }

        return file;
    }
    
    // 🔐 PASSWORD LOGIC
    public static String generatePassword(String username, String dob, String pan) {

        String userPart = username.length() >= 4
                ? username.substring(0, 4).toLowerCase()
                : username.toLowerCase();

        // yyyy-MM-dd → DDMM
        String[] parts = dob.split("-");
        String ddmm = parts[2] + parts[1];

        String panPart = pan.substring(pan.length() - 4);

        return userPart + ddmm + panPart;
    }
}