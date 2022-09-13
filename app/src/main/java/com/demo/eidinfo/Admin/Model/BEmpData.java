package com.demo.eidinfo.Admin.Model;

public class BEmpData {
    private String Status;

    private String ContactNo;

    private String Email;

    private String DeviceCode;

    private String EmployeeNo;

    private String EmployeeId;

    private String EmpName;
    private String Date;

    public String getDate() {
        return Date;
    }

    public void setDate(String date) {
        Date = date;
    }

    public String getStatus ()
    {
        return Status;
    }

    public void setStatus (String Status)
    {
        this.Status = Status;
    }

    public String getContactNo ()
    {
        return ContactNo;
    }

    public void setContactNo (String ContactNo)
    {
        this.ContactNo = ContactNo;
    }

    public String getEmail ()
    {
        return Email;
    }

    public void setEmail (String Email)
    {
        this.Email = Email;
    }

    public String getDeviceCode ()
    {
        return DeviceCode;
    }

    public void setDeviceCode (String DeviceCode)
    {
        this.DeviceCode = DeviceCode;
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

    public String getEmpName ()
    {
        return EmpName;
    }

    public void setEmpName (String EmpName)
    {
        this.EmpName = EmpName;
    }

    @Override
    public String toString()
    {
        return "ClassPojo [Status = "+Status+", ContactNo = "+ContactNo+", Email = "+Email+", DeviceCode = "+DeviceCode+", EmployeeNo = "+EmployeeNo+", EmployeeId = "+EmployeeId+", EmpName = "+EmpName+"]";
    }
}
