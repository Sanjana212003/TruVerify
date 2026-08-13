package com.truverify.action;

import com.opensymphony.xwork2.ActionSupport;
import com.truverify.dao.KycDAO;
import com.truverify.dao.UserDAO;
import com.truverify.notification.NotificationRequest;
import com.truverify.queue.NotificationQueue;
import com.truverify.util.PdfGenerator;
import com.truverify.util.NotificationTemplateUtil;

import org.apache.struts2.ServletActionContext;

import javax.servlet.http.HttpSession;
import java.io.File;
import java.util.Arrays;
import com.truverify.dao.ScheduleDAO;
import java.time.LocalDateTime;

public class SubmitKycAction extends ActionSupport {

    private String aadhaar;
    private String pan;
    private String faceData;

    private File idCard;
    private String idCardFileName;

    public String execute() {

        try {

            HttpSession session = ServletActionContext.getRequest().getSession();

            String username = (String) session.getAttribute("username");
            String customerId = (String) session.getAttribute("customerId");

            if (username == null || customerId == null) {
                addActionError("Session expired");
                return ERROR;
            }

            KycDAO dao = new KycDAO();

            if (dao.isKycAlreadyDone(username)) {
                System.out.println("⚠️ KYC already completed. Skipping...");
                return SUCCESS;
            }

            // Save ID image
            String path = ServletActionContext.getServletContext()
                    .getRealPath("/images");

            File dest = new File(path, idCardFileName);
            idCard.renameTo(dest);

            String imagePath = "images/" + idCardFileName;

            String status = "VERIFIED";

            boolean result = dao.saveKYC(
                    username,
                    aadhaar,
                    pan,
                    imagePath,
                    faceData,
                    status
            );

            dao.updateUserKycStatusByCustomerId(customerId, status);

            if (result) {

                System.out.println("KYC SUCCESS");

                UserDAO userDAO = new UserDAO();

                String email = userDAO.getEmailByUsername(username);
                String name = userDAO.getNameByUsername(username);
                String dob = userDAO.getDobByUsername(username);

                if (email == null || dob == null) {
                    System.out.println("❌ Missing email or DOB");
                    return SUCCESS;
                }

                // 🔐 Generate Secure PDF
                File pdf = PdfGenerator.generateSecurePdf(
                        username,
                        aadhaar,
                        pan,
                        dob
                );

                // Notification
                NotificationRequest request = new NotificationRequest();

                request.setTo(email);
                request.setSubject("KYC Verified - TruVerify Bank");

                request.setMessage(
                        NotificationTemplateUtil
                                .getKycSuccessMessage(name)
                );

                request.setChannel("EMAIL");
                request.setAttachments(Arrays.asList(pdf));

                NotificationQueue.add(request);
                String mobile =
                        userDAO.getMobileByUsername(username);

                // SMS TEST

                NotificationRequest smsReq =
                        new NotificationRequest();

                smsReq.setTo(mobile);

                smsReq.setChannel("SMS");

                smsReq.setMessage(
                        "Dear " + name +
                        ", your KYC verification has been completed successfully. TruVerify Bank."
                );

                NotificationQueue.add(smsReq);

                // WHATSAPP TEST

                NotificationRequest waReq =
                        new NotificationRequest();

                waReq.setTo(mobile);

                waReq.setChannel("WHATSAPP");

                waReq.setMessage(
                        NotificationTemplateUtil
                                .getKycSuccessMessage(name)
                );

                NotificationQueue.add(waReq);
                System.out.println("Notification pushed to queue");
                ScheduleDAO scheduleDAO = new ScheduleDAO();

                LocalDateTime nextMonth = LocalDateTime.now().plusMonths(1);

                scheduleDAO.saveSchedule(
                        username,
                        "EMAIL",
                        "MONTHLY",
                        nextMonth
                );

                scheduleDAO.saveSchedule(
                        username,
                        "SMS",
                        "MONTHLY",
                        nextMonth
                );

                scheduleDAO.saveSchedule(
                        username,
                        "WHATSAPP",
                        "MONTHLY",
                        nextMonth
                );

                System.out.println("Monthly schedules created");
                return SUCCESS;

            } else {
                return ERROR;
            }

        } catch (Exception e) {
            e.printStackTrace();
            return ERROR;
        }
    }

    public String getAadhaar() { return aadhaar; }
    public void setAadhaar(String aadhaar) { this.aadhaar = aadhaar; }

    public String getPan() { return pan; }
    public void setPan(String pan) { this.pan = pan; }

    public String getFaceData() { return faceData; }
    public void setFaceData(String faceData) { this.faceData = faceData; }

    public File getIdCard() { return idCard; }
    public void setIdCard(File idCard) { this.idCard = idCard; }

    public String getIdCardFileName() { return idCardFileName; }
    public void setIdCardFileName(String idCardFileName) { this.idCardFileName = idCardFileName; }
}