package com.demo.eidinfo.model;

public class HolidayData {
    private String HolidayType;

    private String HoliDaysName;

    private String Date;

    public String getHolidayType ()
    {
        return HolidayType;
    }

    public void setHolidayType (String HolidayType)
    {
        this.HolidayType = HolidayType;
    }

    public String getHoliDaysName ()
    {
        return HoliDaysName;
    }

    public void setHoliDaysName (String HoliDaysName)
    {
        this.HoliDaysName = HoliDaysName;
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
        return "ClassPojo [HolidayType = "+HolidayType+", HoliDaysName = "+HoliDaysName+", Date = "+Date+"]";
    }
}
