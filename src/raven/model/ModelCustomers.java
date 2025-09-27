/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package raven.model;

/**
 *
 * @author Berlene
 */
public class ModelCustomers {

    public int getCustomerID() {
        return customerID;
    }

    public void setCustomerID(int customerID) {
        this.customerID = customerID;
    }

    public String getCustomerFName() {
        return customerFName;
    }

    public void setCustomerFName(String customerFName) {
        this.customerFName = customerFName;
    }

    public String getCustomerLName() {
        return customerLName;
    }

    public void setCustomerLName(String customerLName) {
        this.customerLName = customerLName;
    }

    public String getCustomerAddress() {
        return customerAddress;
    }

    public void setCustomerAddress(String customerAddress) {
        this.customerAddress = customerAddress;
    }

    public String getCustomerMobile() {
        return customerMobile;
    }

    public void setCustomerMobile(String customerMobile) {
        this.customerMobile = customerMobile;
    }

    public String getCustomerUsername() {
        return customerUsername;
    }

    public void setCustomerUsername(String customerUsername) {
        this.customerUsername = customerUsername;
    }

    public String getCustomerPassword() {
        return customerPassword;
    }

    public void setCustomerPassword(String customerPassword) {
        this.customerPassword = customerPassword;
    }

    public String getCustomerEmail() {
        return customerEmail;
    }

    public void setCustomerEmail(String customerEmail) {
        this.customerEmail = customerEmail;
    }
        
    public ModelCustomers(int customerID, String customerFName, String customerLName, String customerAddress, String customerMobile, String customerUsername, String customerPassword, String customerEmail) {
        this.customerID = customerID;
        this.customerFName = customerFName;
        this.customerLName = customerLName;
        this.customerAddress = customerAddress;
        this.customerMobile = customerMobile;
        this.customerUsername = customerUsername;
        this.customerPassword = customerPassword;
        this.customerEmail = customerEmail;
        
    }
    
    public ModelCustomers() {
}
    
    private int customerID;
    private String customerFName;
    private String customerLName;
    private String customerAddress;
    private String customerMobile;
    private String customerUsername;
    private String customerPassword;
    private String customerEmail;
}
