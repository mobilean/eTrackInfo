package com.demo.eidinfo.adapter;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.demo.eidinfo.R;
import com.demo.eidinfo.model.DailyAttendance;
import com.demo.eidinfo.model.LeaveType;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;

public class AttendanceAdapter extends RecyclerView.Adapter<AttendanceAdapter.ViewHolder>{
    List<DailyAttendance> dailyAttendanceList;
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

    public AttendanceAdapter(Context context, List<DailyAttendance> dailyAttendanceList) {

        this.context = context;
        this.dailyAttendanceList = dailyAttendanceList;
        //this.context = context;

    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.layout_attendance_row, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(final ViewHolder viewHolder, @SuppressLint("RecyclerView") final int position) {


        String strDate = dailyAttendanceList.get(position).getPunchDate();
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
        Date date = null;
        try {
            date = dateFormat.parse(strDate);
        } catch (ParseException e) {
            e.printStackTrace();
        }

        String formateDate = new SimpleDateFormat("dd-MMM-yyyy").format(date);

        Log.e("DateTIme adapterv","aaa "+dailyAttendanceList.get(position).getLatitude());
        viewHolder.text_date.setText(formateDate);
        viewHolder.text_empid.setText(dailyAttendanceList.get(position).getEmpId());
        viewHolder.text_name.setText(dailyAttendanceList.get(position).getEmpName());
        viewHolder.text_time.setText(dailyAttendanceList.get(position).getPunchTime());
        viewHolder.text_type.setText(dailyAttendanceList.get(position).getPunchType());
        viewHolder.text_location.setText(dailyAttendanceList.get(position).getLocation());
        viewHolder.text_remark.setText(dailyAttendanceList.get(position).getRemark());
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

        TextView text_date, text_time, text_type, text_location,text_name,text_empid,text_remark;
        LinearLayout layout_complete;


        public ViewHolder(View itemView) {
            super(itemView);
            text_date = (TextView) itemView.findViewById(R.id.text_date);
            text_empid = (TextView) itemView.findViewById(R.id.text_empid);
            text_name = (TextView) itemView.findViewById(R.id.text_name);
            text_time = (TextView) itemView.findViewById(R.id.text_time);
            text_type = (TextView) itemView.findViewById(R.id.text_type);
            text_location = (TextView) itemView.findViewById(R.id.text_location);
            text_remark = (TextView) itemView.findViewById(R.id.text_remark);


        }

    }


}
