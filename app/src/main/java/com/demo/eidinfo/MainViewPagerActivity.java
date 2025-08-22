package com.demo.eidinfo;

import static com.demo.eidinfo.AppURLs.PREFS_NAME;

import android.Manifest;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentSender;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.location.LocationManager;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.viewpager.widget.ViewPager;

import com.demo.eidinfo.LanguageSupport.LanguageManager;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.ResolvableApiException;
import com.google.android.gms.common.api.ResultCallback;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.location.LocationSettingsRequest;
import com.google.android.gms.location.LocationSettingsResponse;
import com.google.android.gms.location.LocationSettingsResult;
import com.google.android.gms.location.LocationSettingsStates;
import com.google.android.gms.location.LocationSettingsStatusCodes;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.navigation.NavigationView;


public class MainViewPagerActivity extends AppCompatActivity implements SimpleGestureFilter.SimpleGestureListener{

    @SuppressLint("StaticFieldLeak")
    public static BottomNavigationView bottomNavigationView;
    public static String name_menu = "check_in";
    ViewPager viewPager;
    MenuItem prevMenuItem;
    String user_id, leaveDetail;
    int k = 0;
    String leavtype;
    private String version = null, latestVersion = null;
    String currentVersion = "", is_workzonepro;
    View mainheader, navView;
    NavigationView navForHome;
    NavigationView navigationView;
    Toolbar mToolbar;
    View drawerView1;
    DrawerLayout drawer;
    Bundle bundle;
    LinearLayout linearLayoutLogout,layDeviceLog,layBasicAttendance,layHome,holiday,layChangePassword;
    //LinearLayout linearLayoutLogout, linearLayoutBlogs, linearLayoutApps, linearLayoutComplain, linearLayoutMessages,linearLayoutMyPoints, linearLayoutMyJD;
    //LinearLayout linearLayoutDocs, linearLayoutLeaves, linearLayoutAssets, linearLayoutPayslips, linearLayoutShift, linearLayoutShop, linearLayoutTraining, linearLayoutAccessCode;
    private SimpleGestureFilter detector;
    boolean isSwipeOpenEnabled = true;
    //View view0, view1, view2, view3, view4, view5, view6, view7, view8, view9, view10, view11, view12, view13, view14, vieworder;
    String first_name, last_name, logoutURL, tenant_url, email,UserRole,companyId,tenantId;
    TextView textViewEmpName, textViewTitle, textViewAppVersion;
    AlertDialog b;
  //  PermissionUtil permissionUtils;
   // Boolean gps_enabled, network_enabled;
  //  boolean isPermissionGranted;
  //  ArrayList<String> permissions = new ArrayList<>();
    LocationManager lm;
    MyApplicationClass myApplicationClass;
    SharedPreferences sharedPreferences;
    private static final int PERMISSION_REQUEST_CODE = 100;
    boolean isPermissionGranted = false;
    SharedPreferences.Editor edt;
    protected static final int REQUEST_CHECK_SETTINGS = 0x1;
    Context context;
    Resources resources;
    private GoogleApiClient mGoogleApiClient;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        LanguageManager.loadLocale(this);//Language support
        super.onCreate(savedInstanceState);
        //setContentView(R.layout.activity_view_pager);
        setContentView(R.layout.activity_main_viewpager);
        sharedPreferences = getSharedPreferences(PREFS_NAME, 0); // 0 -
        edt = sharedPreferences.edit();
        isPermissionGranted = sharedPreferences.getBoolean("isPermissionGranted", false);
        Log.e("PErmissssssssssssssssss ","valur "+isPermissionGranted);
        displayProminentClosurreDialog();


        myApplicationClass =  (MyApplicationClass) getApplicationContext();
        Log.e("URLLLLLLLLLL","url  "+myApplicationClass.getBaseUrl());
        String base_url = sharedPreferences.getString("base_url","");
        Log.e("URLLLLLLLLLL","try catch  "+base_url);
        myApplicationClass.setBaseUrl(base_url);

        Log.e("URLLLLLLLLLL","try catch after "+myApplicationClass.getBaseUrl());
        mToolbar = findViewById(R.id.toolbar);
        navForHome = findViewById(R.id.nav_view_for_homepage);
        navigationView = (NavigationView) findViewById(R.id.parent_nav_view);

        textViewTitle = mToolbar.findViewById(R.id.txt_header);

        detector = new SimpleGestureFilter(MainViewPagerActivity.this,this);
        lm = (LocationManager) getSystemService(Context.LOCATION_SERVICE);
        bottomNavigationView = (BottomNavigationView) findViewById(R.id.navigation);
        leavtype = getIntent().getStringExtra("notificationBodyString");
        System.out.println("notificationBodyString = " +leavtype);

        user_id = sharedPreferences.getString("user_id", "");
        is_workzonepro = sharedPreferences.getString("is_workzonepro", "");
        first_name = sharedPreferences.getString("first_name", "");
        last_name = sharedPreferences.getString("last_name", "");
        tenant_url = sharedPreferences.getString("tenant_url", "");
        email = sharedPreferences.getString("email", "");
        UserRole = sharedPreferences.getString("UserRole", "");
        companyId = sharedPreferences.getString("companyId", "");
        tenantId = sharedPreferences.getString("tenantId", "");

        //editor.putString("companyId", empData.getCompanyId());
      //  editor.putString("tenantId", empData.getTenantId());
        Log.e("user_id ","ddddd"+user_id);
        //is_workzonepro = "0";
        textViewTitle.setText(first_name);
        Intent intent = getIntent();
        if (intent.hasExtra("leave")){
            leaveDetail = intent.getStringExtra("leave");
        }else {
            leaveDetail = "";
        }

        setSupportActionBar(mToolbar);
        viewPager = findViewById(R.id.viewpager);
        //setHasOptionsMenu(true);
        mainheader = LayoutInflater.from(this).inflate(R.layout.fragment_navigation_drawer, null, false);
        navForHome.addHeaderView(mainheader);
        navView = navForHome.getHeaderView(0);

        drawer = (DrawerLayout) findViewById(R.id.drawer_layout_for_homepage);

        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(
                MainViewPagerActivity.this, drawer, mToolbar, R.string.navigation_drawer_open, R.string.navigation_drawer_close);
        toggle.getDrawerArrowDrawable().setColor(getResources().getColor(R.color.white));
        drawer.addDrawerListener(toggle);
        toggle.syncState();

        textViewAppVersion = navView.findViewById(R.id.appVersion);
        textViewAppVersion.setText("1.0");

        linearLayoutLogout = navView.findViewById(R.id.laylogout);
        layDeviceLog = navView.findViewById(R.id.layDeviceLog);
        layBasicAttendance = navView.findViewById(R.id.layBasicAttendance);
        textViewEmpName = navView.findViewById(R.id.tv_empname);
        layHome = navView.findViewById(R.id.layHome);
        holiday = navView.findViewById(R.id.holiday);
        layChangePassword = navView.findViewById(R.id.layChangePassword);

        textViewEmpName.setText(first_name);

        layHome.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                displaySelectedScreen(0);
            }
        });
        layBasicAttendance.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Fragment fragment4 = new BasicAttendanceFragment(myApplicationClass.getBaseUrl());
                FragmentTransaction transaction24 = getSupportFragmentManager().beginTransaction();
                transaction24.replace(R.id.frame_layout, fragment4);
                transaction24.commit();
                drawer.closeDrawer(GravityCompat.START);
            }
        });
        layDeviceLog.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Fragment fragment4 = new DeviceLogfragment(myApplicationClass.getBaseUrl());
                FragmentTransaction transaction24 = getSupportFragmentManager().beginTransaction();
                transaction24.replace(R.id.frame_layout, fragment4);
                transaction24.commit();
                drawer.closeDrawer(GravityCompat.START);
            }
        });
        holiday.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Fragment fragment4 = new Holidayinfo(myApplicationClass.getBaseUrl());
                FragmentTransaction transaction24 = getSupportFragmentManager().beginTransaction();
                transaction24.replace(R.id.frame_layout, fragment4);
                transaction24.commit();
                drawer.closeDrawer(GravityCompat.START);
            }
        });
        layChangePassword.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Fragment fragment4 = new ChangePasswordFragment(myApplicationClass.getBaseUrl());
                FragmentTransaction transaction24 = getSupportFragmentManager().beginTransaction();
                transaction24.replace(R.id.frame_layout, fragment4);
                transaction24.commit();
                drawer.closeDrawer(GravityCompat.START);
            }
        });
        /*Fragment fragment0 = new ItemOneFragment();
        Bundle bundle = new Bundle();
        bundle.putString("userid", user_id);//end
        fragment0.setArguments(bundle);
        FragmentTransaction transaction0 = getSupportFragmentManager().beginTransaction();
        transaction0.replace(R.id.frame_layout, fragment0);
        transaction0.commit();*/

        //DrawerLayout drawer1 = (DrawerLayout) findViewById(R.id.drawer_layout);
        drawer.closeDrawer(GravityCompat.START);

        displaySelectedScreen(0);

        linearLayoutLogout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(MainViewPagerActivity.this, "Logout", Toast.LENGTH_SHORT).show();

                SharedPreferences settings = getSharedPreferences(PREFS_NAME, 0); // 0 - for private mode
                SharedPreferences.Editor editor = settings.edit();
                editor.putBoolean("hasLoggedIn", false);
                editor.clear();
                editor.apply();

                Intent intent = new Intent(MainViewPagerActivity.this, LoginActivity.class);
                startActivity(intent);
                finish();
            }
        });



        bottomNavigationView.setOnNavigationItemSelectedListener(new BottomNavigationView.OnNavigationItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {

                switch (item.getItemId()) {
                    case R.id.check_in_out:
                        Fragment fragment = new ItemOneFragment(myApplicationClass.getBaseUrl());
                        //passing the data
                        Bundle bundle = new Bundle();
                        bundle.putString("userid", user_id);//end
                        fragment.setArguments(bundle);
                        FragmentTransaction transaction = getSupportFragmentManager().beginTransaction();

                        if (name_menu.equals("check_in")) {
                            //   transaction.setCustomAnimations(R.anim.slide_in_right, R.anim.slide_out_left);
                        } else {
                            transaction.setCustomAnimations(R.anim.slide_in_left, R.anim.slide_out_right);
                        }

                        transaction.replace(R.id.frame_layout, fragment);
                        transaction.commit();

                        name_menu = "check_in";
                        break;

                    case R.id.attendace:

                        Fragment fragment2 = new ItemTwoFragment(myApplicationClass.getBaseUrl());
                        Bundle bundle2 = new Bundle();
                        bundle2.putString("userid", user_id);//end
                        fragment2.setArguments(bundle2);
                        FragmentTransaction transaction2 = getSupportFragmentManager().beginTransaction();

                        if (name_menu.equals("check_in")) {
                            transaction2.setCustomAnimations(R.anim.slide_in_right, R.anim.slide_out_left);
                        } else if (name_menu.equals("attendace")) {
                            // transaction2.setCustomAnimations(R.anim.slide_in_right, R.anim.slide_out_left);
                        } else if (name_menu.equals("leaves")) {
                            transaction2.setCustomAnimations(R.anim.slide_in_left, R.anim.slide_out_right);
                        }
                        //   overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                        transaction2.replace(R.id.frame_layout, fragment2);
                        transaction2.commit();

                        name_menu = "attendace";
                        break;

                    case R.id.leaves:

                        Fragment fragment3 = new ItemThreeFragment(myApplicationClass.getBaseUrl());
                        Bundle bundle3 = new Bundle();
                        bundle3.putString("userid", user_id);//end
                        fragment3.setArguments(bundle3);

                        FragmentTransaction transaction23 = getSupportFragmentManager().beginTransaction();
                        if (name_menu.equals("leaves")) {
                            // transaction2.setCustomAnimations(R.anim.slide_in_right, R.anim.slide_out_left);
                        } /*else if (name_menu.equals("announcement")) {
                            transaction23.setCustomAnimations(R.anim.slide_in_left, R.anim.slide_out_right);
                        } else if (name_menu.equals("promotions")) {
                            transaction23.setCustomAnimations(R.anim.slide_in_left, R.anim.slide_out_right);
                        }*/ else {
                            transaction23.setCustomAnimations(R.anim.slide_in_right, R.anim.slide_out_left);
                        }
                        //  overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right);
                        transaction23.replace(R.id.frame_layout, fragment3);
                        transaction23.commit();

                        name_menu = "leaves";
                        break;

                    case R.id.outDoorEntry:
                        Fragment fragment4 = new AddOnMainFragment(myApplicationClass.getBaseUrl());
                        Bundle bundle4 = new Bundle();
                        bundle4.putString("userid", user_id);//end
                        fragment4.setArguments(bundle4);

                        FragmentTransaction transaction24 = getSupportFragmentManager().beginTransaction();
                        if (name_menu.equals("outDoorEntry")) {
                        } else if (name_menu.equals("promotions")) {
                            transaction24.setCustomAnimations(R.anim.slide_in_left, R.anim.slide_out_right);
                        } else {
                            transaction24.setCustomAnimations(R.anim.slide_in_right, R.anim.slide_out_left);
                        }
                        transaction24.replace(R.id.frame_layout, fragment4);
                        transaction24.commit();
                        name_menu = "Out Door";
                        break;

                    case R.id.holiday:
                        Fragment fragment5 = new Holidayinfo(myApplicationClass.getBaseUrl());
                        Bundle bundle5 = new Bundle();
                        bundle5.putString("userid", user_id);//end
                        fragment5.setArguments(bundle5);
                        FragmentTransaction transaction25 = getSupportFragmentManager().beginTransaction();
                        if (name_menu.equals("promotions")) {
                        } else {
                            transaction25.setCustomAnimations(R.anim.slide_in_right, R.anim.slide_out_left);
                        }
                        transaction25.replace(R.id.frame_layout, fragment5);
                        transaction25.commit();
                        name_menu = "Holiday List";
                        break;

                    default:

                        Fragment fragment0 = new ItemOneFragment(myApplicationClass.getBaseUrl());
                        //passing the data
                        Bundle bundle0 = new Bundle();
                        bundle0.putString("userid", user_id);//end
                        fragment0.setArguments(bundle0);
                        FragmentTransaction transaction0 = getSupportFragmentManager().beginTransaction();

                        if (name_menu.equals("check_in")) {
                            //   transaction.setCustomAnimations(R.anim.slide_in_right, R.anim.slide_out_left);
                        } else {
                            transaction0.setCustomAnimations(R.anim.slide_in_left, R.anim.slide_out_right);
                        }

                        transaction0.replace(R.id.frame_layout, fragment0);
                        transaction0.commit();

                }

                return true;
            }
        });

        viewPager.addOnPageChangeListener(new ViewPager.OnPageChangeListener() {
            @Override
            public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {

            }

            @Override
            public void onPageSelected(int position) {
                if (prevMenuItem != null) {
                    prevMenuItem.setChecked(false);
                } else {
                    //bottomNavigationView.getMenu().getItem(0).setChecked(false);
                }
                Log.d("page", "" + position);
                //bottomNavigationView.getMenu().getItem(position).setChecked(true);
                //prevMenuItem = bottomNavigationView.getMenu().getItem(position);

                /*DrawerLayout drawer = (DrawerLayout) findViewById(R.id.drawer_layout);
                drawer.closeDrawer(GravityCompat.START);*/
            }

            @Override
            public void onPageScrollStateChanged(int state) {

            }
        });

        try {
            currentVersion = getApplicationContext().getPackageManager().getPackageInfo(getPackageName(), 0).versionName;
            Log.e("Current Version", "::" + currentVersion);
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
        }
    }
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        // Inflate the menu; this adds items to the action bar if it is present.
        getMenuInflater().inflate(R.menu.menu_main, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        // Handle action bar item clicks here. The action bar will
        // automatically handle clicks on the Home/Up button, so long
        // as you specify a parent activity in AndroidManifest.xml.
        int id = item.getItemId();

        if (id == R.id.menu_english) {
            LanguageManager.setLocale(this, "en");
            recreate(); // recreate activity
            return true;
        } else if (id == R.id.menu_marathi) {
            LanguageManager.setLocale(this, "mr");
            recreate();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
    private void displayProminentClosurreDialog() {
        if(!isPermissionGranted) {
            new AlertDialog.Builder(this)
                    .setMessage("This application requires Location and Camera permissions to capture your location and a selfie image during check-in/check-out. Please allow these permissions.")
                    .setPositiveButton("Yes, Go Ahead", new DialogInterface.OnClickListener() {
                        @Override
                        public void onClick(DialogInterface paramDialogInterface, int paramInt) {
                           if (ContextCompat.checkSelfPermission(MainViewPagerActivity.this, Manifest.permission.CAMERA) != PackageManager.PERMISSION_GRANTED ||
                                    ContextCompat.checkSelfPermission(MainViewPagerActivity.this, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED) {

                                // Request the permissions
                                ActivityCompat.requestPermissions(MainViewPagerActivity.this,
                                        new String[]{Manifest.permission.CAMERA, Manifest.permission.ACCESS_FINE_LOCATION},
                                        PERMISSION_REQUEST_CODE);
                            } else {
                                // Permissions are already granted
                                onPermissionsGranted();
                            }

                           // displayLocationPermission();
                           /* if (ContextCompat.checkSelfPermission(MainViewPagerActivity.this, Manifest.permission.CAMERA) != PackageManager.PERMISSION_GRANTED) {

                                // Request the permissions
                                ActivityCompat.requestPermissions(MainViewPagerActivity.this,
                                        new String[]{Manifest.permission.CAMERA},
                                        PERMISSION_REQUEST_CODE);
                            } else {
                                // Permissions are already granted
                                onPermissionsGranted();
                            }*/

                        }
                    })
                    .setNegativeButton("No, Not now", null)
                    .show();

        }

    }

    @Override
    public boolean dispatchTouchEvent(MotionEvent me){
        this.detector.onTouchEvent(me);
        return super.dispatchTouchEvent(me);
    }

    public void enableDisableDrawer(int mode) {
        if (drawer != null) {
            drawer.setDrawerLockMode(mode);
        }
    }

    @Override
    protected void onResume() {
        super.onResume();

        try {
            currentVersion = getApplicationContext().getPackageManager().getPackageInfo(getPackageName(), 0).versionName;
            Log.e("Current Version", "::" + currentVersion);
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
        }

    }
    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        switch (requestCode) {
// Check for the integer request code originally supplied to startResolutionForResult().
            case REQUEST_CHECK_SETTINGS:
                switch (resultCode) {
                    case Activity.RESULT_OK:

                        break;
                    case Activity.RESULT_CANCELED:
                        settingsrequest();//keep asking if imp or do whatever
                        break;
                }
                break;
        }

    }
    private void displaySelectedScreen(int itemId) {

        switch (itemId) {
            case 0:
                loadFragment(new ItemOneFragment(myApplicationClass.getBaseUrl()), "");
                break;
        }

        //drawer_layout_for_homepage
        //DrawerLayout drawer = (DrawerLayout) findViewById(R.id.drawer_layout);
        //drawer.closeDrawer(drawerView1);
        drawer.closeDrawer(GravityCompat.START);
    }

    public void loadFragment(Fragment fragment, String string) {

        FragmentManager fragmentManager = getSupportFragmentManager();
        fragment.setArguments(bundle);
        fragmentManager.beginTransaction()
                .replace(R.id.frame_layout, fragment).commit();
        setTitle(string);
    }

    @Override
    public void onSwipe(int direction) {
        String str = "";

        switch (direction) {
            case SimpleGestureFilter.SWIPE_RIGHT : str = "Swipe Right";
                break;
            case SimpleGestureFilter.SWIPE_LEFT :  str = "Swipe Left";
                break;
            case SimpleGestureFilter.SWIPE_DOWN :  str = "Swipe Down";
                break;
            case SimpleGestureFilter.SWIPE_UP :    str = "Swipe Up";
                break;
        }

        /*navigationView.setVisibility(View.GONE);
        navView.setVisibility(View.GONE);*/
        //Toast.makeText(this, str, Toast.LENGTH_SHORT).show();
    }

    @Override
    public void onDoubleTap() {
        //Toast.makeText(this, "Double Tap", Toast.LENGTH_SHORT).show();
    }

    public void onBackPressed() {
        k++;
        if (k == 1) {
            Toast.makeText(getBaseContext(), "Please press again to exit.", Toast.LENGTH_SHORT).show();
        } else {
            this.finish();
            finishAffinity();
        }
    }
   @RequiresApi(api = Build.VERSION_CODES.R)
    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions,
                                           @NonNull int[] grantResults) {
       super.onRequestPermissionsResult(requestCode, permissions, grantResults);
      // permissionUtils.onRequestPermissionsResult(requestCode, permissions, grantResults);
       if (requestCode == PERMISSION_REQUEST_CODE) {
           if (grantResults.length > 0 &&
                   grantResults[0] == PackageManager.PERMISSION_GRANTED &&
                   grantResults[1] == PackageManager.PERMISSION_GRANTED) {
               // Permissions are granted
               onPermissionsGranted();
           } else {
               // Permissions are denied
               onPermissionsDenied();
           }
       }
   }

   public void displayLocationPermission(){
       LocationRequest locationRequest = LocationRequest.create();
       locationRequest.setPriority(LocationRequest.PRIORITY_HIGH_ACCURACY);
       locationRequest.setInterval(30 * 1000);
       locationRequest.setFastestInterval(5 * 1000);


       LocationSettingsRequest.Builder builder = new LocationSettingsRequest.Builder()
               .addLocationRequest(locationRequest);

       builder.setAlwaysShow(true);

       Task<LocationSettingsResponse> result =
               LocationServices.getSettingsClient(getApplicationContext()).checkLocationSettings(builder.build());

       result.addOnCompleteListener(new OnCompleteListener<LocationSettingsResponse>() {


           @Override
           public void onComplete(Task<LocationSettingsResponse> task) {
               try {
                   LocationSettingsResponse response = task.getResult(ApiException.class);
                   // All location settings are satisfied. The client can initialize location
                   // requests here.

               } catch (ApiException exception) {
                   switch (exception.getStatusCode()) {
                       case LocationSettingsStatusCodes.RESOLUTION_REQUIRED:
                           // Location settings are not satisfied. But could be fixed by showing the
                           // user a dialog.
                           try {
                               // Cast to a resolvable exception.
                               ResolvableApiException resolvable = (ResolvableApiException) exception;
                               // Show the dialog by calling startResolutionForResult(),
                               // and check the result in onActivityResult().
                               resolvable.startResolutionForResult(
                                       MainViewPagerActivity.this,
                                       PERMISSION_REQUEST_CODE);

                           } catch (IntentSender.SendIntentException e) {
                               // Ignore the error.
                           } catch (ClassCastException e) {
                               // Ignore, should be an impossible error.
                           }
                           break;
                       case LocationSettingsStatusCodes.SETTINGS_CHANGE_UNAVAILABLE:
                           // Location settings are not satisfied. However, we have no way to fix the
                           // settings so we won't show the dialog.
                           break;
                   }
               }
           }
       });

   }

   /* @Override
    public void PermissionGranted(int request_code) {
        isPermissionGranted = true;
        //  startFusedLocation();

        try {
            gps_enabled = lm.isProviderEnabled(LocationManager.GPS_PROVIDER);
        } catch (Exception ex) {
            ex.printStackTrace();
        }

        try {
            network_enabled = lm.isProviderEnabled(LocationManager.NETWORK_PROVIDER);
        } catch (Exception ex) {
            ex.printStackTrace();
        }

       *//* if (!gps_enabled && !network_enabled) {
            // notify user
            new AlertDialog.Builder(this)
                    .setMessage("Please enable GPS.")
                    .setPositiveButton("Ok", new DialogInterface.OnClickListener() {
                        @Override
                        public void onClick(DialogInterface paramDialogInterface, int paramInt) {
                            //startActivity(new Intent(Settings.ACTION_LOCATION_SOURCE_SETTINGS));
                        }
                    })
                    .setNegativeButton("No", null)
                    .show();

        }*//*
    }*/

    /*@Override
    public void PartialPermissionGranted(int request_code, ArrayList<String> granted_permissions) {
        Log.e("PERMISSION PARTIALLY", "GRANTED");
    }

    @Override
    public void PermissionDenied(int request_code) {
        Log.e("PERMISSION", "DENIED");
    }

    @Override
    public void NeverAskAgain(int request_code) {
        Log.e("PERMISSION", "NEVER ASK AGAIN");
    }*/

    private void onPermissionsGranted() {
        edt.putBoolean("isPermissionGranted", true);
        edt.apply();
    }

    private void onPermissionsDenied() {
        // Handle the case where permissions are denied
        // For example, show a message to the user
        edt.putBoolean("isPermissionGranted", false);
        edt.apply();
    }

    public void settingsrequest()
    {
        LocationRequest locationRequest = LocationRequest.create();
        locationRequest.setPriority(LocationRequest.PRIORITY_HIGH_ACCURACY);
        locationRequest.setInterval(30 * 1000);
        locationRequest.setFastestInterval(5 * 1000);
        LocationSettingsRequest.Builder builder = new LocationSettingsRequest.Builder()
                .addLocationRequest(locationRequest);
        builder.setAlwaysShow(true); //this is the key ingredient

        PendingResult<LocationSettingsResult> result =
                LocationServices.SettingsApi.checkLocationSettings(mGoogleApiClient, builder.build());
        result.setResultCallback(new ResultCallback<LocationSettingsResult>() {
            @Override
            public void onResult(LocationSettingsResult result) {
                final Status status = result.getStatus();
                final LocationSettingsStates state = result.getLocationSettingsStates();
                switch (status.getStatusCode()) {
                    case LocationSettingsStatusCodes.SUCCESS:
                        // All location settings are satisfied. The client can initialize location
                        // requests here.
                        break;
                    case LocationSettingsStatusCodes.RESOLUTION_REQUIRED:
                        // Location settings are not satisfied. But could be fixed by showing the user
                        // a dialog.
                        try {
                            // Show the dialog by calling startResolutionForResult(),
                            // and check the result in onActivityResult().
                            status.startResolutionForResult(MainViewPagerActivity.this, REQUEST_CHECK_SETTINGS);
                        } catch (IntentSender.SendIntentException e) {
                            // Ignore the error.
                        }
                        break;
                    case LocationSettingsStatusCodes.SETTINGS_CHANGE_UNAVAILABLE:
                        // Location settings are not satisfied. However, we have no way to fix the
                        // settings so we won't show the dialog.
                        break;
                }
            }
        });
    }
    /*@Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        switch (requestCode) {
// Check for the integer request code originally supplied to startResolutionForResult().
            case REQUEST_CHECK_SETTINGS:
                switch (resultCode) {
                    case Activity.RESULT_OK:
                       // startLocationUpdates();
                        break;
                    case Activity.RESULT_CANCELED:
                        settingsrequest();//keep asking if imp or do whatever
                        break;
                }
                break;
        }
    }*/

}
