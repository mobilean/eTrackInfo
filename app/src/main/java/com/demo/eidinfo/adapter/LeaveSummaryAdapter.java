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
import com.demo.eidinfo.model.BirthdayList;
import com.demo.eidinfo.model.DailyAttendance;
import com.demo.eidinfo.model.LeaveSummary;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;

public class LeaveSummaryAdapter extends RecyclerView.Adapter<LeaveSummaryAdapter.ViewHolder>{
    List<LeaveSummary> leaveSummaryList;
    private Context context;
    FragmentActivity activity;
    String href;
    private boolean isAdded = false;
    private boolean isConnected;


    public LeaveSummaryAdapter(Context context, List<LeaveSummary> leaveSummaryList) {

        this.context = context;
        this.leaveSummaryList = leaveSummaryList;
        //this.context = context;

    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.layout_leavesummary_row, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(final ViewHolder viewHolder, @SuppressLint("RecyclerView") final int position) {


        viewHolder.text_elgible.setText(""+leaveSummaryList.get(position).getEligibleLeaves());
        viewHolder.text_type.setText(""+leaveSummaryList.get(position).getLeaveName());
        viewHolder.text_taken.setText(""+leaveSummaryList.get(position).getLeavesTaken());
        viewHolder.text_balanced.setText(""+leaveSummaryList.get(position).getLeaveBalance());
    }

    @Override
    public int getItemViewType(int position) {
        return position;
    }

    @Override
    public int getItemCount() {
        return leaveSummaryList.size();
    }


    public static class ViewHolder extends RecyclerView.ViewHolder {

        TextView text_type, text_elgible, text_taken, text_balanced,book_id;
        LinearLayout layout_complete;


        public ViewHolder(View itemView) {
            super(itemView);
            text_type = (TextView) itemView.findViewById(R.id.text_type);
            text_elgible = (TextView) itemView.findViewById(R.id.text_elgible);
            text_taken = (TextView) itemView.findViewById(R.id.text_taken);
            text_balanced = (TextView) itemView.findViewById(R.id.text_balanced);
        }
    }
}
