package com.jms;

import java.io.Serializable;

public class RechargeRequest implements Serializable {

    private String mobileNumber;
    private Double amount;
    private String operator;

    public RechargeRequest() {
    }

    public RechargeRequest(String mobileNumber, Double amount, String operator) {
        this.mobileNumber = mobileNumber;
        this.amount = amount;
        this.operator = operator;
    }

    public String getMobileNumber() {
        return mobileNumber;
    }

    public void setMobileNumber(String mobileNumber) {
        this.mobileNumber = mobileNumber;
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

    public String getOperator() {
        return operator;
    }

    public void setOperator(String operator) {
        this.operator = operator;
    }
}
