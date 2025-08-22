package com.demo.eidinfo.Admin.ViewModel;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;

public class AdminHomeViewmodel extends AndroidViewModel {
    public AdminHomeViewmodel(@NonNull Application application) {
        super(application);
    }
/*
    GetCompanyRepository getCompanyRepository;
    MutableLiveData<Company> companyMutableLiveData;

    public AdminHomeViewmodel(@NonNull Application application) {
        super(application);
    }

    public void init(){
        getCompanyRepository = new GetCompanyRepository();
        companyMutableLiveData = new MutableLiveData<>();
    }

    public void getCompanyData(String tenantId){
        getCompanyRepository.callApi(tenantId);
    }

    public MutableLiveData<Company> companyMutableLiveData(){
         companyMutableLiveData = getCompanyRepository.getCompanyMutableLiveData();
         return companyMutableLiveData;
    }*/
}
