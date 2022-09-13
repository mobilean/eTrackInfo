package com.demo.eidinfo.model;

public class LoginNew {

    private Boolean Status;

    private String Message;

    private String DeptData;

    private String isDeptHead;

    private EmpData EmpData;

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

    public String getDeptData ()
    {
        return DeptData;
    }

    public void setDeptData (String DeptData)
    {
        this.DeptData = DeptData;
    }

    public String getIsDeptHead ()
    {
        return isDeptHead;
    }

    public void setIsDeptHead (String isDeptHead)
    {
        this.isDeptHead = isDeptHead;
    }

    public EmpData getEmpData ()
    {
        return EmpData;
    }

    public void setEmpData (EmpData EmpData)
    {
        this.EmpData = EmpData;
    }

    @Override
    public String toString()
    {
        return "ClassPojo [Status = "+Status+", Message = "+Message+", DeptData = "+DeptData+", isDeptHead = "+isDeptHead+", EmpData = "+EmpData+"]";
    }
}
