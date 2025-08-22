package com.demo.eidinfo.Admin.View;

import static com.demo.eidinfo.AppURLs.PREFS_NAME;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;

import com.demo.eidinfo.Admin.Model.AdminDashboard;
import com.demo.eidinfo.Admin.Model.Company;
import com.demo.eidinfo.Admin.Model.companyList;
import com.demo.eidinfo.GlobalClass;
import com.demo.eidinfo.R;
import com.demo.eidinfo.api.ApiClient;
import com.demo.eidinfo.api.ApiInterface;
import com.wdullaer.materialdatetimepicker.date.DatePickerDialog;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;

import retrofit2.Call;
import retrofit2.Callback;

public class AdminHomeFragment extends Fragment implements DatePickerDialog.OnDateSetListener {
    SharedPreferences sharedPreferences;
    Spinner spn_company;
    TextView text_date, CompanyName, txt_total_employees, txt_total_present, txt_total_abscent,
            txt_birthday_count, txt_onLeave, txt_mobileApp;
    //AdminHomeViewmodel adminHomeViewmodel;
    String companyId = "";
    List<companyList> companyDataList;
    Button btn_Submit;
    String first_name, last_name, employee_id, user_id, organization, tenantId,CompanyId;
    ApiInterface apiInterface;
    LinearLayout layEmp, layPresent, layAbsent, layBirthday, lay_mobile, lay_leave;
    Date todaysDate;
    String todaysDateString;
    Bundle bundle;
    String getDate = "", getCompanyId = "";
    String base_url;
    public AdminHomeFragment(String base_url) {
        this.base_url =base_url;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        final View view = inflater.inflate(R.layout.layout_admin_home, container, false);
        sharedPreferences = getActivity().getSharedPreferences(PREFS_NAME, 0); // 0 - for private mode
        spn_company = view.findViewById(R.id.spn_company);
        text_date = view.findViewById(R.id.text_date);
        btn_Submit = view.findViewById(R.id.btn_Submit);
        txt_total_employees = view.findViewById(R.id.txt_total_employees);
        txt_total_present = view.findViewById(R.id.txt_total_present);
        txt_total_abscent = view.findViewById(R.id.txt_total_abscent);
        txt_birthday_count = view.findViewById(R.id.txt_birthday_count);
        txt_onLeave = view.findViewById(R.id.txt_onLeave);
        txt_mobileApp = view.findViewById(R.id.txt_mobileApp);
        layEmp = view.findViewById(R.id.layEmp);
        layPresent = view.findViewById(R.id.layPresent);
        layAbsent = view.findViewById(R.id.layAbsent);
        layBirthday = view.findViewById(R.id.layBirthday);
        lay_mobile = view.findViewById(R.id.lay_mobile);
        lay_leave = view.findViewById(R.id.lay_leave);

        user_id = sharedPreferences.getString("user_id", "");
        organization = sharedPreferences.getString("organization", "");
        first_name = sharedPreferences.getString("first_name", "");
        last_name = sharedPreferences.getString("last_name", "");
        employee_id = sharedPreferences.getString("employee_id", "");
        tenantId = sharedPreferences.getString("tenantId", "");
        CompanyId = sharedPreferences.getString("companyId","");
        Log.e("tenatant od ", "if  " + CompanyId);
        Log.e("tenatant od ", "if  " + base_url);
      //  MyApplicationClass myApplicationClass = (MyApplicationClass) getActivity().getApplicationContext();
        apiInterface = ApiClient.getClient(base_url).create(ApiInterface.class);



        todaysDateString = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date());
        Log.e("Todays Date ", "Date " + todaysDateString);
        bundle = new Bundle();
        bundle = this.getArguments();
        if (bundle != null) {
            getCompanyId = bundle.getString("companyId");
            getDate = bundle.getString("date");
            Log.e("hoem Data  "+getCompanyId,"Date "+getDate);

            text_date.setText(getDate);
            todaysDateString = getDate;
            getDashboardData(getCompanyId, getDate);
        }else{
            text_date.setText("" + todaysDateString);

        }

        getCompnayData();

        text_date.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Calendar now = Calendar.getInstance();
                DatePickerDialog dpd = DatePickerDialog.newInstance(AdminHomeFragment.this, now.get(Calendar.YEAR), now.get(Calendar.MONTH), now.get(Calendar.DAY_OF_MONTH));
                dpd.show(getFragmentManager(), "Datepickerdialog");
            }
        });

        btn_Submit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (!companyId.equals("")) {
                    if (text_date.getText().length() > 0) {
                        String date = text_date.getText().toString();
                        getDashboardData(companyId, date);
                    } else {
                        Toast.makeText(getActivity(), "Please select date..!!", Toast.LENGTH_SHORT).show();
                    }
                } else {
                    Toast.makeText(getActivity(), "Please select Company..!!", Toast.LENGTH_SHORT).show();
                }
            }
        });
        layEmp.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (!txt_total_employees.getText().equals("0")) {
                    bundle = new Bundle();
                    if (text_date.getText().length() > 0) {
                        bundle.putString("date", text_date.getText().toString());
                        bundle.putString("companyId", companyId);
                    } else {
                        bundle.putString("date", todaysDateString);
                        bundle.putString("companyId", companyId);
                    }
                    loadFragment(new TotalEmplyeesFragment(base_url), bundle);
                }
            }
        });

        layPresent.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (!txt_total_present.getText().equals("0")) {
                    bundle = new Bundle();
                    if (text_date.getText().length() > 0) {
                        bundle.putString("date", text_date.getText().toString());
                        bundle.putString("companyId", companyId);
                    } else {
                        bundle.putString("date", todaysDateString);
                        bundle.putString("companyId", companyId);
                    }
                    loadFragment(new PresentEmployeeFragment(base_url), bundle);
                }
            }
        });
        layAbsent.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (!txt_total_abscent.getText().equals("0")) {
                    bundle = new Bundle();
                    if (text_date.getText().length() > 0) {
                        bundle.putString("date", text_date.getText().toString());
                        bundle.putString("companyId", companyId);
                    } else {
                        bundle.putString("date", todaysDateString);
                        bundle.putString("companyId", companyId);
                    }
                    loadFragment(new AbsentEmployeeFragment(base_url), bundle);
                }
            }
        });
        layBirthday.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (!txt_birthday_count.getText().equals("0")) {
                    bundle = new Bundle();
                    if (text_date.getText().length() > 0) {
                        bundle.putString("date", text_date.getText().toString());
                        bundle.putString("companyId", companyId);
                    } else {
                        bundle.putString("date", todaysDateString);
                        bundle.putString("companyId", companyId);
                    }
                    loadFragment(new AdminBirthdayFragment(base_url), bundle);
                }
            }
        });
        lay_leave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (!txt_onLeave.getText().equals("0")) {
                    bundle = new Bundle();
                    if (text_date.getText().length() > 0) {
                        bundle.putString("date", text_date.getText().toString());
                        bundle.putString("companyId", companyId);
                    } else {
                        bundle.putString("date", todaysDateString);
                        bundle.putString("companyId", companyId);
                    }
                    loadFragment(new AdminLeaveFragment(base_url), bundle);
                }
            }
        });
        lay_mobile.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (!txt_mobileApp.getText().equals("0")) {
                    bundle = new Bundle();
                    if (text_date.getText().length() > 0) {
                        bundle.putString("date", text_date.getText().toString());
                        bundle.putString("companyId", companyId);
                    } else {
                        bundle.putString("date", todaysDateString);
                        bundle.putString("companyId", companyId);
                    }
                    loadFragment(new AdminMobileDeviceFragment(base_url), bundle);
                }
            }
        });

        return view;
    }

    private void getDashboardData(String companyId, String date) {
        Log.e("Comapn ", "id  " + companyId);
        Log.e("date ", "iddate  " + date);
        Call<AdminDashboard> call = apiInterface.getAdminDashboard(companyId, date);
        call.enqueue(new Callback<AdminDashboard>() {
            @Override
            public void onResponse(Call<AdminDashboard> call, retrofit2.Response<AdminDashboard> response) {

                Log.e("REsponse device", "e " + response.body());
                AdminDashboard adminDashboard = response.body();
                if (response.isSuccessful()) {

                    GlobalClass.setAdminDashboard(adminDashboard);

                    if (adminDashboard.getEmpStatus()) {
                        txt_total_employees.setText(adminDashboard.getEmpCount());
                    } else {
                        txt_total_employees.setText("0");
                    }

                    if (adminDashboard.getPEmpStatus()) {
                        int sum = Integer.valueOf(adminDashboard.getPEmpCount()) + Integer.valueOf(adminDashboard.getMEmpCount());
                        txt_total_present.setText(""+sum);
                    } else {
                        txt_total_present.setText("0");
                    }

                    if (adminDashboard.getAEmpStatus()) {
                        txt_total_abscent.setText(adminDashboard.getAEmpCount());
                    } else {
                        txt_total_abscent.setText("0");
                    }

                    if (adminDashboard.getBEmpStatus()) {
                        txt_birthday_count.setText(adminDashboard.getBEmpCount());
                    } else {
                        txt_birthday_count.setText("0");
                    }

                    if (adminDashboard.getLEmpStatus()) {
                        txt_onLeave.setText(adminDashboard.getLEmpCount());
                    } else {
                        txt_onLeave.setText("0");
                    }

                    if (adminDashboard.getMEmpStatus()) {
                        txt_mobileApp.setText(adminDashboard.getMEmpCount());
                    } else {
                        txt_mobileApp.setText("0");
                    }

                }
            }

            @Override
            public void onFailure(Call<AdminDashboard> call, Throwable t) {
                Log.i("FeedError", "Error: " + t.toString());

            }

        });

    }

    private void getCompnayData() {
        Call<Company> call = apiInterface.getCompanyData(tenantId);
        call.enqueue(new Callback<Company>() {
            @Override
            public void onResponse(Call<Company> call, retrofit2.Response<Company> response) {

                Log.e("REsponse device", "e " + response.body().getData());
                if (response.isSuccessful()) {
                    List<companyList> deviceListDataList = response.body().getData();
                    List<String> diviceIdList = new ArrayList<String>();
                    List<String> diveiceNameList = new ArrayList<String>();

                    for (int i = 0; i < deviceListDataList.size(); i++) {
                        diviceIdList.add(i, deviceListDataList.get(i).getCompanyId());
                        diveiceNameList.add(i, deviceListDataList.get(i).getCompanyName());
                    }

                    ArrayAdapter<String> dataAdapter = new ArrayAdapter<String>(getContext(), android.R.layout.simple_spinner_item, diveiceNameList);
                    dataAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
                    spn_company.setAdapter(dataAdapter);

                    if (!getCompanyId.equals("")) {
                        Log.e("Compnay Id ", "Id " + getCompanyId);
                        int id = 0;
                        for (int i = 0; i < diviceIdList.size(); i++) {
                            if (getCompanyId.equals(diviceIdList.get(i))) {
                                id = i;
                                break;
                            }
                        }
                        Log.e("id Id ", "Id " + id);
                        spn_company.setSelection(id);
                    }

                    spn_company.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                        @Override
                        public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {
                            //  Toast.makeText(getContext(), "Name "+diveiceNameList.get(i)+" ID "+diviceIdList.get(i), Toast.LENGTH_SHORT).show();
                            companyId = diviceIdList.get(i);
                            getDashboardData(companyId, todaysDateString);
                        }

                        @Override
                        public void onNothingSelected(AdapterView<?> adapterView) {

                        }
                    });
                    Log.e("Comapny idf ", "id  " + diviceIdList.get(0));
                    if (bundle == null) {
                        getDashboardData(diviceIdList.get(0), todaysDateString);
                    }
                }
            }

            @Override
            public void onFailure(Call<Company> call, Throwable t) {
                Log.i("FeedError", "Error: " + t.toString());

            }

        });
    }

    @Override
    public void onDateSet(DatePickerDialog view, int year, int monthOfYear, int dayOfMonth) {
        int month = monthOfYear + 1;
        String fm = "" + month;
        String fd = "" + dayOfMonth;
        if (month < 10) {
            fm = "0" + month;
        }
        if (dayOfMonth < 10) {
            fd = "0" + dayOfMonth;
        }


        // String date = fm + "/" + fd + "/" + year;
        String date = year + "-" + fm + "-" + fd;
        text_date.setText(date);

    }

    public void loadFragment(Fragment fragment, Bundle bundle) {
        FragmentManager fragmentManager = getActivity().getSupportFragmentManager();
        fragment.setArguments(bundle);
        fragmentManager.beginTransaction()
                .replace(R.id.frame_layout, fragment).commit();
    }
}
