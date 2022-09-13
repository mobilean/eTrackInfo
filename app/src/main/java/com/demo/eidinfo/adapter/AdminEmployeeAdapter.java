package com.demo.eidinfo.adapter;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.demo.eidinfo.Admin.AdminMainActivity;
import com.demo.eidinfo.Admin.Model.AdminEmpData;
import com.demo.eidinfo.R;
import com.demo.eidinfo.model.DailyAttendance;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;

public class AdminEmployeeAdapter extends RecyclerView.Adapter<AdminEmployeeAdapter.ViewHolder>{
    List<AdminEmpData> dailyAttendanceList;
    public Context context;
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

    public AdminEmployeeAdapter(Context context, List<AdminEmpData> dailyAttendanceList) {

        this.context = context;
        this.dailyAttendanceList = dailyAttendanceList;
        //this.context = context;

    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.layout_admin_emp_row, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(final ViewHolder viewHolder, @SuppressLint("RecyclerView") final int position) {

        viewHolder.text_empid.setText(dailyAttendanceList.get(position).getEmployeeNo());
        viewHolder.text_status.setText(dailyAttendanceList.get(position).getStatus());
        viewHolder.text_name.setText(dailyAttendanceList.get(position).getEmpName());
        viewHolder.text_department.setText(dailyAttendanceList.get(position).getDeptName());
        viewHolder.text_deviceCode.setText(dailyAttendanceList.get(position).getDeviceCode());
        viewHolder.text_contactNo.setText(dailyAttendanceList.get(position).getContactNo());
        viewHolder.text_contactNo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse("tel: "+dailyAttendanceList.get(position).getContactNo()));
                context.startActivity(intent);
            }
        });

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

        TextView text_status, text_department, text_type, text_deviceCode,text_name,text_empid,text_contactNo;
        LinearLayout layout_complete;


        public ViewHolder(View itemView) {
            super(itemView);
            text_status = (TextView) itemView.findViewById(R.id.text_status);
            text_empid = (TextView) itemView.findViewById(R.id.text_empid);
            text_name = (TextView) itemView.findViewById(R.id.text_name);
            text_department = (TextView) itemView.findViewById(R.id.text_department);
            text_deviceCode = (TextView) itemView.findViewById(R.id.text_deviceCode);
            text_contactNo = (TextView) itemView.findViewById(R.id.text_contactNo);


        }

    }


}