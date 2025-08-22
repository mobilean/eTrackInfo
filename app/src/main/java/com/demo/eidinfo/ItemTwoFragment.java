package com.demo.eidinfo;

import static com.demo.eidinfo.BasicAttendanceFragment.base_url;

import android.content.SharedPreferences;
import android.graphics.Rect;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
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

import com.demo.eidinfo.adapter.AttendanceAdapter;
import com.demo.eidinfo.api.ApiClient;
import com.demo.eidinfo.api.ApiInterface;
import com.demo.eidinfo.model.AttendaceData;
import com.demo.eidinfo.model.AttendanceVmlist;
import com.wdullaer.materialdatetimepicker.date.DatePickerDialog;

import org.json.JSONArray;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ItemTwoFragment extends Fragment implements DatePickerDialog.OnDateSetListener {
    ProgressBar progressBar;
    ApiInterface apiInterface;
    ArrayList<String> date_list = new ArrayList<>();
    ArrayList<String> in_time_data = new ArrayList<>();
    ArrayList<String> out_time_data = new ArrayList<>();
    AttendanceAdapter attendanceAdapter;
    ArrayList<String> day_of_mon = new ArrayList<>();
    RecyclerView recyclerView;
    String month = "";
    String year = "";
    TextView txt_no_data;
    JSONArray result;
    String user_id, startime, endtime,tenantId,companyId;
    int result_size = 5;
    TextView txt_data,text_fromdate,text_todate;
    String tenant_url, TOKEN, AttendanceUrl;
    private Spinner spinnerMonth, spinnerYear;
    String dateSelection="fromDate";
    Button btn_submit;
    SharedPreferences sharedPreferences;
    LinearLayout layout;
//    MyApplicationClass myApplicationClass = (MyApplicationClass) getActivity().getApplicationContext();
    public static ItemTwoFragment newInstance() {
        ItemTwoFragment fragment = new ItemTwoFragment(base_url);
        return fragment;
    }

    public ItemTwoFragment() {
    }

    String baseUrl;
    public ItemTwoFragment(String baseUrl) {
        this.baseUrl = baseUrl;
    }
    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        final View view = inflater.inflate(R.layout.fragment_two, container, false);

        MyApplicationClass myApplicationClass =  (MyApplicationClass) requireContext().getApplicationContext();
        baseUrl = myApplicationClass.getBaseUrl();
        Log.e("baseUrl baseUrl baseUrl baseUrl ", "User " + baseUrl);


        apiInterface = ApiClient.getClient(baseUrl).create(ApiInterface.class);
        sharedPreferences = getActivity().getSharedPreferences(AppURLs.PREFS_NAME, 0); // 0 - for private mode
        user_id = sharedPreferences.getString("user_id", "");
        companyId = sharedPreferences.getString("companyId", "");
        tenantId = sharedPreferences.getString("tenantId", "");

        Log.e("user_id ","111111"+user_id);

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



        List<String> list = new ArrayList<String>();
        list.clear();
        list.add("Select Year");
        for (int i = 0; i <= 25; i++) {
            String year = (i + 2000) + "";
            list.add(year);
        }





        recyclerView = (RecyclerView) view.findViewById(R.id.recyclerview);
        recyclerView.setHasFixedSize(true);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getActivity());
        recyclerView.setLayoutManager(linearLayoutManager);
        recyclerView.setHasFixedSize(true);
        recyclerView.setItemAnimator(new DefaultItemAnimator());
        recyclerView.addItemDecoration(new ItemDecoration(10));

        //populatedlist("USD",result_size);

        text_fromdate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                dateSelection = "fromDate";
                Calendar now = Calendar.getInstance();
                //  now.add(Calendar.DATE, -1);
                DatePickerDialog dpd = DatePickerDialog.newInstance(ItemTwoFragment.this, now.get(Calendar.YEAR), now.get(Calendar.MONTH), now.get(Calendar.DAY_OF_MONTH));
                // dpd.setMinDate(now.getTimeInMillis());
                dpd.show(getFragmentManager(), "Datepickerdialog");
            }
        });
        text_todate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                dateSelection = "toDate";
                Calendar now = Calendar.getInstance();
                DatePickerDialog dpd = DatePickerDialog.newInstance(ItemTwoFragment.this, now.get(Calendar.YEAR), now.get(Calendar.MONTH), now.get(Calendar.DAY_OF_MONTH));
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
                        Toast.makeText(getActivity(), getText(R.string.alert_to_date_mr), Toast.LENGTH_SHORT).show();
                    }
                }else {
                    Toast.makeText(getActivity(), getText(R.string.alert_from_date_mr), Toast.LENGTH_SHORT).show();
                }

            }
        });

        return view;
    }

    private void getAttendance() {
        if(InternetConnection.checkConnection(getContext())) {
            progressBar.setVisibility(View.VISIBLE);
            Log.e("Todays Date ", "" + text_fromdate.getText().toString());
            Log.e("user_id ", "" + user_id);
            Log.e("leaveTypeId ", "" + text_todate.getText().toString());
            Call<AttendaceData> call = apiInterface.getAttendance(text_fromdate.getText().toString(), text_todate.getText().toString(), user_id);
            call.enqueue(new Callback<AttendaceData>() {
                @Override
                public void onResponse(Call<AttendaceData> call, Response<AttendaceData> response) {
                    progressBar.setVisibility(View.GONE);
                    //
                    //
                    // Log.e("REsponse ","e "+response.body().size());
                    assert response.body() != null;
                    if (response.body().getStatus()) {
                        AttendaceData attendaceData = response.body();
                        List<AttendanceVmlist> attendanceVmlists = attendaceData.getData();
                        progressBar.setVisibility(View.GONE);
                        layout.setVisibility(View.VISIBLE);
                        attendanceAdapter = new AttendanceAdapter(getActivity(), attendanceVmlists);
                        recyclerView.setAdapter(attendanceAdapter);
                        attendanceAdapter.notifyDataSetChanged();
                    } else {
                        progressBar.setVisibility(View.GONE);
                        Toast.makeText(getActivity(), "" + response.body().getMessage(), Toast.LENGTH_SHORT).show();
                    }

                }

                @Override
                public void onFailure(Call<AttendaceData> call, Throwable t) {
                    Log.i("FeedError", "Error: " + t.toString());
                    progressBar.setVisibility(View.GONE);
                }

            });

        }else{
            InternetConnectionDialog.showNoInternetDialog(getContext());
        }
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

        String date = fm+"/"+fd+"/"+year;
        if(dateSelection.equals("toDate")){
            text_todate.setText(date);
        }else{
            text_fromdate.setText(date);
        }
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


            // Add top margin only for the first item to avoid double space between items
            if (parent.getChildLayoutPosition(view) == 0) {

            } else {
                outRect.top = 0;
            }
        }
    }
}
