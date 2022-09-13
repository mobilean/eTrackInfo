package com.demo.eidinfo.Admin.Model;

public class MEmpData {
    private String Status;

    private String PunchType;

    private String Email;

    private String CompanyId;

    private String Latitude;

    private String Longitude;

    private String EmpName;

    private String ContactNo;

    private String PunchTime;

    private String CompanyName;

    private String DeviceCode;

    private String EmployeeNo;

    private String EmployeeId;

    private String PunchDate;

    private String Location;

    public String getStatus ()
    {
        return Status;
    }

    public void setStatus (String Status)
    {
        this.Status = Status;
    }

    public String getPunchType ()
    {
        return PunchType;
    }

    public void setPunchType (String PunchType)
    {
        this.PunchType = PunchType;
    }

    public String getEmail ()
    {
        return Email;
    }

    public void setEmail (String Email)
    {
        this.Email = Email;
    }

    public String getCompanyId ()
    {
        return CompanyId;
    }

    public void setCompanyId (String CompanyId)
    {
        this.CompanyId = CompanyId;
    }

    public String getLatitude ()
    {
        return Latitude;
    }

    public void setLatitude (String Latitude)
    {
        this.Latitude = Latitude;
    }

    public String getLongitude ()
    {
        return Longitude;
    }

    public void setLongitude (String Longitude)
    {
        this.Longitude = Longitude;
    }

    public String getEmpName ()
    {
        return EmpName;
    }

    public void setEmpName (String EmpName)
    {
        this.EmpName = EmpName;
    }

    public String getContactNo ()
    {
        return ContactNo;
    }

    public void setContactNo (String ContactNo)
    {
        this.ContactNo = ContactNo;
    }

    public String getPunchTime ()
    {
        return PunchTime;
    }

    public void setPunchTime (String PunchTime)
    {
        this.PunchTime = PunchTime;
    }

    public String getCompanyName ()
    {
        return CompanyName;
    }

    public void setCompanyName (String CompanyName)
    {
        this.CompanyName = CompanyName;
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

    public String getPunchDate ()
    {
        return PunchDate;
    }

    public void setPunchDate (String PunchDate)
    {
        this.PunchDate = PunchDate;
    }

    public String getLocation ()
    {
        return Location;
    }

    public void setLocation (String Location)
    {
        this.Location = Location;
    }

    @Override
    public String toString()
    {
        return "ClassPojo [Status = "+Status+", PunchType = "+PunchType+", Email = "+Email+", CompanyId = "+CompanyId+", Latitude = "+Latitude+", Longitude = "+Longitude+", EmpName = "+EmpName+", ContactNo = "+ContactNo+", PunchTime = "+PunchTime+", CompanyName = "+CompanyName+", DeviceCode = "+DeviceCode+", EmployeeNo = "+EmployeeNo+", EmployeeId = "+EmployeeId+", PunchDate = "+PunchDate+", Location = "+Location+"]";
    }
}
