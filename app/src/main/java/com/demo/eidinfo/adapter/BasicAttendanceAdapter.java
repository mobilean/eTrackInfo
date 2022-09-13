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

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;

public class BasicAttendanceAdapter extends RecyclerView.Adapter<BasicAttendanceAdapter.ViewHolder>{
    List<BasicAttendance> basicAttendanceList;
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

    public BasicAttendanceAdapter(Context context, List<BasicAttendance> basicAttendanceList) {

        this.context = context;
        this.basicAttendanceList = basicAttendanceList;
        //this.context = context;

    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.layout_basicattendance_row, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(final ViewHolder viewHolder, @SuppressLint("RecyclerView") final int position) {


        /*String strDate = dailyAttendanceList.get(position).getPunchDate();
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
        Date date = null;
        try {
            date = dateFormat.parse(strDate);
        } catch (ParseException e) {
            e.printStackTrace();
        }

        String formateDate = new SimpleDateFormat("dd-MMM-yyyy").format(date);

        Log.e("DateTIme adapterv","aaa "+formateDate);*/
        viewHolder.textDate.setText(basicAttendanceList.get(position).getDate());
        viewHolder.textDay.setText(basicAttendanceList.get(position).getDay());
        viewHolder.text_shift.setText(basicAttendanceList.get(position).getShiftName());
        viewHolder.textpunchIn.setText(basicAttendanceList.get(position).getPunchIn());
        viewHolder.textPunchOut.setText(basicAttendanceList.get(position).getPunchOut());
        viewHolder.text_Minimum.setText(basicAttendanceList.get(position).getMinHours());
        viewHolder.text_name.setText(basicAttendanceList.get(position).getEmpName());
        viewHolder.text_empno.setText(basicAttendanceList.get(position).getEmployeeNo());
        viewHolder.text_std.setText(basicAttendanceList.get(position).getStanardWorkHours());
        viewHolder.text_Status.setText(basicAttendanceList.get(position).getStatus());
       // viewHolder.text_details.setText(basicAttendanceList.get(position).get());

    }


    @Override
    public int getItemViewType(int position) {
        return position;
    }

    @Override
    public int getItemCount() {
        return basicAttendanceList.size();
    }


    public static class ViewHolder extends RecyclerView.ViewHolder {

        TextView textDate, textDay, text_empno, text_name,text_shift,textpunchIn,textPunchOut,
                text_Minimum,text_std,text_Status,text_details;
        LinearLayout layout_complete;


        public ViewHolder(View itemView) {
            super(itemView);
            textDate = (TextView) itemView.findViewById(R.id.text_date);
            textDay = (TextView) itemView.findViewById(R.id.text_day);
            text_name = (TextView) itemView.findViewById(R.id.text_name);
            text_empno = (TextView) itemView.findViewById(R.id.text_empno);
            text_shift = (TextView) itemView.findViewById(R.id.text_shift);
            textpunchIn = (TextView) itemView.findViewById(R.id.text_punchin);
            textPunchOut = (TextView) itemView.findViewById(R.id.text_punchout);
            text_Minimum = (TextView) itemView.findViewById(R.id.text_Minimum);
            text_std = (TextView) itemView.findViewById(R.id.text_std);
            text_Status = (TextView) itemView.findViewById(R.id.text_Status);
            text_details = (TextView) itemView.findViewById(R.id.text_details);


        }

    }


}
