package com.chakradhar.milkflow.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.chakradhar.milkflow.R;
import com.chakradhar.milkflow.model.Customer;

import java.util.List;

public class CustomerAdapter extends RecyclerView.Adapter<CustomerAdapter.CustomerViewHolder> {

    private List<Customer> customerList;

    public CustomerAdapter(List<Customer> customerList) {
        this.customerList = customerList;
    }

    @NonNull
    @Override
    public CustomerViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.customer_item, parent, false);
        return new CustomerViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CustomerViewHolder holder, int position) {

        Customer customer = customerList.get(position);

        holder.tvName.setText(customer.getName());
        holder.tvMobile.setText("Mobile : " + customer.getMobile());
        holder.tvMilkType.setText("Milk : " + customer.getMilkType());
        holder.tvQuantity.setText("Quantity : " + customer.getQuantity() + " L");
    }

    @Override
    public int getItemCount() {
        return customerList.size();
    }

    public static class CustomerViewHolder extends RecyclerView.ViewHolder {

        TextView tvName, tvMobile, tvMilkType, tvQuantity;

        public CustomerViewHolder(@NonNull View itemView) {
            super(itemView);

            tvName = itemView.findViewById(R.id.tvName);
            tvMobile = itemView.findViewById(R.id.tvMobile);
            tvMilkType = itemView.findViewById(R.id.tvMilkType);
            tvQuantity = itemView.findViewById(R.id.tvQuantity);
        }
    }
}