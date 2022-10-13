package com.demo.eidinfo;

import static com.demo.eidinfo.AppURLs.PREFS_NAME;

import android.Manifest;
import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Handler;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.util.Base64;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;

import java.io.ByteArrayOutputStream;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;

public class ImagePreviewActivity extends AppCompatActivity {

    public static final int RequestPermissionCode = 1;
    public static final int RequestPermissionCode1 = 2;
    Button button;
    Button buttonSubmit;
    ImageView imageView;
    ImageView imageViewClose;
    ImageView imageViewCamera;
    Intent intent;
    Bitmap bitmap;
    TextView textViewCheck;
    String reqImageFrom = "1", start, From,REMARK;

    TimeZone tz;
    Calendar c;
    SharedPreferences sharedPreferences;
    String timezoneL, timezoneL1, TOKEN;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_image_preview);

        sharedPreferences = getSharedPreferences(PREFS_NAME, 0); // 0 - for private mode

        start = "start";
        Intent intentReceive = getIntent();
        if (intentReceive != null) {
            reqImageFrom = intentReceive.getStringExtra("reqImageFrom");
            From = intentReceive.getStringExtra("FROM");
            REMARK = intentReceive.getStringExtra("REMARK");
        }System.out.println("From msg in camera = " + From + REMARK);

        timezoneL = sharedPreferences.getString("timezone", "");
        timezoneL1 = sharedPreferences.getString("timezone1", "");
        TOKEN = sharedPreferences.getString("TOKEN", "");

        //tz = java.util.TimeZone.getTimeZone("GMT" + timezoneL);
        tz = java.util.TimeZone.getTimeZone(timezoneL1);
        c = java.util.Calendar.getInstance(tz);
        Date todaysdate = new Date();
        SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd hh:mm a");
        String date = format.format(todaysdate);

        //SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd hh:mm a");
        //df.setTimeZone(tz);

        //String formattedDate = df.format(c.getTime());


        /*Calendar c = Calendar.getInstance();
        System.out.println("Current time => " + c.getTime());*/

        // add back arrow to toolbar
        /*if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setDisplayShowHomeEnabled(true);
        }*/

        /*SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd hh:mm a");
        String formattedDate = df.format(c.getTime());*/

        textViewCheck = findViewById(R.id.textViewCheck);
        textViewCheck.setText("Current DateTime : " + date);

        button = findViewById(R.id.button);
        buttonSubmit = findViewById(R.id.buttonSubmit);
        buttonSubmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (bitmap != null) {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    bitmap.compress(Bitmap.CompressFormat.JPEG, 70, byteArrayOutputStream);
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    String encoded = Base64.encodeToString(byteArray, Base64.DEFAULT);

                    if (From.equals("SHIFT")) {
                        Intent intent = new Intent();
                        intent.putExtra("MESSAGE", encoded);
                        intent.putExtra("REMARK", REMARK);
                        //intent.putExtra("lat",latitude);
                        //intent.putExtra("long",longitude);
                        setResult(100, intent);
                        finish();
                    }else {
                        Intent intent = new Intent();
                        intent.putExtra("MESSAGE", encoded);
                        intent.putExtra("REMARK", REMARK);
                        setResult(200, intent);
                        finish();
                    }
                } else {
                    buttonSubmit.setVisibility(View.GONE);
                    button.setVisibility(View.GONE);
                    imageViewCamera.setVisibility(View.VISIBLE);
                    Toast.makeText(ImagePreviewActivity.this, "Please click image first.", Toast.LENGTH_SHORT).show();
                }
            }
        });

        imageView = findViewById(R.id.imageView);
        imageViewCamera = findViewById(R.id.imageViewCamera);
        imageViewCamera.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                //intent = new Intent(android.provider.MediaStore.ACTION_IMAGE_CAPTURE);
                intent = new Intent();
                intent.setAction(MediaStore.ACTION_IMAGE_CAPTURE);
                startActivityForResult(intent, 7);
            }
        });

        imageViewClose = findViewById(R.id.imageViewClose);
        imageViewClose.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                imageView.setImageResource(0);
                bitmap = null;
                buttonSubmit.setVisibility(View.GONE);
            }
        });

        //EnableRuntimePermission();

        if (start.equals("start")) {
            start = "";
            intent = new Intent();
            intent.setAction(MediaStore.ACTION_IMAGE_CAPTURE);
            intent.putExtra("android.intent.extras.CAMERA_FACING", 1);
            startActivityForResult(intent, 7);
        }

        /*intent = new Intent(android.provider.MediaStore.ACTION_IMAGE_CAPTURE);
        intent.putExtra("android.intent.extras.CAMERA_FACING", 1);
        startActivityForResult(intent, 7);*/



    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        // handle arrow click here
        if (item.getItemId() == android.R.id.home) {
            finish(); // close this activity and return to preview activity (if there is any)
        }

        return super.onOptionsItemSelected(item);
    }

    @SuppressLint("MissingSuperCall")
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        if (requestCode == 7 && resultCode == RESULT_OK) {

            if (!TextUtils.isEmpty(reqImageFrom)) {
                if (reqImageFrom.equals("1")) {

                    /*final Handler someHandler = new Handler(getMainLooper());
                    someHandler.postDelayed(new Runnable() {
                        @Override
                        public void run() {
                            textViewCheck.setText("Checking In at " + new SimpleDateFormat("yyyy-MM-dd hh:mm:ss a", Locale.US).format(new Date()));
                            someHandler.postDelayed(this, 1000);
                        }
                    }, 10);*/

                    final Handler handler = new Handler();
                    handler.postDelayed(new Runnable() {
                        @Override
                        public void run() {
                            //Do something after 100ms
                            textViewCheck.setText("Checking In at " + new SimpleDateFormat("yyyy-MM-dd hh:mm:ss a", Locale.US).format(new Date()));
                            handler.postDelayed(this, 10);
                        }
                    }, 0);

                    /*textViewCheck.setText("Checking In at " + new SimpleDateFormat("yyyy-MM-dd hh:mm:ss a", Locale.US).format(new Date()));
                    buttonSubmit.setText("Submit Check In");*/

                } else {

                    /*final Handler someHandler = new Handler(getMainLooper());
                    someHandler.postDelayed(new Runnable() {
                        @Override
                        public void run() {
                            textViewCheck.setText("Checking Out at " + new SimpleDateFormat("yyyy-MM-dd hh:mm:ss a", Locale.US).format(new Date()));
                            someHandler.postDelayed(this, 1000);
                        }
                    }, 10);*/

                    final Handler handler = new Handler();
                    handler.postDelayed(new Runnable() {
                        @Override
                        public void run() {
                            //Do something after 100ms
                            textViewCheck.setText("Checking Out at " + new SimpleDateFormat("yyyy-MM-dd hh:mm:ss a", Locale.US).format(new Date()));
                            handler.postDelayed(this, 10);
                        }
                    }, 0);


                    /*textViewCheck.setText("Checking Out at " + new SimpleDateFormat("yyyy-MM-dd hh:mm:ss a", Locale.US).format(new Date()));

                    buttonSubmit.setText("Submit Check Out");*/
                }
            }

            bitmap = (Bitmap) data.getExtras().get("data");
            imageView.setImageBitmap(bitmap);
            buttonSubmit.setVisibility(View.VISIBLE);
            button.setVisibility(View.GONE);

        } else {
            finish();//finishing activity
        }
    }

    public void EnableRuntimePermission() {
        if (ActivityCompat.shouldShowRequestPermissionRationale(ImagePreviewActivity.this,
                Manifest.permission.CAMERA)) {
            Toast.makeText(ImagePreviewActivity.this, "CAMERA permission allows us to Access CAMERA app", Toast.LENGTH_LONG).show();
        } else {
            ActivityCompat.requestPermissions(ImagePreviewActivity.this, new String[]{
                    Manifest.permission.CAMERA}, RequestPermissionCode);
        }
    }

    @Override
    public void onRequestPermissionsResult(int RC, String[] per, int[] PResult) {
        super.onRequestPermissionsResult(RC, per, PResult);
        switch (RC) {
            case RequestPermissionCode:
                if (PResult.length > 0 && PResult[0] == PackageManager.PERMISSION_GRANTED) {
//                    Toast.makeText(ImagePreviewActivity.this, "Permission Granted, Now your application can access CAMERA.", Toast.LENGTH_LONG).show();
                    /*intent = new Intent(android.provider.MediaStore.ACTION_IMAGE_CAPTURE);
                    intent.putExtra("android.intent.extras.CAMERA_FACING", 1);
                    startActivityForResult(intent, 7);*/
                } else {
                    Toast.makeText(ImagePreviewActivity.this, "Permission Canceled, Now your application cannot access CAMERA.", Toast.LENGTH_LONG).show();
                }
                break;

            case RequestPermissionCode1:
                if (PResult.length > 0 && PResult[0] == PackageManager.PERMISSION_GRANTED) {

                } else {
                    Toast.makeText(ImagePreviewActivity.this, "Permission Canceled, Now your application cannot access CAMERA.", Toast.LENGTH_LONG).show();
                }
                break;
        }
    }
}
