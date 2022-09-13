package com.demo.eidinfo.model;

public class LeaveResponse {
    private String Message;
    private Boolean Status;
    public String getMessage() {
        return Message;
    }
    public void setMessage(String message) {
        this.Message = message;
    }
    public Boolean getStatus() {
        return Status;
    }
    public void setStatus(Boolean status) {
        this.Status = status;
    }
}
