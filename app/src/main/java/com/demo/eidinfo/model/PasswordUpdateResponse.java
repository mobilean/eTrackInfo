package com.demo.eidinfo.model;

import com.google.gson.annotations.SerializedName;

public class PasswordUpdateResponse {
    @SerializedName("Message")
    private String message;
    @SerializedName("Status")
    private boolean status;
    @SerializedName("Data")
    private Data data;

    // Getters and Setters
    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public boolean isStatus() {
        return status;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }

    public Data getData() {
        return data;
    }

    public void setData(Data data) {
        this.data = data;
    }

    // Data inner class
    public static class Data {

        private int employeeId;
        private String oldPassword;
        private String oldPasswordHash;
        private String empName;
        private String fName;
        private String lName;
        private String newPassword;
        private String newPasswordHash;

        // Getters and Setters
        public int getEmployeeId() {
            return employeeId;
        }

        public void setEmployeeId(int employeeId) {
            this.employeeId = employeeId;
        }

        public String getOldPassword() {
            return oldPassword;
        }

        public void setOldPassword(String oldPassword) {
            this.oldPassword = oldPassword;
        }

        public String getOldPasswordHash() {
            return oldPasswordHash;
        }

        public void setOldPasswordHash(String oldPasswordHash) {
            this.oldPasswordHash = oldPasswordHash;
        }

        public String getEmpName() {
            return empName;
        }

        public void setEmpName(String empName) {
            this.empName = empName;
        }

        public String getfName() {
            return fName;
        }

        public void setfName(String fName) {
            this.fName = fName;
        }

        public String getlName() {
            return lName;
        }

        public void setlName(String lName) {
            this.lName = lName;
        }

        public String getNewPassword() {
            return newPassword;
        }

        public void setNewPassword(String newPassword) {
            this.newPassword = newPassword;
        }

        public String getNewPasswordHash() {
            return newPasswordHash;
        }

        public void setNewPasswordHash(String newPasswordHash) {
            this.newPasswordHash = newPasswordHash;
        }
    }
}
