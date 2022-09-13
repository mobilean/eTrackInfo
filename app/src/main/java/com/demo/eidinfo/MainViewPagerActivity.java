package com.demo.eidinfo;

import android.Manifest;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.location.LocationManager;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.viewpager.widget.ViewPager;

import com.demo.eidinfo.customfont.PermissionUtil;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.navigation.NavigationView;

import java.util.ArrayList;

import static com.demo.eidinfo.AppURLs.PREFS_NAME;


public class MainViewPagerActivity extends AppCompatActivity implements SimpleGestureFilter.SimpleGestureListener, PermissionUtil.PermissionResultCallback {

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
    LinearLayout linearLayoutLogout,layDeviceLog,layBasicAttendance,layHome,holiday;
    //LinearLayout linearLayoutLogout, linearLayoutBlogs, linearLayoutApps, linearLayoutComplain, linearLayoutMessages,linearLayoutMyPoints, linearLayoutMyJD;
    //LinearLayout linearLayoutDocs, linearLayoutLeaves, linearLayoutAssets, linearLayoutPayslips, linearLayoutShift, linearLayoutShop, linearLayoutTraining, linearLayoutAccessCode;
    private SimpleGestureFilter detector;
    boolean isSwipeOpenEnabled = true;
    //View view0, view1, view2, view3, view4, view5, view6, view7, view8, view9, view10, view11, view12, view13, view14, vieworder;
    String first_name, last_name, logoutURL, tenant_url, email,UserRole;
    TextView textViewEmpName, textViewTitle, textViewAppVersion;
    AlertDialog b;
    PermissionUtil permissionUtils;
    Boolean gps_enabled, network_enabled;
    boolean isPermissionGranted;
    ArrayList<String> permissions = new ArrayList<>();
    LocationManager lm;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        //setContentView(R.layout.activity_view_pager);
        setContentView(R.layout.activity_main_viewpager);

        mToolbar = findViewById(R.id.toolbar);
        navForHome = findViewById(R.id.nav_view_for_homepage);
        navigationView = (NavigationView) findViewById(R.id.parent_nav_view);

        textViewTitle = mToolbar.findViewById(R.id.txt_header);

        detector = new SimpleGestureFilter(MainViewPagerActivity.this,this);
        lm = (LocationManager) getSystemService(Context.LOCATION_SERVICE);
        bottomNavigationView = (BottomNavigationView) findViewById(R.id.navigation);
        leavtype = getIntent().getStringExtra("notificationBodyString");
        System.out.println("notificationBodyString = " +leavtype);
        SharedPreferences sharedPreferences = getSharedPreferences(PREFS_NAME, 0); // 0 - for private mode
        user_id = sharedPreferences.getString("user_id", "");
        is_workzonepro = sharedPreferences.getString("is_workzonepro", "");
        first_name = sharedPreferences.getString("first_name", "");
        last_name = sharedPreferences.getString("last_name", "");
        tenant_url = sharedPreferences.getString("tenant_url", "");
        email = sharedPreferences.getString("email", "");
        UserRole = sharedPreferences.getString("UserRole", "");
        Log.e("user_id ","ddddd"+user_id);
        //is_workzonepro = "0";
        textViewTitle.setText(first_name);
        Intent intent = getIntent();
        if (intent.hasExtra("leave")){
            leaveDetail = intent.getStringExtra("leave");
        }else {
            leaveDetail = "";
        }
        permissionUtils = new PermissionUtil(MainViewPagerActivity.this);
        permissions.add(Manifest.permission.ACCESS_FINE_LOCATION);
        permissions.add(Manifest.permission.ACCESS_COARSE_LOCATION);
        permissions.add(Manifest.permission.CAMERA);
        permissionUtils.check_permission(permissions, "Need location permission..!!", 1);
        //setSupportActionBar(mToolbar);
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
        textViewAppVersion.setText("App Version: 1.0(Nov 15)");

        linearLayoutLogout = navView.findViewById(R.id.laylogout);
        layDeviceLog = navView.findViewById(R.id.layDeviceLog);
        layBasicAttendance = navView.findViewById(R.id.layBasicAttendance);
        textViewEmpName = navView.findViewById(R.id.tv_empname);
        layHome = navView.findViewById(R.id.layHome);
        holiday = navView.findViewById(R.id.holiday);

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
                Fragment fragment4 = new BasicAttendanceFragment();
                FragmentTransaction transaction24 = getSupportFragmentManager().beginTransaction();
                transaction24.replace(R.id.frame_layout, fragment4);
                transaction24.commit();
                drawer.closeDrawer(GravityCompat.START);
            }
        });
        layDeviceLog.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Fragment fragment4 = new DeviceLogfragment();
                FragmentTransaction transaction24 = getSupportFragmentManager().beginTransaction();
                transaction24.replace(R.id.frame_layout, fragment4);
                transaction24.commit();
                drawer.closeDrawer(GravityCompat.START);
            }
        });
        holiday.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Fragment fragment4 = new Holidayinfo();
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
                        Fragment fragment = new ItemOneFragment();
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

                        Fragment fragment2 = new ItemTwoFragment();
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

                        Fragment fragment3 = new ItemThreeFragment();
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
                        Fragment fragment4 = new AddOnMainFragment();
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
                        Fragment fragment5 = new Holidayinfo();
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

                        Fragment fragment0 = new ItemOneFragment();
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

    private void displaySelectedScreen(int itemId) {

        switch (itemId) {
            case 0:
                loadFragment(new ItemOneFragment(), "");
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
        permissionUtils.onRequestPermissionsResult(requestCode, permissions, grantResults);
    }
    @Override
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

       /* if (!gps_enabled && !network_enabled) {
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

        }*/
    }

    @Override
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
    }
}
