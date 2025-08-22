package com.demo.eidinfo;

import android.app.Application;

import com.demo.eidinfo.model.mobileAppURLList;

import java.util.ArrayList;
import java.util.List;

public class MyApplicationClass extends Application {

    private List<mobileAppURLList> globalList;
    private String baseUrl;
    private static MyApplicationClass instance;



    @Override
    public void onCreate() {
        super.onCreate();
        globalList = new ArrayList<>();
        baseUrl = new String();
    }

    public List<mobileAppURLList> getGlobalList() {
        return globalList;
    }

    public void addItemToGlobalList(Object item) {
        globalList.add((mobileAppURLList) item);
    }

    public String getBaseUrl() {
        return baseUrl;
    }

    public void setBaseUrl(String baseUrl) {
        this.baseUrl = baseUrl;
    }

    public static MyApplicationClass getInstance() {
        return instance;
    }
}
