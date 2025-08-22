package com.demo.eidinfo;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.demo.eidinfo.api.ApiClient;
import com.demo.eidinfo.api.ApiInterface;
import com.demo.eidinfo.model.LeaveResponse;
import com.demo.eidinfo.model.LeaveSummarymain;
import com.demo.eidinfo.model.LeaveTypeMain;
import com.demo.eidinfo.model.Leavesummarylist;
import com.demo.eidinfo.model.Leavetypelist;
import com.wdullaer.materialdatetimepicker.date.DatePickerDialog;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class AddLavesFragment extends Fragment implements DatePickerDialog.OnDateSetListener {
    ApiInterface apiInterface;
    Spinner spinnerLeaveType;
    List<Leavetypelist> leaveTypeList;
    String leaveTypeId = "", leaveTypename = "";
    TextView text_fromdate, text_todate;
    EditText edt_reason;
    Button btn_Submit;
    String dateSelection = "fromDate";
    SharedPreferences sharedPreferences;
    String user_id, applicationDate, startime, endtime, companyId, tenantId;
    private Calendar calendar;
    private SimpleDateFormat dateFormat;
    private String todaysDate;
    List<Leavesummarylist> leaveSummaryList;
    boolean leaveSummeryResponse = false;
    int isLossofPay = 0;
    float leaveBalance;
    RadioGroup radioGroupTo, radioGroup_from;
    String base_url;

    public AddLavesFragment(String base_url) {
        this.base_url = base_url;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        final View view = inflater.inflate(R.layout.layout_add_leave, container, false);

        spinnerLeaveType = view.findViewById(R.id.spinnerLeaveType);
        text_fromdate = view.findViewById(R.id.text_fromdate);
        text_todate = view.findViewById(R.id.text_todate);
        edt_reason = view.findViewById(R.id.edt_reason);
        btn_Submit = view.findViewById(R.id.btn_Submit);
        radioGroupTo = view.findViewById(R.id.radioGroupTo);
        radioGroup_from = view.findViewById(R.id.radioGroup_from);
        sharedPreferences = getActivity().getSharedPreferences(AppURLs.PREFS_NAME, 0); // 0 - for private mode
        user_id = sharedPreferences.getString("user_id", "");
        companyId = sharedPreferences.getString("companyId", "");
        tenantId = sharedPreferences.getString("tenantId", "");
        Log.e("user_id ", "111111" + user_id);
        Log.e("companyId ", "111111" + companyId);
        Log.e("tenantId ", "111111" + tenantId);
        calendar = Calendar.getInstance();
        dateFormat = new SimpleDateFormat("yyyy-MM-dd");
        todaysDate = dateFormat.format(calendar.getTime());
        // MyApplicationClass myApplicationClass = (MyApplicationClass) getActivity().getApplicationContext();
        Log.e("Todays Date ", "" + todaysDate);
        applicationDate = todaysDate;
        //  MyApplicationClass myApplicationClass = (MyApplicationClass) getActivity().getApplicationContext();
        apiInterface = ApiClient.getClient(base_url).create(ApiInterface.class);
        if (InternetConnection.checkConnection(getContext())) {
            getleaveData();
        } else {
            InternetConnectionDialog.showNoInternetDialog(getContext());
        }

        getLeaveType();
        btn_Submit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if(!text_fromdate.getText().toString().isEmpty()) {
                    if(text_todate.getText().toString().isEmpty()) {
                        if (edt_reason.getText().length() > 0) {
                            postLeave();
                        } else {
                            Toast.makeText(getActivity(), getText(R.string.leave_reason_msg_mr), Toast.LENGTH_SHORT).show();
                        }
                    }else{
                        Toast.makeText(getActivity(), getText(R.string.to_date_mr), Toast.LENGTH_SHORT).show();
                    }
                }else{
                    Toast.makeText(getActivity(), getText(R.string.from_date_mr), Toast.LENGTH_SHORT).show();
                }
            }
        });
        radioGroupTo.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(RadioGroup radioGroup, int i) {
                RadioButton radioButton = (RadioButton) radioGroup.findViewById(i);
            }
        });

        text_fromdate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                dateSelection = "fromDate";
                Calendar nowMinimum = Calendar.getInstance();
                DatePickerDialog dpd = DatePickerDialog.newInstance(
                        AddLavesFragment.this,
                        nowMinimum.get(Calendar.YEAR),
                        nowMinimum.get(Calendar.MONTH),
                        nowMinimum.get(Calendar.DAY_OF_MONTH));

                // dpd.setMinDate(nowMinimum); //today's date is minimum
                dpd.show(getFragmentManager(), "Datepickerdialog");
            }
        });
        text_todate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                dateSelection = "toDate";
                Calendar nowMinimum = Calendar.getInstance();
                DatePickerDialog dpd = DatePickerDialog.newInstance(
                        AddLavesFragment.this,
                        nowMinimum.get(Calendar.YEAR),
                        nowMinimum.get(Calendar.MONTH),
                        nowMinimum.get(Calendar.DAY_OF_MONTH));
                //dpd.setMinDate(nowMinimum); //today's date is minimum
                dpd.show(getFragmentManager(), "Datepickerdialog");
            }
        });

        return view;
    }

    private void getleaveData() {

        Call<LeaveSummarymain> call = apiInterface.getLeaveSummary(user_id);
        call.enqueue(new Callback<LeaveSummarymain>() {
            @Override
            public void onResponse(Call<LeaveSummarymain> call, retrofit2.Response<LeaveSummarymain> response) {

                if (response.body().getStatus()) {
                    Log.e("REsponse ", "leavese " + response.body());
                    leaveSummeryResponse = true;
                    leaveSummaryList = response.body().getData();
                } else {
                    leaveSummeryResponse = false;
                    // Toast.makeText(getContext(), getText(R.string.try_after_sometime_mr), Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<LeaveSummarymain> call, Throwable t) {
                Log.i("FeedError", "Error: " + t.toString());
            }

        });

    }

    private void postLeave() {
        if (InternetConnection.checkConnection(getContext())) {

            Log.e("Todays Date ", "" + 0);
            Log.e("user_id ", "" + user_id);
            Log.e("leaveTypeId ", "" + leaveTypeId);
            Log.e("text_fromdate ", "" + text_fromdate.getText().toString());
            Log.e("todaysDate ", "" + text_fromdate.getText().toString());
            Log.e("Duration ", "" + 1);
            Log.e("rsn ", "" + edt_reason.getText().toString());

            Log.e("CompnyId ", "" + companyId);
            Log.e("TenantId ", "" + tenantId);
            boolean radioButtonTo = false, radioButtonFrom = false, IsHalfDay, postLeave = true;
            String radioButtonToGetText = "", radioButtonFromText = "", StartHalf = "", EndHalf = "";
            double Duration = 0.0;
            int selectedIdTo = radioGroupTo.getCheckedRadioButtonId();
            int selectedIdFrom = radioGroup_from.getCheckedRadioButtonId();
            if (selectedIdFrom != -1) {
                radioButtonFrom = true;
                RadioButton radioButton = (RadioButton) radioGroup_from.findViewById(selectedIdFrom);
                radioButtonFromText = radioButton.getText().toString();
            }
            if (selectedIdTo != -1) {
                radioButtonTo = true;
                RadioButton radioButton = (RadioButton) radioGroupTo.findViewById(selectedIdTo);
                radioButtonToGetText = radioButton.getText().toString();
            }


        /*if (radioButtonTo) {// check which selected
            IsHalfDay = true;
        } else if (radioButtonFrom) {
            IsHalfDay = true;
        } else {
            IsHalfDay = false;
        }

        if (IsHalfDay) {
            Duration = 0.5;
            if (radioButtonFromText.length() > 0) {
                StartHalf = "First half";
                EndHalf = "First half";
            } else if (radioButtonToGetText.length() > 0) {
                StartHalf = "Second half";
                EndHalf = "Second half";
            }
        } else {
            Duration = 1.0;
            StartHalf = "First half";
            EndHalf = "Second half";
        }*/
            Log.e("From Datev ", "" + radioButtonFromText);
            Log.e("Tooo date ", "" + radioButtonToGetText);

            if (text_fromdate.getText().toString().equals(text_todate.getText().toString())) {//same date duration
                if (radioButtonFromText.equals(radioButtonToGetText)) {// if both same
                    if (radioButtonFromText.equals("First Half")) {// both first half
                        Duration = 0.5;
                        StartHalf = "First";
                        EndHalf = "Second";
                    } else if (radioButtonFromText.equals("Second Half")) {//both second half
                        Duration = 0.5;
                        StartHalf = "Second";
                        EndHalf = "Second";
                    }

                } else {
                    Duration = 1.0;
                    StartHalf = "First";
                    EndHalf = "Second";
                }
            } else {//date different


                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
                double dateDifference = 0;
                try {
                    Date date1 = simpleDateFormat.parse(text_fromdate.getText().toString());
                    Date date2 = simpleDateFormat.parse(text_todate.getText().toString());

                    dateDifference = printDifference(date1, date2);

                } catch (ParseException e) {
                    e.printStackTrace();
                }
                Log.e("dateDifference ", "" + dateDifference);

                if (radioButtonFromText.equals(radioButtonToGetText)) {// if both same
                    if (radioButtonFromText.equals("First Half")) {// both first half
                        Duration = 1 + dateDifference - 0.5;
                        StartHalf = "First";
                        EndHalf = "First";
                    } else if (radioButtonFromText.equals("Second Half")) {//both second half
                        Duration = 1 + dateDifference - 0.5;
                        StartHalf = "Second";
                        EndHalf = "Second";
                    }

                } else {//both different
                    if (radioButtonFromText.equals("First Half") && radioButtonToGetText.equals("First Half")) {// first half + second half
                        Duration = 1 + dateDifference - 0.5;
                        StartHalf = "First";
                        EndHalf = "Second";
                    } else if (radioButtonFromText.equals("First Half") && radioButtonToGetText.equals("Second Half")) {//second half + first half
                        Duration = 1 + dateDifference;
                        StartHalf = "First";
                        EndHalf = "Second";
                    } else if (radioButtonFromText.equals("Second Half") && radioButtonToGetText.equals("First Half")) {//second half + first half
                        Duration = 1 + dateDifference - 1;
                        StartHalf = "Second";
                        EndHalf = "Second";
                    } else if (radioButtonFromText.equals("Second Half") && radioButtonToGetText.equals("Second Half")) {//second half + first half
                        Duration = 1 + dateDifference - 0.5;
                        StartHalf = "Second";
                        EndHalf = "Second";
                    }
                }
            }

            if (Duration == 0.5) //check half day
                IsHalfDay = true;
            else
                IsHalfDay = false;


            if (leaveSummeryResponse) {
                for (int i = 0; i < leaveSummaryList.size(); i++) {
                    if (leaveSummaryList.get(i).getLeaveName().equals(leaveTypename)) {
                        if (leaveSummaryList.get(i).getLeaveBalance() > 0) {
                            isLossofPay = 0;
                        } else {
                            isLossofPay = 1;
                        }

                        if (Duration > leaveSummaryList.get(i).getLeaveBalance()) {
                            postLeave = false;
                            Toast.makeText(getActivity(), getString(R.string.pending_leaves_mr, leaveSummaryList.get(i).getLeaveBalance().toString()), Toast.LENGTH_SHORT).show();
                        } else {
                            postLeave = true;
                        }
                    }
                }
            } else {
                Toast.makeText(getActivity(), "", Toast.LENGTH_SHORT).show();
            }
            Log.e("user_id ", "" + user_id);
            Log.e("leaveTypeId ", "" + leaveTypeId);
            Log.e("text_fromdate ", "" + text_fromdate.getText().toString());
            Log.e("LeaveEndDate ", "" + text_todate.getText().toString());
            Log.e("todaysDate ", "" + todaysDate);
            Log.e("rsn ", "" + edt_reason.getText().toString());

            Log.e("CompnyId ", "" + companyId);
            Log.e("TenantId ", "" + tenantId);
            Log.e("postLeave ", "" + postLeave);
            Log.e("isLOssof ", "" + isLossofPay);
            Log.e("IsHalfDay ", "" + IsHalfDay);
            Log.e("StartHalf ", "" + StartHalf);
            Log.e("EndHalf ", "" + EndHalf);
            Log.e("Duration ", "" + Duration);

            HashMap<String, String> map = new HashMap<String, String>();
            map.put("LeaveApplicationId", "1");
            map.put("EmpId", "" + user_id);
            map.put("LeaveTypeId", "" + leaveTypeId);
            map.put("LeaveDate", "" + text_fromdate.getText().toString());
            map.put("LeaveEndDate", "" + text_todate.getText().toString());
            map.put("ApplicationDate", "" + todaysDate);
            map.put("Duration", "" + Duration);
            map.put("LeaveReason", "" + edt_reason.getText().toString());
            map.put("IsLossofPay", "" + isLossofPay);
            map.put("CompanyId", "" + companyId);
            map.put("TenantId", "" + tenantId);
            map.put("IsHalfDay", "" + IsHalfDay);
            map.put("StartHalf", "" + StartHalf);
            map.put("EndHalf", "" + EndHalf);


            if (postLeave) {
                if (leaveSummaryList.get(0).getLeaveBalance() > 0) {
                    Call<LeaveResponse> call = apiInterface.postLeave(map);

                    call.enqueue(new Callback<LeaveResponse>() {
                        @Override
                        public void onResponse(Call<LeaveResponse> call, Response<LeaveResponse> response) {

                            Log.e("REsponse ", "e " + response.body().getStatus());
                            Log.e("REsponse ", "e " + response.body().getMessage());


                            if (response.body().getStatus()) {
                                Toast.makeText(getActivity(), getText(R.string.toast_leave_apply_mr), Toast.LENGTH_SHORT).show();
                                text_todate.setText("");
                                text_fromdate.setText("");
                                edt_reason.setText("");
                            } else {
                                Toast.makeText(getActivity(), "" + response.body().getMessage(), Toast.LENGTH_SHORT).show();
                            }
                        }

                        @Override
                        public void onFailure(Call<LeaveResponse> call, Throwable t) {
                            Log.i("FeedError", "Error: " + t.toString());
                        }

                    });
                }
            } else {
                Toast.makeText(getActivity(), getText(R.string.zero_leave_bal_mr), Toast.LENGTH_SHORT).show();
            }
        } else {
            InternetConnectionDialog.showNoInternetDialog(getContext());
        }
    }


    private void getLeaveType() {
        Call<LeaveTypeMain> call = apiInterface.getLeaveType(companyId, tenantId);
        call.enqueue(new Callback<LeaveTypeMain>() {
            @Override
            public void onResponse(Call<LeaveTypeMain> call, Response<LeaveTypeMain> response) {

                Log.e("REsponse ", "e " + response.body());
                leaveTypeList = response.body().getLeavetypelist();


                final String[] ltypeName = new String[leaveTypeList.size()];
                final String[] ltypeId = new String[leaveTypeList.size()];
                final String[] typeType = new String[leaveTypeList.size()];

                for (int i = 0; i < leaveTypeList.size(); i++) {
                    ltypeId[i] = leaveTypeList.get(i).getLeaveID();
                    ltypeName[i] = leaveTypeList.get(i).getLeaveName();
                    typeType[i] = leaveTypeList.get(i).getLeaveType();
                }

                ArrayAdapter<String> dataAdapter = new ArrayAdapter<String>(getActivity(), android.R.layout.simple_spinner_item, ltypeName);
                dataAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
                spinnerLeaveType.setAdapter(dataAdapter);

                spinnerLeaveType.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                    @Override
                    public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {
                        leaveTypeId = ltypeId[i];
                        leaveTypename = ltypeName[i];
                        Log.e("SPoinnerr name ", "Name " + leaveTypeId);

                    }

                    @Override
                    public void onNothingSelected(AdapterView<?> adapterView) {

                    }
                });

            }

            @Override
            public void onFailure(Call<LeaveTypeMain> call, Throwable t) {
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
        if (dateSelection.equals("toDate")) {
            text_todate.setText(date);
        } else {
            text_fromdate.setText(date);
        }
    }

    public double printDifference(Date startDate, Date endDate) {
        //milliseconds
        long different = endDate.getTime() - startDate.getTime();

        System.out.println("startDate : " + startDate);
        System.out.println("endDate : " + endDate);
        System.out.println("different : " + different);

        long secondsInMilli = 1000;
        long minutesInMilli = secondsInMilli * 60;
        long hoursInMilli = minutesInMilli * 60;
        long daysInMilli = hoursInMilli * 24;

        long elapsedDays = different / daysInMilli;
        different = different % daysInMilli;

        long elapsedHours = different / hoursInMilli;
        different = different % hoursInMilli;

        long elapsedMinutes = different / minutesInMilli;
        different = different % minutesInMilli;

        long elapsedSeconds = different / secondsInMilli;

       /* System.out.printf(
                "%d days, %d hours, %d minutes, %d seconds%n",
                elapsedDays, elapsedHours, elapsedMinutes, elapsedSeconds);*/

        return elapsedDays;
    }
}
