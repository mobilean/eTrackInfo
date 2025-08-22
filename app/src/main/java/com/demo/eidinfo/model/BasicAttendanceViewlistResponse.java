package com.demo.eidinfo.model;

import com.google.gson.annotations.SerializedName;

import java.util.ArrayList;
import java.util.List;

public class BasicAttendanceViewlistResponse {
    @SerializedName("BasicAttendanceViewlist")
    private List<BasicAttendance> basicAttendanceViewlist = new ArrayList<BasicAttendance>();
    public List<BasicAttendance> getBasicAttendanceViewlist() {
        return basicAttendanceViewlist;
    }
    public void setBasicAttendanceViewlist(List<BasicAttendance> basicAttendanceViewlist) {
        this.basicAttendanceViewlist = basicAttendanceViewlist;
    }
}
