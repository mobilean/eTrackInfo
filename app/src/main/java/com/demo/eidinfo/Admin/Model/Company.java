package com.demo.eidinfo.Admin.Model;

import com.google.gson.annotations.SerializedName;

import java.util.List;

public class Company {
  //  private String Status;

  //  private String Message;

    @SerializedName("companyList")
    private List<companyList> Data;

   /* public String getStatus ()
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
    }*/

    public List<companyList> getData ()
    {
        return Data;
    }

    public void setData (List<companyList> Data)
    {
        this.Data = Data;
    }

    /*@Override
    public String toString()
    {
        return "ClassPojo [Status = "+Status+", Message = "+Message+", Data = "+Data+"]";
    }*/
}
