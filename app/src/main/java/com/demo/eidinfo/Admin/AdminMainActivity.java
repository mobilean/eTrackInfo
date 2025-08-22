package com.demo.eidinfo.Admin;

import static com.demo.eidinfo.AppURLs.PREFS_NAME;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;

import com.demo.eidinfo.Admin.View.AdminDeviceLogfragment;
import com.demo.eidinfo.Admin.View.AdminHomeFragment;
import com.demo.eidinfo.LoginActivity;
import com.demo.eidinfo.MyApplicationClass;
import com.demo.eidinfo.R;
import com.google.android.material.navigation.NavigationView;

public class AdminMainActivity extends AppCompatActivity {
    NavigationView navForHome;
    NavigationView navigationView;
    TextView textViewEmpName, textViewTitle, textViewAppVersion;
    Toolbar mToolbar;
    String first_name, last_name, user_id, tenant_url, email,UserRole;
    View mainheader, navView;
    DrawerLayout drawer;
    Bundle bundle;
    LinearLayout linearLayoutLogout,layHome,layDeviceLog;
    MyApplicationClass myApplicationClass;
    String base_url;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.admin_main_activty);

        mToolbar = findViewById(R.id.toolbar);
        navForHome = findViewById(R.id.nav_view_for_homepage);
        navigationView = (NavigationView) findViewById(R.id.parent_nav_view);
        SharedPreferences sharedPreferences = getSharedPreferences(PREFS_NAME, 0); // 0 - for private mode
        textViewTitle = mToolbar.findViewById(R.id.txt_header);
        myApplicationClass =  (MyApplicationClass) getApplicationContext();
        Log.e("URLLLLLLLLLL","url  "+myApplicationClass.getBaseUrl());
        base_url = sharedPreferences.getString("base_url","");
        Log.e("URLLLLLLLLLL","try catch  "+base_url);
        myApplicationClass.setBaseUrl(base_url);
        user_id = sharedPreferences.getString("user_id", "");
        first_name = sharedPreferences.getString("first_name", "");
        last_name = sharedPreferences.getString("last_name", "");
        tenant_url = sharedPreferences.getString("tenant_url", "");
        email = sharedPreferences.getString("email", "");
        UserRole = sharedPreferences.getString("UserRole", "");
        Log.e("user_id ","ddddd"+user_id);
        //is_workzonepro = "0";
        textViewTitle.setText(first_name);
        mainheader = LayoutInflater.from(this).inflate(R.layout.admin_navigation_drawer, null, false);
        navForHome.addHeaderView(mainheader);

        navView = navForHome.getHeaderView(0);
        linearLayoutLogout = navView.findViewById(R.id.laylogout);
        drawer = (DrawerLayout) findViewById(R.id.drawer_layout_for_homepage);
        textViewAppVersion = navView.findViewById(R.id.appVersion);
        textViewAppVersion.setText("App Version: 1.0(Nov 15)");
        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(
                AdminMainActivity.this, drawer, mToolbar, R.string.navigation_drawer_open, R.string.navigation_drawer_close);
        toggle.getDrawerArrowDrawable().setColor(getResources().getColor(R.color.white));
        drawer.addDrawerListener(toggle);
        toggle.syncState();

        drawer.closeDrawer(GravityCompat.START);
        layHome = navView.findViewById(R.id.layHome);
        layDeviceLog = navView.findViewById(R.id.layDeviceLog);

        layHome.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                displaySelectedScreen(0);
            }
        });

        layDeviceLog.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                displaySelectedScreen(1);
            }
        });
        displaySelectedScreen(0);
        linearLayoutLogout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(AdminMainActivity.this, "Logout", Toast.LENGTH_SHORT).show();

                SharedPreferences settings = getSharedPreferences(PREFS_NAME, 0); // 0 - for private mode
                SharedPreferences.Editor editor = settings.edit();
                editor.putBoolean("hasLoggedIn", false);
                editor.clear();
                editor.apply();

                Intent intent = new Intent(AdminMainActivity.this, LoginActivity.class);
                startActivity(intent);
                finish();
            }
        });
    }
    private void displaySelectedScreen(int itemId) {

        switch (itemId) {
            case 0:
                loadFragment(new AdminHomeFragment(base_url), "");
                break;
            case 1:
                loadFragment(new AdminDeviceLogfragment(base_url), "");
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
}
