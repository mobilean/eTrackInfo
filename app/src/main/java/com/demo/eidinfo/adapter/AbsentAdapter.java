package com.demo.eidinfo.adapter;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.demo.eidinfo.Admin.Model.AEmpData;
import com.demo.eidinfo.Admin.Model.PEmpData;
import com.demo.eidinfo.R;
import com.demo.eidinfo.model.DailyAttendance;

import java.util.List;

import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;

public class AbsentAdapter extends RecyclerView.Adapter<AbsentAdapter.ViewHolder>{
    List<AEmpData> dailyAttendanceList;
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

    public AbsentAdapter(Context context, List<AEmpData> dailyAttendanceList) {

        this.context = context;
        this.dailyAttendanceList = dailyAttendanceList;
        //this.context = context;

    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.layout_admin_absent_row, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(final ViewHolder viewHolder, @SuppressLint("RecyclerView") final int position) {

        viewHolder.text_empid.setText(dailyAttendanceList.get(position).getEmployeeNo());
        viewHolder.text_name.setText(dailyAttendanceList.get(position).getEmpName());
        viewHolder.text_deviceCode.setText(dailyAttendanceList.get(position).getDeviceCode());
        viewHolder.text_status.setText(dailyAttendanceList.get(position).getStatus());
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

        TextView text_status, text_dayofweek, text_day, text_deviceCode,text_name,text_empid,text_date;
        LinearLayout layout_complete;


        public ViewHolder(View itemView) {
            super(itemView);

            text_empid = (TextView) itemView.findViewById(R.id.text_empid);
            text_name = (TextView) itemView.findViewById(R.id.text_name);
            text_deviceCode = (TextView) itemView.findViewById(R.id.text_deviceCode);
            text_status = (TextView) itemView.findViewById(R.id.text_status);

        }

    }



}