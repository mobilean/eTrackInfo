package com.demo.eidinfo;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.demo.eidinfo.api.ApiClient;
import com.demo.eidinfo.api.ApiInterface;
import com.demo.eidinfo.model.Password;
import com.demo.eidinfo.model.PasswordUpdateResponse;

import org.apache.commons.logging.LogFactory;

import java.util.HashMap;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;

public class ChangePasswordFragment extends Fragment {
    private static final org.apache.commons.logging.Log log = LogFactory.getLog(ChangePasswordFragment.class);
    ApiInterface apiInterface;
    SharedPreferences sharedPreferences;
    String user_id, applicationDate, startime, endtime,companyId,tenantId;
    Button btn_Submit;
    LinearLayout layout;
    EditText et_old_password,et_new_password,et_confirm_password;
    String base_url;

    public ChangePasswordFragment() {
    }

    public ChangePasswordFragment(String base_url) {
        this.base_url = base_url;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        final View view = inflater.inflate(R.layout.layout_change_password, container, false);

        MyApplicationClass myApplicationClass =  (MyApplicationClass) requireContext().getApplicationContext();
        base_url = myApplicationClass.getBaseUrl();
        Log.e("baseUrl baseUrl baseUrl baseUrl ", "User " + base_url);
        sharedPreferences = getActivity().getSharedPreferences(AppURLs.PREFS_NAME, 0); // 0 - for private mode
        user_id = sharedPreferences.getString("user_id", "");
        companyId = sharedPreferences.getString("companyId", "");
        tenantId = sharedPreferences.getString("tenantId", "");
        Log.e("user_id ","111111"+user_id);


        et_old_password = view.findViewById(R.id.et_old_password);
        et_new_password = view.findViewById(R.id.et_new_password);
        et_confirm_password = view.findViewById(R.id.et_confirm_password);
        btn_Submit = view.findViewById(R.id.btn_Submit);

        apiInterface = ApiClient.getClient(base_url).create(ApiInterface.class);


        getData(user_id);


        btn_Submit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if(et_new_password.getText().toString().equals(et_confirm_password.getText().toString())){


                    submitData(et_confirm_password.getText().toString(),user_id);

                }else {
                    Toast.makeText(getActivity(),getText(R.string.alert_new_confirm_pass_mr),Toast.LENGTH_LONG).show();
                }
            }
        });



        return view;
    }

    private void submitData(String newPass, String userid) {

        Log.e("newPassnewPass ","e "+newPass);
        Log.e("useriduserid ","e "+userid);
        HashMap<String, String> map = new HashMap<String, String>();
        map.put("EmployeeId", ""+user_id);
        map.put("OldPassword", "");
        map.put("OldPasswordHash", "");
        map.put("EmpName", "");
        map.put("FName", "");
        map.put("LName", "");
        map.put("NewPassword", ""+newPass);
        map.put("NewPasswordHash", "");

        /*Call<Password> call = apiInterface.postPassword(userid,"null","null","null","null",
                "null",newPass,"null");*/
        Call<PasswordUpdateResponse> call=apiInterface.postPassword(map);
        call.enqueue(new Callback<PasswordUpdateResponse>() {
            @Override
            public void onResponse(Call<PasswordUpdateResponse> call, retrofit2.Response<PasswordUpdateResponse> response) {
                Log.e("REsponse CHange Password ","e "+response.body().toString());

                Toast.makeText(getActivity(),""+response.body().getMessage().toString(),Toast.LENGTH_SHORT).show();
            }

            @Override
            public void onFailure(Call<PasswordUpdateResponse> call, Throwable t) {
                Log.i("FeedError", "Error: " + t.toString());
            }

        });


    }

    private void getData(String user_id) {
        Call<Password> call = apiInterface.getOldPassword(user_id);
        call.enqueue(new Callback<Password>() {
            @Override
            public void onResponse(Call<Password> call, retrofit2.Response<Password> response) {

                Log.e("REsponse CHange Password ","e "+response.body().getMessage());
                if (response.body() != null) {
                    Log.e("Response", "Response body: " + response.body().toString());

                    List<Password.OldPasswordData> oldPasswordData = response.body().getOldEmpData();

                    et_old_password.setText(oldPasswordData.get(0).getOldPassword());
                } else {
                    Log.e("Response Error", "Response body is null");
                }
            }

            @Override
            public void onFailure(Call<Password> call, Throwable t) {
                Log.i("FeedError", "Error: " + t.toString());
            }

        });
    }
}
