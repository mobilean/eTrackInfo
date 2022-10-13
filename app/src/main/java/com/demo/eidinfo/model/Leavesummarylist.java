package com.demo.eidinfo.model;

public class Leavesummarylist {
    private Double EligibleLeaves;

    private String LName;

    private String LeaveAllocationId;

    private String LeaveName;

    private String EmployeeNo;

    private Double LeaveBalance;

    private String EmployeeId;

    private Double LeavesTaken;

    private String EmpName;

    private String FName;

    public Double getEligibleLeaves ()
    {
        return EligibleLeaves;
    }

    public void setEligibleLeaves (Double EligibleLeaves)
    {
        this.EligibleLeaves = EligibleLeaves;
    }

    public String getLName ()
    {
        return LName;
    }

    public void setLName (String LName)
    {
        this.LName = LName;
    }

    public String getLeaveAllocationId ()
    {
        return LeaveAllocationId;
    }

    public void setLeaveAllocationId (String LeaveAllocationId)
    {
        this.LeaveAllocationId = LeaveAllocationId;
    }

    public String getLeaveName ()
    {
        return LeaveName;
    }

    public void setLeaveName (String LeaveName)
    {
        this.LeaveName = LeaveName;
    }

    public String getEmployeeNo ()
    {
        return EmployeeNo;
    }

    public void setEmployeeNo (String EmployeeNo)
    {
        this.EmployeeNo = EmployeeNo;
    }

    public Double getLeaveBalance ()
    {
        return LeaveBalance;
    }

    public void setLeaveBalance (Double LeaveBalance)
    {
        this.LeaveBalance = LeaveBalance;
    }

    public String getEmployeeId ()
    {
        return EmployeeId;
    }

    public void setEmployeeId (String EmployeeId)
    {
        this.EmployeeId = EmployeeId;
    }

    public Double getLeavesTaken ()
    {
        return LeavesTaken;
    }

    public void setLeavesTaken (Double LeavesTaken)
    {
        this.LeavesTaken = LeavesTaken;
    }

    public String getEmpName ()
    {
        return EmpName;
    }

    public void setEmpName (String EmpName)
    {
        this.EmpName = EmpName;
    }

    public String getFName ()
    {
        return FName;
    }

    public void setFName (String FName)
    {
        this.FName = FName;
    }

    @Override
    public String toString()
    {
        return "ClassPojo [EligibleLeaves = "+EligibleLeaves+", LName = "+LName+", LeaveAllocationId = "+LeaveAllocationId+", LeaveName = "+LeaveName+", EmployeeNo = "+EmployeeNo+", LeaveBalance = "+LeaveBalance+", EmployeeId = "+EmployeeId+", LeavesTaken = "+LeavesTaken+", EmpName = "+EmpName+", FName = "+FName+"]";
    }
}
