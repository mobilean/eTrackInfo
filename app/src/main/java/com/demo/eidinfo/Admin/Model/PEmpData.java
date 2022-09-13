package com.demo.eidinfo.Admin.Model;

public class PEmpData {
    private String Status;

    private String DayofWeek;

    private String DeviceCode;

    private String EmployeeNo;

    private String Day;

    private String EmpName;

    private String Date;
    private String PunchTime;

    public String getPunchTime() {
        return PunchTime;
    }

    public void setPunchTime(String punchTime) {
        PunchTime = punchTime;
    }

    public String getStatus ()
    {
        return Status;
    }

    public void setStatus (String Status)
    {
        this.Status = Status;
    }

    public String getDayofWeek ()
    {
        return DayofWeek;
    }

    public void setDayofWeek (String DayofWeek)
    {
        this.DayofWeek = DayofWeek;
    }

    public String getDeviceCode ()
    {
        return DeviceCode;
    }

    public void setDeviceCode (String DeviceCode)
    {
        this.DeviceCode = DeviceCode;
    }

    public String getEmployeeNo ()
    {
        return EmployeeNo;
    }

    public void setEmployeeNo (String EmployeeNo)
    {
        this.EmployeeNo = EmployeeNo;
    }

    public String getDay ()
    {
        return Day;
    }

    public void setDay (String Day)
    {
        this.Day = Day;
    }

    public String getEmpName ()
    {
        return EmpName;
    }

    public void setEmpName (String EmpName)
    {
        this.EmpName = EmpName;
    }

    public String getDate ()
    {
        return Date;
    }

    public void setDate (String Date)
    {
        this.Date = Date;
    }

    @Override
    public String toString()
    {
        return "ClassPojo [Status = "+Status+", DayofWeek = "+DayofWeek+", DeviceCode = "+DeviceCode+", EmployeeNo = "+EmployeeNo+", Day = "+Day+", EmpName = "+EmpName+", Date = "+Date+"]";
    }
}
