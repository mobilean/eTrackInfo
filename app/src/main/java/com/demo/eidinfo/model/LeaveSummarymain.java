package com.demo.eidinfo.model;

import java.util.List;

public class LeaveSummarymain {
    private Boolean Status;

    private String Message;

    private List<LeaveSummary> Data;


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

    public List<LeaveSummary> getData ()
    {
        return Data;
    }

    public void setData (List<LeaveSummary> Data)
    {
        this.Data = Data;
    }

    @Override
    public String toString()
    {
        return "ClassPojo [Status = "+Status+", Message = "+Message+", Data = "+Data+"]";
    }
}
