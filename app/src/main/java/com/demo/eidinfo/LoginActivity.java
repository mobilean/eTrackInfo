package com.demo.eidinfo;

import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Toast;

import androidx.annotation.RequiresApi;
import androidx.appcompat.app.AppCompatActivity;

import com.demo.eidinfo.Admin.AdminMainActivity;
import com.demo.eidinfo.api.ApiClient;
import com.demo.eidinfo.api.ApiInterface;
import com.demo.eidinfo.model.AnotherLogin;
import com.demo.eidinfo.model.EmpData;
import com.demo.eidinfo.model.LoginNew;
import com.demo.eidinfo.model.LoginWithCode;
import com.demo.eidinfo.model.LoginWithCodeData;

import retrofit2.Call;
import retrofit2.Callback;

public class LoginActivity extends AppCompatActivity {

    EditText edt_username, edt_password;
    LinearLayout sign_in_button;
    String loginURL, device_token, android_id;
    ApiInterface apiInterface;

    @RequiresApi(api = Build.VERSION_CODES.M)
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        /*device_Id = Settings.Secure.getString(getContentResolver(), Settings.Secure.ANDROID_ID);*/
        apiInterface = ApiClient.getClient().create(ApiInterface.class);
        //device_token = MyFirebaseMessagingService.getToken();
        System.out.println("Token = " + device_token);
        //store data
        edt_username = findViewById(R.id.et_username);
        edt_password = findViewById(R.id.et_password);

        sign_in_button = findViewById(R.id.laysignin);
        android_id = Settings.Secure.getString(getContentResolver(), Settings.Secure.ANDROID_ID);
        Log.e("device id ", "id    " + android_id);
        sign_in_button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                /*edt_username.setText("admin");
                edt_password.setText("sys@dmin");*/

                //edt_username.setText("surya.durgawale");
                //edt_password.setText("surya@123");

                if (edt_username.getText().toString().isEmpty()) {
                    edt_username.setError("Please enter the user");
                    edt_username.requestFocus();
                } else if (edt_password.getText().toString().isEmpty()) {
                    edt_password.setError("Please enter password");
                    edt_password.requestFocus();
                } else {
                    checkLoginSuccess(edt_username.getText().toString(), edt_password.getText().toString());
                }
            }
        });

    }

    public String checkString(String str) {
        if (str != null) {
            return str;
        } else {
            return "";
        }
    }

    private void checkLoginSuccess(String username, String password) {
        Call<LoginNew> call = apiInterface.newLogin(username, password);
        call.enqueue(new Callback<LoginNew>() {
            @Override
            public void onResponse(Call<LoginNew> call, retrofit2.Response<LoginNew> response) {

                if (response.body().getStatus()) {

                    EmpData empData = response.body().getEmpData();
                    Log.e("Dayayaya ", "Finalll   " + empData);


                    if(empData.getUserRole().equals("Admin")) {
                        SharedPreferences sharedPreferences = getSharedPreferences(AppURLs.PREFS_NAME, 0); // 0 - for private mode
                        SharedPreferences.Editor editor = sharedPreferences.edit();
                        editor.putBoolean("hasLoggedIn", true);
                        editor.putString("user_id", empData.getEmployeeId());
                        editor.putString("first_name", empData.getDisplayName());
                        editor.putString("middle_name", empData.getDisplayName());
                        editor.putString("last_name", empData.getDisplayName());
                        editor.putString("employee_id", empData.getEmployeeId());
                        editor.putString("userName", empData.getUsername());
                        editor.putString("password", password);
                        editor.putString("UserRole", empData.getUserRole());
                        editor.putString("mobileNo", empData.getPhoneNumber());
                        editor.putString("emailID", empData.getEmail());
                        editor.putString("roll", "");
                        editor.putString("status", empData.getActive());
                        //editor.putString("flag", flag);
                        //editor.putString("solitude", solitude);
                        editor.putString("companyId", empData.getCompanyId());
                        editor.putString("tenantId", empData.getTenantId());
                        editor.apply();
                        Log.e("Login","Admin");
                        Intent intent = new Intent(LoginActivity.this, AdminMainActivity.class);
                        intent.putExtra("user_id", empData.getEmployeeId());
                        startActivity(intent);
                        finish();
                    }else {
                        if (empData.getDeviceId().length() < 1) { // fresh login
                            SharedPreferences sharedPreferences = getSharedPreferences(AppURLs.PREFS_NAME, 0); // 0 - for private mode
                            SharedPreferences.Editor editor = sharedPreferences.edit();
                            editor.putBoolean("hasLoggedIn", true);
                            editor.putString("user_id", empData.getEmployeeId());
                            editor.putString("first_name", empData.getDisplayName());
                            editor.putString("middle_name", empData.getDisplayName());
                            editor.putString("last_name", empData.getDisplayName());
                            editor.putString("employee_id", empData.getEmployeeId());
                            editor.putString("userName", empData.getUsername());
                            editor.putString("password", password);
                            editor.putString("UserRole", empData.getUserRole());
                            editor.putString("mobileNo", empData.getPhoneNumber());
                            editor.putString("emailID", empData.getEmail());
                            editor.putString("roll", "");
                            editor.putString("status", empData.getActive());
                            //editor.putString("flag", flag);
                            //editor.putString("solitude", solitude);
                            editor.putString("companyId", empData.getCompanyId());
                            editor.putString("tenantId", empData.getTenantId());
                            editor.apply();

                            callAnotherLogin(empData.getUsername(), empData.getEmployeeId());

                            SharedPreferences pref1 = LoginActivity.this.getPreferences(Context.MODE_PRIVATE);
                            SharedPreferences.Editor edt = pref1.edit();
                            edt.putBoolean("firstLogin", true);
                            edt.apply();

                            if (empData.getUserRole().equals("Admin")) {
                                Intent intent = new Intent(LoginActivity.this, AdminMainActivity.class);
                                intent.putExtra("user_id", empData.getEmployeeId());
                                startActivity(intent);
                                finish();
                            } else {
                                Intent intent = new Intent(LoginActivity.this, MainViewPagerActivity.class);
                                intent.putExtra("user_id", empData.getEmployeeId());
                                startActivity(intent);
                                finish();
                            }

                        } else {// non fresh

                            if (empData.getIsCodeRequested()) {     //if true then enter code
                                LayoutInflater layoutInflater = LayoutInflater.from(LoginActivity.this);
                                View promptView = layoutInflater.inflate(R.layout.layout_enter_code_dailog, null);

                                final AlertDialog alertD = new AlertDialog.Builder(LoginActivity.this).create();

                                Button btnAdd1 = (Button) promptView.findViewById(R.id.btn_requestcode);
                                EditText edt_code = (EditText) promptView.findViewById(R.id.edt_code);

                                btnAdd1.setOnClickListener(new View.OnClickListener() {
                                    public void onClick(View v) {
                                        if (edt_code.getText().length() > 1) {
                                            Call<LoginWithCode> call = apiInterface.enterCode(empData.getUsername(), password, edt_code.getText().toString());
                                            call.enqueue(new Callback<LoginWithCode>() {
                                                @Override
                                                public void onResponse(Call<LoginWithCode> call, retrofit2.Response<LoginWithCode> response) {
                                                    Log.e("Respinse lh ", "ds " + response.body());
                                                    LoginWithCodeData empData = response.body().getEmpData();
                                                    Log.e("Respinse lh ", "ds " + empData);
                                                    if (response.body().getStatus()) {
                                                        Toast.makeText(LoginActivity.this, "Login Successful..!!", Toast.LENGTH_SHORT).show();

                                                        SharedPreferences sharedPreferences = getSharedPreferences(AppURLs.PREFS_NAME, 0); // 0 - for private mode
                                                        SharedPreferences.Editor editor = sharedPreferences.edit();
                                                        editor.putBoolean("hasLoggedIn", true);
                                                        editor.putString("user_id", empData.getEmployeeId());
                                                        editor.putString("first_name", empData.getDisplayName());
                                                        editor.putString("middle_name", empData.getDisplayName());
                                                        editor.putString("last_name", empData.getDisplayName());
                                                        editor.putString("employee_id", empData.getEmployeeId());
                                                        editor.putString("userName", empData.getUsername());
                                                        editor.putString("password", password);
                                                        editor.putString("UserRole", empData.getUserRole());
                                                        editor.putString("mobileNo", empData.getPhoneNumber());
                                                        editor.putString("emailID", empData.getEmail());
                                                        editor.putString("roll", "");
                                                        editor.putString("status", empData.getActive());
                                                        editor.putString("companyId", empData.getCompanyId());
                                                        editor.putString("tenantId", empData.getTenantId());
                                                        editor.apply();


                                                        if (empData.getUserRole().equals("Admin")) {
                                                            Intent intent = new Intent(LoginActivity.this, AdminMainActivity.class);
                                                            intent.putExtra("user_id", empData.getEmployeeId());
                                                            startActivity(intent);
                                                            finish();
                                                        } else {
                                                            Intent intent = new Intent(LoginActivity.this, MainViewPagerActivity.class);
                                                            intent.putExtra("user_id", empData.getEmployeeId());
                                                            startActivity(intent);
                                                            finish();
                                                        }
                                                        alertD.dismiss();
                                                    } else {
                                                        Toast.makeText(LoginActivity.this, "Something went wrong please try latter..!!!", Toast.LENGTH_SHORT).show();
                                                    }
                                                }

                                                @Override
                                                public void onFailure(Call<LoginWithCode> call, Throwable t) {
                                                    Log.i("FeedError", "Error: " + t.toString());
                                                }
                                            });
                                        } else {
                                            Toast.makeText(LoginActivity.this, "Please enter code first.", Toast.LENGTH_SHORT).show();
                                        }
                                    }
                                });
                                alertD.setView(promptView);
                                alertD.show();

                            } else {// false then request code or login as it is
                                if (android_id.equals(empData.getDeviceId())) {  // if same device then normal login
                                    SharedPreferences sharedPreferences = getSharedPreferences(AppURLs.PREFS_NAME, 0); // 0 - for private mode
                                    SharedPreferences.Editor editor = sharedPreferences.edit();
                                    editor.putBoolean("hasLoggedIn", true);
                                    editor.putString("user_id", empData.getEmployeeId());
                                    editor.putString("first_name", empData.getDisplayName());
                                    editor.putString("middle_name", empData.getDisplayName());
                                    editor.putString("last_name", empData.getDisplayName());
                                    editor.putString("employee_id", empData.getEmployeeId());
                                    editor.putString("userName", empData.getUsername());
                                    editor.putString("password", password);
                                    editor.putString("UserRole", empData.getUserRole());
                                    editor.putString("mobileNo", empData.getPhoneNumber());
                                    editor.putString("emailID", empData.getEmail());
                                    editor.putString("roll", "");
                                    editor.putString("status", empData.getActive());
                                    //editor.putString("flag", flag);
                                    //editor.putString("solitude", solitude);
                                    editor.putString("companyId", empData.getCompanyId());
                                    editor.putString("tenantId", empData.getTenantId());
                                    editor.apply();

                                    callAnotherLogin(empData.getUsername(), empData.getEmployeeId());

                                    SharedPreferences pref1 = LoginActivity.this.getPreferences(Context.MODE_PRIVATE);
                                    SharedPreferences.Editor edt = pref1.edit();
                                    edt.putBoolean("firstLogin", true);
                                    edt.apply();

                                    if (empData.getUserRole().equals("Admin")) {
                                        Intent intent = new Intent(LoginActivity.this, AdminMainActivity.class);
                                        intent.putExtra("user_id", empData.getEmployeeId());
                                        startActivity(intent);
                                        finish();
                                    } else {
                                        Intent intent = new Intent(LoginActivity.this, MainViewPagerActivity.class);
                                        intent.putExtra("user_id", empData.getEmployeeId());
                                        startActivity(intent);
                                        finish();
                                    }
                                } else { // device id different then enter code
                                    LayoutInflater layoutInflater = LayoutInflater.from(LoginActivity.this);
                                    View promptView = layoutInflater.inflate(R.layout.layout_request_code_dialog, null);

                                    final AlertDialog alertD = new AlertDialog.Builder(LoginActivity.this).create();

                                    Button btnAdd1 = (Button) promptView.findViewById(R.id.btn_requestcode);

                                    btnAdd1.setOnClickListener(new View.OnClickListener() {
                                        public void onClick(View v) {

                                            Call<LoginNew> call = apiInterface.requestLoginCode(empData.getUsername(), empData.getEmployeeId());
                                            call.enqueue(new Callback<LoginNew>() {
                                                @Override
                                                public void onResponse(Call<LoginNew> call, retrofit2.Response<LoginNew> response) {

                                                    if (response.body().getStatus()) {
                                                        Toast.makeText(LoginActivity.this, "Code sent to your email id.", Toast.LENGTH_SHORT).show();
                                                        alertD.dismiss();
                                                    } else {
                                                        Toast.makeText(LoginActivity.this, "Something went wrong please try latter..!!!", Toast.LENGTH_SHORT).show();
                                                    }
                                                }

                                                @Override
                                                public void onFailure(Call<LoginNew> call, Throwable t) {
                                                    Log.i("FeedError", "Error: " + t.toString());
                                                }
                                            });
                                        }
                                    });
                                    alertD.setView(promptView);
                                    alertD.show();
                                }
                            }

                        }
                    }
                }else{
                    Toast.makeText(LoginActivity.this, "Please enter correct credentials.", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<LoginNew> call, Throwable t) {
                Log.i("FeedError", "Error: " + t.toString());
            }
        });
    }














        /*loginURL = AppURLs.LOGIN_API + "?UserName=" + username + "&Password=" + password;

        System.out.println("Login URL: " + loginURL);
        RequestQueue MyRequestQueue = Volley.newRequestQueue(LoginActivity.this);
        StringRequest stringRequest = new StringRequest(Request.Method.GET, loginURL,
                new Response.Listener<String>() {
                    @Override
                    public void onResponse(String response) {
                        System.out.println("Login Response: " + response);

                        try {
                            JSONObject jsonObject = new JSONObject(response);
                            //String registrationId = checkString(jsonObject.getString("EmployeeId"));
                            String firstName = checkString(jsonObject.getString("DisplayName"));
                            String middleName = checkString(jsonObject.getString("DisplayName"));
                            String lastName = checkString(jsonObject.getString("DisplayName"));
                            String employeeId = checkString(jsonObject.getString("EmployeeId"));
                            String userName = checkString(jsonObject.getString("Username"));
                            String password = checkString(jsonObject.getString("Password"));
                            String userType = checkString(jsonObject.getString("UserRole"));
                          *//*  String reenterPassword = checkString(jsonObject.getString("ReenterPassword"));
                            String securityQuestion = checkString(jsonObject.getString("SecurityQuestion"));
                            String securityAnswer = checkString(jsonObject.getString("SecurityAnswer"));*//*
                            String mobileNo = checkString(jsonObject.getString("PhoneNumber"));
                            String emailID = checkString(jsonObject.getString("Email"));
                            String roll = checkString(jsonObject.getString("UserRole"));
                            String status = checkString(jsonObject.getString("Active"));
                            // String flag = checkString(jsonObject.getString("Flag"));
                            String companyId = checkString(jsonObject.getString("CompanyId"));
                            String tenantId = checkString(jsonObject.getString("TenantId"));
                            //boolean flag = jsonObject.getBoolean("Flag");
                            //String solitude = checkString(jsonObject.getString("Solitude"));

                            SharedPreferences sharedPreferences = getSharedPreferences(AppURLs.PREFS_NAME, 0); // 0 - for private mode
                            SharedPreferences.Editor editor = sharedPreferences.edit();
                            editor.putBoolean("hasLoggedIn", true);
                            editor.putString("user_id", employeeId);
                            editor.putString("first_name", firstName);
                            editor.putString("middle_name", middleName);
                            editor.putString("last_name", lastName);
                            editor.putString("employee_id", employeeId);
                            editor.putString("userName", userName);
                            editor.putString("password", password);
                            editor.putString("userType", userType);
                            editor.putString("mobileNo", mobileNo);
                            editor.putString("emailID", emailID);
                            editor.putString("roll", roll);
                            editor.putString("status", status);
                            //editor.putString("flag", flag);
                            //editor.putString("solitude", solitude);
                            editor.putString("companyId", companyId);
                            editor.putString("tenantId", tenantId);
                            editor.apply();

                            callAnotherLogin(userName, employeeId);

                            SharedPreferences pref1 = LoginActivity.this.getPreferences(Context.MODE_PRIVATE);
                            SharedPreferences.Editor edt = pref1.edit();
                            edt.putBoolean("firstLogin", true);
                            edt.apply();

                            Intent intent = new Intent(LoginActivity.this, MainViewPagerActivity.class);
                            intent.putExtra("user_id", employeeId);
                            startActivity(intent);
                            finish();

                        } catch (JSONException e) {
                            e.printStackTrace();
                        }
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                    }
                }) {
            @Override
            protected Map<String, String> getParams() {
                Map<String, String> params = new HashMap<String, String>();
                //params.put("user_id", "1");
                //System.out.println("GetLeaveType Params = " + params.toString());
                return params;
            }

            @Override
            public Map<String, String> getHeaders() throws AuthFailureError {
                Map<String, String> params = new HashMap<String, String>();
                //params.put("token", TOKEN);
                //params.put(AppConstants.CONTENT_TYPE, AppConstants.APPLICATION_WWW);
                return params;
            }
        };
        MyRequestQueue.add(stringRequest);
        stringRequest.setRetryPolicy(new RetryPolicy() {
            @Override
            public int getCurrentTimeout() {
                return 30000;
            }

            @Override
            public int getCurrentRetryCount() {
                return 30000;
            }

            @Override
            public void retry(VolleyError error) throws VolleyError {

            }
        });*/

    //}

    private void callAnotherLogin(String userName, String empid) {

        Log.e("Username ", "fdsyf " + userName);
        Log.e("empid ", "fdsyf " + empid);
        Log.e("fcmKey ", "fdsyf " + device_token);
        Log.e("android ", "fdsyf " + android_id);

        Call<AnotherLogin> call = apiInterface.loginActivity(userName, empid, android_id, device_token);
        call.enqueue(new Callback<AnotherLogin>() {
            @Override
            public void onResponse(Call<AnotherLogin> call, retrofit2.Response<AnotherLogin> response) {


            }

            @Override
            public void onFailure(Call<AnotherLogin> call, Throwable t) {
                Log.i("FeedError", "Error: " + t.toString());
            }

        });

    }

}
