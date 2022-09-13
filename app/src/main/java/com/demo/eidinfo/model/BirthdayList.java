package com.demo.eidinfo.model;

public class BirthdayList {
    private String MobileNo;

    private String Email;

    private String EmployeeNo;

    private String EmployeeId;

    private String BirthDate;
    private String EmployeeName;

    public String getEmployeeName() {
        return EmployeeName;
    }

    public void setEmployeeName(String employeeName) {
        EmployeeName = employeeName;
    }

    public String getMobileNo ()
    {
        return MobileNo;
    }

    public void setMobileNo (String MobileNo)
    {
        this.MobileNo = MobileNo;
    }

    public String getEmail ()
    {
        return Email;
    }

    public void setEmail (String Email)
    {
        this.Email = Email;
    }

    public String getEmployeeNo ()
    {
        return EmployeeNo;
    }

    public void setEmployeeNo (String EmployeeNo)
    {
        this.EmployeeNo = EmployeeNo;
    }

    public String getEmployeeId ()
    {
        return EmployeeId;
    }

    public void setEmployeeId (String EmployeeId)
    {
        this.EmployeeId = EmployeeId;
    }

    public String getBirthDate ()
    {
        return BirthDate;
    }

    public void setBirthDate (String BirthDate)
    {
        this.BirthDate = BirthDate;
    }

    @Override
    public String toString()
    {
        return "ClassPojo [MobileNo = "+MobileNo+", Email = "+Email+", EmployeeNo = "+EmployeeNo+", EmployeeId = "+EmployeeId+", BirthDate = "+BirthDate+"]";
    }
}
