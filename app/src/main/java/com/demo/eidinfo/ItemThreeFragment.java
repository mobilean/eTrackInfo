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
import com.demo.eidinfo.model.LeaveHistory;
import com.demo.eidinfo.model.LeaveReportVmlist;
import com.demo.eidinfo.model.LeaveSummaryResponse;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.wdullaer.materialdatetimepicker.date.DatePickerDialog;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;

public class ItemThreeFragment extends Fragment implements DatePickerDialog.OnDateSetListener {

    /*List<Data> listOfBuyDetails = new ArrayList<Data>();
    List<Data> listOfBuyDetails1 = new ArrayList<Data>();*/
    LeaveHistoryAdaptor pAdapter;
    FloatingActionButton myFab;
    RecyclerView recyclerView;
    LinearLayout layout;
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
    //  MyApplicationClass myApplicationClass = (MyApplicationClass) getActivity().getApplicationContext();

    static String base_url;

    public ItemThreeFragment() {
    }

    public ItemThreeFragment(String base_url) {
        this.base_url = base_url;
    }

    public static ItemThreeFragment newInstance() {
        ItemThreeFragment fragment = new ItemThreeFragment(base_url);
        return fragment;
    }

    @Override
    public View onCreateView(final LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        final View view = inflater.inflate(R.layout.activity_main_leave, container, false);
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
        layout = view.findViewById(R.id.layout);
        Calendar c = Calendar.getInstance();
        year = c.get(Calendar.YEAR) + "";
        month = (c.get(Calendar.MONTH) + 1) + "";

        final LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
        linearLayoutManager.setOrientation(LinearLayoutManager.VERTICAL);
        recyclerView.setLayoutManager(linearLayoutManager);
        recyclerView.setItemAnimator(new DefaultItemAnimator());
        recyclerView.addItemDecoration(new ItemDecoration(10));


        text_fromdate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                dateSelection = "fromDate";
                Calendar now = Calendar.getInstance();
                //  now.add(Calendar.DATE, -1);
                DatePickerDialog dpd = DatePickerDialog.newInstance(ItemThreeFragment.this, now.get(Calendar.YEAR), now.get(Calendar.MONTH), now.get(Calendar.DAY_OF_MONTH));
                // dpd.setMinDate(now.getTimeInMillis());
                dpd.show(getFragmentManager(), "Datepickerdialog");
            }
        });
        text_todate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                dateSelection = "toDate";
                Calendar now = Calendar.getInstance();
                DatePickerDialog dpd = DatePickerDialog.newInstance(ItemThreeFragment.this, now.get(Calendar.YEAR), now.get(Calendar.MONTH), now.get(Calendar.DAY_OF_MONTH));
                dpd.show(getFragmentManager(), "Datepickerdialog");
            }
        });
        btn_submit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (text_fromdate.getText().length() > 0) {
                    if (!text_todate.getText().toString().isEmpty()) {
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
                Fragment fragment2 = new AddLavesFragment(base_url);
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
            Log.e("URLLL ", "" + base_url);
            Call<LeaveHistory> call = apiInterface.getLeaveHistory(text_fromdate.getText().toString(), text_todate.getText().toString(), user_id);
            call.enqueue(new Callback<LeaveHistory>() {
                @Override
                public void onResponse(Call<LeaveHistory> call, retrofit2.Response<LeaveHistory> response) {
                    Log.e("REsponse ", "e " + response.body());
                    progressBar.setVisibility(View.GONE);
                    if (response.body().getStatus()) {
                        layout.setVisibility(View.VISIBLE);

                        List<LeaveReportVmlist> leaveHistoryList = response.body().getData();

                        recyclerView.setVisibility(View.VISIBLE);
                        pAdapter = new LeaveHistoryAdaptor(leaveHistoryList);
                        recyclerView.setAdapter(pAdapter);
                        txt_data.setVisibility(View.GONE);
                        pAdapter.notifyDataSetChanged();
                    } else {
                        layout.setVisibility(View.GONE);
                        Toast.makeText(getActivity(), "" + response.body().getMessage(), Toast.LENGTH_SHORT).show();
                    }
                }

                @Override
                public void onFailure(Call<LeaveHistory> call, Throwable t) {
                    progressBar.setVisibility(View.GONE);
                    layout.setVisibility(View.GONE);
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

        String date = fm + "/" + fd + "/" + year;
        if (dateSelection.equals("toDate")) {
            text_todate.setText(date);
        } else {
            text_fromdate.setText(date);
        }
    }


    public class LeaveHistoryAdaptor extends RecyclerView.Adapter<LeaveHistoryAdaptor.BuyViewHolder> {
        private List<LeaveReportVmlist> leaveHistoryList;

        public LeaveHistoryAdaptor(List<LeaveReportVmlist> leaveHistoryList) {
            this.leaveHistoryList = leaveHistoryList;
        }

        @NonNull
        @Override
        public BuyViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
            View itemview = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.activity_main_recycler_leave, viewGroup, false);

            return new BuyViewHolder(itemview);
        }

        @Override
        public void onBindViewHolder(BuyViewHolder buyViewHolder, int position) {
            try {

                String FromDate = leaveHistoryList.get(position).getLeaveStartDate().toString();
                String[] SplitArray = FromDate.split("T");
                buyViewHolder.text_fromDate.setText(SplitArray[0]);

                String toDate = leaveHistoryList.get(position).getLeaveEndDate().toString();
                String[] SplitToArray = toDate.split("T");
                buyViewHolder.text_ToDate.setText(SplitToArray[0]);

                buyViewHolder.text_LeaveType.setText(leaveHistoryList.get(position).getLeaveName());
                buyViewHolder.text_MngrStatus.setText(leaveHistoryList.get(position).getManagerStatus());
                buyViewHolder.text_MngrRemark.setText(leaveHistoryList.get(position).getManRemark());
                buyViewHolder.text_HrStatus.setText(leaveHistoryList.get(position).getHrStatus());
                buyViewHolder.text_HrRemark.setText(leaveHistoryList.get(position).getHrRemark());

            } catch (Exception E) {

            }
        }

        @Override
        public int getItemCount() {
            return leaveHistoryList.size();
        }

        class BuyViewHolder extends RecyclerView.ViewHolder {
            TextView text_fromDate, text_ToDate, text_LeaveType, text_MngrStatus, text_MngrRemark, text_HrStatus, text_HrRemark;

            BuyViewHolder(View itemView) {
                super(itemView);
                text_fromDate = itemView.findViewById(R.id.text_fromDate);
                text_ToDate = itemView.findViewById(R.id.text_ToDate);
                text_LeaveType = itemView.findViewById(R.id.text_LeaveType);
                text_MngrStatus = itemView.findViewById(R.id.text_MngrStatus);
                text_MngrRemark = itemView.findViewById(R.id.text_MngrRemark);
                text_HrStatus = itemView.findViewById(R.id.text_HrStatus);
                text_HrRemark = itemView.findViewById(R.id.text_HrRemark);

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




