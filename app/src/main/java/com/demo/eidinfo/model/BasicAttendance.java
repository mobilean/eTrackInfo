package com.demo.eidinfo.model;

public class BasicAttendance {
    private String LateBy;

    private String Status;

    private String ShiftName;

    private String PunchIn;

    private String DayofWeek;

    private String StanardWorkHours;

    private String EmpName;

    private String Date;

    private String PunchOut;

    private String MinHours;

    private String Remarks;

    private String ActualHours;

    private String EmployeeNo;

    private String Day;

    public String getLateBy ()
    {
        return LateBy;
    }

    public void setLateBy (String LateBy)
    {
        this.LateBy = LateBy;
    }

    public String getStatus ()
    {
        return Status;
    }

    public void setStatus (String Status)
    {
        this.Status = Status;
    }

    public String getShiftName ()
    {
        return ShiftName;
    }

    public void setShiftName (String ShiftName)
    {
        this.ShiftName = ShiftName;
    }

    public String getPunchIn ()
    {
        return PunchIn;
    }

    public void setPunchIn (String PunchIn)
    {
        this.PunchIn = PunchIn;
    }

    public String getDayofWeek ()
    {
        return DayofWeek;
    }

    public void setDayofWeek (String DayofWeek)
    {
        this.DayofWeek = DayofWeek;
    }

    public String getStanardWorkHours ()
    {
        return StanardWorkHours;
    }

    public void setStanardWorkHours (String StanardWorkHours)
    {
        this.StanardWorkHours = StanardWorkHours;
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

    public String getPunchOut ()
    {
        return PunchOut;
    }

    public void setPunchOut (String PunchOut)
    {
        this.PunchOut = PunchOut;
    }

    public String getMinHours ()
    {
        return MinHours;
    }

    public void setMinHours (String MinHours)
    {
        this.MinHours = MinHours;
    }

    public String getRemarks ()
    {
        return Remarks;
    }

    public void setRemarks (String Remarks)
    {
        this.Remarks = Remarks;
    }

    public String getActualHours ()
    {
        return ActualHours;
    }

    public void setActualHours (String ActualHours)
    {
        this.ActualHours = ActualHours;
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

    @Override
    public String toString()
    {
        return "ClassPojo [LateBy = "+LateBy+", Status = "+Status+", ShiftName = "+ShiftName+", PunchIn = "+PunchIn+", DayofWeek = "+DayofWeek+", StanardWorkHours = "+StanardWorkHours+", EmpName = "+EmpName+", Date = "+Date+", PunchOut = "+PunchOut+", MinHours = "+MinHours+", Remarks = "+Remarks+", ActualHours = "+ActualHours+", EmployeeNo = "+EmployeeNo+", Day = "+Day+"]";
    }
}
