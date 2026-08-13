package com.truverify.action;

import com.truverify.dao.LoginDAO;
import javax.servlet.http.HttpSession;
import com.opensymphony.xwork2.ActionSupport;
import org.apache.struts2.ServletActionContext;
import org.mindrot.jbcrypt.BCrypt;

public class LoginAction extends ActionSupport {

    private String username;
	private String password;

    public String execute() {

        try {

            LoginDAO dao = new LoginDAO();

            String storedPassword = dao.getPassword(username);

            if (storedPassword != null && BCrypt.checkpw(password, storedPassword)) {

                HttpSession session = ServletActionContext.getRequest().getSession();
                session.setAttribute("username", username);

                // CHECK KYC STATUS
                String kycStatus = dao.getKycStatusFromUsers(username);

                session.setAttribute("kycStatus", kycStatus);

                return SUCCESS;
            } else {
                addActionError("Invalid Credentials!");
                return ERROR;
            }

        } catch (Exception e) {
            e.printStackTrace();
            return ERROR;
        }
    }

    // Getters & Setters
    public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
