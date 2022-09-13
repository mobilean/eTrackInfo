package com.demo.eidinfo.Admin.Model;

public class CompanyData {
    private String Status;

    private String Email;

    private String CompanyId;

    private String Address;

    private String Website;

    private String ShortName;

    private String ContactPerson;

    private String Imgpath;

    private String Logo;

    private String CompanyName;

    private String ContactNo;

    private String TenantId;

    private String LandlineNo;

    private String Country;

    private String Pincode;

    public String getStatus ()
    {
        return Status;
    }

    public void setStatus (String Status)
    {
        this.Status = Status;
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

    public String getAddress ()
    {
        return Address;
    }

    public void setAddress (String Address)
    {
        this.Address = Address;
    }

    public String getWebsite ()
    {
        return Website;
    }

    public void setWebsite (String Website)
    {
        this.Website = Website;
    }

    public String getShortName ()
    {
        return ShortName;
    }

    public void setShortName (String ShortName)
    {
        this.ShortName = ShortName;
    }

    public String getContactPerson ()
    {
        return ContactPerson;
    }

    public void setContactPerson (String ContactPerson)
    {
        this.ContactPerson = ContactPerson;
    }

    public String getImgpath ()
    {
        return Imgpath;
    }

    public void setImgpath (String Imgpath)
    {
        this.Imgpath = Imgpath;
    }

    public String getLogo ()
    {
        return Logo;
    }

    public void setLogo (String Logo)
    {
        this.Logo = Logo;
    }

    public String getCompanyName ()
    {
        return CompanyName;
    }

    public void setCompanyName (String CompanyName)
    {
        this.CompanyName = CompanyName;
    }

    public String getContactNo ()
    {
        return ContactNo;
    }

    public void setContactNo (String ContactNo)
    {
        this.ContactNo = ContactNo;
    }

    public String getTenantId ()
    {
        return TenantId;
    }

    public void setTenantId (String TenantId)
    {
        this.TenantId = TenantId;
    }

    public String getLandlineNo ()
    {
        return LandlineNo;
    }

    public void setLandlineNo (String LandlineNo)
    {
        this.LandlineNo = LandlineNo;
    }

    public String getCountry ()
    {
        return Country;
    }

    public void setCountry (String Country)
    {
        this.Country = Country;
    }

    public String getPincode ()
    {
        return Pincode;
    }

    public void setPincode (String Pincode)
    {
        this.Pincode = Pincode;
    }

    @Override
    public String toString()
    {
        return "ClassPojo [Status = "+Status+", Email = "+Email+", CompanyId = "+CompanyId+", Address = "+Address+", Website = "+Website+", ShortName = "+ShortName+", ContactPerson = "+ContactPerson+", Imgpath = "+Imgpath+", Logo = "+Logo+", CompanyName = "+CompanyName+", ContactNo = "+ContactNo+", TenantId = "+TenantId+", LandlineNo = "+LandlineNo+", Country = "+Country+", Pincode = "+Pincode+"]";
    }
}
