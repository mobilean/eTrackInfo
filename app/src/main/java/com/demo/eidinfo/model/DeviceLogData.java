package com.demo.eidinfo.model;

public class DeviceLogData {
    private String AccessCardNo;

    private String DeviceAccountId;

    private String ATime;

    private String EmployeeNo;

    private String ADate;

    private String EmpName;

    private String DeviceSerialNo;

    private String PunchStatus;

    public String getAccessCardNo ()
    {
        return AccessCardNo;
    }

    public void setAccessCardNo (String AccessCardNo)
    {
        this.AccessCardNo = AccessCardNo;
    }

    public String getDeviceAccountId ()
    {
        return DeviceAccountId;
    }

    public void setDeviceAccountId (String DeviceAccountId)
    {
        this.DeviceAccountId = DeviceAccountId;
    }

    public String getATime ()
    {
        return ATime;
    }

    public void setATime (String ATime)
    {
        this.ATime = ATime;
    }

    public String getEmployeeNo ()
    {
        return EmployeeNo;
    }

    public void setEmployeeNo (String EmployeeNo)
    {
        this.EmployeeNo = EmployeeNo;
    }

    public String getADate ()
    {
        return ADate;
    }

    public void setADate (String ADate)
    {
        this.ADate = ADate;
    }

    public String getEmpName ()
    {
        return EmpName;
    }

    public void setEmpName (String EmpName)
    {
        this.EmpName = EmpName;
    }

    public String getDeviceSerialNo ()
    {
        return DeviceSerialNo;
    }

    public void setDeviceSerialNo (String DeviceSerialNo)
    {
        this.DeviceSerialNo = DeviceSerialNo;
    }

    public String getPunchStatus ()
    {
        return PunchStatus;
    }

    public void setPunchStatus (String PunchStatus)
    {
        this.PunchStatus = PunchStatus;
    }

    @Override
    public String toString()
    {
        return "ClassPojo [AccessCardNo = "+AccessCardNo+", DeviceAccountId = "+DeviceAccountId+", ATime = "+ATime+", EmployeeNo = "+EmployeeNo+", ADate = "+ADate+", EmpName = "+EmpName+", DeviceSerialNo = "+DeviceSerialNo+", PunchStatus = "+PunchStatus+"]";
    }
}
