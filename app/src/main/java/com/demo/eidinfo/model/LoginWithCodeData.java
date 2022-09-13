package com.demo.eidinfo.model;

public class LoginWithCodeData {
    private String Email;

    private String CompanyId;

    private String DeviceId;

    private String FCMKey;

    private String DeptId;

    private String UID;

    private String Active;

    private String TenantId;

    private String RequestCode;

    private String Username;

    private String IsCodeRequested;

    private String UserRole;

    private String DisplayName;

    private String PhoneNumber;

    private String PasswordHash;

    private String Disabled;

    private String EmployeeId;

    private String Password;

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

    public String getDeviceId ()
    {
        return DeviceId;
    }

    public void setDeviceId (String DeviceId)
    {
        this.DeviceId = DeviceId;
    }

    public String getFCMKey ()
    {
        return FCMKey;
    }

    public void setFCMKey (String FCMKey)
    {
        this.FCMKey = FCMKey;
    }

    public String getDeptId ()
    {
        return DeptId;
    }

    public void setDeptId (String DeptId)
    {
        this.DeptId = DeptId;
    }

    public String getUID ()
    {
        return UID;
    }

    public void setUID (String UID)
    {
        this.UID = UID;
    }

    public String getActive ()
    {
        return Active;
    }

    public void setActive (String Active)
    {
        this.Active = Active;
    }

    public String getTenantId ()
    {
        return TenantId;
    }

    public void setTenantId (String TenantId)
    {
        this.TenantId = TenantId;
    }

    public String getRequestCode ()
    {
        return RequestCode;
    }

    public void setRequestCode (String RequestCode)
    {
        this.RequestCode = RequestCode;
    }

    public String getUsername ()
    {
        return Username;
    }

    public void setUsername (String Username)
    {
        this.Username = Username;
    }

    public String getIsCodeRequested ()
    {
        return IsCodeRequested;
    }

    public void setIsCodeRequested (String IsCodeRequested)
    {
        this.IsCodeRequested = IsCodeRequested;
    }

    public String getUserRole ()
    {
        return UserRole;
    }

    public void setUserRole (String UserRole)
    {
        this.UserRole = UserRole;
    }

    public String getDisplayName ()
    {
        return DisplayName;
    }

    public void setDisplayName (String DisplayName)
    {
        this.DisplayName = DisplayName;
    }

    public String getPhoneNumber ()
    {
        return PhoneNumber;
    }

    public void setPhoneNumber (String PhoneNumber)
    {
        this.PhoneNumber = PhoneNumber;
    }

    public String getPasswordHash ()
    {
        return PasswordHash;
    }

    public void setPasswordHash (String PasswordHash)
    {
        this.PasswordHash = PasswordHash;
    }

    public String getDisabled ()
    {
        return Disabled;
    }

    public void setDisabled (String Disabled)
    {
        this.Disabled = Disabled;
    }

    public String getEmployeeId ()
    {
        return EmployeeId;
    }

    public void setEmployeeId (String EmployeeId)
    {
        this.EmployeeId = EmployeeId;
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
        return "ClassPojo [Email = "+Email+", CompanyId = "+CompanyId+", DeviceId = "+DeviceId+", FCMKey = "+FCMKey+", DeptId = "+DeptId+", UID = "+UID+", Active = "+Active+", TenantId = "+TenantId+", RequestCode = "+RequestCode+", Username = "+Username+", IsCodeRequested = "+IsCodeRequested+", UserRole = "+UserRole+", DisplayName = "+DisplayName+", PhoneNumber = "+PhoneNumber+", PasswordHash = "+PasswordHash+", Disabled = "+Disabled+", EmployeeId = "+EmployeeId+", Password = "+Password+"]";
    }
}
