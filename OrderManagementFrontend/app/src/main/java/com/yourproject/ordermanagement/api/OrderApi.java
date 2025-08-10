// File: com/yourproject/ordermanagement/api/OrderApi.java
package com.yourproject.ordermanagement.api;

import com.yourproject.ordermanagement.model.OrderRequestDTO;
import com.yourproject.ordermanagement.model.PrimaryOrder;
import java.util.List;
import retrofit2.Call;
import retrofit2.http.*;

public interface OrderApi {

    @GET("orders")
    Call<List<PrimaryOrder>> getAllOrders();

    @POST("orders")
    Call<PrimaryOrder> createOrder(@Body OrderRequestDTO order);

    @GET("orders/{id}")
    Call<PrimaryOrder> getOrderById(@Path("id") Long id);

    @PUT("orders/{id}")
    Call<PrimaryOrder> updateOrder(@Path("id") Long id, @Body OrderRequestDTO order);

    @DELETE("orders/{id}")
    Call<Void> deleteOrder(@Path("id") Long id);
}
