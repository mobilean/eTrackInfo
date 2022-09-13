package com.demo.eidinfo.model;

public class LeaveSummaryResponse {

    private int EmployeeId;

    private int LeaveAllocationId;

    private String EmployeeNo;

    private String EmpName;

    private String FName;

    private String LName;

    private int LeavesTaken;

    private int EligibleLeaves;

    private int LeaveBalance;

    public int getEmployeeId() {
        return EmployeeId;
    }

    public void setEmployeeId(int employeeId) {
        EmployeeId = employeeId;
    }

    public int getLeaveAllocationId() {
        return LeaveAllocationId;
    }

    public void setLeaveAllocationId(int leaveAllocationId) {
        LeaveAllocationId = leaveAllocationId;
    }

    public String getEmployeeNo() {
        return EmployeeNo;
    }

    public void setEmployeeNo(String employeeNo) {
        EmployeeNo = employeeNo;
    }

    public String getEmpName() {
        return EmpName;
    }

    public void setEmpName(String empName) {
        EmpName = empName;
    }

    public String getFName() {
        return FName;
    }

    public void setFName(String FName) {
        this.FName = FName;
    }

    public String getLName() {
        return LName;
    }

    public void setLName(String LName) {
        this.LName = LName;
    }

    public int getLeavesTaken() {
        return LeavesTaken;
    }

    public void setLeavesTaken(int leavesTaken) {
        LeavesTaken = leavesTaken;
    }

    public int getEligibleLeaves() {
        return EligibleLeaves;
    }

    public void setEligibleLeaves(int eligibleLeaves) {
        EligibleLeaves = eligibleLeaves;
    }

    public int getLeaveBalance() {
        return LeaveBalance;
    }

    public void setLeaveBalance(int leaveBalance) {
        LeaveBalance = leaveBalance;
    }

    @Override
    public String toString() {
        return "LeaveSummaryResponse{" +
                "EmployeeId=" + EmployeeId +
                ", LeaveAllocationId=" + LeaveAllocationId +
                ", EmployeeNo='" + EmployeeNo + '\'' +
                ", EmpName='" + EmpName + '\'' +
                ", FName='" + FName + '\'' +
                ", LName='" + LName + '\'' +
                ", LeavesTaken=" + LeavesTaken +
                ", EligibleLeaves=" + EligibleLeaves +
                ", LeaveBalance=" + LeaveBalance +
                '}';
    }
}
