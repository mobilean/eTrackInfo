package com.demo.eidinfo.adapter;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.demo.eidinfo.Admin.Model.AdminEmpData;
import com.demo.eidinfo.Admin.Model.PEmpData;
import com.demo.eidinfo.R;
import com.demo.eidinfo.model.DailyAttendance;

import java.util.List;

import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;

public class AdminPresentAdapter extends RecyclerView.Adapter<AdminPresentAdapter.ViewHolder>{
    List<PEmpData> dailyAttendanceList;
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

    public AdminPresentAdapter(Context context, List<PEmpData> dailyAttendanceList) {

        this.context = context;
        this.dailyAttendanceList = dailyAttendanceList;
        //this.context = context;

    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.layout_admin_present_row, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(final ViewHolder viewHolder, @SuppressLint("RecyclerView") final int position) {

        viewHolder.text_empid.setText(dailyAttendanceList.get(position).getEmployeeNo());
        viewHolder.text_day.setText(dailyAttendanceList.get(position).getDay());
        viewHolder.text_name.setText(dailyAttendanceList.get(position).getEmpName());
        viewHolder.text_dayofweek.setText(dailyAttendanceList.get(position).getDayofWeek());
        viewHolder.text_deviceCode.setText(dailyAttendanceList.get(position).getDeviceCode());
        viewHolder.text_time.setText(dailyAttendanceList.get(position).getPunchTime());

        String[] splitArray = dailyAttendanceList.get(position).getDate().split("T");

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

        TextView text_time, text_dayofweek, text_day, text_deviceCode,text_name,text_empid,text_date;
        LinearLayout layout_complete;


        public ViewHolder(View itemView) {
            super(itemView);
            text_day = (TextView) itemView.findViewById(R.id.text_day);
            text_empid = (TextView) itemView.findViewById(R.id.text_empid);
            text_name = (TextView) itemView.findViewById(R.id.text_name);
            text_dayofweek = (TextView) itemView.findViewById(R.id.text_dayofweek);
            text_deviceCode = (TextView) itemView.findViewById(R.id.text_deviceCode);
            text_date = (TextView) itemView.findViewById(R.id.text_date);
            text_time = (TextView) itemView.findViewById(R.id.text_time);

        }

    }



}
