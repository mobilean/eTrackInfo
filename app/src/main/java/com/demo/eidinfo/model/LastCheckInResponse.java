package com.demo.eidinfo.model;

public class LastCheckInResponse {

    private int AppAttendId;

    private int EmpId;

    private int AddedBy;

    private String PunchTime;

    private String PunchDate;

    private String Remark;

    private String Latitude;

    private String Longitude;

    private String Photo;

    private String Location;

    private String CreatedDate;

    private String PunchType;

    public void setAppAttendId(int AppAttendId){
        this.AppAttendId = AppAttendId;
    }
    public int getAppAttendId(){
        return this.AppAttendId;
    }
    public void setEmpId(int EmpId){
        this.EmpId = EmpId;
    }
    public int getEmpId(){
        return this.EmpId;
    }
    public void setAddedBy(int AddedBy){
        this.AddedBy = AddedBy;
    }
    public int getAddedBy(){
        return this.AddedBy;
    }
    public void setPunchTime(String PunchTime){
        this.PunchTime = PunchTime;
    }
    public String getPunchTime(){
        return this.PunchTime;
    }
    public void setPunchDate(String PunchDate){
        this.PunchDate = PunchDate;
    }
    public String getPunchDate(){
        return this.PunchDate;
    }
    public void setRemark(String Remark){
        this.Remark = Remark;
    }
    public String getRemark(){
        return this.Remark;
    }
    public void setLatitude(String Latitude){
        this.Latitude = Latitude;
    }
    public String getLatitude(){
        return this.Latitude;
    }
    public void setLongitude(String Longitude){
        this.Longitude = Longitude;
    }
    public String getLongitude(){
        return this.Longitude;
    }
    public void setPhoto(String Photo){
        this.Photo = Photo;
    }
    public String getPhoto(){
        return this.Photo;
    }
    public void setLocation(String Location){
        this.Location = Location;
    }
    public String getLocation(){
        return this.Location;
    }
    public void setCreatedDate(String CreatedDate){
        this.CreatedDate = CreatedDate;
    }
    public String getCreatedDate(){
        return this.CreatedDate;
    }
    public void setPunchType(String PunchType){
        this.PunchType = PunchType;
    }
    public String getPunchType(){
        return this.PunchType;
    }

    @Override
    public String toString() {
        return "LastCheckInResponse{" +
                "AppAttendId=" + AppAttendId +
                ", EmpId=" + EmpId +
                ", AddedBy=" + AddedBy +
                ", PunchTime='" + PunchTime + '\'' +
                ", PunchDate='" + PunchDate + '\'' +
                ", Remark='" + Remark + '\'' +
                ", Latitude='" + Latitude + '\'' +
                ", Longitude='" + Longitude + '\'' +
                ", Photo='" + Photo + '\'' +
                ", Location='" + Location + '\'' +
                ", CreatedDate='" + CreatedDate + '\'' +
                ", PunchType='" + PunchType + '\'' +
                '}';
    }
}
