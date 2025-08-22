package com.demo.eidinfo;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.demo.eidinfo.api.ApiClient;
import com.demo.eidinfo.api.ApiInterface;
import com.demo.eidinfo.model.LeaveResponse;
import com.demo.eidinfo.model.Leavetypelist;
import com.wdullaer.materialdatetimepicker.date.DatePickerDialog;
import com.wdullaer.materialdatetimepicker.time.TimePickerDialog;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class AddAddOnEntry extends Fragment implements DatePickerDialog.OnDateSetListener, TimePickerDialog.OnTimeSetListener {
    ApiInterface apiInterface;
    Spinner spinnerLeaveType;
    List<Leavetypelist> leaveTypeList;
    String leaveTypeId = "";
    TextView text_travelDate, text_fromTime, text_toTime, text_travelToDate;
    EditText edt_travelReason, edt_travelPlace, text_desc;
    Button btn_Submit;
    String dateSelection = "fromDate";
    String timeSelection = "fromTime";
    SharedPreferences sharedPreferences;
    String user_id, applicationDate, startime, endtime, companyId, tenantId;
    private Calendar calendar;
    private SimpleDateFormat dateFormat;
    TimePickerDialog timePickerDialog;
    private String todaysDate;
    String base_url;

    public AddAddOnEntry(String base_url) {
        this.base_url = base_url;
    }


    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        final View view = inflater.inflate(R.layout.layout_add_addon, container, false);


        edt_travelPlace = view.findViewById(R.id.edt_travelPlace);
        text_travelDate = view.findViewById(R.id.text_travelDate);
        text_travelToDate = view.findViewById(R.id.text_travelToDate);
        text_fromTime = view.findViewById(R.id.text_fromTime);
        text_toTime = view.findViewById(R.id.text_toTime);
        edt_travelReason = view.findViewById(R.id.edt_travelReason);
        text_desc = view.findViewById(R.id.text_desc);
        btn_Submit = view.findViewById(R.id.btn_Submit);


        sharedPreferences = getActivity().getSharedPreferences(AppURLs.PREFS_NAME, 0); // 0 - for private mode
        user_id = sharedPreferences.getString("user_id", "");
        companyId = sharedPreferences.getString("companyId", "");
        tenantId = sharedPreferences.getString("tenantId", "");
        Log.e("user_id ", "111111" + user_id);
        calendar = Calendar.getInstance();
        dateFormat = new SimpleDateFormat("MM/dd/yyyy");
        todaysDate = dateFormat.format(calendar.getTime());

        Log.e("Todays Date ", "" + todaysDate);
        applicationDate = todaysDate;
        //MyApplicationClass myApplicationClass = (MyApplicationClass) getActivity().getApplicationContext();
        apiInterface = ApiClient.getClient(base_url).create(ApiInterface.class);


        text_fromTime.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                timeSelection = "fromTime";
                Calendar now = Calendar.getInstance();
                TimePickerDialog timePickerDialog = TimePickerDialog.newInstance(AddAddOnEntry.this, now.get(Calendar.HOUR_OF_DAY), now.get(Calendar.MINUTE), false);
                timePickerDialog.show(getFragmentManager(), "TimePickerDialog");
            }
        });
        text_toTime.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                timeSelection = "toTime";
                Calendar now = Calendar.getInstance();
                TimePickerDialog timePickerDialog = TimePickerDialog.newInstance(AddAddOnEntry.this, now.get(Calendar.HOUR_OF_DAY), now.get(Calendar.MINUTE), false);
                timePickerDialog.show(getFragmentManager(), "TimePickerDialog");
            }
        });
        btn_Submit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                postAddOnEntry();
            }
        });

        text_travelDate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                dateSelection = "fromDate";
                Calendar nowMinimum = Calendar.getInstance();
                DatePickerDialog dpd = DatePickerDialog.newInstance(
                        AddAddOnEntry.this,
                        nowMinimum.get(Calendar.YEAR),
                        nowMinimum.get(Calendar.MONTH),
                        nowMinimum.get(Calendar.DAY_OF_MONTH));

                // dpd.setMinDate(nowMinimum); //today's date is minimum
                dpd.show(getFragmentManager(), "Datepickerdialog");
            }
        });
        text_travelToDate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                dateSelection = "toDate";
                Calendar nowMinimum = Calendar.getInstance();
                DatePickerDialog dpd = DatePickerDialog.newInstance(
                        AddAddOnEntry.this,
                        nowMinimum.get(Calendar.YEAR),
                        nowMinimum.get(Calendar.MONTH),
                        nowMinimum.get(Calendar.DAY_OF_MONTH));

                //dpd.setMinDate(nowMinimum); //today's date is minimum
                dpd.show(getFragmentManager(), "Datepickerdialog");
            }
        });

        return view;
    }

    private void postAddOnEntry() {

        Log.e("Todays Date ", "" + 0);
        Log.e("user_id ", "" + user_id);
        Log.e("leaveTypeId ", "" + leaveTypeId);
        Log.e("text_fromdate ", "" + text_travelDate.getText().toString());
        Log.e("todaysDate ", "" + todaysDate);
        Log.e("Duration ", "" + 1);
        Log.e("rsn ", "" + text_desc.getText().toString());
        Log.e("isLOssof ", "" + 1);
        Log.e("timete ", "" + text_fromTime.getText().toString());
        Log.e("yime ", "" + text_toTime.getText().toString());
        if (InternetConnection.checkConnection(getContext())) {
            if (edt_travelPlace.getText().length() > 0) {
                if (text_travelDate.getText().length() > 0) {
                    if (text_fromTime.getText().length() > 0) {
                        if (edt_travelReason.getText().length() > 0) {
                            if (text_desc.getText().length() > 0) {

                                Call<LeaveResponse> call = apiInterface.postAddOnEntry(user_id, edt_travelPlace.getText().toString(), text_travelDate.getText().toString(), text_travelToDate.getText().toString(), edt_travelReason.getText().toString(),
                                        text_desc.getText().toString(), text_fromTime.getText().toString(), text_toTime.getText().toString(), "0");
                                call.enqueue(new Callback<LeaveResponse>() {
                                    @Override
                                    public void onResponse(Call<LeaveResponse> call, Response<LeaveResponse> response) {

                                        Log.e("REsponse ", "e " + response.body());
                                        if (response.body().getStatus()) {
                                            Toast.makeText(getActivity(), getText(R.string.added_successfully_mr), Toast.LENGTH_SHORT).show();
                                            edt_travelPlace.setText("");
                                            text_travelDate.setText("");
                                            text_fromTime.setText("");
                                            text_toTime.setText("");
                                            edt_travelReason.setText("");
                                            text_desc.setText("");
                                            text_desc.setText("");
                                            text_travelToDate.setText("");
                                        } else {
                                            Toast.makeText(getActivity(), getText(R.string.try_after_sometime_mr), Toast.LENGTH_SHORT).show();
                                        }
                                    }

                                    @Override
                                    public void onFailure(Call<LeaveResponse> call, Throwable t) {
                                        Log.i("FeedError", "Error: " + t.toString());
                                    }

                                });
                            } else {
                                Toast.makeText(getActivity(), getText(R.string.alert_travel_place_mr), Toast.LENGTH_SHORT).show();
                            }
                        } else {
                            Toast.makeText(getActivity(), getText(R.string.alert_travel_place_mr), Toast.LENGTH_SHORT).show();
                        }
                    } else {
                        Toast.makeText(getActivity(), getText(R.string.alert_travel_time_mr), Toast.LENGTH_SHORT).show();
                    }
                } else {
                    Toast.makeText(getActivity(), getText(R.string.alert_travel_reason_mr), Toast.LENGTH_SHORT).show();
                }
            } else {
                Toast.makeText(getActivity(), getText(R.string.alert_description_mr), Toast.LENGTH_SHORT).show();
            }
        } else {
            InternetConnectionDialog.showNoInternetDialog(getContext());
        }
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
        if (dateSelection.equals("fromDate")) {
            text_travelDate.setText(date);
        } else {
            text_travelToDate.setText(date);
        }

    }

    @Override
    public void onTimeSet(TimePickerDialog view, int hourOfDay, int minute, int second) {
        String time;/* = "Time: "+hourOfDay+"h"+minute+"m"+second;*/

        if (hourOfDay == 0) {
            if (minute < 10) {
                time = "" + (hourOfDay + 12) + " : 0" + minute + " am";

            } else {
                time = "" + (hourOfDay + 12) + " : " + minute + " am";

            }
        } else if (hourOfDay > 12) {
            if (minute < 10) {
                time = "" + (hourOfDay - 12) + " : 0" + minute + " pm";

            } else {
                time = "" + (hourOfDay - 12) + " : " + minute + " pm";

            }
        } else if (hourOfDay == 12) {
            if (minute < 10) {
                time = "" + (hourOfDay) + " : 0" + minute + " pm";

            } else {
                time = "" + (hourOfDay) + " : " + minute + " pm";

            }
        } else {
            if (minute < 10) {
                time = "" + (hourOfDay) + " : " + minute + " am";

            } else {
                time = "" + (hourOfDay) + " : " + minute + " am";

            }
        }

        if (timeSelection.equals("fromTime")) {
            text_fromTime.setText(time);
        } else if (timeSelection.equals("toTime")) {
            text_toTime.setText(time);
        }

    }
}
