package com.demo.eidinfo.model;

public class OdStatusData {
    private String HrRemark;

    private String OddId;

    private String Description;

    private String TravelDate;

    private String ManagerRemark;

    private String EmpName;

    private String HrStatus;

    private String ToTime;

    private String ManagerStatus;

    private String EmployeeNo;

    private String TravelReason;

    private String FromTime;

    private String TravelPlace;

    public String getHrRemark ()
    {
        return HrRemark;
    }

    public void setHrRemark (String HrRemark)
    {
        this.HrRemark = HrRemark;
    }

    public String getOddId ()
    {
        return OddId;
    }

    public void setOddId (String OddId)
    {
        this.OddId = OddId;
    }

    public String getDescription ()
    {
        return Description;
    }

    public void setDescription (String Description)
    {
        this.Description = Description;
    }

    public String getTravelDate ()
    {
        return TravelDate;
    }

    public void setTravelDate (String TravelDate)
    {
        this.TravelDate = TravelDate;
    }

    public String getManagerRemark ()
    {
        return ManagerRemark;
    }

    public void setManagerRemark (String ManagerRemark)
    {
        this.ManagerRemark = ManagerRemark;
    }

    public String getEmpName ()
    {
        return EmpName;
    }

    public void setEmpName (String EmpName)
    {
        this.EmpName = EmpName;
    }

    public String getHrStatus ()
    {
        return HrStatus;
    }

    public void setHrStatus (String HrStatus)
    {
        this.HrStatus = HrStatus;
    }

    public String getToTime ()
    {
        return ToTime;
    }

    public void setToTime (String ToTime)
    {
        this.ToTime = ToTime;
    }

    public String getManagerStatus ()
    {
        return ManagerStatus;
    }

    public void setManagerStatus (String ManagerStatus)
    {
        this.ManagerStatus = ManagerStatus;
    }

    public String getEmployeeNo ()
    {
        return EmployeeNo;
    }

    public void setEmployeeNo (String EmployeeNo)
    {
        this.EmployeeNo = EmployeeNo;
    }

    public String getTravelReason ()
    {
        return TravelReason;
    }

    public void setTravelReason (String TravelReason)
    {
        this.TravelReason = TravelReason;
    }

    public String getFromTime ()
    {
        return FromTime;
    }

    public void setFromTime (String FromTime)
    {
        this.FromTime = FromTime;
    }

    public String getTravelPlace ()
    {
        return TravelPlace;
    }

    public void setTravelPlace (String TravelPlace)
    {
        this.TravelPlace = TravelPlace;
    }

    @Override
    public String toString()
    {
        return "ClassPojo [HrRemark = "+HrRemark+", OddId = "+OddId+", Description = "+Description+", TravelDate = "+TravelDate+", ManagerRemark = "+ManagerRemark+", EmpName = "+EmpName+", HrStatus = "+HrStatus+", ToTime = "+ToTime+", ManagerStatus = "+ManagerStatus+", EmployeeNo = "+EmployeeNo+", TravelReason = "+TravelReason+", FromTime = "+FromTime+", TravelPlace = "+TravelPlace+"]";
    }
}
