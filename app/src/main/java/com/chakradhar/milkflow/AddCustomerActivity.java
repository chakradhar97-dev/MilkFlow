package com.chakradhar.milkflow;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import com.google.firebase.firestore.FirebaseFirestore;

import java.util.HashMap;
import java.util.Map;

public class AddCustomerActivity extends AppCompatActivity {
    EditText etName, etMobile, etAddress, etMilkType, etQuantity;
    Button btnSave;

    FirebaseFirestore db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_add_customer);
        db = FirebaseFirestore.getInstance();

        etName = findViewById(R.id.etCustomerName);
        etMobile = findViewById(R.id.etMobile);
        etAddress = findViewById(R.id.etAddress);
        etMilkType = findViewById(R.id.etMilkType);
        etQuantity = findViewById(R.id.etQuantity);

        btnSave = findViewById(R.id.btnSaveCustomer);
        btnSave.setOnClickListener(v -> {

            String name = etName.getText().toString().trim();
            String mobile = etMobile.getText().toString().trim();
            String address = etAddress.getText().toString().trim();
            String milkType = etMilkType.getText().toString().trim();
            String quantity = etQuantity.getText().toString().trim();

            if(name.isEmpty() || mobile.isEmpty() || address.isEmpty()
                    || milkType.isEmpty() || quantity.isEmpty()){

                Toast.makeText(this,"Fill all fields",Toast.LENGTH_SHORT).show();
                return;
            }

            Map<String, Object> customer = new HashMap<>();
            customer.put("name", name);
            customer.put("mobile", mobile);
            customer.put("address", address);
            customer.put("milkType", milkType);
            customer.put("quantity", quantity);

            db.collection("customers")
                    .add(customer)
                    .addOnSuccessListener(documentReference -> {

                        Toast.makeText(this,
                                "Customer Added Successfully",
                                Toast.LENGTH_SHORT).show();

                        etName.setText("");
                        etMobile.setText("");
                        etAddress.setText("");
                        etMilkType.setText("");
                        etQuantity.setText("");

                    })
                    .addOnFailureListener(e -> {

                        Toast.makeText(this,
                                e.getMessage(),
                                Toast.LENGTH_LONG).show();

                    });

        });
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}
