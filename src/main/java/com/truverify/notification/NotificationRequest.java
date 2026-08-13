package com.truverify.notification;

import java.io.File;
import java.util.List;

public class NotificationRequest {

    private String to;
    private String subject;
    private String message;
    private String channel;
    private String username;
    private String frequency;
    private java.time.LocalDateTime nextRun;

	// Dynamic attachments
    private List<File> attachments;
    // NEW FIELDS FOR ENCRYPTION
    private String pan;
    private String aadhaar;
    
    // Getters & Setters
    public String getTo() { return to; }
    public void setTo(String to) { this.to = to; }

    public String getSubject() { return subject; }
    public void setSubject(String subject) { this.subject = subject; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    public String getChannel() { return channel; }
    public void setChannel(String channel) { this.channel = channel; }

    public List<File> getAttachments() { return attachments; }
    public void setAttachments(List<File> attachments) { this.attachments = attachments; }
    
    public String getPan() { return pan; }
    public void setPan(String pan) { this.pan = pan; }

    public String getAadhaar() { return aadhaar; }
    public void setAadhaar(String aadhaar) { this.aadhaar = aadhaar; }
    
    public String getUsername() {return username;}
	public void setUsername(String username) {this.username = username;}
	
	public String getFrequency() {return frequency;}
	public void setFrequency(String frequency) {this.frequency = frequency;}
	
	public java.time.LocalDateTime getNextRun() {return nextRun;}
	public void setNextRun(java.time.LocalDateTime nextRun) {this.nextRun = nextRun;}
}