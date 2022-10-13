package com.demo.eidinfo.model;

public class Leavetypelist {
    private String Status;

    private String StartDate;

    private String LeaveID;

    private String EncashStatus;

    private String Maxdays;

    private String LeaveName;

    private String LeaveType;

    private String Limit;

    private String EndDate;

    public String getStatus ()
    {
        return Status;
    }

    public void setStatus (String Status)
    {
        this.Status = Status;
    }

    public String getStartDate ()
    {
        return StartDate;
    }

    public void setStartDate (String StartDate)
    {
        this.StartDate = StartDate;
    }

    public String getLeaveID ()
    {
        return LeaveID;
    }

    public void setLeaveID (String LeaveID)
    {
        this.LeaveID = LeaveID;
    }

    public String getEncashStatus ()
    {
        return EncashStatus;
    }

    public void setEncashStatus (String EncashStatus)
    {
        this.EncashStatus = EncashStatus;
    }

    public String getMaxdays ()
    {
        return Maxdays;
    }

    public void setMaxdays (String Maxdays)
    {
        this.Maxdays = Maxdays;
    }

    public String getLeaveName ()
    {
        return LeaveName;
    }

    public void setLeaveName (String LeaveName)
    {
        this.LeaveName = LeaveName;
    }

    public String getLeaveType ()
    {
        return LeaveType;
    }

    public void setLeaveType (String LeaveType)
    {
        this.LeaveType = LeaveType;
    }

    public String getLimit ()
    {
        return Limit;
    }

    public void setLimit (String Limit)
    {
        this.Limit = Limit;
    }

    public String getEndDate ()
    {
        return EndDate;
    }

    public void setEndDate (String EndDate)
    {
        this.EndDate = EndDate;
    }

    @Override
    public String toString()
    {
        return "ClassPojo [Status = "+Status+", StartDate = "+StartDate+", LeaveID = "+LeaveID+", EncashStatus = "+EncashStatus+", Maxdays = "+Maxdays+", LeaveName = "+LeaveName+", LeaveType = "+LeaveType+", Limit = "+Limit+", EndDate = "+EndDate+"]";
    }
}
