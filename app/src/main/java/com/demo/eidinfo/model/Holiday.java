package com.demo.eidinfo.model;

import java.util.List;

public class Holiday {
    private String Status;

    private String Message;

    private List<HolidayData> Data;

    public String getStatus ()
    {
        return Status;
    }

    public void setStatus (String Status)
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

    public List<HolidayData> getData ()
    {
        return Data;
    }

    public void setData (List<HolidayData> Data)
    {
        this.Data = Data;
    }

    @Override
    public String toString()
    {
        return "ClassPojo [Status = "+Status+", Message = "+Message+", Data = "+Data+"]";
    }
}
