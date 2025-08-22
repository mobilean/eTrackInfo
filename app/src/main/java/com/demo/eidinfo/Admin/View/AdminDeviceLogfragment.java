package com.demo.eidinfo.Admin.View;

import android.content.SharedPreferences;
import android.graphics.Rect;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.demo.eidinfo.Admin.Model.Company;
import com.demo.eidinfo.Admin.Model.companyList;
import com.demo.eidinfo.AppURLs;
import com.demo.eidinfo.ItemTwoFragment;
import com.demo.eidinfo.R;
import com.demo.eidinfo.adapter.DeviceLogAdapter;
import com.demo.eidinfo.api.ApiClient;
import com.demo.eidinfo.api.ApiInterface;
import com.demo.eidinfo.model.DeviceLog;
import com.demo.eidinfo.model.DeviceLogData;
import com.wdullaer.materialdatetimepicker.date.DatePickerDialog;

import org.json.JSONArray;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class AdminDeviceLogfragment extends Fragment implements DatePickerDialog.OnDateSetListener {
    ProgressBar progressBar;
    ApiInterface apiInterface;
    ArrayList<String> date_list = new ArrayList<>();
    ArrayList<String> in_time_data = new ArrayList<>();
    ArrayList<String> out_time_data = new ArrayList<>();
    DeviceLogAdapter attendanceAdapter;
    ArrayList<String> day_of_mon = new ArrayList<>();
    RecyclerView recyclerView;
    String month = "";
    String year = "";
    TextView txt_no_data;
    JSONArray result;
    String user_id, startime, endtime,tenantId,companyId,CompanyId;
    int result_size = 5;
    TextView txt_data,text_fromdate,text_todate;
    String tenant_url, TOKEN, AttendanceUrl;
    private Spinner spinnerMonth, spinnerYear;
    String dateSelection="fromDate";
    Button btn_submit;
    SharedPreferences sharedPreferences;
    LinearLayout layout;
    Spinner spn_company;

    static String base_url;
    public AdminDeviceLogfragment(String base_url) {
        this.base_url = base_url;
    }

    public static ItemTwoFragment newInstance() {
        ItemTwoFragment fragment = new ItemTwoFragment(base_url);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        final View view = inflater.inflate(R.layout.layout_admin_devicelog, container, false);
        apiInterface = ApiClient.getClient(base_url).create(ApiInterface.class);
        sharedPreferences = getActivity().getSharedPreferences(AppURLs.PREFS_NAME, 0); // 0 - for private mode
        tenantId = sharedPreferences.getString("tenantId", "");
        CompanyId = sharedPreferences.getString("companyId","");
        user_id = sharedPreferences.getString("companyId","");
        spn_company = view.findViewById(R.id.spn_company);

        txt_data = view.findViewById(R.id.txt_data);
        progressBar = view.findViewById(R.id.progress_circular);
        progressBar.setVisibility(View.GONE);
        text_fromdate = view.findViewById(R.id.text_fromdate);
        text_todate = view.findViewById(R.id.text_todate);
        btn_submit = view.findViewById(R.id.btn_submit);
        layout = view.findViewById(R.id.layout);

        Calendar c = Calendar.getInstance();
        year = c.get(Calendar.YEAR) + "";
        month = (c.get(Calendar.MONTH) + 1) + "";

        getCompnayData();

        recyclerView = (RecyclerView) view.findViewById(R.id.recyclerview);
        recyclerView.setHasFixedSize(true);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getActivity());
        recyclerView.setLayoutManager(linearLayoutManager);
        recyclerView.setItemAnimator(new DefaultItemAnimator());
        recyclerView.addItemDecoration(new ItemDecoration(10));

        //populatedlist("USD",result_size);

        text_fromdate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                dateSelection = "fromDate";
                Calendar now = Calendar.getInstance();
                //  now.add(Calendar.DATE, -1);
                DatePickerDialog dpd = DatePickerDialog.newInstance(AdminDeviceLogfragment.this, now.get(Calendar.YEAR), now.get(Calendar.MONTH), now.get(Calendar.DAY_OF_MONTH));
                // dpd.setMinDate(now.getTimeInMillis());
                dpd.show(getFragmentManager(), "Datepickerdialog");
            }
        });
        text_todate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                dateSelection = "toDate";
                Calendar now = Calendar.getInstance();
                DatePickerDialog dpd = DatePickerDialog.newInstance(AdminDeviceLogfragment.this, now.get(Calendar.YEAR), now.get(Calendar.MONTH), now.get(Calendar.DAY_OF_MONTH));
                dpd.show(getFragmentManager(), "Datepickerdialog");
            }
        });
        btn_submit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if(text_fromdate.getText().length()>0){
                    if(text_todate.getText().toString().length()>0){
                        getAttendance();
                    }else{
                        Toast.makeText(getActivity(), "Please select To date.", Toast.LENGTH_SHORT).show();
                    }
                }else {
                    Toast.makeText(getActivity(), "Please select From date.", Toast.LENGTH_SHORT).show();
                }

            }
        });

        return view;
    }

    private void getAttendance() {
        progressBar.setVisibility(View.VISIBLE);
        Log.e("Todays Date ",""+text_fromdate.getText().toString());
        Log.e("user_id ",""+user_id);
        Log.e("leaveTypeId ",""+text_todate.getText().toString());
        Call<DeviceLog> call = apiInterface.getAdminDeviceLog(text_fromdate.getText().toString(),text_todate.getText().toString(),companyId);
        call.enqueue(new Callback<DeviceLog>() {
            @Override
            public void onResponse(Call<DeviceLog> call, Response<DeviceLog> response) {

                Log.e("REsponse ","e "+response.body());
                if(response.body().getStatus()) {
                    List<DeviceLogData> deviceLogData = new ArrayList<>();
                    deviceLogData.clear();
                    deviceLogData = response.body().getData();
                    if (deviceLogData.size() > 0) {

                        progressBar.setVisibility(View.GONE);
                        layout.setVisibility(View.VISIBLE);
                        attendanceAdapter = new DeviceLogAdapter(getActivity(), deviceLogData);
                        recyclerView.setAdapter(attendanceAdapter);
                        attendanceAdapter.notifyDataSetChanged();
                    } else {
                        layout.setVisibility(View.GONE);
                    }
                }else{
                    Toast.makeText(getContext(), "Something went wrong", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<DeviceLog> call, Throwable t) {
                Log.i("FeedError", "Error: " + t.toString());
                progressBar.setVisibility(View.GONE);
            }

        });


    }


    @Override
    public void onDateSet(DatePickerDialog view, int year, int monthOfYear, int dayOfMonth) {
        int month= monthOfYear+1;
        String fm=""+month;
        String fd=""+dayOfMonth;
        if(month<10){
            fm ="0"+month;
        }
        if (dayOfMonth<10){
            fd="0"+dayOfMonth;
        }

        String date = year+"-"+fm+"-"+fd;
        if(dateSelection.equals("toDate")){
            text_todate.setText(date);
        }else{
            text_fromdate.setText(date);
        }
    }
    private void getCompnayData() {
        Call<Company> call = apiInterface.getCompanyData(tenantId);
        call.enqueue(new Callback<Company>() {
            @Override
            public void onResponse(Call<Company> call, retrofit2.Response<Company> response) {

                Log.e("REsponse device", "e " + response.body());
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

                    spn_company.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                        @Override
                        public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {
                            //  Toast.makeText(getContext(), "Name "+diveiceNameList.get(i)+" ID "+diviceIdList.get(i), Toast.LENGTH_SHORT).show();
                            companyId = diviceIdList.get(i);
                        }

                        @Override
                        public void onNothingSelected(AdapterView<?> adapterView) {

                        }
                    });
                    Log.e("Comapny idf ", "id  " + diviceIdList.get(0));

                }
            }

            @Override
            public void onFailure(Call<Company> call, Throwable t) {
                Log.i("FeedError", "Error: " + t.toString());

            }

        });
    }
    public class ItemDecoration extends RecyclerView.ItemDecoration {

        private int space;

        public ItemDecoration(int space) {
            this.space = space;
        }

        @Override
        public void getItemOffsets(Rect outRect, View view,
                                   RecyclerView parent, RecyclerView.State state) {

           /* outRect.left = space;
            outRect.right = space;*/
          /*  outRect.top = space;
            outRect.bottom = space;*/

            // Add top margin only for the first item to avoid double space between items
            /*if (parent.getChildLayoutPosition(view) == 0) {
                outRect.top = space;
            } else {

            }*/
        }
    }
}

