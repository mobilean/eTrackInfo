package com.demo.eidinfo.Admin.Model;

public class AdminEmpData {
    private String Status;

    private String ContactNo;

    private String Email;

    private String PassportNo;

    private String DeviceCode;

    private String EmployeeNo;

    private String DeptName;

    private String PanNo;

    private String EmpName;

    private String DOJ;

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

    public String getPassportNo ()
    {
        return PassportNo;
    }

    public void setPassportNo (String PassportNo)
    {
        this.PassportNo = PassportNo;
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

    public String getDeptName ()
    {
        return DeptName;
    }

    public void setDeptName (String DeptName)
    {
        this.DeptName = DeptName;
    }

    public String getPanNo ()
    {
        return PanNo;
    }

    public void setPanNo (String PanNo)
    {
        this.PanNo = PanNo;
    }

    public String getEmpName ()
    {
        return EmpName;
    }

    public void setEmpName (String EmpName)
    {
        this.EmpName = EmpName;
    }

    public String getDOJ ()
    {
        return DOJ;
    }

    public void setDOJ (String DOJ)
    {
        this.DOJ = DOJ;
    }

    @Override
    public String toString()
    {
        return "ClassPojo [Status = "+Status+", ContactNo = "+ContactNo+", Email = "+Email+", PassportNo = "+PassportNo+", DeviceCode = "+DeviceCode+", EmployeeNo = "+EmployeeNo+", DeptName = "+DeptName+", PanNo = "+PanNo+", EmpName = "+EmpName+", DOJ = "+DOJ+"]";
    }
}
