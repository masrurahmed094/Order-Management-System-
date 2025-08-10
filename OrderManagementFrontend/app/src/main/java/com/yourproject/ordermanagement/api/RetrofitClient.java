// File: com/yourproject/ordermanagement/api/RetrofitClient.java
package com.yourproject.ordermanagement.api;

import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class RetrofitClient {

    private static Retrofit retrofit;
    // NOTE: 10.0.2.2 is the special IP for Android emulator to access the host machine's localhost.
    private static final String BASE_URL = "http://10.0.2.2:8081/api/";

    public static Retrofit getRetrofitInstance() {
        if (retrofit == null) {
            retrofit = new Retrofit.Builder()
                    .baseUrl(BASE_URL)
                    .addConverterFactory(GsonConverterFactory.create())
                    .build();
        }
        return retrofit;
    }
}