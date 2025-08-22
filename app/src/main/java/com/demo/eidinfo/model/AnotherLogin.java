package com.demo.eidinfo.model;

import com.google.gson.annotations.SerializedName;

public class AnotherLogin {

    @SerializedName("Status")
    private String Status;
    @SerializedName("Message")
    private String Message;
    @SerializedName("Data")
    private String Data;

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

    public String getData ()
    {
        return Data;
    }

    public void setData (String Data)
    {
        this.Data = Data;
    }

    @Override
    public String toString()
    {
        return "ClassPojo [Status = "+Status+", Message = "+Message+", Data = "+Data+"]";
    }
}
