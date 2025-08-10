package com.yourproject.ordermanagement.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.yourproject.ordermanagement.R;
import com.yourproject.ordermanagement.model.PrimaryOrder;
import java.util.List;

public class OrderAdapter extends RecyclerView.Adapter<OrderAdapter.OrderViewHolder> {

    private List<PrimaryOrder> orders;
    private OnItemActionListener listener;

    public OrderAdapter(List<PrimaryOrder> orders, OnItemActionListener listener) {
        this.orders = orders;
        this.listener = listener;
    }

    public interface OnItemActionListener {
        void onEditClick(PrimaryOrder order);
        void onDeleteClick(PrimaryOrder order);
    }

    @NonNull
    @Override
    public OrderViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_order, parent, false);
        return new OrderViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull OrderViewHolder holder, int position) {
        PrimaryOrder order = orders.get(position);
        holder.bind(order);
    }

    @Override
    public int getItemCount() {
        return orders.size();
    }

    public void updateData(List<PrimaryOrder> newOrders) {
        this.orders = newOrders;
        notifyDataSetChanged();
    }

    class OrderViewHolder extends RecyclerView.ViewHolder {
        private TextView tvOrderId, tvOrderSummary;
        private Button btnEdit, btnDelete;

        OrderViewHolder(View itemView) {
            super(itemView);
            tvOrderId = itemView.findViewById(R.id.tv_order_id);
            tvOrderSummary = itemView.findViewById(R.id.tv_order_summary);
            btnEdit = itemView.findViewById(R.id.btn_edit);
            btnDelete = itemView.findViewById(R.id.btn_delete);

            btnEdit.setOnClickListener(v -> listener.onEditClick(orders.get(getAdapterPosition())));
            btnDelete.setOnClickListener(v -> listener.onDeleteClick(orders.get(getAdapterPosition())));
        }

        void bind(PrimaryOrder order) {
            tvOrderId.setText("Order ID: #" + order.getId());
            String summary = String.format("Type: %s | Method: %s | Total: $%.2f",
                    order.getOrderType(),
                    order.getPaymentMethod().getName(),
                    order.getTotalOrderAmount());
            tvOrderSummary.setText(summary);
        }
    }
}
