package com.demo.eidinfo.adapter;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.demo.eidinfo.Admin.Model.MEmpData;
import com.demo.eidinfo.Admin.Model.PEmpData;
import com.demo.eidinfo.R;
import com.demo.eidinfo.model.DailyAttendance;

import java.util.List;

import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;

public class AdminMobileAdapter extends RecyclerView.Adapter<AdminMobileAdapter.ViewHolder>{
    List<MEmpData> dailyAttendanceList;
    private Context context;
    FragmentActivity activity;
    String href;
    private boolean isAdded = false;
    private boolean isConnected;
    String mOldMenu;
    String mMenu;
    RecyclerView recyclerView;
    DailyAttendance dailyAttendance;
    String categoryId, CategoryName;
    String link = "http://demo.cdicloud.in/wish/storage/services/";
    String name, address, mobileNo, date, time, amount, mode, status, dcharge, trasnId;

    public AdminMobileAdapter(Context context, List<MEmpData> dailyAttendanceList) {

        this.context = context;
        this.dailyAttendanceList = dailyAttendanceList;
        //this.context = context;

    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.layout_admin_mobile_row, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(final ViewHolder viewHolder, @SuppressLint("RecyclerView") final int position) {

        viewHolder.text_empno.setText(dailyAttendanceList.get(position).getEmployeeNo());
        viewHolder.text_name.setText(dailyAttendanceList.get(position).getEmpName());
        viewHolder.text_deviceCode.setText(dailyAttendanceList.get(position).getDeviceCode());
        viewHolder.text_company.setText(dailyAttendanceList.get(position).getCompanyName());
        viewHolder.text_latitude.setText(dailyAttendanceList.get(position).getLatitude());
        viewHolder.text_longitude.setText(dailyAttendanceList.get(position).getLongitude());
        viewHolder.text_time.setText(dailyAttendanceList.get(position).getPunchTime());
        viewHolder.text_punchStatus.setText(dailyAttendanceList.get(position).getPunchType());
        viewHolder.text_location.setText(dailyAttendanceList.get(position).getLocation());

        String[] splitArray = dailyAttendanceList.get(position).getPunchDate().split("T");
        viewHolder.text_date.setText(splitArray[0]);

    }


    @Override
    public int getItemViewType(int position) {
        return position;
    }

    @Override
    public int getItemCount() {
        return dailyAttendanceList.size();
    }


    public static class ViewHolder extends RecyclerView.ViewHolder {

        TextView text_company, text_dayofweek, text_day, text_deviceCode,text_name,text_empno,
                text_date,text_latitude,text_longitude,text_time,text_punchStatus,text_location;
        LinearLayout layout_complete;


        public ViewHolder(View itemView) {
            super(itemView);
            text_company = (TextView) itemView.findViewById(R.id.text_company);
            text_empno = (TextView) itemView.findViewById(R.id.text_empno);
            text_name = (TextView) itemView.findViewById(R.id.text_name);
            text_deviceCode = (TextView) itemView.findViewById(R.id.text_deviceCode);
            text_date = (TextView) itemView.findViewById(R.id.text_date);
            text_latitude = (TextView) itemView.findViewById(R.id.text_latitude);
            text_longitude = (TextView) itemView.findViewById(R.id.text_longitude);
            text_time = (TextView) itemView.findViewById(R.id.text_time);
            text_punchStatus = (TextView) itemView.findViewById(R.id.text_punchStatus);
            text_location = (TextView) itemView.findViewById(R.id.text_location);
            text_latitude = (TextView) itemView.findViewById(R.id.text_latitude);

        }

    }



}
