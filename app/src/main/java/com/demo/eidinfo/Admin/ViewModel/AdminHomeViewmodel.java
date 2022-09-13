package com.demo.eidinfo.Admin.ViewModel;

import android.app.Application;

import com.demo.eidinfo.Admin.Model.Company;
import com.demo.eidinfo.Admin.Repositories.GetCompanyRepository;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

public class AdminHomeViewmodel extends AndroidViewModel {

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
    }
}
