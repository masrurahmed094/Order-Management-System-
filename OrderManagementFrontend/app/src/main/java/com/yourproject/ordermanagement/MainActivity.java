package com.yourproject.ordermanagement;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.yourproject.ordermanagement.adapter.OrderAdapter;
import com.yourproject.ordermanagement.api.OrderApi;
import com.yourproject.ordermanagement.api.RetrofitClient;
import com.yourproject.ordermanagement.model.OrderRequestDTO;
import com.yourproject.ordermanagement.model.PrimaryOrder;
import com.yourproject.ordermanagement.model.PrimaryOrderDetails;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MainActivity extends AppCompatActivity implements OrderAdapter.OnItemActionListener {

    private OrderApi orderApi;
    private RecyclerView rvOrders;
    private OrderAdapter orderAdapter;
    private List<PrimaryOrder> orderList = new ArrayList<>();

    private EditText etOrderType, etPaymentMethod;
    private LinearLayout detailsContainer;
    private Button btnAddItem, btnCreateUpdateOrder;

    private Long currentOrderId = null;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize UI components
        rvOrders = findViewById(R.id.rv_orders);
        etOrderType = findViewById(R.id.et_order_type);
        etPaymentMethod = findViewById(R.id.et_payment_method);
        detailsContainer = findViewById(R.id.details_container);
        btnAddItem = findViewById(R.id.btn_add_item);
        btnCreateUpdateOrder = findViewById(R.id.btn_create_update_order);

        // Setup RecyclerView
        rvOrders.setLayoutManager(new LinearLayoutManager(this));
        orderAdapter = new OrderAdapter(orderList, this);
        rvOrders.setAdapter(orderAdapter);

        // Setup Retrofit API client
        orderApi = RetrofitClient.getRetrofitInstance().create(OrderApi.class);

        // Fetch all orders on app start
        fetchOrders();

        // Setup button listeners
        btnCreateUpdateOrder.setOnClickListener(v -> {
            if (currentOrderId == null) {
                createOrder();
            } else {
                updateOrder(currentOrderId);
            }
        });
        btnAddItem.setOnClickListener(v -> addItemDetailLayout());

        // Add initial item detail fields
        addItemDetailLayout();
    }

    private void addItemDetailLayout() {
        LayoutInflater inflater = LayoutInflater.from(this);
        View detailView = inflater.inflate(R.layout.item_order_detail_input, detailsContainer, false);
        detailsContainer.addView(detailView);
    }

    private Set<PrimaryOrderDetails> getOrderDetailsFromUI() {
        Set<PrimaryOrderDetails> details = new HashSet<>();
        for (int i = 0; i < detailsContainer.getChildCount(); i++) {
            View view = detailsContainer.getChildAt(i);
            EditText itemCodeEt = view.findViewById(R.id.et_detail_item_code);
            EditText quantityEt = view.findViewById(R.id.et_detail_quantity);
            EditText amountEt = view.findViewById(R.id.et_detail_amount);

            if (itemCodeEt != null && quantityEt != null && amountEt != null &&
                    !itemCodeEt.getText().toString().isEmpty() &&
                    !quantityEt.getText().toString().isEmpty() &&
                    !amountEt.getText().toString().isEmpty()) {
                PrimaryOrderDetails detail = new PrimaryOrderDetails();
                detail.setItemCode(itemCodeEt.getText().toString());
                detail.setItemQuantity(Integer.parseInt(quantityEt.getText().toString()));
                detail.setAmount(Double.parseDouble(amountEt.getText().toString()));
                details.add(detail);
            }
        }
        return details;
    }

    private void fetchOrders() {
        orderApi.getAllOrders().enqueue(new Callback<List<PrimaryOrder>>() {
            @Override
            public void onResponse(Call<List<PrimaryOrder>> call, Response<List<PrimaryOrder>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    orderList = response.body();
                    orderAdapter.updateData(orderList);
                } else {
                    Toast.makeText(MainActivity.this, "Failed to fetch orders", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<List<PrimaryOrder>> call, Throwable t) {
                Log.e("MainActivity", "Error fetching orders", t);
                Toast.makeText(MainActivity.this, "Network error: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void createOrder() {
        String orderType = etOrderType.getText().toString();
        String paymentMethodName = etPaymentMethod.getText().toString();
        Set<PrimaryOrderDetails> details = getOrderDetailsFromUI();

        if (orderType.isEmpty() || paymentMethodName.isEmpty() || details.isEmpty()) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        OrderRequestDTO newOrder = new OrderRequestDTO(orderType, paymentMethodName, details);
        orderApi.createOrder(newOrder).enqueue(new Callback<PrimaryOrder>() {
            @Override
            public void onResponse(Call<PrimaryOrder> call, Response<PrimaryOrder> response) {
                if (response.isSuccessful()) {
                    Toast.makeText(MainActivity.this, "Order created successfully!", Toast.LENGTH_SHORT).show();
                    fetchOrders();
                    resetForm();
                } else {
                    Toast.makeText(MainActivity.this, "Failed to create order", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<PrimaryOrder> call, Throwable t) {
                Log.e("MainActivity", "Error creating order", t);
                Toast.makeText(MainActivity.this, "Network error: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void updateOrder(Long id) {
        String orderType = etOrderType.getText().toString();
        String paymentMethodName = etPaymentMethod.getText().toString();
        Set<PrimaryOrderDetails> details = getOrderDetailsFromUI();

        if (orderType.isEmpty() || paymentMethodName.isEmpty() || details.isEmpty()) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        OrderRequestDTO updatedOrder = new OrderRequestDTO(orderType, paymentMethodName, details);
        orderApi.updateOrder(id, updatedOrder).enqueue(new Callback<PrimaryOrder>() {
            @Override
            public void onResponse(Call<PrimaryOrder> call, Response<PrimaryOrder> response) {
                if (response.isSuccessful()) {
                    Toast.makeText(MainActivity.this, "Order updated successfully!", Toast.LENGTH_SHORT).show();
                    fetchOrders();
                    resetForm();
                } else {
                    Toast.makeText(MainActivity.this, "Failed to update order", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<PrimaryOrder> call, Throwable t) {
                Log.e("MainActivity", "Error updating order", t);
                Toast.makeText(MainActivity.this, "Network error: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void resetForm() {
        etOrderType.setText("");
        etPaymentMethod.setText("");
        detailsContainer.removeAllViews();
        addItemDetailLayout();
        currentOrderId = null;
        btnCreateUpdateOrder.setText("Create Order");
    }

    @Override
    public void onEditClick(PrimaryOrder order) {
        // Populate form with existing data
        currentOrderId = order.getId();
        etOrderType.setText(order.getOrderType());
        etPaymentMethod.setText(order.getPaymentMethod().getName());
        btnCreateUpdateOrder.setText("Update Order");

        // Clear and populate order details
        detailsContainer.removeAllViews();
        for (PrimaryOrderDetails detail : order.getOrderDetails()) {
            addItemDetailLayout(detail.getItemCode(), String.valueOf(detail.getItemQuantity()), String.valueOf(detail.getAmount()));
        }
    }

    private void addItemDetailLayout(String itemCode, String quantity, String amount) {
        LayoutInflater inflater = LayoutInflater.from(this);
        View detailView = inflater.inflate(R.layout.item_order_detail_input, detailsContainer, false);
        ((EditText) detailView.findViewById(R.id.et_detail_item_code)).setText(itemCode);
        ((EditText) detailView.findViewById(R.id.et_detail_quantity)).setText(quantity);
        ((EditText) detailView.findViewById(R.id.et_detail_amount)).setText(amount);
        detailsContainer.addView(detailView);
    }

    @Override
    public void onDeleteClick(PrimaryOrder order) {
        new AlertDialog.Builder(this)
                .setTitle("Delete Order")
                .setMessage("Are you sure you want to delete this order?")
                .setPositiveButton("Yes", (dialog, which) -> {
                    orderApi.deleteOrder(order.getId()).enqueue(new Callback<Void>() {
                        @Override
                        public void onResponse(Call<Void> call, Response<Void> response) {
                            if (response.isSuccessful()) {
                                Toast.makeText(MainActivity.this, "Order deleted successfully!", Toast.LENGTH_SHORT).show();
                                fetchOrders();
                            } else {
                                Toast.makeText(MainActivity.this, "Failed to delete order", Toast.LENGTH_SHORT).show();
                            }
                        }

                        @Override
                        public void onFailure(Call<Void> call, Throwable t) {
                            Log.e("MainActivity", "Error deleting order", t);
                            Toast.makeText(MainActivity.this, "Network error: " + t.getMessage(), Toast.LENGTH_SHORT).show();
                        }
                    });
                })
                .setNegativeButton("No", null)
                .show();
    }
}
