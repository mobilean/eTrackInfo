package com.demo.eidinfo.model;

import java.util.List;

public class OdStatus {
    private Boolean Status;

    private String Message;

    private List<OdStatusData> Data;
    private List<LeaveSummary> leaveSummaryList;

    public List<LeaveSummary> getLeaveSummaryList() {
        return leaveSummaryList;
    }

    public void setLeaveSummaryList(List<LeaveSummary> leaveSummaryList) {
        this.leaveSummaryList = leaveSummaryList;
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

    public List<OdStatusData> getData ()
    {
        return Data;
    }

    public void setData (List<OdStatusData> Data)
    {
        this.Data = Data;
    }

    @Override
    public String toString()
    {
        return "ClassPojo [Status = "+Status+", Message = "+Message+", Data = "+Data+"]";
    }
}
