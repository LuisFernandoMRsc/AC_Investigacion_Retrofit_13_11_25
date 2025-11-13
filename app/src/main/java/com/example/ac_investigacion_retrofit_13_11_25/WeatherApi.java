package com.example.ac_investigacion_retrofit_13_11_25;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Path;

public interface WeatherApi {

    @GET("weather/{city}")
    Call<WeatherResponse> getWeather(@Path("city") String city);
}
