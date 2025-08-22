package com.demo.eidinfo.model;

import com.google.gson.annotations.SerializedName;

import java.util.List;

public class Password {

    @SerializedName("Message")
    public String message;

    @SerializedName("Status")
    public boolean status;
    @SerializedName("Data")
    private List<OldPasswordData> oldEmpData;

    public List<OldPasswordData> getOldEmpData() {
        return oldEmpData;
    }

    public void setOldEmpData(List<OldPasswordData> oldEmpData) {
        this.oldEmpData = oldEmpData;
    }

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

    @Override
    public String toString() {
        return "Password{" +
                "message='" + message + '\'' +
                ", status=" + status +
                ", oldEmpData=" + oldEmpData +
                '}';
    }

    public static class OldPasswordData {
        @SerializedName("EmployeeId")
        private int employeeId;
        @SerializedName("OldPassword")
        private String oldPassword;
        @SerializedName("OldPasswordHash")
        private String oldPasswordHash;
        @SerializedName("EmpName")
        private String empName;
        @SerializedName("FName")
        private String fName;
        @SerializedName("LName")
        private String lName;

        private String newPassword;
        private String newPasswordHash;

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

        @Override
        public String toString() {
            return "OldPasswordData{" +
                    "employeeId=" + employeeId +
                    ", oldPassword='" + oldPassword + '\'' +
                    ", oldPasswordHash='" + oldPasswordHash + '\'' +
                    ", empName='" + empName + '\'' +
                    ", fName='" + fName + '\'' +
                    ", lName='" + lName + '\'' +
                    ", newPassword='" + newPassword + '\'' +
                    ", newPasswordHash='" + newPasswordHash + '\'' +
                    '}';
        }
    }

}
