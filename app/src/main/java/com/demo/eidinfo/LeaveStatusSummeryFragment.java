package com.demo.eidinfo;

import android.content.SharedPreferences;
import android.graphics.Rect;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.demo.eidinfo.adapter.LeaveSummaryAdapter;
import com.demo.eidinfo.api.ApiClient;
import com.demo.eidinfo.api.ApiInterface;
import com.demo.eidinfo.model.LeaveSummarymain;
import com.demo.eidinfo.model.Leavesummarylist;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;

public class LeaveStatusSummeryFragment extends Fragment {
    ApiInterface apiInterface;
    SharedPreferences sharedPreferences;
    String user_id, applicationDate, startime, endtime, companyId, tenantId;
    private Calendar calendar;
    private SimpleDateFormat dateFormat;
    private String todaysDate;
    RecyclerView recyclerView;
    LinearLayout layout;
    LeaveSummaryAdapter leaveSummaryAdapter;
    List<Leavesummarylist> leaveSummaryList;
    //MyApplicationClass myApplicationClass = (MyApplicationClass) getActivity().getApplicationContext();
    String baseUrl;

    public LeaveStatusSummeryFragment(String baseUrl) {
        this.baseUrl = baseUrl;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        final View view = inflater.inflate(R.layout.layout_leavesummary, container, false);

        sharedPreferences = getActivity().getSharedPreferences(AppURLs.PREFS_NAME, 0); // 0 - for private mode
        user_id = sharedPreferences.getString("user_id", "");
        companyId = sharedPreferences.getString("companyId", "");
        tenantId = sharedPreferences.getString("tenantId", "");
        Log.e("user_id ", "111111" + user_id);


        applicationDate = todaysDate;
        apiInterface = ApiClient.getClient(baseUrl).create(ApiInterface.class);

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
        if (InternetConnection.checkConnection(getContext())) {
            Call<LeaveSummarymain> call = apiInterface.getLeaveSummary(user_id);
            call.enqueue(new Callback<LeaveSummarymain>() {
                @Override
                public void onResponse(Call<LeaveSummarymain> call, retrofit2.Response<LeaveSummarymain> response) {

                    //  if (response.body().getStatus()) {
                    Log.e("REsponse ", "leavese " + response.body());
                    leaveSummaryList = response.body().getData();
                    leaveSummaryAdapter = new LeaveSummaryAdapter(getActivity(), leaveSummaryList);
                    recyclerView.setAdapter(leaveSummaryAdapter);
                    leaveSummaryAdapter.notifyDataSetChanged();

                    // }else{
                    //     Toast.makeText(getContext(), "Please try after sometime..", Toast.LENGTH_SHORT).show();
                    // }


                }

                @Override
                public void onFailure(Call<LeaveSummarymain> call, Throwable t) {
                    Log.i("FeedError", "Error: " + t.toString());
                }

            });
        } else {
            InternetConnectionDialog.showNoInternetDialog(getContext());
        }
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