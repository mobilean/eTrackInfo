package com.demo.eidinfo.model;

import java.util.List;

public class DeviceMain {
    private Boolean Status;

    private String Message;

    private List<DeviceListData> Data;

    public List<DeviceListData> getData() {
        return Data;
    }

    public void setData(List<DeviceListData> data) {
        Data = data;
    }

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


    @Override
    public String toString()
    {
        return "ClassPojo [Status = "+Status+", Message = "+Message+", Data = "+Data+"]";
    }
}
