package com.demo.eidinfo.Admin.Repositories;

import android.app.Application;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;

import com.demo.eidinfo.Admin.Model.Company;
import com.demo.eidinfo.api.ApiClient;
import com.demo.eidinfo.api.ApiInterface;
import com.demo.eidinfo.model.DeviceListData;
import com.demo.eidinfo.model.DeviceMain;

import java.util.ArrayList;
import java.util.List;

import androidx.lifecycle.MutableLiveData;
import retrofit2.Call;
import retrofit2.Callback;

public class GetCompanyRepository {
    ApiInterface apiInterface;
    private MutableLiveData<Company> companyMutableLiveData;

    public GetCompanyRepository() {
        this.apiInterface = ApiClient.getClient().create(ApiInterface.class);
        companyMutableLiveData = new MutableLiveData<>();
    }


    public MutableLiveData<Company> callApi(String tenentId) {
        Call<Company> call = apiInterface.getCompanyData(tenentId);
        call.enqueue(new Callback<Company>() {
            @Override
            public void onResponse(Call<Company> call, retrofit2.Response<Company> response) {

                Log.e("REsponse device", "e " + response.body());
                if(response.isSuccessful()) {
                    companyMutableLiveData.postValue(response.body());
                }
            }

            @Override
            public void onFailure(Call<Company> call, Throwable t) {
                Log.i("FeedError", "Error: " + t.toString());
                companyMutableLiveData.postValue(null);
            }

        });

        return companyMutableLiveData;
    }


    public MutableLiveData<Company> getCompanyMutableLiveData(){
        return companyMutableLiveData;
    }


}
