package com.demo.eidinfo;

import static com.demo.eidinfo.AppURLs.PREFS_NAME;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.demo.eidinfo.Admin.AdminMainActivity;
import com.demo.eidinfo.api.ApiInterface;
import com.demo.eidinfo.model.MobileURLResponse;
import com.demo.eidinfo.model.mobileAppURLList;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

import okhttp3.OkHttpClient;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;


public class SplashActivity extends AppCompatActivity implements Runnable {

    Thread mThread;
    String valueIntent = null;
    String user_id, is_workzonepro;
    //ImageView imageView;
    ApiInterface apiInterface;
    private static final String BASE_URL = "http://208.109.231.145:7272/";
    private static Retrofit retrofit = null;

    private List<mobileAppURLList> mobileAppURLLists;
    MyApplicationClass myApplicationClass;
    public static final String rooturl = "http://208.109.231.145:7272/";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);
        //  apiInterface = ApiClient.getClient().create(ApiInterface.class);

        apiInterface = getRetrofitInstance().create(ApiInterface.class);
        //imageView = findViewById(R.id.imageView);
        SharedPreferences sharedPreferences = getSharedPreferences(PREFS_NAME, 0); // 0 - for private mode
        user_id = sharedPreferences.getString("user_id", "");

        myApplicationClass = (MyApplicationClass) getApplicationContext();
      //  boolean isPermissionGranted = sharedPreferences.getBoolean("isPermissionGranted", false);

        // Handle possible data accompanying notification message.
        // [START handle_data_extras]
        if (getIntent().getExtras() != null) {
            for (String key : getIntent().getExtras().keySet()) {
                if (!TextUtils.isEmpty(key) && key.equals("body")) {
                    valueIntent = getIntent().getExtras().get(key).toString();
                    Log.v("Splash", "Key: " + key + " Value: " + valueIntent);
                }
            }
        }
        // [END handle_data_extras]


        /*if (is_workzonepro.equals("1")) {
            imageView.setImageDrawable(getResources().getDrawable(R.drawable.text1));
        } else {
            imageView.setImageDrawable(getResources().getDrawable(R.drawable.text));
        }*/

        if (InternetConnection.checkConnection(this)) {
            getUrlData();
        } else {
            // ❌ No internet -> Show popup
            InternetConnectionDialog.showNoInternetDialog(this);
        }



        String device_token = MyFirebaseMessagingService.getToken(SplashActivity.this);
        System.out.println("Token = " + device_token);

        //store data
        SharedPreferences pref = this.getPreferences(Context.MODE_PRIVATE);
        SharedPreferences.Editor edt = pref.edit();
        edt.putString("device_token", device_token);
        edt.apply();

        mThread = new Thread(this);
        mThread.start();
    }

    private void getUrlData() {
        mobileAppURLLists = new ArrayList<>();
        mobileAppURLLists.clear();
        Call<MobileURLResponse> call = apiInterface.getAllUrls();
        call.enqueue(new Callback<MobileURLResponse>() {
            @Override
            public void onResponse(Call<MobileURLResponse> call, retrofit2.Response<MobileURLResponse> response) {
                try {
                    assert response.body() != null;
                    mobileAppURLLists = response.body().getMobileAppURLList();
                    Log.e("REsponse ", "leavese " + mobileAppURLLists.get(0).getCompanyName());

                    for (int i = 0; i < mobileAppURLLists.size(); i++) {
                        myApplicationClass.addItemToGlobalList(mobileAppURLLists.get(i));
                    }
                    //Log.e("REsponse ", "URL " + mobileAppURLLists.get(0).getCompanyName());
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }

            @Override
            public void onFailure(Call<MobileURLResponse> call, Throwable t) {
                Log.i("FeedError", "Error: " + t.toString());
            }

        });


    }

    @Override
    public void run() {
        try {
            Thread.sleep(3000);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            SharedPreferences sharedPreferences = getSharedPreferences(PREFS_NAME, 0);
            boolean hasLoggedIn = sharedPreferences.getBoolean("hasLoggedIn", false);

            String UserRole = sharedPreferences.getString("UserRole", "");


            if (InternetConnection.checkConnection(this)) {
                if (hasLoggedIn) {
                    if (UserRole.equals("Admin")) {
                        Intent intent = new Intent(SplashActivity.this, AdminMainActivity.class);
                        if (!TextUtils.isEmpty(valueIntent)) {
                            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                            intent.putExtra("notificationBodyString", valueIntent);
                        }
                        startActivity(intent);
                        finish();
                    } else {
                        Intent intent = new Intent(SplashActivity.this, MainViewPagerActivity.class);
                        if (!TextUtils.isEmpty(valueIntent)) {
                            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                            intent.putExtra("notificationBodyString", valueIntent);
                        }
                        startActivity(intent);
                        finish();
                    }
                } else {
                    startActivity(new Intent(SplashActivity.this, LoginActivity.class));
                    finish();
                }
            }else{
                runOnUiThread(() -> {
                    InternetConnectionDialog.showNoInternetDialog(SplashActivity.this);
                });

            }


        }
    }

    private static Retrofit getRetrofitInstance() {
        OkHttpClient.Builder client = new OkHttpClient.Builder();
        client.connectTimeout(30, TimeUnit.SECONDS);
        client.readTimeout(30, TimeUnit.SECONDS);
        client.writeTimeout(30, TimeUnit.SECONDS);

        Gson gson = new GsonBuilder()
                .setLenient()
                .create();
        retrofit = new Retrofit.Builder()
                .baseUrl(BASE_URL)
                .addConverterFactory(GsonConverterFactory.create(gson))
                //.client(client)
                .client(client.build())
                .build();

        return retrofit;
    }

    public void showProminentDisclosureDialog(Context context){
        AlertDialog.Builder builder = new AlertDialog.Builder(SplashActivity.this);
        builder.setMessage("Location permission and camera permission are needed while checkin to store location and capture selfie. Please allow permissions..!!");

        builder.setTitle("Permission Alert !");

        builder.setCancelable(false);


        builder.setPositiveButton("", (DialogInterface.OnClickListener) (dialog, which) -> {

            finish();
        });

        AlertDialog alertDialog = builder.create();

        alertDialog.show();
    }
}
