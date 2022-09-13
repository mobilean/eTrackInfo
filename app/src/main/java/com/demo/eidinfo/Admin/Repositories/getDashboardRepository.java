package com.demo.eidinfo.Admin.Repositories;

import android.util.Log;

import com.demo.eidinfo.Admin.Model.Company;
import com.demo.eidinfo.api.ApiClient;
import com.demo.eidinfo.api.ApiInterface;

import androidx.lifecycle.MutableLiveData;
import retrofit2.Call;
import retrofit2.Callback;

public class getDashboardRepository {
    ApiInterface apiInterface;
    private MutableLiveData<Company> companyMutableLiveData;

    public getDashboardRepository() {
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
