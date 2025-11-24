package com.example.test2.network;

import com.example.test2.model.Drink;
import com.example.test2.model.DrinksResponse;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Path;

public interface ApiService {

    @GET("drinks")
    Call<DrinksResponse> getDrinks();

    @GET("drinks/{id}")
    Call<Drink> getDrink(@Path("id") int id);

    @POST("drinks")
    Call<Drink> createDrink(@Body Drink drink);
}
