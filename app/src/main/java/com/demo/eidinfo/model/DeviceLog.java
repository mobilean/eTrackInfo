package com.demo.eidinfo.model;

import java.util.List;

public class DeviceLog {
    private Boolean Status;

    private String Message;

    private List<DeviceLogData> Data;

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

    public List<DeviceLogData> getData ()
    {
        return Data;
    }

    public void setData (List<DeviceLogData> Data)
    {
        this.Data = Data;
    }

    @Override
    public String toString()
    {
        return "ClassPojo [Status = "+Status+", Message = "+Message+", Data = "+Data+"]";
    }
}
