package com.demo.eidinfo;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class AppURLs {

    //public static final String BASE_URL1 = "http://115.124.123.80:8089/";
    //public static final String BASE_URL = "http://103.240.91.206/attendance_api/api/";
   // public static final String BASE_URL = "http://103.240.89.139/Mobileapi/api/";
  // public static final String BASE_URL = "http://68.178.168.27/MobileApp/api/";
   public static final String BASE_URL = "http://208.109.231.145:7272/api/";

    public static final String LOGIN_API1 = "loginservice.asmx/login";
    public static final String LOGIN_API = "LoginService/Login";

    public static final String LAST_CHECK_IN1 = "attendanceservice.asmx/GetEmployeeAttendanceStatus";
    public static final String IN_PUNCH_API1 = "attendanceservice.asmx/InPunch";

    public static final String LAST_CHECK_IN = "/api/Attendanceservice/GetEmployeeAttendanceStatus";
    public static final String IN_PUNCH_API =  "/api/Attendanceservice/Post";

    public static final String GET_LEAVE_SUMMARY = BASE_URL + "Leaves/GetLeaveSummary";

    public static final String PREFS_NAME = "MyEidInfoPrefsFile";

    public static String finalDateToString(String sourceFormat, String targetFormat, String date) {
        DateFormat inputFormat = new SimpleDateFormat(sourceFormat, Locale.ENGLISH);
        Date targetDate = null;
        try {
            targetDate = inputFormat.parse(date);
        } catch (ParseException e) {
            e.printStackTrace();
        }
        DateFormat outputFormat = new SimpleDateFormat(targetFormat, Locale.ENGLISH);
        return outputFormat.format(targetDate);
    }

}
