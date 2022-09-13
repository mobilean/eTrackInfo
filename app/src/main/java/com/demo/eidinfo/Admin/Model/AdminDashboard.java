package com.demo.eidinfo.Admin.Model;

import java.util.List;

public class AdminDashboard {
    private boolean Status;

    private boolean LEmpStatus;

    private String Message;

    private boolean EmpStatus;

    private String MEmpCount;

    private String PEmpCount;

    private String BEmpCount;

    private List<AdminEmpData> EmpData;

    private String AEmpCount;

    private List<PEmpData> PEmpData;

    private List<AEmpData> AEmpData;

    private List<LEmpData> LEmpData;

    private boolean BEmpStatus;

    private List<BEmpData> BEmpData;

    private List<MEmpData> MEmpData;

    private boolean PEmpStatus;

    private boolean MEmpStatus;

    private String EmpCount;

    private boolean AEmpStatus;

    private String LEmpCount;

    public boolean getStatus ()
    {
        return Status;
    }
    public void setStatus (boolean Status)
    {
        this.Status = Status;
    }

    public boolean getLEmpStatus ()
    {
        return LEmpStatus;
    }

    public void setLEmpStatus (boolean LEmpStatus)
    {
        this.LEmpStatus = LEmpStatus;
    }

    public String getMessage ()
    {
        return Message;
    }

    public void setMessage (String Message)
    {
        this.Message = Message;
    }

    public boolean getEmpStatus ()
    {
        return EmpStatus;
    }

    public void setEmpStatus (boolean EmpStatus)
    {
        this.EmpStatus = EmpStatus;
    }

    public String getMEmpCount ()
    {
        return MEmpCount;
    }

    public void setMEmpCount (String MEmpCount)
    {
        this.MEmpCount = MEmpCount;
    }

    public String getPEmpCount ()
    {
        return PEmpCount;
    }

    public void setPEmpCount (String PEmpCount)
    {
        this.PEmpCount = PEmpCount;
    }

    public String getBEmpCount ()
    {
        return BEmpCount;
    }

    public void setBEmpCount (String BEmpCount)
    {
        this.BEmpCount = BEmpCount;
    }

    public List<AdminEmpData> getEmpData ()
    {
        return EmpData;
    }

    public void setEmpData (List<AdminEmpData> EmpData)
    {
        this.EmpData = EmpData;
    }

    public String getAEmpCount ()
    {
        return AEmpCount;
    }

    public void setAEmpCount (String AEmpCount)
    {
        this.AEmpCount = AEmpCount;
    }

    public List<PEmpData> getPEmpData ()
    {
        return PEmpData;
    }

    public void setPEmpData (List<PEmpData> PEmpData)
    {
        this.PEmpData = PEmpData;
    }

    public List<AEmpData> getAEmpData ()
    {
        return AEmpData;
    }

    public void setAEmpData (List<AEmpData> AEmpData)
    {
        this.AEmpData = AEmpData;
    }

    public List<LEmpData> getLEmpData ()
    {
        return LEmpData;
    }

    public void setLEmpData (List<LEmpData> LEmpData)
    {
        this.LEmpData = LEmpData;
    }

    public boolean getBEmpStatus ()
    {
        return BEmpStatus;
    }

    public void setBEmpStatus (boolean BEmpStatus)
    {
        this.BEmpStatus = BEmpStatus;
    }

    public List<BEmpData> getBEmpData ()
    {
        return BEmpData;
    }

    public void setBEmpData (List<BEmpData> BEmpData)
    {
        this.BEmpData = BEmpData;
    }

    public List<MEmpData> getMEmpData ()
    {
        return MEmpData;
    }

    public void setMEmpData (List<MEmpData> MEmpData)
    {
        this.MEmpData = MEmpData;
    }

    public boolean getPEmpStatus ()
    {
        return PEmpStatus;
    }

    public void setPEmpStatus (boolean PEmpStatus)
    {
        this.PEmpStatus = PEmpStatus;
    }

    public boolean getMEmpStatus ()
    {
        return MEmpStatus;
    }

    public void setMEmpStatus (boolean MEmpStatus)
    {
        this.MEmpStatus = MEmpStatus;
    }

    public String getEmpCount ()
    {
        return EmpCount;
    }

    public void setEmpCount (String EmpCount)
    {
        this.EmpCount = EmpCount;
    }

    public boolean getAEmpStatus ()
    {
        return AEmpStatus;
    }

    public void setAEmpStatus (boolean AEmpStatus)
    {
        this.AEmpStatus = AEmpStatus;
    }

    public String getLEmpCount ()
    {
        return LEmpCount;
    }

    public void setLEmpCount (String LEmpCount)
    {
        this.LEmpCount = LEmpCount;
    }

    @Override
    public String toString()
    {
        return "ClassPojo [Status = "+Status+", LEmpStatus = "+LEmpStatus+", Message = "+Message+", EmpStatus = "+EmpStatus+", MEmpCount = "+MEmpCount+", PEmpCount = "+PEmpCount+", BEmpCount = "+BEmpCount+", EmpData = "+EmpData+", AEmpCount = "+AEmpCount+", PEmpData = "+PEmpData+", AEmpData = "+AEmpData+", LEmpData = "+LEmpData+", BEmpStatus = "+BEmpStatus+", BEmpData = "+BEmpData+", MEmpData = "+MEmpData+", PEmpStatus = "+PEmpStatus+", MEmpStatus = "+MEmpStatus+", EmpCount = "+EmpCount+", AEmpStatus = "+AEmpStatus+", LEmpCount = "+LEmpCount+"]";
    }
}
