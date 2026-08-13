package com.truverify.action;

import com.opensymphony.xwork2.ActionSupport;
import com.truverify.dao.UserDAO;
import org.mindrot.jbcrypt.BCrypt;

public class RegisterAction extends ActionSupport {

    private String customerId;
    private String name;
    private String email;
    private String mobile;
    private String username;
    private String password;
    private String dob;

	public String execute() {

        try {

            System.out.println("Registering user with FORM data (no session)");

            System.out.println("CustomerId: " + customerId);
            System.out.println("Name: " + name);
            System.out.println("Email: " + email);
            System.out.println("Mobile: " + mobile);
            System.out.println("Username: " + username);

            if (customerId == null || email == null || mobile == null) {
                addActionError("Missing required data from bank verification.");
                return ERROR;
            }

            String hashedPassword = BCrypt.hashpw(password, BCrypt.gensalt());

            UserDAO dao = new UserDAO();

            boolean status = dao.saveUser(
            	    customerId,
            	    name,
            	    email,
            	    mobile,
            	    username,
            	    hashedPassword,
            	    dob
            	);

            if (status) {
                System.out.println("✅ USER REGISTERED SUCCESSFULLY");
                return SUCCESS;
            } else {
                System.out.println("❌ USER REGISTRATION FAILED");
                addActionError("Registration Failed! (DB issue)");
                return ERROR;
            }

        } catch (Exception e) {
            e.printStackTrace();
            addActionError("System Error: " + e.getMessage());
            return ERROR;
        }
    }

    // GETTERS & SETTERS

    public String getCustomerId() { return customerId; }
    public void setCustomerId(String customerId) { this.customerId = customerId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getMobile() { return mobile; }
    public void setMobile(String mobile) { this.mobile = mobile; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    
    public String getDob() { return dob; }
	public void setDob(String dob) { this.dob = dob;}

}