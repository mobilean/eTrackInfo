package com.demo.eidinfo.Admin.View;

import android.graphics.Rect;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.demo.eidinfo.Admin.Model.AdminDashboard;
import com.demo.eidinfo.Admin.Model.BEmpData;
import com.demo.eidinfo.GlobalClass;
import com.demo.eidinfo.R;
import com.demo.eidinfo.adapter.AdminBirthdayAdapter;

import java.util.List;

public class AdminBirthdayFragment extends Fragment {

    LinearLayout table_heading_layout;;
    RecyclerView recyclerView;
    AdminDashboard adminDashboard;
    List<BEmpData> bEmpDataList;
    AdminBirthdayAdapter adminPresentAdapter;
    Button btn_home;
    String companyId, date;
    Bundle bundle;
    String base_url;
    public AdminBirthdayFragment(String base_url) {
        this.base_url = base_url;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        final View view = inflater.inflate(R.layout.layout_admin_birthday, container, false);

        table_heading_layout = view.findViewById(R.id.table_heading_layout);
        btn_home = view.findViewById(R.id.btn_home);

        adminDashboard = GlobalClass.getAdminDashboard();
        bEmpDataList = adminDashboard.getBEmpData();
        Log.e("All Empyee ","emp  "+bEmpDataList.size());
        recyclerView = (RecyclerView) view.findViewById(R.id.recyclerview);
        recyclerView.setHasFixedSize(true);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getActivity());
        recyclerView.setLayoutManager(linearLayoutManager);
        recyclerView.setItemAnimator(new DefaultItemAnimator());
        recyclerView.addItemDecoration(new ItemDecoration(10));

        if(bEmpDataList.size()>0){
            table_heading_layout.setVisibility(View.VISIBLE);
            adminPresentAdapter = new AdminBirthdayAdapter(getActivity(), bEmpDataList);
            recyclerView.setAdapter(adminPresentAdapter);
            adminPresentAdapter.notifyDataSetChanged();
        }
        bundle = this.getArguments();
        if (bundle != null) {
            companyId = bundle.getString("companyId");
            date = bundle.getString("date");
        }
        btn_home.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                bundle.putString("date", date);
                bundle.putString("companyId", companyId);
                loadFragment(new AdminHomeFragment(base_url), bundle);
            }
        });
        return view;
    }

    public class ItemDecoration extends RecyclerView.ItemDecoration {

        private int space;

        public ItemDecoration(int space) {
            this.space = space;
        }

        @Override
        public void getItemOffsets(Rect outRect, View view,
                                   RecyclerView parent, RecyclerView.State state) {

            /*outRect.left = space;
            outRect.right = space;*/
           /* outRect.top = space;
            outRect.bottom = space;*/

            // Add top margin only for the first item to avoid double space between items
            /*if (parent.getChildLayoutPosition(view) == 0) {
                outRect.top = space;
            } else {

            }*/
        }
    }
    public void loadFragment(Fragment fragment, Bundle bundle) {
        FragmentManager fragmentManager = getActivity().getSupportFragmentManager();
        fragment.setArguments(bundle);
        fragmentManager.beginTransaction()
                .replace(R.id.frame_layout, fragment).commit();
    }
}
