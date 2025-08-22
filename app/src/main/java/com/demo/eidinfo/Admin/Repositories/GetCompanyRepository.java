package com.demo.eidinfo.Admin.Repositories;

public class GetCompanyRepository {
   /* ApiInterface apiInterface;
    private MutableLiveData<Company> companyMutableLiveData;

    public GetCompanyRepository() {
       // MyApplicationClass myApplicationClass = (MyApplicationClass) getApplicationContext();
        this.apiInterface = ApiClient.getClient(myApplicationClass.getBaseUrl()).create(ApiInterface.class);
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

*/
}
