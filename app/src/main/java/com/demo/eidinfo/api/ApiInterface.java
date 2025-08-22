package com.demo.eidinfo.api;

import com.demo.eidinfo.Admin.Model.AdminDashboard;
import com.demo.eidinfo.Admin.Model.Company;
import com.demo.eidinfo.model.AnotherLogin;
import com.demo.eidinfo.model.AttendaceData;
import com.demo.eidinfo.model.BasicAttendanceViewlistResponse;
import com.demo.eidinfo.model.CheckInResponse;
import com.demo.eidinfo.model.Dashboard;
import com.demo.eidinfo.model.DeviceLog;
import com.demo.eidinfo.model.DeviceMain;
import com.demo.eidinfo.model.DoorStatus;
import com.demo.eidinfo.model.Holiday;
import com.demo.eidinfo.model.LeaveHistory;
import com.demo.eidinfo.model.LeaveResponse;
import com.demo.eidinfo.model.LeaveSummarymain;
import com.demo.eidinfo.model.LeaveTypeMain;
import com.demo.eidinfo.model.LoginNew;
import com.demo.eidinfo.model.LoginWithCode;
import com.demo.eidinfo.model.MobileURLResponse;
import com.demo.eidinfo.model.OdStatus;
import com.demo.eidinfo.model.Password;
import com.demo.eidinfo.model.PasswordUpdateResponse;

import java.util.Map;

import retrofit2.Call;
import retrofit2.http.Field;
import retrofit2.http.FieldMap;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;
import retrofit2.http.QueryMap;

public interface ApiInterface {



   @FormUrlEncoded
   @POST("api/Attendanceservice/Post")  // Example endpoint
   Call<CheckInResponse> checkIn(@FieldMap Map<String, String> params);

   @GET("api/MobileAppURL/GetMobileAppURLList")
   Call<MobileURLResponse> getAllUrls();


  @GET("api/Leaves/GetLeaveTypes")
  Call<LeaveTypeMain> getLeaveType(@Query("companyId") String companyId, @Query("tenantId") String tenantId);

   // @GET("api/LoginServiceNew/LoginSuccess")
   // Call<AnotherLogin> loginActivity(@Query("userName") String userName, @Query("empId") String empId, @Query("deviceId") String deviceId, @Query("fcmKey") String fcmKey);
    //
    @GET("api/LoginServiceNew/LoginSuccess")
    Call<AnotherLogin> loginActivity(@QueryMap Map<String, String> params);


    @FormUrlEncoded
    @POST("api/Leaves/Post")
    Call<LeaveResponse> postLeave(@FieldMap Map<String, String> params);
   /* Call<LeaveResponse> postLeave(@Field("LeaveApplicationId") String LeaveApplicationId, @Field("EmpId") String EmpId, @Field("LeaveTypeId") String LeaveTypeId,
                                  @Field("LeaveDate") String LeaveDate, @Field("ApplicationDate") String ApplicationDate, @Field("Duration") String Duration,
                                  @Field("LeaveReason") String LeaveReason, @Field("IsLossofPay") String IsLossofPay, @Field("CompanyId") String CompanyId,
                                  @Field("TenantId") String TenantId,@Field("IsHalfDay") String IsHalfDay,@Field("StartHalf") String StartHalf,@Field("EndHalf") String EndHalf);*/


    @GET("api/AttendanceService/GetAttendance")
    Call<AttendaceData> getAttendance(@Query("fromDate") String fromDate, @Query("toDate") String toDate, @Query("EmpId") String EmpId);

    @FormUrlEncoded
    @POST("api/OD/AddODEntry")
    Call<LeaveResponse> postAddOnEntry(@Field("EmployeeId") String EmployeeId, @Field("TravelPlace") String TravelPlace, @Field("FromDate") String FromDate,@Field("ToDate") String ToDate,
                                       @Field("TravelReason") String TravelReason, @Field("Description") String Description, @Field("FromTime") String FromTime,
                                       @Field("ToTime") String ToTime, @Field("OddId") String OddId);

    @GET("api/Dashboard/Dashboard")
    Call<Dashboard> getDashboard(@Query("empId") String empId);

    @GET("api/Leaves/GetLeaveSummary")
    Call<LeaveSummarymain> getLeaveSummary(@Query("empId") String empId);

    @GET("api/Reports/GetHolidays")
    Call<Holiday> getHolidays(@Query("empId") String empId);

    @GET("api/Reports/GetBasicAttendance")
    Call<BasicAttendanceViewlistResponse> getBasicAttendance(@Query("fromDate") String fromDate, @Query("toDate") String toDate, @Query("EmpId") String EmpId);

    @GET("api/Reports/GetDeviceLog")
    Call<DeviceLog> getDeviceLog(@Query("fromDate") String fromDate, @Query("toDate") String toDate, @Query("empId") String EmpId);

    @GET("api/Reports/GetEmployeeLeaves")
    Call<LeaveHistory> getLeaveHistory(@Query("fromDate") String fromDate, @Query("toDate") String toDate, @Query("empId") String EmpId);

    @GET("api/Reports/GetEmployeeODStatus")
    Call<OdStatus> getOdStatus(@Query("fromDate") String fromDate, @Query("toDate") String toDate, @Query("empId") String EmpId);

    @GET("api/DeviceManagement/GetDeviceList")
    Call<DeviceMain> getDeviceList(@Query("empId") String empId);

    @GET("api/DeviceManagement/OpenDoor")
    Call<DoorStatus> doOpenDoor(@Query("deviceId") String deviceId);

    @GET("api/DeviceManagement/CloseDoor")
    Call<DoorStatus> doCloseDoor(@Query("deviceId") String deviceId);

    //////=---------New Login ----///////

    @GET("api/LoginServiceNew/Login")
    Call<LoginNew> newLogin(@Query("userName") String userName, @Query("Password") String Password);

    @GET("api/LoginServiceNew/RequestLoginCode")
    Call<LoginNew> requestLoginCode(@Query("userName") String userName, @Query("empId") String empId);

    @GET("api/LoginServiceNew/LoginWithCode")
    Call<LoginWithCode> enterCode(@Query("userName") String userName, @Query("Password") String Password, @Query("Code") String Code);

    /////////////////////////admin

    @GET("api/Dashboard/GetCompanyList")
    Call<Company> getCompanyData(@Query("tenantId") String tenantId);

  /*   @GET("api/Dashboard/GetCompanyListByCompanyId")
    Call<Company> getCompanyData(@Query("companyId") String tenantId);*/

    @GET("api/Dashboard/AdminDashboard")
    Call<AdminDashboard> getAdminDashboard(@Query("companyId") String companyId, @Query("dateTime") String dateTime);

    @GET("api/Reports/GetAdminDeviceLog")
    Call<DeviceLog> getAdminDeviceLog(@Query("fromDate") String fromDate, @Query("toDate") String toDate, @Query("companyId") String companyId);


    /////////////////////////////Change password

  @GET("api/Dashboard/GetEmployeeOldPassword")
  Call<Password> getOldPassword(@Query("empId") String empId);
  @FormUrlEncoded
  @POST("api/Dashboard/NewPasswordPost")
  Call<PasswordUpdateResponse> postPassword(@FieldMap Map<String, String> params);
 /* Call<Password> postPassword(@Query("EmployeeId") String empId,@Query("OldPassword") String OldPassword,@Query("OldPasswordHash") String OldPasswordHash,@Query("EmpName") String EmpName, @Query("FName") String FName,
                                @Query("LName") String LName, @Query("NewPassword") String NewPassword, @Query("NewPasswordHash") String NewPasswordHash);*/


}
