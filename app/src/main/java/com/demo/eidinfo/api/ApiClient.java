package com.demo.eidinfo.api;


import com.demo.eidinfo.MyApplicationClass;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.util.concurrent.TimeUnit;

import okhttp3.OkHttpClient;
import okhttp3.logging.HttpLoggingInterceptor;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class ApiClient {


    public static final String rooturl = "http://208.109.231.145:7272/"; //get all company URLs from this



    private static Retrofit retrofit = null;
    //public static final String BASE_URL = "http://103.240.91.206/testattendance_api/";
    //public static final String BASE_URL = "http://103.240.89.139/Mobileapi/";
   // public static final String BASE_URL = "http://68.178.168.27/MobileApp/";//01/08/2023
    //public static final String BASE_URL = "http://117.239.42.170:9092/";//01/08/2023
    public static final String BASE_URL = "http://208.109.231.145:7272/";//01/08/2023

    static MyApplicationClass myApplicationClass = MyApplicationClass.getInstance();

//     static final String BaseUrl = myApplicationClass.getBaseUrl();


    public static Retrofit getClient(String baseUrl) {


        HttpLoggingInterceptor logging = new HttpLoggingInterceptor();
        logging.setLevel(HttpLoggingInterceptor.Level.BODY);

        //OkHttpClient client = new OkHttpClient.Builder().addInterceptor(interceptor).build();

        OkHttpClient.Builder client = new OkHttpClient.Builder();
        client.connectTimeout(30, TimeUnit.SECONDS);
        client.readTimeout(30, TimeUnit.SECONDS);
        client.writeTimeout(30, TimeUnit.SECONDS);
        client.interceptors().add(logging);
        Gson gson = new GsonBuilder()
                .setLenient()
                .create();

        retrofit = new Retrofit.Builder()

                .baseUrl(baseUrl)
                .addConverterFactory(GsonConverterFactory.create(gson))
                //.client(client)
                .client(client.build())
                .build();

        return retrofit;
    }
}
