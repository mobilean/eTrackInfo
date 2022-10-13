package com.demo.eidinfo.model;

import com.google.gson.annotations.SerializedName;

import java.util.List;

public class LeaveHistory {
    private Boolean Status;

    private String Message;

    @SerializedName("Data")
    private List<LeaveReportVmlist> Data;


    private List<ODReportVmlist> odStatusData;

    /*public List<OdStatusData> getOdStatusData() {
        return odStatusData;
    }

    public void setOdStatusData(List<OdStatusData> odStatusData) {
        this.odStatusData = odStatusData;
    }*/

    public boolean getStatus ()
    {
        return Status;
    }

    public void setStatus (Boolean Status)
    {
        this.Status = Status;
    }

    public String getMessage ()
    {
        return Message;
    }

    public void setMessage (String Message)
    {
        this.Message = Message;
    }

    public List<LeaveReportVmlist> getData ()
    {
        return Data;
    }

    public void setData (List<LeaveReportVmlist> Data)
    {
        this.Data = Data;
    }

    /*@Override
    public String toString()
    {
        return "ClassPojo [Status = "+Status+", Message = "+Message+", Data = "+Data+"]";
    }*/
}
