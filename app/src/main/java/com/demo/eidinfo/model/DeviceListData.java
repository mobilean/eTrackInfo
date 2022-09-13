package com.demo.eidinfo.model;

public class DeviceListData {
    private String UserName;

    private String CompanyId;

    private String DeviceId;

    private String DeviceSerialNo;

    private String DeviceDirection;

    private String DeviceLocation;

    private String TenantId;

    private String DeviceAccountId;

    private String PortNo;

    private String DeviceStatus;

    private String IPAddress;

    private String DeviceName;

    private String Password;

    public String getUserName ()
    {
        return UserName;
    }

    public void setUserName (String UserName)
    {
        this.UserName = UserName;
    }

    public String getCompanyId ()
    {
        return CompanyId;
    }

    public void setCompanyId (String CompanyId)
    {
        this.CompanyId = CompanyId;
    }

    public String getDeviceId ()
    {
        return DeviceId;
    }

    public void setDeviceId (String DeviceId)
    {
        this.DeviceId = DeviceId;
    }

    public String getDeviceSerialNo ()
    {
        return DeviceSerialNo;
    }

    public void setDeviceSerialNo (String DeviceSerialNo)
    {
        this.DeviceSerialNo = DeviceSerialNo;
    }

    public String getDeviceDirection ()
    {
        return DeviceDirection;
    }

    public void setDeviceDirection (String DeviceDirection)
    {
        this.DeviceDirection = DeviceDirection;
    }

    public String getDeviceLocation ()
    {
        return DeviceLocation;
    }

    public void setDeviceLocation (String DeviceLocation)
    {
        this.DeviceLocation = DeviceLocation;
    }

    public String getTenantId ()
    {
        return TenantId;
    }

    public void setTenantId (String TenantId)
    {
        this.TenantId = TenantId;
    }

    public String getDeviceAccountId ()
    {
        return DeviceAccountId;
    }

    public void setDeviceAccountId (String DeviceAccountId)
    {
        this.DeviceAccountId = DeviceAccountId;
    }

    public String getPortNo ()
    {
        return PortNo;
    }

    public void setPortNo (String PortNo)
    {
        this.PortNo = PortNo;
    }

    public String getDeviceStatus ()
    {
        return DeviceStatus;
    }

    public void setDeviceStatus (String DeviceStatus)
    {
        this.DeviceStatus = DeviceStatus;
    }

    public String getIPAddress ()
    {
        return IPAddress;
    }

    public void setIPAddress (String IPAddress)
    {
        this.IPAddress = IPAddress;
    }

    public String getDeviceName ()
    {
        return DeviceName;
    }

    public void setDeviceName (String DeviceName)
    {
        this.DeviceName = DeviceName;
    }

    public String getPassword ()
    {
        return Password;
    }

    public void setPassword (String Password)
    {
        this.Password = Password;
    }

    @Override
    public String toString()
    {
        return "ClassPojo [UserName = "+UserName+", CompanyId = "+CompanyId+", DeviceId = "+DeviceId+", DeviceSerialNo = "+DeviceSerialNo+", DeviceDirection = "+DeviceDirection+", DeviceLocation = "+DeviceLocation+", TenantId = "+TenantId+", DeviceAccountId = "+DeviceAccountId+", PortNo = "+PortNo+", DeviceStatus = "+DeviceStatus+", IPAddress = "+IPAddress+", DeviceName = "+DeviceName+", Password = "+Password+"]";
    }
}
