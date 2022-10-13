package com.demo.eidinfo.adapter;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;

import com.demo.eidinfo.R;
import com.demo.eidinfo.model.AttendanceVmlist;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

public class AttendanceAdapter extends RecyclerView.Adapter<AttendanceAdapter.ViewHolder>{
    List<AttendanceVmlist> attendanceVmlistList;
    private Context context;
    FragmentActivity activity;
    String href;
    private boolean isAdded = false;
    private boolean isConnected;
    String mOldMenu;
    String mMenu;
    RecyclerView recyclerView;
    AttendanceVmlist attendanceVmlist;
    String categoryId, CategoryName;
    String link = "http://demo.cdicloud.in/wish/storage/services/";
    String name, address, mobileNo, date, time, amount, mode, status, dcharge, trasnId;

    public AttendanceAdapter(Context context, List<AttendanceVmlist> attendanceVmlistList) {

        this.context = context;
        this.attendanceVmlistList = attendanceVmlistList;
        //this.context = context;

    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.layout_attendance_row, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(final ViewHolder viewHolder, @SuppressLint("RecyclerView") final int position) {


        String strDate = attendanceVmlistList.get(position).getPunchDate();
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
        Date date = null;
        try {
            date = dateFormat.parse(strDate);
        } catch (ParseException e) {
            e.printStackTrace();
        }

        String formateDate = new SimpleDateFormat("dd-MMM-yyyy").format(date);

        Log.e("DateTIme adapterv","aaa "+ attendanceVmlistList.get(position).getLatitude());
        viewHolder.text_date.setText(formateDate);
        viewHolder.text_empid.setText(attendanceVmlistList.get(position).getEmpId());
        viewHolder.text_name.setText(attendanceVmlistList.get(position).getEmpName());
        viewHolder.text_time.setText(attendanceVmlistList.get(position).getPunchTime());
        viewHolder.text_type.setText(attendanceVmlistList.get(position).getPunchType());
        viewHolder.text_location.setText(attendanceVmlistList.get(position).getLocation());
        viewHolder.text_remark.setText(attendanceVmlistList.get(position).getRemark());
    }


    @Override
    public int getItemViewType(int position) {
        return position;
    }

    @Override
    public int getItemCount() {
        return attendanceVmlistList.size();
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
