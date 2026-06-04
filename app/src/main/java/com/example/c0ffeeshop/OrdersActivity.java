package com.example.c0ffeeshop;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

public class OrdersActivity extends AppCompatActivity {

    TextView txtOrders;
    Button btnBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_orders);

        txtOrders = findViewById(R.id.txtOrders);
        btnBack = findViewById(R.id.btnBack);

        btnBack.setOnClickListener(v -> finish());

        // Reference to the "Orders" node in Firebase
        DatabaseReference ref = FirebaseDatabase.getInstance().getReference("Orders");

        // Set initial text
        txtOrders.setText("Fetching orders from database...");

        ref.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                if (!snapshot.exists()) {
                    txtOrders.setText("No orders found in the database.");
                    return;
                }

                StringBuilder builder = new StringBuilder();
                int orderNumber = 1;

                // Loop through all orders found in the database
                for (DataSnapshot ds : snapshot.getChildren()) {
                    Order order = ds.getValue(Order.class);
                    if (order != null) {
                        builder.append(orderNumber).append(". ")
                                .append(order.getQuantity())
                                .append(" x ")
                                .append(order.getItem())
                                .append("\n");
                        orderNumber++;
                    }
                }

                if (builder.length() == 0) {
                    txtOrders.setText("Orders were found but could not be displayed.");
                } else {
                    txtOrders.setText(builder.toString());
                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                // If there's a permission issue or network error, it will show here
                txtOrders.setText("Database Error: " + error.getMessage() + 
                        "\n\nPossible Fix: Go to Firebase Console -> Realtime Database -> Rules and set .read and .write to true.");
            }
        });
    }
}