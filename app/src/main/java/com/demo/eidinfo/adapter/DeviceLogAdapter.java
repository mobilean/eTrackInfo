package com.demo.eidinfo.adapter;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.demo.eidinfo.R;
import com.demo.eidinfo.model.BasicAttendance;
import com.demo.eidinfo.model.DailyAttendance;
import com.demo.eidinfo.model.DeviceLog;
import com.demo.eidinfo.model.DeviceLogData;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;

public class DeviceLogAdapter  extends RecyclerView.Adapter<DeviceLogAdapter.ViewHolder>{
    List<DeviceLogData> deviceLogList;
    private Context context;
    FragmentActivity activity;
    String href;
    private boolean isAdded = false;
    private boolean isConnected;


    public DeviceLogAdapter(Context context, List<DeviceLogData> deviceLogList) {

        this.context = context;
        this.deviceLogList = deviceLogList;
        Log.e("deviceLogList","aaa "+deviceLogList.size());
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.layout_devicelog_row, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(final ViewHolder viewHolder, @SuppressLint("RecyclerView") final int position) {


        String dateString = deviceLogList.get(position).getADate();
        String[] separated = dateString.split("T");

        Log.e("DateTIme adapterv","aaa "+deviceLogList.get(position).getEmployeeNo());
       // viewHolder.textDate.setText(basicAttendanceList.get(position).getDate());
        viewHolder.textDeviceAcctId.setText(deviceLogList.get(position).getDeviceAccountId());
       // viewHolder.text_shift.setText(basicAttendanceList.get(position).getShiftName());
        viewHolder.textpunchDate.setText(separated[0]);
        viewHolder.textPunchTime.setText(deviceLogList.get(position).getATime());
        viewHolder.text_accessCardNo.setText(deviceLogList.get(position).getAccessCardNo());
        viewHolder.text_name.setText(deviceLogList.get(position).getEmpName());
        viewHolder.text_empid.setText(deviceLogList.get(position).getEmployeeNo());

    }


    @Override
    public int getItemViewType(int position) {
        return position;
    }

    @Override
    public int getItemCount() {
        return deviceLogList.size();
    }


    public static class ViewHolder extends RecyclerView.ViewHolder {

        TextView textDeviceAcctId, textDay, text_type, text_name,text_accessCardNo,textpunchDate,textPunchTime,text_empid;
        LinearLayout layout_complete;


        public ViewHolder(View itemView) {
            super(itemView);
            textDeviceAcctId = (TextView) itemView.findViewById(R.id.textDeviceAcctId);
           // textDay = (TextView) itemView.findViewById(R.id.textDay);
            text_name = (TextView) itemView.findViewById(R.id.text_name);
            text_accessCardNo = (TextView) itemView.findViewById(R.id.text_accessCardNo);
            text_empid = (TextView) itemView.findViewById(R.id.text_empid);
            textpunchDate = (TextView) itemView.findViewById(R.id.textpunchDate);
            textPunchTime = (TextView) itemView.findViewById(R.id.textPunchTime);
           // textHours = (TextView) itemView.findViewById(R.id.textHours);


        }

    }


}
