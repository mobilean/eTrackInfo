package com.demo.eidinfo.model;

import com.google.gson.annotations.SerializedName;

import java.util.List;

public class Dashboard {
    @SerializedName("PresentDays")
    private String PresentDays;

    private List<BirthdayList> BirthdayList;

    private String AbsentDays;
    private String MobilePunches;
    private Boolean QRCodeScan;

    public Boolean getQRCodeScan() {
        return QRCodeScan;
    }

    public void setQRCodeScan(Boolean QRCodeScan) {
        this.QRCodeScan = QRCodeScan;
    }

    public String getMobilePunches() {
        return MobilePunches;
    }

    public void setMobilePunches(String mobilePunches) {
        MobilePunches = mobilePunches;
    }

    public String getPresentDays ()
    {
        return PresentDays;
    }

    public void setPresentDays (String PresentDays)
    {
        this.PresentDays = PresentDays;
    }

    public List<BirthdayList> getBirthdayList ()
    {
        return BirthdayList;
    }

    public void setBirthdayList (List<BirthdayList> BirthdayList)
    {
        this.BirthdayList = BirthdayList;
    }

    public String getAbsentDays ()
    {
        return AbsentDays;
    }

    public void setAbsentDays (String AbsentDays)
    {
        this.AbsentDays = AbsentDays;
    }

    @Override
    public String toString()
    {
        return "ClassPojo [PresentDays = "+PresentDays+", BirthdayList = "+BirthdayList+", AbsentDays = "+AbsentDays+"]";
    }
}
