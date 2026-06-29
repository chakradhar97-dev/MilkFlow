package com.chakradhar.milkflow;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.firebase.auth.FirebaseAuth;

public class HomeActivity extends AppCompatActivity {

    Button btnLogout, btnAddCustomer, btnCustomer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_home);

        btnLogout = findViewById(R.id.btnLogout);
        btnAddCustomer = findViewById(R.id.btnAddCustomer);
        btnCustomer = findViewById(R.id.btnCustomer);

        btnLogout.setOnClickListener(v -> {


            FirebaseAuth.getInstance().signOut();

            Intent intent = new Intent(HomeActivity.this, LoginActivity.class);
            startActivity(intent);
            finish();

        });
        btnAddCustomer.setOnClickListener(v -> {

            Intent intent = new Intent(HomeActivity.this, AddCustomerActivity.class);
            startActivity(intent);

        });
        btnCustomer.setOnClickListener(v -> {

            Intent intent = new Intent(HomeActivity.this, CustomerListActivity.class);
            startActivity(intent);

        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}