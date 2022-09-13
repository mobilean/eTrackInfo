package com.demo.eidinfo;

import static com.demo.eidinfo.AppURLs.PREFS_NAME;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;

import androidx.appcompat.app.AppCompatActivity;

import com.demo.eidinfo.Admin.AdminMainActivity;


public class SplashActivity extends AppCompatActivity implements Runnable {

    Thread mThread;
    String valueIntent = null;
    String user_id, is_workzonepro;
    //ImageView imageView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        //imageView = findViewById(R.id.imageView);
        SharedPreferences sharedPreferences = getSharedPreferences(PREFS_NAME, 0); // 0 - for private mode
        user_id = sharedPreferences.getString("user_id", "");

        // Handle possible data accompanying notification message.
        // [START handle_data_extras]
        if (getIntent().getExtras() != null) {
            for (String key : getIntent().getExtras().keySet()) {
                if (!TextUtils.isEmpty(key) && key.equals("body")){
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

    @Override
    public void run() {
        try {
            Thread.sleep(2000);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            SharedPreferences sharedPreferences = getSharedPreferences(PREFS_NAME, 0);
            boolean hasLoggedIn = sharedPreferences.getBoolean("hasLoggedIn", false);
            String UserRole = sharedPreferences.getString("UserRole", "");

            if (hasLoggedIn) {
                if(UserRole.equals("Admin")) {
                    Intent intent = new Intent(SplashActivity.this, AdminMainActivity.class);
                    if (!TextUtils.isEmpty(valueIntent)) {
                        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                        intent.putExtra("notificationBodyString", valueIntent);
                    }
                    startActivity(intent);
                    finish();
                }else{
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


        }
    }
}
