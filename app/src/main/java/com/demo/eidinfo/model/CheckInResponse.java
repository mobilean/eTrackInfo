package com.demo.eidinfo.model;

import com.google.gson.annotations.SerializedName;

public class CheckInResponse {
    @SerializedName("Message")
    private String message;

    @SerializedName("Status")
    private boolean status;

    @SerializedName("Data")
    private Data data;

    public String getMessage() { return message; }
    public boolean isStatus() { return status; }
    public Data getData() { return data; }

    public class Data {
        @SerializedName("EmpId")
        public String empId;

        @SerializedName("PunchTime")
        public String punchTime;

        @SerializedName("Latitude")
        public String latitude;

        @SerializedName("Longitude")
        public String longitude;

        @SerializedName("PunchDate")
        public String punchDate;

        @SerializedName("Remark")
        public String remark;

        @SerializedName("punchType")
        public String punchType;
    }
}
