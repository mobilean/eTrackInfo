package com.demo.eidinfo.api;

import com.demo.eidinfo.model.LeaveType;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class AppURLs {

    //public static final String BASE_URL = "http://115.124.123.80:8089/loginservice.asmx/";
    public static final String BASE_URL = "http://103.240.91.206/attendance_api/api/loginservice/";

    //"http://115.124.123.80:8089/loginservice.asmx/Login?UserName=admin&Password=sys@dmin"
    /*public static final String LOGIN_API = BASE_URL + "super_admin/index.php/api/login";
    public static final String CHECK_IN_OUT_API = BASE_URL + "checkInOut";
    public static final String GET_ATTENDANCE_API = BASE_URL + "getAttendance";
    public static final String GET_LEAVES_TYPE = BASE_URL + "getLeaveType";
    public static final String GET_LEAVES = BASE_URL + "getMyLeaves";
    public static final String GET_BANNER_API = BASE_URL + "get_org_banner";
    public static final String GET_ANNOUNCEMENT = BASE_URL + "get_announcements";
    public static final String APPLY_LEAVE_API = BASE_URL + "applyLeave";
    public static final String GET_MY_LEAVES_API = BASE_URL + "getMyLeaves";
    public static final String GET_PAY_SLIPS_API = BASE_URL + "getPaySlips";
    //by mayur
    public static final String LOGIN_API_SCAN = BASE_URL + "login_with_qr_code";*/

    public static final String LOGIN_API = BASE_URL + "login";

    public static final String CHECK_IN_OUT_API = "index.php/api/checkInOut";
    public static final String GET_ATTENDANCE_API = "index.php/api/getAttendance";
    public static final String GET_LEAVES_TYPE = "index.php/api/getLeaveType";
    public static final String GET_LEAVES = "index.php/api/getMyLeaves";
    public static final String GET_BANNER_API = "index.php/api/get_org_banner";
    public static final String GET_ANNOUNCEMENT = "index.php/api/get_announcements";
    public static final String APPLY_LEAVE_API = "index.php/api/applyLeave";
    public static final String LOGOUT_API = "index.php/api/logout";                                //new api 26-07-2021

    public static final String GET_MY_LEAVES_API = BASE_URL + "getMyLeaves";
    public static final String GET_PAY_SLIPS_API = BASE_URL + "getPaySlips";

    public static final String GET_BLOGS = "index.php/api/getBlogs";
    public static final String GET_APPS = "index.php/api/getOrgapps";
    public static final String GET_MSGS = "index.php/api/getMessages";
    public static final String GET_HR_EMPLOYEES = "index.php/api/getHrEmployees";
    public static final String GET_EMP_POINTS = "index.php/api/getEmployeePoints";
    public static final String GET_JD_LIST = "index.php/api/getJobDescripation";

    public static final String GET_DOCS_LIST = "index.php/api/getEmployeeDocs";
    public static final String GET_ASSETS_LIST = "index.php/api/GetAssetsByEmp";
    public static final String GET_LEAVEBANK_LIST = "index.php/api/getEmployeeLeaveBank";
    public static final String GET_PAYSLIPS_LIST = "index.php/api/getEmployeePayslip";
    public static final String GET_SHIFTS_LIST = "index.php/api/getEmpShiftSchedule";
    public static final String GET_CATEGORY_LIST = "index.php/api/getProductCategory";
    public static final String GET_PAYSLIPS_PDF = "index.php/api/generatePayslipPdf";
    public static final String GET_ORDER_LIST = "index.php/api/getOrder";
    public static final String GET_ORDER_DETAILS = "index.php/api/getOrderDetails";
    public static final String GET_COURSES_LIST = "index.php/api/getCourses";
    public static final String GET_COURSE_DETAILS = "index.php/api/getCoursesDetails";

    public static final String GET_PRODUCTS_BY_CATEGORY = "index.php/api/getProduct";
    public static final String GET_COMPLAINTS = "index.php/api/getComplaintsByEmp";
    public static final String ADD_COMPLAINT = "index.php/api/addComplaint";
    public static final String SEND_MESSAGE = "index.php/api/postMessage";
    public static final String PLACEORDER_API =  "index.php/api/postOrder";

    public static final String GET_PROFILE = "index.php/api/getEmpprofile";

    public static final String GET_TOTAL_WORK = "index.php/api/getEmpTotalWork";
    public static final String BANNER_API = "index.php/api/get_product_banner";
    public static final String CATEGORY_API = "index.php/api/getProducttoplist";
    public static final String PRODUCTS_API = "index.php/api/getProductCategory";

    //by mayur
    public static final String LOGIN_API_SCAN = BASE_URL + "super_admin/index.php/api/login_with_qr_code";



    public static final String PREFS_NAME = "MyPrefsFile";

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
