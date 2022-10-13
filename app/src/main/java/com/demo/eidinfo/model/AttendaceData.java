package com.demo.eidinfo.model;

import com.google.gson.annotations.SerializedName;

import java.util.List;

public class AttendaceData {
    private Boolean Status;

    private String Message;

    public Boolean getStatus() {
        return Status;
    }

    public void setStatus(Boolean status) {
        Status = status;
    }

    public String getMessage() {
        return Message;
    }

    public void setMessage(String message) {
        Message = message;
    }

    @SerializedName("Data")
    private List<AttendanceVmlist> Data;

    public List<AttendanceVmlist> getData() {
        return Data;
    }

    public void setData(List<AttendanceVmlist> data) {
        Data = data;
    }
}
