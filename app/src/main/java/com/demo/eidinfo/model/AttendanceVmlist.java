package com.demo.eidinfo.model;

public class AttendanceVmlist {
    private String PunchTime;

    private String AttendanceId;

    private String PunchType;

    private String Latitude;

    private String EmpId;

    private String Longitude;

    private String EmpName;

    private String PunchDate;

    private String Remark;

    private String Location;

    public String getPunchTime ()
    {
        return PunchTime;
    }

    public void setPunchTime (String PunchTime)
    {
        this.PunchTime = PunchTime;
    }

    public String getAttendanceId ()
    {
        return AttendanceId;
    }

    public void setAttendanceId (String AttendanceId)
    {
        this.AttendanceId = AttendanceId;
    }

    public String getPunchType ()
    {
        return PunchType;
    }

    public void setPunchType (String PunchType)
    {
        this.PunchType = PunchType;
    }

    public String getLatitude ()
    {
        return Latitude;
    }

    public void setLatitude (String Latitude)
    {
        this.Latitude = Latitude;
    }

    public String getEmpId ()
    {
        return EmpId;
    }

    public void setEmpId (String EmpId)
    {
        this.EmpId = EmpId;
    }

    public String getLongitude ()
    {
        return Longitude;
    }

    public void setLongitude (String Longitude)
    {
        this.Longitude = Longitude;
    }

    public String getEmpName ()
    {
        return EmpName;
    }

    public void setEmpName (String EmpName)
    {
        this.EmpName = EmpName;
    }

    public String getPunchDate ()
    {
        return PunchDate;
    }

    public void setPunchDate (String PunchDate)
    {
        this.PunchDate = PunchDate;
    }

    public String getRemark ()
    {
        return Remark;
    }

    public void setRemark (String Remark)
    {
        this.Remark = Remark;
    }

    public String getLocation ()
    {
        return Location;
    }

    public void setLocation (String Location)
    {
        this.Location = Location;
    }

    @Override
    public String toString()
    {
        return "ClassPojo [PunchTime = "+PunchTime+", AttendanceId = "+AttendanceId+", PunchType = "+PunchType+", Latitude = "+Latitude+", EmpId = "+EmpId+", Longitude = "+Longitude+", EmpName = "+EmpName+", PunchDate = "+PunchDate+", Remark = "+Remark+", Location = "+Location+"]";
    }
}
