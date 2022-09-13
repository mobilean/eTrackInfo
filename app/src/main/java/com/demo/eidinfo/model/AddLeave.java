package com.demo.eidinfo.model;

public class AddLeave {
    private String LeaveApplicationId;

    private String IsLossofPay;

    private String LeaveDate;

    private String Duration;

    private String EmpId;

    private String LeaveReason;

    private String LeaveTypeId;

    private String ApplicationDate;

    public String getLeaveApplicationId ()
    {
        return LeaveApplicationId;
    }

    public void setLeaveApplicationId (String LeaveApplicationId)
    {
        this.LeaveApplicationId = LeaveApplicationId;
    }

    public String getIsLossofPay ()
    {
        return IsLossofPay;
    }

    public void setIsLossofPay (String IsLossofPay)
    {
        this.IsLossofPay = IsLossofPay;
    }

    public String getLeaveDate ()
    {
        return LeaveDate;
    }

    public void setLeaveDate (String LeaveDate)
    {
        this.LeaveDate = LeaveDate;
    }

    public String getDuration ()
    {
        return Duration;
    }

    public void setDuration (String Duration)
    {
        this.Duration = Duration;
    }

    public String getEmpId ()
    {
        return EmpId;
    }

    public void setEmpId (String EmpId)
    {
        this.EmpId = EmpId;
    }

    public String getLeaveReason ()
    {
        return LeaveReason;
    }

    public void setLeaveReason (String LeaveReason)
    {
        this.LeaveReason = LeaveReason;
    }

    public String getLeaveTypeId ()
    {
        return LeaveTypeId;
    }

    public void setLeaveTypeId (String LeaveTypeId)
    {
        this.LeaveTypeId = LeaveTypeId;
    }

    public String getApplicationDate ()
    {
        return ApplicationDate;
    }

    public void setApplicationDate (String ApplicationDate)
    {
        this.ApplicationDate = ApplicationDate;
    }

    @Override
    public String toString()
    {
        return "ClassPojo [LeaveApplicationId = "+LeaveApplicationId+", IsLossofPay = "+IsLossofPay+", LeaveDate = "+LeaveDate+", Duration = "+Duration+", EmpId = "+EmpId+", LeaveReason = "+LeaveReason+", LeaveTypeId = "+LeaveTypeId+", ApplicationDate = "+ApplicationDate+"]";
    }
}
