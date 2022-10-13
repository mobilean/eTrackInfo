package com.demo.eidinfo.model;

import com.google.gson.annotations.SerializedName;

import java.util.List;

public class OdStatus {
    private Boolean Status;

    private String Message;

    @SerializedName("Data")
    private List<ODReportVmlist> Data;


    public Boolean getStatus ()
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

    public List<ODReportVmlist> getData ()
    {
        return Data;
    }

    public void setData (List<ODReportVmlist> Data)
    {
        this.Data = Data;
    }

    /*@Override
    public String toString()
    {
        return "ClassPojo [Status = "+Status+", Message = "+Message+", Data = "+Data+"]";
    }*/
}
