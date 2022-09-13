package com.demo.eidinfo;

import android.content.SharedPreferences;
import android.graphics.Rect;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import com.demo.eidinfo.AddLavesFragment;
import com.demo.eidinfo.AppURLs;
import com.demo.eidinfo.R;
import com.demo.eidinfo.adapter.AttendanceAdapter;
import com.demo.eidinfo.adapter.BirthdayListAdapter;
import com.demo.eidinfo.api.ApiClient;
import com.demo.eidinfo.api.ApiInterface;
import com.demo.eidinfo.model.AddLeave;
import com.demo.eidinfo.model.BirthdayList;
import com.demo.eidinfo.model.DailyAttendance;
import com.demo.eidinfo.model.Dashboard;
import com.demo.eidinfo.model.LeaveType;
import com.wdullaer.materialdatetimepicker.date.DatePickerDialog;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.List;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class BirthdayListFragment extends Fragment {
    ApiInterface apiInterface;
    SharedPreferences sharedPreferences;
    String user_id, applicationDate, startime, endtime,companyId,tenantId;
    private Calendar calendar;
    private SimpleDateFormat dateFormat;
    private String todaysDate;
    RecyclerView recyclerView;
    LinearLayout layout;
    BirthdayListAdapter birthdayListAdapter;
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        final View view = inflater.inflate(R.layout.layout_birthdaylist, container, false);

        sharedPreferences = getActivity().getSharedPreferences(AppURLs.PREFS_NAME, 0); // 0 - for private mode
        user_id = sharedPreferences.getString("user_id", "");
        companyId = sharedPreferences.getString("companyId", "");
        tenantId = sharedPreferences.getString("tenantId", "");
        Log.e("user_id ","111111"+user_id);
        calendar = Calendar.getInstance();
        dateFormat = new SimpleDateFormat("MM/dd/yyyy");
        todaysDate = dateFormat.format(calendar.getTime());

        Log.e("Todays Date ",""+todaysDate);
        applicationDate = todaysDate;
        apiInterface = ApiClient.getClient().create(ApiInterface.class);

        recyclerView = (RecyclerView) view.findViewById(R.id.recyclerView);
        //recyclerView.setHasFixedSize(true);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getActivity());
        recyclerView.setLayoutManager(linearLayoutManager);
        recyclerView.setHasFixedSize(true);
        recyclerView.setItemAnimator(new DefaultItemAnimator());
        recyclerView.addItemDecoration(new ItemDecoration(10));
        layout = view.findViewById(R.id.layout);
        getData(user_id);

        return view;
    }

    private void getData(String user_id) {
        Call<Dashboard> call = apiInterface.getDashboard(user_id);
        call.enqueue(new Callback<Dashboard>() {
            @Override
            public void onResponse(Call<Dashboard> call, retrofit2.Response<Dashboard> response) {
                Log.e("REsponse ","e "+response.body());
                Dashboard dashboard= response.body();
                List<BirthdayList> birthdayLists = dashboard.getBirthdayList();
                if(birthdayLists.size()>0) {

                    //progressBar.setVisibility(View.GONE);
                    layout.setVisibility(View.VISIBLE);
                    birthdayListAdapter = new BirthdayListAdapter(getActivity(), birthdayLists);
                    recyclerView.setAdapter(birthdayListAdapter);
                    birthdayListAdapter.notifyDataSetChanged();
                }else{
                    layout.setVisibility(View.GONE);
                }


            }

            @Override
            public void onFailure(Call<Dashboard> call, Throwable t) {
                Log.i("FeedError", "Error: " + t.toString());
            }

        });
    }

    public class ItemDecoration extends RecyclerView.ItemDecoration {

        private int space;

        public ItemDecoration(int space) {
            this.space = space;
        }

        @Override
        public void getItemOffsets(Rect outRect, View view,
                                   RecyclerView parent, RecyclerView.State state) {

            outRect.left = space;
            outRect.right = space;


            // Add top margin only for the first item to avoid double space between items
            if (parent.getChildLayoutPosition(view) == 0) {

            } else {
                outRect.top = 0;
            }
        }
    }
}

