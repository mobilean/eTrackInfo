package com.demo.eidinfo;

import static com.demo.eidinfo.AppURLs.PREFS_NAME;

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
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.demo.eidinfo.api.ApiClient;
import com.demo.eidinfo.api.ApiInterface;
import com.demo.eidinfo.model.LeaveSummaryResponse;
import com.demo.eidinfo.model.OdStatus;
import com.demo.eidinfo.model.ODReportVmlist;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.wdullaer.materialdatetimepicker.date.DatePickerDialog;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;

public class AddOnMainFragment extends Fragment implements DatePickerDialog.OnDateSetListener {

    /*List<Data> listOfBuyDetails = new ArrayList<Data>();
    List<Data> listOfBuyDetails1 = new ArrayList<Data>();*/
    OddStatusAdapter pAdapter;
    FloatingActionButton myFab;
    RecyclerView recyclerView;

    TextView txt_data;
    ProgressBar progressBar;
    String leave_id, leave_type, total_days, startday, endday;
    String user_id;
    ArrayList<String> leavetype = new ArrayList<>();
    ArrayList<String> total_dayslist = new ArrayList<>();
    ArrayList<String> startday_list = new ArrayList<>();
    ArrayList<String> endday_list = new ArrayList<>();
    ArrayList<String> leavetype_id_list = new ArrayList<>();
    ArrayList<String> status_list = new ArrayList<>();

    ArrayList<LeaveSummaryResponse> leaveSummaryResponseList = new ArrayList<>();

    String lastId = "0";
    String tenant_url, TOKEN, LeavesURL;
    boolean callapi = false;

    private int EmployeeId, EligibleLeaves, LeaveBalance, LeavesTaken, LeaveAllocationId;
    private String EmployeeNo, EmpName, FName, LName;
    ApiInterface apiInterface;
    TextView text_fromdate, text_todate;
    String dateSelection = "fromDate";
    Button btn_submit;
    String month = "";
    String year = "";

    LinearLayout layout;
//    MyApplicationClass myApplicationClass = (MyApplicationClass) getActivity().getApplicationContext();

    static String base_url;

    public AddOnMainFragment() {
    }

    public AddOnMainFragment(String base_url) {
        this.base_url = base_url;
    }

    @Override
    public View onCreateView(final LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        final View view = inflater.inflate(R.layout.layout_addon_main, container, false);
        callapi = false;

        MyApplicationClass myApplicationClass = (MyApplicationClass) requireContext().getApplicationContext();
        base_url = myApplicationClass.getBaseUrl();
        Log.e("baseUrl baseUrl baseUrl baseUrl ", "User " + base_url);

        SharedPreferences sharedPreferences = getActivity().getSharedPreferences(PREFS_NAME, 0); // 0 - for private mode
        user_id = sharedPreferences.getString("user_id", "");
        TOKEN = sharedPreferences.getString("TOKEN", "");
        tenant_url = sharedPreferences.getString("tenant_url", "");
        apiInterface = ApiClient.getClient(base_url).create(ApiInterface.class);
        progressBar = view.findViewById(R.id.progress_circular);
        progressBar.setVisibility(View.GONE);
        recyclerView = (RecyclerView) view.findViewById(R.id.recyclerview);
        txt_data = view.findViewById(R.id.txt_data);
        text_fromdate = view.findViewById(R.id.text_fromdate);
        text_todate = view.findViewById(R.id.text_todate);
        btn_submit = view.findViewById(R.id.btn_submit);

        Calendar c = Calendar.getInstance();
        year = c.get(Calendar.YEAR) + "";
        month = (c.get(Calendar.MONTH) + 1) + "";

        final LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
        linearLayoutManager.setOrientation(LinearLayoutManager.VERTICAL);
        recyclerView.setLayoutManager(linearLayoutManager);
        recyclerView.setItemAnimator(new DefaultItemAnimator());
        recyclerView.addItemDecoration(new ItemDecoration(10));
        layout = view.findViewById(R.id.layout);


        text_fromdate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                dateSelection = "fromDate";
                Calendar now = Calendar.getInstance();
                //  now.add(Calendar.DATE, -1);
                DatePickerDialog dpd = DatePickerDialog.newInstance(AddOnMainFragment.this, now.get(Calendar.YEAR), now.get(Calendar.MONTH), now.get(Calendar.DAY_OF_MONTH));
                // dpd.setMinDate(now.getTimeInMillis());
                dpd.show(getFragmentManager(), "Datepickerdialog");
            }
        });
        text_todate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                dateSelection = "toDate";
                Calendar now = Calendar.getInstance();
                DatePickerDialog dpd = DatePickerDialog.newInstance(AddOnMainFragment.this, now.get(Calendar.YEAR), now.get(Calendar.MONTH), now.get(Calendar.DAY_OF_MONTH));
                dpd.show(getFragmentManager(), "Datepickerdialog");
            }
        });
        btn_submit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (text_fromdate.getText().length() > 0) {
                    if (text_todate.getText().toString().length() > 0) {
                        getleave(user_id);
                    } else {
                        Toast.makeText(getActivity(), getText(R.string.alert_to_date_mr), Toast.LENGTH_SHORT).show();
                    }
                } else {
                    Toast.makeText(getActivity(), getText(R.string.alert_from_date_mr), Toast.LENGTH_SHORT).show();
                }

            }
        });
        myFab = (FloatingActionButton) view.findViewById(R.id.fab);
        myFab.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                Fragment fragment2 = new AddAddOnEntry(base_url);
                FragmentTransaction transaction2 = getActivity().getSupportFragmentManager().beginTransaction();
                transaction2.replace(R.id.frame_layout, fragment2);
                transaction2.commit();
            }
        });

        return view;
    }

    public String checkString(String str) {
        if (str != null) {
            return str;
        } else {
            return "";
        }
    }

    private void getleave(String lastId) {
        if (InternetConnection.checkConnection(getContext())) {
            progressBar.setVisibility(View.VISIBLE);
            Log.e("Todays Date ", "" + text_fromdate.getText().toString());
            Log.e("user_id ", "" + user_id);
            Log.e("leaveTypeId ", "" + text_todate.getText().toString());
            Call<OdStatus> call = apiInterface.getOdStatus(text_fromdate.getText().toString(), text_todate.getText().toString(), user_id);
            call.enqueue(new Callback<OdStatus>() {
                @Override
                public void onResponse(Call<OdStatus> call, retrofit2.Response<OdStatus> response) {
                    progressBar.setVisibility(View.GONE);
                    if (response.body().getStatus()) {

                        layout.setVisibility(View.VISIBLE);
                        List<ODReportVmlist> ODReportVmlistList = response.body().getData();
                        Log.e("Size of List", "siexe " + ODReportVmlistList.size());
                        recyclerView.setVisibility(View.VISIBLE);
                        pAdapter = new OddStatusAdapter(ODReportVmlistList);
                        recyclerView.setAdapter(pAdapter);
                        txt_data.setVisibility(View.GONE);
                        pAdapter.notifyDataSetChanged();
                    } else {
                        progressBar.setVisibility(View.GONE);
                        Toast.makeText(getActivity(), getText(R.string.try_after_sometime_mr), Toast.LENGTH_SHORT).show();
                    }
                }

                @Override
                public void onFailure(Call<OdStatus> call, Throwable t) {
                    progressBar.setVisibility(View.GONE);
                    Log.i("FeedError", "Error: " + t.toString());
                }

            });
        } else {
            InternetConnectionDialog.showNoInternetDialog(getContext());
        }
    }

    private void setData(ArrayList<LeaveSummaryResponse> leaveSummaryResponseList) {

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

        //String date = fm+"/"+fd+"/"+year;
        String date = year + "-" + fm + "-" + fd;
        if (dateSelection.equals("toDate")) {
            text_todate.setText(date);
        } else {
            text_fromdate.setText(date);
        }
    }


    public class OddStatusAdapter extends RecyclerView.Adapter<OddStatusAdapter.BuyViewHolder> {
        private List<ODReportVmlist> ODReportVmlistList;

        public OddStatusAdapter(List<ODReportVmlist> ODReportVmlistList) {
            this.ODReportVmlistList = ODReportVmlistList;
        }

        @NonNull
        @Override
        public OddStatusAdapter.BuyViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
            View itemview = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.layout_odstatus_row, viewGroup, false);

            return new OddStatusAdapter.BuyViewHolder(itemview);
        }

        @Override
        public void onBindViewHolder(OddStatusAdapter.BuyViewHolder buyViewHolder, int position) {
            try {

                String FromDate = ODReportVmlistList.get(position).getFromDate().toString();
                String[] SplitArray = FromDate.split("T");
                buyViewHolder.text_Date.setText(SplitArray[0]);

                String toDate = ODReportVmlistList.get(position).getToDate().toString();
                String[] SplitArray1 = toDate.split("T");
                buyViewHolder.text_Date_to.setText(SplitArray1[0]);

                buyViewHolder.text_place.setText(ODReportVmlistList.get(position).getTravelPlace());
                buyViewHolder.text_fromTime.setText(ODReportVmlistList.get(position).getFromTime());
                buyViewHolder.text_toTime.setText(ODReportVmlistList.get(position).getToTime());
                buyViewHolder.text_MngrStatus.setText(ODReportVmlistList.get(position).getManagerStatus());
                buyViewHolder.text_MngrRemark.setText(ODReportVmlistList.get(position).getManagerRemark());
                buyViewHolder.text_HrStatus.setText(ODReportVmlistList.get(position).getHrStatus());
                buyViewHolder.text_HrRemark.setText(ODReportVmlistList.get(position).getHrRemark());

            } catch (Exception E) {

            }
        }

        @Override
        public int getItemCount() {
            return ODReportVmlistList.size();
        }

        class BuyViewHolder extends RecyclerView.ViewHolder {
            TextView text_Date, text_place, text_fromTime, text_toTime, text_Date_to, text_MngrStatus, text_MngrRemark, text_HrStatus, text_HrRemark;

            BuyViewHolder(View itemView) {
                super(itemView);
                text_Date = itemView.findViewById(R.id.text_Date);
                text_place = itemView.findViewById(R.id.text_place);
                text_fromTime = itemView.findViewById(R.id.text_fromTime);
                text_toTime = itemView.findViewById(R.id.text_toTime);
                text_MngrStatus = itemView.findViewById(R.id.text_MngrStatus);
                text_MngrRemark = itemView.findViewById(R.id.text_MngrRemark);
                text_HrStatus = itemView.findViewById(R.id.text_HrStatus);
                text_HrRemark = itemView.findViewById(R.id.text_HrRemark);
                text_Date_to = itemView.findViewById(R.id.text_Date_to);

            }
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