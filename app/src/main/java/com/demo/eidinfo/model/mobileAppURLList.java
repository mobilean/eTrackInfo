package com.demo.eidinfo.model;

import com.google.gson.annotations.SerializedName;


public class mobileAppURLList {

    @SerializedName("MobileAppURLId")
    public String mobileAppURLId;
    @SerializedName("CompanyName")
    public String companyName;
    @SerializedName("CompanyURL")
    public String companyURL;

    public String getMobileAppURLId() {
        return mobileAppURLId;
    }

    public void setMobileAppURLId(String mobileAppURLId) {
        this.mobileAppURLId = mobileAppURLId;
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public String getCompanyURL() {
        return companyURL;
    }

    public void setCompanyURL(String companyURL) {
        this.companyURL = companyURL;
    }
}
