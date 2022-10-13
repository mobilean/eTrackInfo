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
import com.demo.eidinfo.model.AttendanceVmlist;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;

public class BirthdayListAdapter extends RecyclerView.Adapter<BirthdayListAdapter.ViewHolder>{
    List<BirthdayList> birthdayLists;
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

    public BirthdayListAdapter(Context context, List<BirthdayList> birthdayLists) {

        this.context = context;
        this.birthdayLists = birthdayLists;
        //this.context = context;

    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.layout_birthdaylistrow, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(final ViewHolder viewHolder, @SuppressLint("RecyclerView") final int position) {


        String strDate = birthdayLists.get(position).getBirthDate();
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
        Date date = null;
        try {
            date = dateFormat.parse(strDate);
        } catch (ParseException e) {
            e.printStackTrace();
        }

        String formateDate = new SimpleDateFormat("dd-MMM-yyyy").format(date);

        Log.e("DateTIme adapterv","aaa "+formateDate);
        viewHolder.text_date.setText(formateDate);
        viewHolder.text_empyno.setText(birthdayLists.get(position).getEmployeeName());
        viewHolder.text_mobile.setText(birthdayLists.get(position).getMobileNo());


    }


    @Override
    public int getItemViewType(int position) {
        return position;
    }

    @Override
    public int getItemCount() {
        return birthdayLists.size();
    }


    public static class ViewHolder extends RecyclerView.ViewHolder {

        TextView text_date, text_empyno, text_mobile, textTime,book_id;
        LinearLayout layout_complete;


        public ViewHolder(View itemView) {
            super(itemView);
            text_date = (TextView) itemView.findViewById(R.id.text_date);
            text_empyno = (TextView) itemView.findViewById(R.id.text_empyno);
            text_mobile = (TextView) itemView.findViewById(R.id.text_mobile);


        }

    }


}
