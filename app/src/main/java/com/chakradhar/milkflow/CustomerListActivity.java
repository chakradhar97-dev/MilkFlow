package com.chakradhar.milkflow;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.chakradhar.milkflow.adapter.CustomerAdapter;
import com.chakradhar.milkflow.model.Customer;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;

import java.util.ArrayList;
import java.util.List;

public class CustomerListActivity extends AppCompatActivity {

    RecyclerView recyclerCustomers;
    CustomerAdapter adapter;
    List<Customer> customerList;

    FirebaseFirestore db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_customer_list);

        recyclerCustomers = findViewById(R.id.recyclerCustomers);

        recyclerCustomers.setLayoutManager(new LinearLayoutManager(this));

        customerList = new ArrayList<>();
        adapter = new CustomerAdapter(customerList);

        recyclerCustomers.setAdapter(adapter);

        db = FirebaseFirestore.getInstance();

        loadCustomers();
    }

    private void loadCustomers() {

        db.collection("customers")
                .get()
                .addOnSuccessListener(queryDocumentSnapshots -> {

                    customerList.clear();

                    for (QueryDocumentSnapshot document : queryDocumentSnapshots) {

                        Customer customer = document.toObject(Customer.class);
                        //customer.setDocumentId(document.getId());
                        customerList.add(customer);

                    }

                    adapter.notifyDataSetChanged();

                });

    }
}