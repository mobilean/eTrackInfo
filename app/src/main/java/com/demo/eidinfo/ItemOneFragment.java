package com.demo.eidinfo;

import static com.demo.eidinfo.AppURLs.PREFS_NAME;
import static com.demo.eidinfo.ImagePreviewActivity.RequestPermissionCode;
import static com.demo.eidinfo.ImagePreviewActivity.RequestPermissionCode1;

import android.Manifest;
import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.graphics.drawable.Drawable;
import android.location.Address;
import android.location.Criteria;
import android.location.Geocoder;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.preference.PreferenceManager;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Chronometer;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.RequiresApi;
import androidx.appcompat.widget.Toolbar;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.viewpager.widget.ViewPager;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonArrayRequest;
import com.android.volley.toolbox.Volley;
import com.demo.eidinfo.api.ApiClient;
import com.demo.eidinfo.api.ApiInterface;
import com.demo.eidinfo.model.CheckInResponse;
import com.demo.eidinfo.model.Dashboard;
import com.demo.eidinfo.model.DeviceListData;
import com.demo.eidinfo.model.DeviceMain;
import com.demo.eidinfo.model.DoorStatus;
import com.demo.eidinfo.model.LastCheckInResponse;
import com.demo.eidinfo.model.LeaveSummarymain;
import com.google.android.gms.location.LocationCallback;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationResult;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.location.LocationSettingsRequest;
import com.google.android.gms.location.SettingsClient;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;

import retrofit2.Call;
import retrofit2.Callback;

public class ItemOneFragment extends Fragment implements LocationListener {

    //private static ViewPager mPager;
    private static int currentPage = 0;
    protected Context context;
    //ProSwipeButton proSwipeBtn, awesome_btn_scanning;
    Button proSwipeBtn, awesome_btn_scanning,breakSwipeBtn;
    boolean isScanEnable = false;
    String isswipe, isBreakswipe,finalQRCodeID = "0";
    boolean isChecked = false;
    boolean isScannChecked = false;
    String formattedDate;
    ViewPager pager;
    String log_name, log_password;
    String user_id;
    String organization;
    LinearLayout linearLayout;
    String time_attendance_id, time;
    TextView txt_name;  //txt_date,
    TextView txt_company_name;
    Chronometer simpleChronometer;
    String latitude, longitude, empTotalWorkURL;
    String image;
    long timeWhenStopped = 0;
    String[] urls;
    String fromactivity = "no";
    ProgressBar progressBar;
    ArrayList<String> images_strng = new ArrayList<>();
    ArrayList<String> list_googlr_url = new ArrayList<>();
    private LocationRequest mLocationRequest;
    private long UPDATE_INTERVAL = 10 * 1000;  /* 10 secs */
    private long FASTEST_INTERVAL = 2000; /* 2 sec */
    String first_name, last_name, employee_id, loc, tenant_url, TOKEN;
    String bannerURL, is_workzonepro, timezoneL1;
    Date oneWayTripDate2;
    SharedPreferences sharedPreferences;
    private static final int REQUEST_CAMERA = 1;
    String total_work, total_rest, shift_status, shift_status1, remarkText;
    //ProSwipeButton breakSwipeBtn;
    SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd");
    SimpleDateFormat df1 = new SimpleDateFormat("yyyy-MM-dd");
    String status1, lastCheckinDate, lastcheckoutDate, currentDateTime, shift_status_title;
    boolean isBreakChecked = false;
    SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
    SimpleDateFormat simpleDateFormat1 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
    int hours, minutes;
    int count = 1;
    MainViewPagerActivity activity;
    ImageView imageViewProOrPlus;
    TextView textViewTitle, txt_date, txt_presentDays, txt_absentDays, txt_birthdayDays, txt_mobilePunch, txt_eleigibleLeavs,
            txt_balanceLeaves, txt_takenLeaves;
    TimeZone tz;
    Calendar c;
    String time_checkout;

    SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("MM/dd/yyyy HH:mm:ss");
    SimpleDateFormat simpleDateFormat3 = new SimpleDateFormat("MM/dd/yyyy");
    DateFormat timeFormat = new SimpleDateFormat("HH:mm:ss");
    private static final long MIN_DISTANCE_CHANGE_FOR_UPDATES = 10; // 10 meters
    private static final long MIN_TIME_BW_UPDATES = 200 * 10 * 1; // 2 seconds
    /*private static String SOAP_ACTION = "http://tempuri.org/InPunch";
    private static String NAMESPACE = "http://tempuri.org/";
    private static String METHOD_NAME = "InPunch";*/

    private static String SOAP_ACTION = "http://tempuri.org/HelloWorld";
    private static String NAMESPACE = "http://tempuri.org/";
    private static String METHOD_NAME = "HelloWorld";
    private static String URL = "http://bimbim.in/Sample/TestService.asmx?WSDL";

    String lastCheckInURL, todaysDateTimeString, todaysDateString, currentTime, userType;
    Date todaysDate;
    String AddedBy, EmpId, PunchTime, Latitude, Longitude, PunchDate, Remark, punchType,punchTypeBreak,punchTypeShift;
    ArrayList<LastCheckInResponse> lastCheckInResponseArrayList;
    String punchTime, punchDate, remark, latitude1, longitude1, photo, createdDate;
    int appAttendId, empID, addedBy;
    ApiInterface apiInterface;
    LinearLayout leavLayout;
    Spinner spn_devices;
    Button btn_deviceopen, btn_deviceclose;
    String deviceId = null;
    Location location;
    LocationManager locationManager;
    Boolean isGpsEnable, isNetworkEnable;
    double currentLatitude = 0.0;
    double currentLongitude = 0.0;
    String mprovider,companyId,tenantId;
    String finalLocation;
    Geocoder geocoder;
    List<Address> addresses;
    //MyApplicationClass myApplicationClass = (MyApplicationClass) getActivity().getApplicationContext();
    String baseUrl;
    public ItemOneFragment(String baseUrl) {
        this.baseUrl = baseUrl;
    }
    public ItemOneFragment() {
    }


    public static Date StringDateToDate(String StrDate) {
        Date dateToReturn = null;
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

        try {
            dateToReturn = (Date) dateFormat.parse(StrDate);
        } catch (ParseException e) {
            e.printStackTrace();
        }
        return dateToReturn;
    }

    public static Date getSomeDate(final String str, final TimeZone tz)
            throws ParseException {
        final SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        sdf.setTimeZone(tz);
        return sdf.parse(str);
    }

    public static Date getSomeDate1(final String str, final TimeZone tz)
            throws ParseException {
        final SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        sdf.setTimeZone(tz);
        return sdf.parse(str);
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setHasOptionsMenu(true);
        shift_status1 = "";
        count = 1;
        activity = (MainViewPagerActivity) getActivity();
    }
    private void openGPSSettings() {
        Intent intent = new Intent(Settings.ACTION_LOCATION_SOURCE_SETTINGS);
        startActivity(intent);
        System.exit(0);
    }
    @RequiresApi(api = Build.VERSION_CODES.KITKAT)
    @Override
    public View onCreateView(final LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        final View view = inflater.inflate(R.layout.fragment_one, container, false);

        MyApplicationClass myApplicationClass =  (MyApplicationClass) requireContext().getApplicationContext();
        baseUrl = myApplicationClass.getBaseUrl();
        Log.e("baseUrl baseUrl baseUrl baseUrl ", "User " + baseUrl);

        sharedPreferences = getActivity().getSharedPreferences(PREFS_NAME, 0); // 0 - for private mode
        user_id = sharedPreferences.getString("user_id", "");
        organization = sharedPreferences.getString("organization", "");
        first_name = sharedPreferences.getString("first_name", "");
        last_name = sharedPreferences.getString("last_name", "");
        employee_id = sharedPreferences.getString("employee_id", "");
        userType = sharedPreferences.getString("userType", "");
        companyId = sharedPreferences.getString("companyId", "");
        tenantId = sharedPreferences.getString("tenantId", "");
        Log.e("user_id ", "User " + user_id);
        todaysDate = new Date();
        todaysDateTimeString = simpleDateFormat2.format(todaysDate);
        todaysDateString = simpleDateFormat3.format(todaysDate);

        apiInterface = ApiClient.getClient(baseUrl).create(ApiInterface.class);
        System.out.println("todaysDateTimeString: " + todaysDateTimeString + " todaysDateString: " + todaysDateString);

        geocoder = new Geocoder(getActivity(), Locale.getDefault());

        Criteria criteria = new Criteria();
        int currentapiVersion = android.os.Build.VERSION.SDK_INT;
        if (currentapiVersion >= android.os.Build.VERSION_CODES.HONEYCOMB) {
            criteria.setSpeedAccuracy(Criteria.ACCURACY_HIGH);
            criteria.setAccuracy(Criteria.ACCURACY_FINE);
            criteria.setAltitudeRequired(true);
            criteria.setBearingRequired(true);
            criteria.setSpeedRequired(true);
        }
        locationManager = (LocationManager) getActivity().getSystemService(Context.LOCATION_SERVICE);
        try {
            isNetworkEnable = locationManager.isProviderEnabled(LocationManager.NETWORK_PROVIDER);
            isGpsEnable = locationManager.isProviderEnabled(LocationManager.GPS_PROVIDER);
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        mprovider = locationManager.getBestProvider(criteria, true);
       if (Build.VERSION.SDK_INT >= 23) {

            if (ActivityCompat.checkSelfPermission(getActivity(), Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED &&
                    ActivityCompat.checkSelfPermission(getActivity(), Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {

               // requestPermissions(new String[]{Manifest.permission.ACCESS_FINE_LOCATION}, 1);
              //  requestPermissions(new String[]{Manifest.permission.ACCESS_COARSE_LOCATION}, 1);
                // Toast.makeText(getActivity(), "True 23", Toast.LENGTH_SHORT).show();
            } else {
                //  startFusedLocation();
                //  registerRequestUpdate(this);
                if (!isGpsEnable && !isNetworkEnable) {
                    // no network provider is enabled

                } else {

                    // First get location from Network Provider
                    if (isNetworkEnable) {
                        locationManager.requestLocationUpdates(
                                LocationManager.NETWORK_PROVIDER,
                                MIN_TIME_BW_UPDATES,
                                MIN_DISTANCE_CHANGE_FOR_UPDATES, this);
                        // Log.e("Network", "Network");
                        if (locationManager != null) {
                            location = locationManager
                                    .getLastKnownLocation(LocationManager.NETWORK_PROVIDER);
                            if (location != null) {
                                currentLatitude = location.getLatitude();
                                currentLongitude = location.getLongitude();
                            }
                        }
                    } else {
                        // if GPS Enabled get lat/long using GPS Services
                        if (isGpsEnable) {
                            if (location == null) {
                                locationManager.requestLocationUpdates(
                                        LocationManager.GPS_PROVIDER,
                                        MIN_TIME_BW_UPDATES,
                                        MIN_DISTANCE_CHANGE_FOR_UPDATES, this);
                                //Log.e("GPS Enabled", "GPS Enabled");
                                if (locationManager != null) {
                                    location = locationManager
                                            .getLastKnownLocation(LocationManager.GPS_PROVIDER);
                                    if (location != null) {
                                        currentLatitude = location.getLatitude();
                                        currentLongitude = location.getLongitude();
                                    }
                                }
                            }
                        }
                    }
                }
                //Location location = locationManager.getLastKnownLocation(mprovider);
                // locationManager.requestLocationUpdates(mprovider, 15000, 1, this);

                if (location != null)
                    onLocationChanged(location);
                else
                    Toast.makeText(getActivity(), "No Location Provider Found.", Toast.LENGTH_SHORT).show();
            }


        } else {
            //     Log.e("else ", "elsebig 2");
            locationManager.requestLocationUpdates(LocationManager.NETWORK_PROVIDER, 1000, 15, this);

            if (locationManager != null) {
                //       Log.e("else ", "elsebig 3");
                location = locationManager.getLastKnownLocation(LocationManager.NETWORK_PROVIDER);

            }
            if (location != null) {
                currentLongitude = location.getLongitude();
                currentLatitude = location.getLatitude();
            }
        }
        /*if (!isGpsEnable) {
            final android.app.AlertDialog.Builder dialog = new android.app.AlertDialog.Builder(getActivity());
            dialog.setMessage("GPS service is off. Would you like to enable??");
            dialog.setPositiveButton("Setting", new DialogInterface.OnClickListener() {
                @Override
                public void onClick(DialogInterface paramDialogInterface, int paramInt) {
                    // TODO Auto-generated method stub
                    Intent myIntent = new Intent(Settings.ACTION_LOCATION_SOURCE_SETTINGS);
                    startActivity(myIntent);
                    getActivity().finish();
                }
            });
            dialog.setNegativeButton("No", new DialogInterface.OnClickListener() {

                @Override
                public void onClick(DialogInterface paramDialogInterface, int paramInt) {
                    // TODO Auto-generated method stub

                }
            });
            dialog.show();
        }*/
        //txt_company_name = view.findViewById(R.id.txt_company_name);

        /*if (!TextUtils.isEmpty(organization)) {
            txt_company_name.setText(organization);
        }*/

        System.out.println("Todays Date: " + todaysDate + " currentDateTime: " + currentDateTime);
        txt_name = view.findViewById(R.id.txt_name);
        txt_date = view.findViewById(R.id.txt_time);
        txt_presentDays = view.findViewById(R.id.txt_presentDays);
        txt_absentDays = view.findViewById(R.id.txt_absentDays);
        txt_birthdayDays = view.findViewById(R.id.txt_birthdayDays);
        txt_mobilePunch = view.findViewById(R.id.txt_mobilePunch);
        txt_eleigibleLeavs = view.findViewById(R.id.txt_eleigibleLeavs);
        txt_balanceLeaves = view.findViewById(R.id.txt_balanceLeaves);
        txt_takenLeaves = view.findViewById(R.id.txt_takenLeaves);
        leavLayout = view.findViewById(R.id.leavLayout);
        btn_deviceopen = view.findViewById(R.id.btn_deviceopen);
        spn_devices = view.findViewById(R.id.spn_devices);
        btn_deviceclose = view.findViewById(R.id.btn_deviceclose);
      //  getDeviceList(user_id);
        txt_birthdayDays.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Fragment fragment2 = new BirthdayListFragment(baseUrl);
                FragmentTransaction transaction2 = getActivity().getSupportFragmentManager().beginTransaction();
                transaction2.replace(R.id.frame_layout, fragment2);
                transaction2.commit();
            }
        });
        if (InternetConnection.checkConnection(getContext())) {
            getDashboardData(user_id);
            getLeaveStatus(user_id);
        } else {
            // ❌ No internet -> Show popup
            InternetConnectionDialog.showNoInternetDialog(getContext());
        }


        btn_deviceopen.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (deviceId != null) {
                    doorOpen();
                }
            }
        });

        btn_deviceclose.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (deviceId != null) {
                    doCloseDoor();
                }
            }
        });
        progressBar = view.findViewById(R.id.progress);
        //mPager = (ViewPager) view.findViewById(R.id.pager2);
        imageViewProOrPlus = view.findViewById(R.id.imagepro);
        currentPage = 0;

        txt_name.setText(first_name + "(" + userType + ")");
        Toolbar toolbar = (Toolbar) view.findViewById(R.id.toolbar);
        startLocationUpdates();
        setHasOptionsMenu(true);

        String strTim1e = "20:15:40";
        String strTime = "20:15";
        DateFormat dateFormat1 = new SimpleDateFormat("hh:mm:ss");
        DateFormat dateFormat = new SimpleDateFormat("hh:mm");
        Date d = null;
        try {
            d = dateFormat.parse(strTime);
        } catch (ParseException e) {
            e.printStackTrace();
        }
        System.out.println("Resultant Date and Time = " + d);
        System.out.println("Token: " + TOKEN);

        Drawable drawable = ContextCompat.getDrawable(requireContext(), R.drawable.ic_more_vert_black_24dp);
        toolbar.setOverflowIcon(drawable);
        toolbar.inflateMenu(R.menu.menu_main);
        toolbar.setOnMenuItemClickListener(new Toolbar.OnMenuItemClickListener() {
            @Override
            public boolean onMenuItemClick(MenuItem item) {
                int id = item.getItemId();
                switch (id) {
                    // case R.id.item1:
                    //Toast.makeText(getContext(), "Item 1 Selected", Toast.LENGTH_LONG).show();
                    // return true;
                    /*case R.id.item2:
                        SharedPreferences settings = getActivity().getSharedPreferences(PREFS_NAME, 0); // 0 - for private mode
                        SharedPreferences.Editor editor = settings.edit();
                        editor.putBoolean("hasLoggedIn", false);
                        editor.apply();

                        Intent intent = new Intent(getActivity(), LoginActivity.class);
                        startActivity(intent);
                        getActivity().finish();*/
                        //return true;
                }
                return true;
            }
        });


        SharedPreferences pref3 = PreferenceManager.getDefaultSharedPreferences(getActivity());
        time_attendance_id = pref3.getString("timeid", "");
        if (InternetConnection.checkConnection(getContext())) {
            lastcheckin();
        } else {
            // ❌ No internet -> Show popup
            InternetConnectionDialog.showNoInternetDialog(getContext());
        }


       /* SwipeButton breakSwipeBtn = (SwipeButton) view.findViewById(R.id.break_btn);
        SwipeButton proSwipeBtn = (SwipeButton) view.findViewById(R.id.awesome_btn);
        SwipeButton awesome_btn_scanning = (SwipeButton) view.findViewById(R.id.awesome_btn_scanning);*/

        breakSwipeBtn = (Button) view.findViewById(R.id.break_btn);
        proSwipeBtn = (Button) view.findViewById(R.id.awesome_btn);
        awesome_btn_scanning = (Button) view.findViewById(R.id.awesome_btn_scanning);



        proSwipeBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (isGpsEnable) {
                    // user has swiped the btn. Perform your async operation now
                    new Handler().postDelayed(new Runnable() {
                        @Override
                        public void run() {
                            //  ActivityCompat.requestPermissions(getActivity(), new String[]{
                            //        Manifest.permission.CAMERA, Manifest.permission.ACCESS_FINE_LOCATION, Manifest.permission.ACCESS_COARSE_LOCATION}, RequestPermissionCode);
                           // proSwipeBtn.showResultIcon(true, true);
                        }
                    }, 2000);
                    isswipe = "yes";

                    System.out.println("latitude: " + currentLatitude + "  Longitude: " + currentLongitude);

                /*if (latitude == null && longitude == null) {
                    final Dialog dialog = new Dialog(getContext());
                    fromactivity = "yes";
                    dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
                    dialog.setContentView(R.layout.custom);
                    Button dialogButton = (Button) dialog.findViewById(R.id.btn_ok);
                    dialogButton.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {
                           *//* Intent gpsOptionsIntent = new Intent(
                                    android.provider.Settings.ACTION_LOCATION_SOURCE_SETTINGS);
                            startActivity(gpsOptionsIntent);*//*
                        }
                    });
                    // dialog.show();

                }
                //end
                else {*/
                    LayoutInflater layoutInflater = LayoutInflater.from(getActivity());/// remark
                    View promptView = layoutInflater.inflate(R.layout.layout_remark_dialog, null);

                    final android.app.AlertDialog alertD = new android.app.AlertDialog.Builder(getActivity()).create();
                    alertD.setCancelable(false);
                    Button btnAdd1 = (Button) promptView.findViewById(R.id.btn_requestcode);
                    EditText edt_code = (EditText) promptView.findViewById(R.id.edt_code);

                    btnAdd1.setOnClickListener(new View.OnClickListener() {
                        public void onClick(View v) {
                            if (edt_code.getText().toString().length() > 1) {
                                alertD.dismiss();
                                //selfie image taken
                                Intent intent1 = new Intent(getActivity(), ImagePreviewActivity.class);
                                intent1.putExtra("FROM", "SHIFT");
                                intent1.putExtra("REMARK", "" + edt_code.getText().toString());
                                startActivityForResult(intent1, 100);


                            } else {
                                edt_code.setError("Please enter remark first.");
                            }
                        }
                    });

                    alertD.setView(promptView);
                    alertD.show();
                    //}
                } else {
                   // proSwipeBtn.showResultIcon(false);
                    displayLocationProviderDialog();
                    // Toast.makeText(getActivity(), "Please enable GPS and restart the app.", Toast.LENGTH_SHORT).show();
                    //openGPSSettings();
                }
            }
        });



        awesome_btn_scanning.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (isGpsEnable) {
                    // user has swiped the btn. Perform your async operation now
                    new Handler().postDelayed(new Runnable() {
                        @Override
                        public void run() {
                            // ActivityCompat.requestPermissions(getActivity(), new String[]{
                            //       Manifest.permission.CAMERA, Manifest.permission.ACCESS_FINE_LOCATION, Manifest.permission.ACCESS_COARSE_LOCATION}, RequestPermissionCode1);
                           // awesome_btn_scanning.showResultIcon(true, true);
                        }
                    }, 2000);


                    isswipe = "yes";

                    LayoutInflater layoutInflater = LayoutInflater.from(getActivity());/// remark
                    View promptView = layoutInflater.inflate(R.layout.layout_remark_dialog, null);

                    final android.app.AlertDialog alertD = new android.app.AlertDialog.Builder(getActivity()).create();
                    alertD.setCancelable(false);
                    Button btnAdd1 = (Button) promptView.findViewById(R.id.btn_requestcode);
                    EditText edt_code = (EditText) promptView.findViewById(R.id.edt_code);

                    btnAdd1.setOnClickListener(new View.OnClickListener() {
                        public void onClick(View v) {
                            if (edt_code.getText().toString().length() > 1) {
                                alertD.dismiss();
                                //selfie image taken
                                Intent intent1 = new Intent(getActivity(), ScannerActivity.class);
                                intent1.putExtra("FROM", "SHIFT");
                                intent1.putExtra("REMARK", "" + edt_code.getText().toString());
                                startActivityForResult(intent1, 100);


                            } else {
                                edt_code.setError("Please enter remark first.");
                            }
                        }
                    });

                    alertD.setView(promptView);
                    alertD.show();

                }else{
                   // breakSwipeBtn.showResultIcon(false, false);
                    displayLocationProviderDialog();
                    // Toast.makeText(getActivity(), "Please enable GPS and restart the app", Toast.LENGTH_SHORT).show();
                    //  openGPSSettings();
                }
            }
        });


        breakSwipeBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (isGpsEnable) {
                    // user has swiped the btn. Perform your async operation now
                    new Handler().postDelayed(new Runnable() {
                        @Override
                        public void run() {
                            // ActivityCompat.requestPermissions(getActivity(), new String[]{
                            //       Manifest.permission.CAMERA, Manifest.permission.ACCESS_FINE_LOCATION, Manifest.permission.ACCESS_COARSE_LOCATION}, RequestPermissionCode1);
                            //breakSwipeBtn.showResultIcon(true, true);
                        }
                    }, 2000);
                    isBreakswipe = "yes";


                    LayoutInflater layoutInflater = LayoutInflater.from(getActivity());/// remark
                    View promptView = layoutInflater.inflate(R.layout.layout_remark_dialog, null);

                    final android.app.AlertDialog alertD = new android.app.AlertDialog.Builder(getActivity()).create();
                    alertD.setCancelable(false);
                    Button btnAdd1 = (Button) promptView.findViewById(R.id.btn_requestcode);
                    EditText edt_code = (EditText) promptView.findViewById(R.id.edt_code);

                    btnAdd1.setOnClickListener(new View.OnClickListener() {
                        public void onClick(View v) {
                            if (edt_code.getText().toString().length() > 1) {
                                alertD.dismiss();
                                Intent intent1 = new Intent(getActivity(), ImagePreviewActivity.class);
                                intent1.putExtra("FROM", "BREAK");
                                intent1.putExtra("REMARK", "" + edt_code.getText().toString());
                                startActivityForResult(intent1, 200);
                            } else {
                                edt_code.setError("Please enter remark first.");
                            }
                        }
                    });
                    alertD.setView(promptView);
                    alertD.show();

                } else {
                  //  breakSwipeBtn.showResultIcon(false, false);
                    displayLocationProviderDialog();
                    // Toast.makeText(getActivity(), "Please enable GPS and restart the app", Toast.LENGTH_SHORT).show();
                }
            }
        });


        return view;
    }

    private void doCloseDoor() {
        Call<DoorStatus> call = apiInterface.doCloseDoor(deviceId);
        call.enqueue(new Callback<DoorStatus>() {
            @Override
            public void onResponse(Call<DoorStatus> call, retrofit2.Response<DoorStatus> response) {

                Log.e("REsponse ", "e " + response.body());
                if (response.body().getStatus()) {
                    Toast.makeText(getContext(), "" + response.body().getData(), Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(getContext(), "" + response.body().getData(), Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<DoorStatus> call, Throwable t) {
                Log.i("FeedError", "Error: " + t.toString());
            }

        });
    }

    private void doorOpen() {
        Log.e("Device id for door", "Door  " + deviceId);
        Call<DoorStatus> call = apiInterface.doOpenDoor(deviceId);
        call.enqueue(new Callback<DoorStatus>() {
            @Override
            public void onResponse(Call<DoorStatus> call, retrofit2.Response<DoorStatus> response) {

                Log.e("REsponse ", "e " + response.body());
                if (response.body().getStatus()) {
                    Toast.makeText(getContext(), "" + response.body().getData(), Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(getContext(), "" + response.body().getData(), Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<DoorStatus> call, Throwable t) {
                Log.i("FeedError", "Error: " + t.toString());
            }

        });
    }

    private void getDeviceList(String user_id) {
        Call<DeviceMain> call = apiInterface.getDeviceList(user_id);
        call.enqueue(new Callback<DeviceMain>() {
            @Override
            public void onResponse(Call<DeviceMain> call, retrofit2.Response<DeviceMain> response) {

                Log.e("REsponse device", "e " + response.body());

                List<DeviceListData> deviceListDataList = response.body().getData();
                List<String> diviceIdList = new ArrayList<String>();
                List<String> diveiceNameList = new ArrayList<String>();

                for (int i = 0; i < deviceListDataList.size(); i++) {
                    diviceIdList.add(i, deviceListDataList.get(i).getDeviceId());
                    diveiceNameList.add(i, deviceListDataList.get(i).getDeviceName() + " (" + deviceListDataList.get(i).getDeviceStatus() + ")");
                }

                ArrayAdapter<String> dataAdapter = new ArrayAdapter<String>(getContext(), android.R.layout.simple_spinner_item, diveiceNameList);
                dataAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
                spn_devices.setAdapter(dataAdapter);

                spn_devices.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                    @Override
                    public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {
                        //  Toast.makeText(getContext(), "Name "+diveiceNameList.get(i)+" ID "+diviceIdList.get(i), Toast.LENGTH_SHORT).show();
                        deviceId = diviceIdList.get(i);
                    }

                    @Override
                    public void onNothingSelected(AdapterView<?> adapterView) {

                    }
                });

            }

            @Override
            public void onFailure(Call<DeviceMain> call, Throwable t) {
                Log.i("FeedError", "Error: " + t.toString());
            }

        });
    }

    private void getDashboardData(String user_id) {
        Call<Dashboard> call = apiInterface.getDashboard(user_id);
        call.enqueue(new Callback<Dashboard>() {

            @Override
            public void onResponse(Call<Dashboard> call, retrofit2.Response<Dashboard> response) {

                Log.e("REsponse ", "e " + response.body());
                Dashboard dashboard = response.body();

                if(isAdded()) {
                    txt_presentDays.setText(getString(R.string.present, dashboard.getPresentDays().toString()));
                    txt_absentDays.setText(getString(R.string.absent, dashboard.getAbsentDays().toString()));
                    txt_birthdayDays.setText(getString(R.string.birthdays, dashboard.getBirthdayList().size()));
                    txt_mobilePunch.setText(getString(R.string.mobile_punches, dashboard.getMobilePunches().toString()));
                }else{
                    Log.e("FragmentError", "Fragment is not attached to activity");
                }
                isScanEnable = dashboard.getQRCodeScan();
                Log.e("IsScannEnable",""+isScanEnable);
                //check for Scan button is enable
                if (dashboard.getQRCodeScan()) {
                    awesome_btn_scanning.setVisibility(View.VISIBLE);
                    proSwipeBtn.setVisibility(View.GONE);
                } else {
                    awesome_btn_scanning.setVisibility(View.GONE);
                    proSwipeBtn.setVisibility(View.VISIBLE);
                }
            }

            @Override
            public void onFailure(Call<Dashboard> call, Throwable t) {
                Log.i("FeedError", "Error: " + t.toString());
            }

        });
    }

    private void getLeaveStatus(String user_id) {
        Call<LeaveSummarymain> call = apiInterface.getLeaveSummary(user_id);
        call.enqueue(new Callback<LeaveSummarymain>() {
            @Override
            public void onResponse(Call<LeaveSummarymain> call, retrofit2.Response<LeaveSummarymain> response) {
//                Log.e("REsponse ", "leavese " + response.body().getData().size());

                Log.e("REsponse ", "leavese " + response.body());
                if (response.body().getStatus()) {
                    Double ltaken = 0.0, lEligible = 0.0, tBalance = 0.0;
                    try {
                        for (int i = 0; i < response.body().getData().size(); i++) {
                            ltaken = ltaken + response.body().getData().get(i).getLeavesTaken();
                            lEligible = lEligible + response.body().getData().get(i).getEligibleLeaves();
                            tBalance = tBalance + response.body().getData().get(i).getLeaveBalance();
                        }

                        Log.e("Taken " + ltaken + " elegible " + lEligible, "Balanced " + tBalance);

                        txt_takenLeaves.setText("" + ltaken);
                        txt_eleigibleLeavs.setText("" + lEligible);
                        txt_balanceLeaves.setText("" + tBalance);

                        leavLayout.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public void onClick(View view) {
                                Fragment fragment = new LeaveStatusSummeryFragment(baseUrl);
                                FragmentTransaction transaction = getActivity().getSupportFragmentManager().beginTransaction();
                                transaction.replace(R.id.frame_layout, fragment);
                                transaction.commit();
                            }
                        });
                    } catch (Exception ex) {
                        ex.printStackTrace();
                    }
                } else {
                    txt_takenLeaves.setText("0");
                    txt_eleigibleLeavs.setText("0");
                    txt_balanceLeaves.setText("0");
                    //Toast.makeText(getActivity(), "Try after some time.", Toast.LENGTH_SHORT).show();
                }

            }

            @Override
            public void onFailure(Call<LeaveSummarymain> call, Throwable t) {
                Log.i("FeedError", "Error: " + t.toString());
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

    public void onResume() {
        super.onResume();

        //((MainViewPagerActivity) activity).enableDisableDrawer(DrawerLayout.LOCK_MODE_LOCKED_CLOSED);

        if (fromactivity.equals("yes")) {
            Toast.makeText(getActivity(), "Please Swipe Again", Toast.LENGTH_SHORT).show();
            fromactivity = "no";
        }
        startLocationUpdates();
        lastcheckin();
    }

    private void startLocationUpdates() {
        mLocationRequest = new LocationRequest();
        mLocationRequest.setPriority(LocationRequest.PRIORITY_HIGH_ACCURACY);
        mLocationRequest.setInterval(UPDATE_INTERVAL);
        mLocationRequest.setFastestInterval(FASTEST_INTERVAL);

        // Create LocationSettingsRequest object using location request
        LocationSettingsRequest.Builder builder = new LocationSettingsRequest.Builder();
        builder.addLocationRequest(mLocationRequest);
        LocationSettingsRequest locationSettingsRequest = builder.build();

        // Check whether location settings are satisfied
        // https://developers.google.com/android/reference/com/google/android/gms/location/SettingsClient
        SettingsClient settingsClient = LocationServices.getSettingsClient(getActivity());
        settingsClient.checkLocationSettings(locationSettingsRequest);

        // new Google API SDK v11 uses getFusedLocationProviderClient(this)
        if (ActivityCompat.checkSelfPermission(getActivity(), Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED && ActivityCompat.checkSelfPermission(getActivity(), Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
            // TODO: Consider calling
            //    ActivityCompat#requestPermissions
            // here to request the missing permissions, and then overriding
            //   public void onRequestPermissionsResult(int requestCode, String[] permissions,
            //                                          int[] grantResults)
            // to handle the case where the user grants the permission. See the documentation
            // for ActivityCompat#requestPermissions for more details.
            return;
        }
        LocationServices.getFusedLocationProviderClient(getActivity()).requestLocationUpdates(mLocationRequest, new LocationCallback() {
                    @Override
                    public void onLocationResult(LocationResult locationResult) {
                        // do work here
                        onLocationChanged(locationResult.getLastLocation());
                    }
                },
                Looper.myLooper());
    }

    @Override
    public void onRequestPermissionsResult(int RC, String[] per, int[] PResult) {
        switch (RC) {
            case RequestPermissionCode:
                Intent intent = new Intent(getActivity(), ImagePreviewActivity.class);
                intent.putExtra("FROM", "SHIFT");
                //startActivityForResult(intent, 100);
                /*Intent intent = new Intent();
                intent.setAction(MediaStore.ACTION_IMAGE_CAPTURE);
                startActivityForResult(intent, REQUEST_CAMERA);*/

                break;

            case RequestPermissionCode1:
                Intent intent1 = new Intent(getActivity(), ImagePreviewActivity.class);
                intent1.putExtra("FROM", "BREAK");
              //  startActivityForResult(intent1, 200);
                break;
        }
    }

    // Call Back method  to get the Message form other Activity
    @Override
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        //if (isScanEnable) {
          /*  IntentResult result = IntentIntegrator.parseActivityResult(requestCode, resultCode, data);//get scanning string here
            if (result != null) {
                if (result.getContents() == null) {
                    Toast.makeText(getContext(), "Cancelled", Toast.LENGTH_LONG).show();
                } else {

                    String code = result.getContents();
                    Log.e("Scanned data",""+code);
                    Toast.makeText(getContext(), "Scanned : " + result.getContents(), Toast.LENGTH_LONG).show();
                }
            }*/
        //}
        todaysDate = new Date();
        todaysDateTimeString = simpleDateFormat2.format(todaysDate);
        todaysDateString = simpleDateFormat3.format(todaysDate);
        currentTime = todaysDateTimeString.replace(todaysDateString, "");
        currentTime = checkString(currentTime);
        System.out.println("todaysDateTimeString: " + todaysDateTimeString + " todaysDateString: " + todaysDateString + " currentTime: " + currentTime);
        sharedPreferences = getActivity().getSharedPreferences(PREFS_NAME, 0); // 0 - for private mode
        String punchTypeNew = sharedPreferences.getString("punchType", "");
        String punchTypeBreak = sharedPreferences.getString("punchTypeBreak", "");
        String punchTypeShift = sharedPreferences.getString("punchTypeShift", "");
        if (requestCode == 100) { //break

            finalQRCodeID = "0";
            if(isScanEnable) {//if scan
                System.out.println("QRCODE = " + data.getStringExtra("QRCODE"));
                if (data != null) {
                    String qrCode = data.getStringExtra("QRCODE");
                    String REMARK = data.getStringExtra("REMARK");//image
                    Log.e("Statuss Finaaaallllll", "Fnal   " + shift_status1);
                    Log.e("punchTypeNew", "Fnal   " + punchTypeNew);


                    String[] splitQr = qrCode.split("_");

                    finalQRCodeID = splitQr[0];
                    if (!TextUtils.isEmpty(qrCode)) {
                        System.out.println("qrcode = " + qrCode);
                            System.out.println("Shift  latitude = " + currentLatitude);
                            System.out.println("Shift  latitude = " + currentLongitude);
                            System.out.println("isScannChecked = " + isScannChecked);
                            if (currentLatitude != 0.0 && currentLongitude != 0.0) {
                                //if (count == 1) {
                                isBreakswipe = "yes";
                               // if (punchType.equals("shift_end")) {
                                if(punchTypeShift.equals("shift_end")){
                                    System.out.println("Shift Srtst Response = ");

                                    //     shift_status1 = "shift_end";
                                    shift_status1 = "shift_start";

                                    isswipe = "no";
                                    newCheckIn(REMARK);
                                    isScannChecked = true;
                                }else if(punchTypeShift.equals("shift_start")){
                                    System.out.println("Shifft End Response = ");
                                    //   shift_status1 = "shift_start";
                                    shift_status1 = "shift_end";
                                    //timezoneL.toString()

                                    newCheckIn(REMARK);
                                    //checkout(timezoneL);
                                    isScannChecked = false;
                                }else{
                                    System.out.println("Shift Srtst Response = ");

                                    //     shift_status1 = "shift_end";
                                    shift_status1 = "shift_start";

                                    isswipe = "no";
                                    newCheckIn(REMARK);
                                    isScannChecked = true;
                                }
                            } /*else {
                            Intent gpsOptionsIntent = new Intent(
                                    android.provider.Settings.ACTION_LOCATION_SOURCE_SETTINGS);
                            startActivity(gpsOptionsIntent);
                        }*/
                            System.out.println("SHIFTT STATSTSTATS ATS " + shift_status1);

                    }
                }
            }else{
                System.out.println("message = " + data.getStringExtra("MESSAGE"));
                if (data != null) {
                    String message = data.getStringExtra("MESSAGE");
                    String REMARK = data.getStringExtra("REMARK");
                    Log.e("Statuss Finaaaallllll", "Fnal   " + shift_status1);
                    image = data.getStringExtra("MESSAGE");
                    if (!TextUtils.isEmpty(message)) {
                        System.out.println("message = " + message);
                        if (image != null) {
                            System.out.println("Shift  latitude = " + currentLatitude);
                            System.out.println("Shift  latitude = " + currentLongitude);
                            if (currentLatitude != 0.0 && currentLongitude != 0.0) {
                                //if (count == 1) {
                                isBreakswipe = "yes";
                                if (punchTypeShift.equals("shift_end")) {
                                    System.out.println("Shift Srtst Response = ");

                                    //     shift_status1 = "shift_end";
                                    shift_status1 = "shift_start";

                                    isswipe = "no";
                                    newCheckIn(REMARK);
                                    isChecked = true;
                                } else if(punchTypeShift.equals("shift_start")){
                                    System.out.println("Shifft End Response = ");
                                    //   shift_status1 = "shift_start";
                                    shift_status1 = "shift_end";
                                    //timezoneL.toString()
                                    System.out.println("Break end1");
                                    newCheckIn(REMARK);
                                    //checkout(timezoneL);
                                    isChecked = false;
                                }else{
                                    System.out.println("Shift Srtst Response = ");

                                    //     shift_status1 = "shift_end";
                                    shift_status1 = "shift_start";

                                    isswipe = "no";
                                    newCheckIn(REMARK);
                                    isChecked = true;
                                }
                            } /*else {
                            Intent gpsOptionsIntent = new Intent(
                                    android.provider.Settings.ACTION_LOCATION_SOURCE_SETTINGS);
                            startActivity(gpsOptionsIntent);
                        }*/
                            System.out.println("SHIFTT STATSTSTATS ATS " + shift_status1);
                        }
                    }
                }
            }
        }

        if (requestCode == 200) { //break
            if (data != null) {
                String message = data.getStringExtra("MESSAGE");
                image = data.getStringExtra("MESSAGE");
                String REMARK = data.getStringExtra("REMARK");
                if (!TextUtils.isEmpty(message)) {
                    System.out.println("message = " + message);
                    if (image != null) {
                        if (currentLatitude != 0.0 && currentLongitude != 0.0) {
                            shift_status1 = "";
                            if (punchTypeBreak.equals("break_end")) {
                                System.out.println("break Srtst Response = ");

                                //     shift_status1 = "shift_end";
                                shift_status1 = "break_start";

                                isswipe = "no";
                                newCheckIn(REMARK);
                                isChecked = true;
                            } else if(punchTypeBreak.equals("break_start")){
                                System.out.println("break End Response = ");
                                //   shift_status1 = "shift_start";
                                shift_status1 = "break_end";
                                //timezoneL.toString()
                                System.out.println("Break end1");
                                newCheckIn(REMARK);
                                //checkout(timezoneL);
                                isChecked = false;
                            }else{
                                System.out.println("Shift Srtst Response = ");

                                //     shift_status1 = "shift_end";
                                shift_status1 = "break_start";

                                isswipe = "no";
                                newCheckIn(REMARK);
                                isChecked = true;
                            }
                        }/* else {
                            Intent gpsOptionsIntent = new Intent(android.provider.Settings.ACTION_LOCATION_SOURCE_SETTINGS);
                            startActivity(gpsOptionsIntent);
                        }*/
                        System.out.println("SHIFTT STATSTSTATS ATS " + shift_status1);
                    }
                }
            }
        }
    }

    private void lastcheckin() {
        lastCheckInURL = baseUrl + AppURLs.LAST_CHECK_IN + "?id=" + user_id;
        System.out.println("C= " + lastCheckInURL);
        RequestQueue MyRequestQueue = Volley.newRequestQueue(getActivity());
        JsonArrayRequest jsonArrayRequest = new JsonArrayRequest(
                Request.Method.GET,
                lastCheckInURL,
                null,
                new Response.Listener<JSONArray>() {
                    @Override
                    public void onResponse(JSONArray coursesJsonArray) {
                        lastCheckInResponseArrayList = new ArrayList<>();
                        System.out.println("lastCheckInResponseArrayList: " + lastCheckInResponseArrayList.size());
                        try {
                            if (coursesJsonArray.length() > 0) {
                                for (int i = 0; i < coursesJsonArray.length(); i++) {
                                    JSONObject jsonObject = coursesJsonArray.getJSONObject(i);
                                    LastCheckInResponse lastCheckInResponse = new LastCheckInResponse();
                                    appAttendId = jsonObject.getInt("AppAttendId");
                                    empID = jsonObject.getInt("EmpId");
                                    addedBy = jsonObject.getInt("AddedBy");
                                    punchTime = checkString(jsonObject.getString("PunchTime"));
                                    punchDate = checkString(jsonObject.getString("PunchDate"));
                                    remark = checkString(jsonObject.getString("Remark"));
                                    latitude1 = checkString(jsonObject.getString("Latitude"));
                                    longitude1 = checkString(jsonObject.getString("Longitude"));
                                    photo = checkString(jsonObject.getString("Photo"));
                                    loc = checkString(jsonObject.getString("Location"));
                                    createdDate = checkString(jsonObject.getString("CreatedDate"));
                                    punchType = checkString(jsonObject.getString("PunchType"));

                                    lastCheckInResponse.setAppAttendId(appAttendId);
                                    lastCheckInResponse.setEmpId(empID);
                                    lastCheckInResponse.setAddedBy(addedBy);
                                    lastCheckInResponse.setPunchTime(punchTime);
                                    lastCheckInResponse.setPunchDate(punchDate);
                                    lastCheckInResponse.setRemark(remark);
                                    lastCheckInResponse.setLatitude(latitude1);
                                    lastCheckInResponse.setLongitude(longitude1);
                                    lastCheckInResponse.setPhoto(photo);
                                    lastCheckInResponse.setLocation(loc);
                                    lastCheckInResponse.setCreatedDate(createdDate);
                                    lastCheckInResponse.setPunchType(punchType);

                                    lastCheckInResponseArrayList.add(lastCheckInResponse);

                                 //   SharedPreferences settings = getActivity().getSharedPreferences(PREFS_NAME, 0); // 0 - for private mode
                                    SharedPreferences.Editor editor = sharedPreferences.edit();
                                    editor.putString("punchType", punchType);
                                    editor.apply();
                                }

                                System.out.println("lastCheckInResponseArrayList: " + lastCheckInResponseArrayList.size());

                            }
                            setButtons(lastCheckInResponseArrayList);


                        } catch (JSONException e) {
                            //Do something with error
                            System.out.println("JSONException: " + e.getMessage());
                        }
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        // Do something when error occurred
                        System.out.println("VolleyError: " + error.getMessage());
                    }
                }
        ) {
            @Override
            public Map<String, String> getHeaders() {
                Map<String, String> params = new HashMap<>();
                params.put("Content-Type", "application/json");
                return params;
            }
        };

        // Add JsonObjectRequest to the RequestQueue
        MyRequestQueue.add(jsonArrayRequest);

    }

    private void setButtons(ArrayList<LastCheckInResponse> lastCheckInResponseArrayList) {
        if (lastCheckInResponseArrayList.size() > 0) {
            int size1 = lastCheckInResponseArrayList.size();

            punchType = checkString(lastCheckInResponseArrayList.get(size1 - 1).getPunchType());


           // String arr[] = new String[lastCheckInResponseArrayList.size()];

            for(int i=0;i<lastCheckInResponseArrayList.size();i++){

                if(lastCheckInResponseArrayList.get(i).getPunchType().contains("shift")){
                    punchTypeShift = checkString(lastCheckInResponseArrayList.get(i).getPunchType());

                   // arr[i] = punchTypeShift = checkString(lastCheckInResponseArrayList.get(i).getPunchType());

                }



                if (lastCheckInResponseArrayList.get(i).getPunchType().contains("break")) {
                    punchTypeBreak = checkString(lastCheckInResponseArrayList.get(i).getPunchType());
                }else{
                    punchTypeBreak = "";
                }
            }
           // SharedPreferences settings = getActivity().getSharedPreferences(PREFS_NAME, 0); // 0 - for private mode
            SharedPreferences.Editor editor = sharedPreferences.edit();
            editor.putString("punchTypeShift", punchTypeShift);
            editor.putString("punchTypeBreak", punchTypeBreak);
            editor.apply();
      /*  for(int i=0;i<arr.length;i++){
            Log.e("Arr", "type  " + arr[i]);
        }*/
            Log.e("PunchType", "type  " + punchType);
            Log.e("punchTypeShift", "type  " + punchTypeShift);
            Log.e("punchTypeBreak", "type  " + punchTypeBreak);


            if(punchTypeShift.equals("shift_start")){

                if (isAdded()) {
                    //  proSwipeBtn.setText("SWIPE TO END SHIFT");
                    proSwipeBtn.setText(getText(R.string.shiftend_btn));
                    breakSwipeBtn.setVisibility(View.VISIBLE);

                    awesome_btn_scanning.setText(R.string.shiftend_btn);
                }

            }else if(punchTypeShift.equals("shift_end")){

                if (isAdded()) {
                    breakSwipeBtn.setVisibility(View.GONE);
                    proSwipeBtn.setText(R.string.shiftstart_btn);

                    awesome_btn_scanning.setText(R.string.shiftstart_scan_btn);
                }
            }else{
                if (isAdded()) {
                    breakSwipeBtn.setVisibility(View.GONE);
                    proSwipeBtn.setText(R.string.shiftstart_btn);

                    awesome_btn_scanning.setText(getText(R.string.shiftstart_scan_btn));
                }
            }


            if(punchTypeBreak.equals("break_start")){
                if (isAdded()) {

                    breakSwipeBtn.setText(R.string.endbreak_btn);
                }

            }else if(punchTypeBreak.equals("break_end")){
                if (isAdded()) {
                    breakSwipeBtn.setText(R.string.startbreak_btn);
                }
            }else{
                if (isAdded()) {
                    breakSwipeBtn.setText(R.string.startbreak_btn);
                }
            }

        } else {
            if (isAdded()) {
                Log.e("PunchType", "type  " + punchType);
                isBreakChecked = false;
                breakSwipeBtn.setVisibility(View.GONE);

                awesome_btn_scanning.setText(R.string.shiftstart_scan_btn);
            }
        }

    }

    //1 minute = 60 seconds
    //1 hour = 60 x 60 = 3600 seconds
    //1 day = 3600 x 24 = 86400 seconds
    private void newCheckIn(String REMARK) {

        if (InternetConnection.checkConnection(getContext())) {

            progressBar.setVisibility(View.VISIBLE);


            // Prepare request params
            Map<String, String> params = new HashMap<>();
            System.out.println("checkinparams1: " + "user_id: " + user_id + " location_lat:" + currentLatitude + " location_long:" + currentLongitude + " PunchDate:" + currentTime + " PunchTime:" + todaysDateString + " QRCodeId:" + finalQRCodeID);
            System.out.println("PunchTime " + currentTime);
            System.out.println("Latitude " + currentLatitude);
            System.out.println("Longitude " + currentLongitude);
            System.out.println("PunchDate " + todaysDateString);
            System.out.println("Remark " + REMARK);
            System.out.println("punchType " + shift_status1);
            System.out.println("QRCodeId  " + finalQRCodeID);
            System.out.println("ImageData " + "");
            System.out.println("Location " + finalLocation);
            System.out.println("isScanEnable " + isScanEnable);
            System.out.println("CompanyId " + companyId);
            System.out.println("tenantId " + tenantId);

            params.put("AddedBy", user_id);
            params.put("EmpId", user_id);
            params.put("PunchTime", currentTime);
            params.put("Latitude", "" + currentLatitude);
            params.put("Longitude", "" + currentLongitude);
            params.put("PunchDate", todaysDateString);   // MM/DD/YYYY
            params.put("Remark", REMARK);
            params.put("TenantId", tenantId);
            params.put("CompanyId", companyId);
            params.put("punchType", shift_status1);
            params.put("Location", "" + finalLocation);

            if (isScanEnable) {
                params.put("QRCodeId", finalQRCodeID);
                params.put("ImageData", "");
            } else {
                params.put("QRCodeId", finalQRCodeID);
                params.put("ImageData", image);
            }

// Retrofit API call
            Call<CheckInResponse> call = apiInterface.checkIn(params);
            call.enqueue(new retrofit2.Callback<CheckInResponse>() {
                @Override
                public void onResponse(Call<CheckInResponse> call, retrofit2.Response<CheckInResponse> response) {
                    progressBar.setVisibility(View.GONE);

                    if (response.isSuccessful() && response.body() != null) {
                        CheckInResponse CheckInResponse = response.body();
                        String message = CheckInResponse.getMessage();
                        boolean status = CheckInResponse.isStatus();

                        CheckInResponse.Data obj = CheckInResponse.getData();
                        EmpId = obj.empId;
                        PunchTime = obj.punchTime;
                        Latitude = obj.latitude;
                        Longitude = obj.longitude;
                        PunchDate = obj.punchDate;
                        Remark = obj.remark;
                        punchType = obj.punchType;

                        if (punchType.equals("shift_start")) {
                            isBreakChecked = false;
                            proSwipeBtn.setText(getText(R.string.shiftend_btn));
                            breakSwipeBtn.setVisibility(View.VISIBLE);
                            breakSwipeBtn.setText(R.string.startbreak_btn);

                            new AlertDialog.Builder(getActivity())
                                    .setCancelable(false)
                                    .setMessage("" + message)
                                    .setPositiveButton(android.R.string.ok, null)
                                    .show();

                        } else if (punchType.equals("break_start")) {
                            isBreakChecked = true;
                            proSwipeBtn.setText(getText(R.string.shiftend_btn));
                            breakSwipeBtn.setVisibility(View.VISIBLE);
                            breakSwipeBtn.setText(R.string.endbreak_btn);

                            new AlertDialog.Builder(getActivity())
                                    .setCancelable(false)
                                    .setMessage("" + message)
                                    .setPositiveButton(android.R.string.ok, null)
                                    .show();

                        } else if (punchType.equals("break_end")) {
                            isBreakChecked = false;
                            proSwipeBtn.setText(getText(R.string.shiftend_btn));
                            breakSwipeBtn.setVisibility(View.VISIBLE);
                            breakSwipeBtn.setText(R.string.startbreak_btn);

                            new AlertDialog.Builder(getActivity())
                                    .setCancelable(false)
                                    .setMessage("" + message)
                                    .setPositiveButton(android.R.string.ok, null)
                                    .show();

                        } else if (punchType.equals("shift_end")) {
                            isBreakChecked = false;
                            proSwipeBtn.setText(getText(R.string.shiftend_btn));
                            breakSwipeBtn.setVisibility(View.VISIBLE);
                            breakSwipeBtn.setText(R.string.startbreak_btn);

                            new AlertDialog.Builder(getActivity())
                                    .setCancelable(false)
                                    .setMessage("" + message)
                                    .setPositiveButton(android.R.string.ok, null)
                                    .show();

                        } else {
                            isBreakChecked = false;
                            breakSwipeBtn.setVisibility(View.GONE);
                            proSwipeBtn.setText(getString(R.string.checkin_btn));

                            new AlertDialog.Builder(getActivity())
                                    .setCancelable(false)
                                    .setMessage("" + message)
                                    .setPositiveButton(android.R.string.ok, null)
                                    .show();
                        }

                        lastcheckin();

                    } else {
                        Log.e("RetrofitError", "Response not successful: " + response.message());
                    }
                }

                @Override
                public void onFailure(Call<CheckInResponse> call, Throwable t) {
                    progressBar.setVisibility(View.GONE);
                    Log.e("RetrofitError", "Failure: " + t.getMessage());
                }
            });


        } else {
            // ❌ No internet -> Show popup
            InternetConnectionDialog.showNoInternetDialog(getContext());
        }
    }

    /*private void checkin(String REMARK) {
        progressBar.setVisibility(View.VISIBLE);
        RequestQueue MyRequestQueue = Volley.newRequestQueue(getActivity());
        System.out.println("check in URL: " +baseUrl+ AppURLs.IN_PUNCH_API);
        System.out.println("REMARK  gettoing  : " + REMARK);
        System.out.println("REMARK  gettoing  : " + shift_status1);
        StringRequest stringRequest = new StringRequest(Request.Method.POST, baseUrl+AppURLs.IN_PUNCH_API, new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {
                System.out.println("Checkin Response = " + response);
                progressBar.setVisibility(View.GONE);
                try {
                    //JSONObject obj = new JSONObject(response);

                    JSONObject jsonObject = new JSONObject(response);
                    String message = jsonObject.getString("Message");
                    boolean status = jsonObject.getBoolean("Status");

                    JSONObject obj = jsonObject.getJSONObject("Data");
                    EmpId = obj.getString("EmpId");
                    PunchTime = obj.getString("PunchTime");
                    Latitude = obj.getString("Latitude");
                    Longitude = obj.getString("Longitude");
                    PunchDate = obj.getString("PunchDate");
                    Remark = obj.getString("Remark");
                    punchType = obj.getString("punchType");

                    if (punchType.equals("shift_start")) {
                        isBreakChecked = false;
                     //   proSwipeBtn.setText("SWIPE TO END SHIFT");
                        proSwipeBtn.setText(getText(R.string.shiftend_btn));
                        breakSwipeBtn.setVisibility(View.VISIBLE);
                        breakSwipeBtn.setText(R.string.startbreak_btn);
                        //proSwipeBtn.showResultIcon(true);
                        new AlertDialog.Builder(getActivity())
                                .setCancelable(false)
                                .setMessage(""+message)
                                .setPositiveButton(android.R.string.ok, new DialogInterface.OnClickListener() {
                                    public void onClick(DialogInterface dialog, int which) {
                                        //   finish();
                                        //current time shows
                                        //txt_date.setText("You Checked out at " + formattedDate);
                                    }
                                })
                                .show();

                    } else if (punchType.equals("break_start")) {
                        isBreakChecked = true;
                        proSwipeBtn.setText(getText(R.string.shiftend_btn));
                        breakSwipeBtn.setVisibility(View.VISIBLE);
                        breakSwipeBtn.setText(R.string.endbreak_btn);
                        //proSwipeBtn.showResultIcon(true);
                        new AlertDialog.Builder(getActivity())
                                .setCancelable(false)
                                .setMessage(""+message)
                                .setPositiveButton(android.R.string.ok, new DialogInterface.OnClickListener() {
                                    public void onClick(DialogInterface dialog, int which) {
                                        //   finish();
                                        //current time shows
                                        //txt_date.setText("You Checked out at " + formattedDate);
                                    }
                                })
                                .show();

                    } else if (punchType.equals("break_end")) {
                        isBreakChecked = false;
                        proSwipeBtn.setText(getText(R.string.shiftend_btn));
                        breakSwipeBtn.setVisibility(View.VISIBLE);
                        breakSwipeBtn.setText(R.string.startbreak_btn);
                       // proSwipeBtn.showResultIcon(true);
                        new AlertDialog.Builder(getActivity())
                                .setCancelable(false)
                                .setMessage(""+message)
                                .setPositiveButton(android.R.string.ok, new DialogInterface.OnClickListener() {
                                    public void onClick(DialogInterface dialog, int which) {
                                        //   finish();
                                        //current time shows
                                        //txt_date.setText("You Checked out at " + formattedDate);
                                    }
                                })
                                .show();

                    } else if (punchType.equals("shift_end")) {
                        isBreakChecked = false;
                        proSwipeBtn.setText(getText(R.string.shiftend_btn));
                        breakSwipeBtn.setVisibility(View.VISIBLE);
                        breakSwipeBtn.setText(R.string.startbreak_btn);
                        //proSwipeBtn.showResultIcon(true);
                        new AlertDialog.Builder(getActivity())
                                .setCancelable(false)
                                .setMessage(""+message)
                                .setPositiveButton(android.R.string.ok, new DialogInterface.OnClickListener() {
                                    public void onClick(DialogInterface dialog, int which) {
                                        //   finish();
                                        //current time shows
                                        //txt_date.setText("You Checked out at " + formattedDate);
                                    }
                                })
                                .show();

                    } else {
                        isBreakChecked = false;
                        breakSwipeBtn.setVisibility(View.GONE);
                       // proSwipeBtn.setText(R.string.shiftstart_btn);
                        proSwipeBtn.setText(getString(R.string.checkin_btn));

                        new AlertDialog.Builder(getActivity())
                                .setCancelable(false)
                                .setMessage(""+message)
                                .setPositiveButton(android.R.string.ok, new DialogInterface.OnClickListener() {
                                    public void onClick(DialogInterface dialog, int which) {
                                        //   finish();
                                        //current time shows
                                        //txt_date.setText("You Checked out at " + formattedDate);
                                    }
                                })
                                .show();

                    }

                    lastcheckin();

                } catch (JSONException e) {
                    e.printStackTrace();
                }


            }
        }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {
                Log.d("error", error.getMessage());
                //print("Failure (" + error.networkResponse.statusCode + ")");
            }
        }) {
            @Override
            protected Map<String, String> getParams() {
                Map<String, String> params = new HashMap<String, String>();
                System.out.println("checkinparams1: " + "user_id: " + user_id + " location_lat:" + currentLatitude + " location_long:" + currentLongitude + " PunchDate:" + currentTime+ " PunchTime:" + todaysDateString+ " QRCodeId:" + finalQRCodeID);
                System.out.println("checkinparams" + params.toString() + punchType);
                System.out.println("PunchTime " + currentTime);
                System.out.println("Latitude " + currentLatitude);
                System.out.println("Longitude " + currentLongitude);
                System.out.println("PunchDate " + todaysDateString);
                System.out.println("Remark " + REMARK);
                System.out.println("punchType " + shift_status1);
                System.out.println("QRCodeId  " + finalQRCodeID);
                System.out.println("ImageData " + "");
                System.out.println("Location " + finalLocation);
                System.out.println("isScanEnable " + isScanEnable);
                System.out.println("CompanyId " + companyId);
                System.out.println("tenantId " + tenantId);

                params.put("AddedBy", user_id);
                params.put("EmpId", user_id);
                params.put("PunchTime", currentTime);
                params.put("Latitude", "" + currentLatitude);
                params.put("Longitude", "" + currentLongitude);
                params.put("PunchDate", todaysDateString);   // MM/DD/YYYY
                params.put("Remark", REMARK);
                params.put("TenantId", tenantId);
                params.put("CompanyId", companyId);

                params.put("punchType", shift_status1);          //
                params.put("Location", "" + finalLocation);          //

                if(isScanEnable) {
                    params.put("QRCodeId", finalQRCodeID);
                    params.put("ImageData", "");
                }else{
                    params.put("QRCodeId", finalQRCodeID);
                    params.put("ImageData", image);
                }
                return params;
            }

            @Override
            public Map<String, String> getHeaders() throws AuthFailureError {
                Map<String, String> params = new HashMap<String, String>();
                params.put("content-type", "application/x-www-form-urlencoded");
                //params.put("content-Type", "application/json; charset=utf-8");
                //params.put("token", TOKEN);
                return params;
            }

            @Override
            protected VolleyError parseNetworkError(VolleyError volleyError) {
                //return super.parseNetworkError(volleyError);
                String json;
                if (volleyError.networkResponse != null && volleyError.networkResponse.data != null) {
                    try {
                        json = new String(volleyError.networkResponse.data,
                                HttpHeaderParser.parseCharset(volleyError.networkResponse.headers));
                    } catch (UnsupportedEncodingException e) {
                        return new VolleyError(e.getMessage());
                    }
                    return new VolleyError(json);
                }
                return volleyError;
            }
        };

        MyRequestQueue.add(stringRequest);
        stringRequest.setRetryPolicy(new DefaultRetryPolicy(
                30000,
                DefaultRetryPolicy.DEFAULT_MAX_RETRIES,
                DefaultRetryPolicy.DEFAULT_BACKOFF_MULT));

    }*/



    @Override
    public void onCreateOptionsMenu(Menu menu, MenuInflater inflater) {
        // TODO Add your menu entries here
        super.onCreateOptionsMenu(menu, inflater);
        menu.clear();
        inflater.inflate(R.menu.menu_main, menu);
    }

    @Override
    public void onPrepareOptionsMenu(Menu menu) {
        super.onPrepareOptionsMenu(menu);
        menu.clear();    //remove all items
        getActivity().getMenuInflater().inflate(R.menu.menu_main, menu);
    }

    @Override
    public void onLocationChanged(Location location) {
        if (location != null) {
            currentLatitude = location.getLatitude();
            currentLongitude = location.getLongitude();
            //Log.e("sdfsdfsf " + currentLatitude, "zdfsd " + currentLongitude);

            getAddress(currentLatitude, currentLongitude);
        }
    }

    private void getAddress(Double latitude, Double longitude) {

        String finalAddress = "";
        try {


            //  String newAddr = GetLocationAddressFromLatLong(getActivity(), latitude, longitude);


            try {
                List<Address> addresses = geocoder.getFromLocation(latitude, longitude, 1);
                if (addresses != null) {
                    Address returnedAddress = addresses.get(0);
                    StringBuilder strReturnedAddress = new StringBuilder("");

                    String city = addresses.get(0).getLocality();
                    String subLocality = addresses.get(0).getSubLocality();

                    for (int i = 0; i <= returnedAddress.getMaxAddressLineIndex(); i++) {
                        strReturnedAddress.append(returnedAddress.getAddressLine(i)).append("\n");
                    }

                    String currentAddress = strReturnedAddress.toString();


                    //    System.out.println("currentLat: " + latitude + " currentLng: " + longitude + " currentAddress: " + currentAddress);
                    //  System.out.println("Currentloction: " + city + " & subLocality: " + subLocality + " & Address: " + currentAddress);
                    //  Log.w("Currentloction", strReturnedAddress.toString());
                    finalLocation = strReturnedAddress.toString();

                } else {
                    //   Log.w("loction address", "No Address returned!");

                    finalLocation = "" + latitude + "+ " + longitude;
                }
            } catch (Exception e) {
                e.printStackTrace();
                //  Log.w("address", "Canont get Address!");
            }


            String newAddr = latitude + " + " + longitude;
            newAddr = newAddr.replaceAll("null", "");

            //  Log.e("Address", "add   " + newAddr);

        } catch (Exception e) {
            e.printStackTrace();
        }

    }





    @Override
    public void onStatusChanged(String provider, int status, Bundle extras) {

    }

    @Override
    public void onProviderEnabled(String provider) {

    }

    @Override
    public void onProviderDisabled(String provider) {

    }



    public void displayLocationProviderDialog(){
        new androidx.appcompat.app.AlertDialog.Builder(getActivity())
                .setMessage("Hmmm...To get the exact location, Please ensure device;s location is enabled in settings.")
                .setPositiveButton("Yes, Go Ahead", null)
                .setNegativeButton("No, Not now", null)
                .show();
    }

}
