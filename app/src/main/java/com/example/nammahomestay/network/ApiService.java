package com.example.nammahomestay.network;

import com.example.nammahomestay.database.Homestay;
import java.util.List;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Body;
import retrofit2.http.POST;

public interface ApiService {
    @GET("homestays")
    Call<List<Homestay>> getAllHomestays();

    @POST("homestays")
    Call<Homestay> createHomestay(@Body Homestay homestay);
}