package com.demo.eidinfo.adapter;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.demo.eidinfo.Admin.Model.LEmpData;
import com.demo.eidinfo.Admin.Model.PEmpData;
import com.demo.eidinfo.R;
import com.demo.eidinfo.model.DailyAttendance;

import java.util.List;

import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;

public class AdminLeaveAdapter extends RecyclerView.Adapter<AdminLeaveAdapter.ViewHolder>{
    List<LEmpData> dailyAttendanceList;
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

    public AdminLeaveAdapter(Context context, List<LEmpData> dailyAttendanceList) {

        this.context = context;
        this.dailyAttendanceList = dailyAttendanceList;
        //this.context = context;

    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.layout_admin_leave_row, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(final ViewHolder viewHolder, @SuppressLint("RecyclerView") final int position) {

        viewHolder.text_empno.setText(dailyAttendanceList.get(position).getEmployeeNo());
        viewHolder.text_reason.setText(dailyAttendanceList.get(position).getLeaveReason());
        viewHolder.text_name.setText(dailyAttendanceList.get(position).getEmpName());
        viewHolder.text_LeaveType.setText(dailyAttendanceList.get(position).getLeaveName());
        viewHolder.text_duration.setText(dailyAttendanceList.get(position).getDuration());
        viewHolder.text_mng_status.setText(dailyAttendanceList.get(position).getManagerStatus());
        viewHolder.text_hr_status.setText(dailyAttendanceList.get(position).getHrStatus());




        viewHolder.text_from_date.setText(getDate(dailyAttendanceList.get(position).getLeaveStartDate()));
        viewHolder.text_to_date.setText(getDate(dailyAttendanceList.get(position).getLeaveEndDate()));

    }

    public String getDate(String date){
        String[] splitArray = date.split("T");
        return splitArray[0];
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

        TextView text_duration, text_LeaveType, text_reason, text_to_date,text_name,text_empno,
                text_from_date,text_mng_status,text_hr_status;
        LinearLayout layout_complete;


        public ViewHolder(View itemView) {
            super(itemView);
            text_reason = (TextView) itemView.findViewById(R.id.text_reason);
            text_empno = (TextView) itemView.findViewById(R.id.text_empno);
            text_name = (TextView) itemView.findViewById(R.id.text_name);
            text_LeaveType = (TextView) itemView.findViewById(R.id.text_LeaveType);
            text_to_date = (TextView) itemView.findViewById(R.id.text_to_date);
            text_from_date = (TextView) itemView.findViewById(R.id.text_from_date);
            text_duration = (TextView) itemView.findViewById(R.id.text_duration);
            text_mng_status = (TextView) itemView.findViewById(R.id.text_mng_status);
            text_hr_status = (TextView) itemView.findViewById(R.id.text_hr_status);

        }

    }



}
