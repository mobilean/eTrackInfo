package com.demo.eidinfo.model;

import com.google.gson.annotations.SerializedName;

import java.util.List;

public class LeaveTypeMain {

    @SerializedName("Leavetypelist")
    private List<Leavetypelist> Leavetypelist;

    public List<Leavetypelist> getLeavetypelist ()
    {
        return Leavetypelist;
    }

    public void setLeavetypelist (List<Leavetypelist> Leavetypelist)
    {
        this.Leavetypelist = Leavetypelist;
    }

    @Override
    public String toString()
    {
        return "ClassPojo [Leavetypelist = "+Leavetypelist+"]";
    }
}
