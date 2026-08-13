package com.truverify.action;

import com.opensymphony.xwork2.ActionSupport;
import com.truverify.dao.CustomerDAO;
import org.apache.struts2.ServletActionContext;

import javax.servlet.http.HttpSession;

public class VerifyCustomerAction extends ActionSupport {

    private String customerId;
    private String emailOrMobile;

    public String execute() {

        CustomerDAO dao = new CustomerDAO();

        String[] data = dao.getCustomerDetails(customerId, emailOrMobile);

        if (data != null) {

            HttpSession session = ServletActionContext.getRequest().getSession();

            session.setAttribute("customerId", customerId);
            session.setAttribute("name", data[0]);
            session.setAttribute("email", data[1]);   // BANK EMAIL
            session.setAttribute("mobile", data[2]);

            System.out.println("Customer verified. Data loaded from bank DB");

            return SUCCESS;

        } else {
            addActionError("Invalid Customer Details!");
            return ERROR;
        }
    }

    public String getCustomerId() { return customerId; }
    public void setCustomerId(String customerId) { this.customerId = customerId; }

    public String getEmailOrMobile() { return emailOrMobile; }
    public void setEmailOrMobile(String emailOrMobile) { this.emailOrMobile = emailOrMobile; }
}