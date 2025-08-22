package com.demo.eidinfo;

import static com.demo.eidinfo.AppURLs.PREFS_NAME;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.annotation.RequiresApi;
import androidx.appcompat.app.AppCompatActivity;

import com.demo.eidinfo.Admin.AdminMainActivity;
import com.demo.eidinfo.api.ApiClient;
import com.demo.eidinfo.api.ApiInterface;
import com.demo.eidinfo.model.EmpData;
import com.demo.eidinfo.model.LoginNew;
import com.demo.eidinfo.model.mobileAppURLList;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;

public class LoginActivity extends AppCompatActivity {

    EditText edt_username, edt_password;
    LinearLayout sign_in_button;
    String loginURL, device_token, android_id;
    ApiInterface apiInterface;
    Spinner spn_companyList;
    List<mobileAppURLList> mobileAppURLLists;

    SharedPreferences sharedPreferences;

    @SuppressLint("HardwareIds")
    @RequiresApi(api = Build.VERSION_CODES.M)
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);
        sharedPreferences = getSharedPreferences(PREFS_NAME, 0); // 0 - for private mode
        /*device_Id = Settings.Secure.getString(getContentResolver(), Settings.Secure.ANDROID_ID);*/


        MyApplicationClass myApplicationClass = (MyApplicationClass) getApplicationContext();
        //device_token = MyFirebaseMessagingService.getToken();
        System.out.println("Token = " + device_token);
        //store data
        edt_username = findViewById(R.id.et_username);
        edt_password = findViewById(R.id.et_password);
        spn_companyList = findViewById(R.id.spn_companyList);
        sign_in_button = findViewById(R.id.laysignin);
        android_id = Settings.Secure.getString(getContentResolver(), Settings.Secure.ANDROID_ID);
        System.out.println("device id id    " + android_id);

        mobileAppURLLists = myApplicationClass.getGlobalList();
        List<String> companyList = new ArrayList<>();
        List<String> companyUrl = new ArrayList<>();
        for (int i = 0; i < mobileAppURLLists.size(); i++) {
            companyList.add(i, mobileAppURLLists.get(i).getCompanyName());
            companyUrl.add(i, mobileAppURLLists.get(i).getCompanyURL());
        }

        ArrayAdapter<String> dataAdapter = new ArrayAdapter<String>(this, android.R.layout.simple_spinner_item, companyList);
        dataAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spn_companyList.setAdapter(dataAdapter);

        SharedPreferences pref = this.getPreferences(Context.MODE_PRIVATE);
        SharedPreferences.Editor edt = pref.edit();

        spn_companyList.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {
                Log.e("URL slected ", "" + companyUrl.get(i));
                myApplicationClass.setBaseUrl(companyUrl.get(i));
                SharedPreferences sharedPreferences = getSharedPreferences(AppURLs.PREFS_NAME, 0); // 0 - for private mode
                SharedPreferences.Editor editor = sharedPreferences.edit();
                editor.putString("base_url", "" + companyUrl.get(i));
                editor.apply();

            }

            @Override
            public void onNothingSelected(AdapterView<?> adapterView) {

            }
        });

        sign_in_button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                /*edt_username.setText("admin");
                edt_password.setText("sys@dmin");*/
                Log.e("URL slectedsdasdasd ", "sdasd" + myApplicationClass.getBaseUrl());
                //edt_username.setText("surya.durgawale");
                //edt_password.setText("surya@123");
                apiInterface = ApiClient.getClient(myApplicationClass.getBaseUrl()).create(ApiInterface.class);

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
        if (InternetConnection.checkConnection(this)) {
            Call<LoginNew> call = apiInterface.newLogin(username, password);
            call.enqueue(new Callback<LoginNew>() {
                @Override
                public void onResponse(Call<LoginNew> call, retrofit2.Response<LoginNew> response) {

                    if (response.body().getStatus()) {

                        EmpData empData = response.body().getEmpData();
                        Log.e("Dayayaya ", "Finalll   " + empData);


                        if (empData.getUserRole().equals("Admin")) {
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
                            Log.e("Login", "Admin");
                            Intent intent = new Intent(LoginActivity.this, AdminMainActivity.class);
                            intent.putExtra("user_id", empData.getEmployeeId());
                            startActivity(intent);
                            finish();
                        } else {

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
                        }
                    } else {
                        Toast.makeText(LoginActivity.this, "Please enter correct credentials.", Toast.LENGTH_SHORT).show();
                    }
                }

                @Override
                public void onFailure(Call<LoginNew> call, Throwable t) {
                    Log.i("FeedError", "Error: " + t.toString());
                }
            });

        } else {
            InternetConnectionDialog.showNoInternetDialog(this);
        }
    }
}
