package com.example.c0ffeeshop;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    EditText displayBox;

    Button btnMinus, btnPlus, btnCircle;
    Button btnChapati, btnBread, btnCoffee, btnDoughnut, btnPlace;

    int quantity = 1;
    List<Order> cart = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        displayBox = findViewById(R.id.displayBox);

        btnMinus = findViewById(R.id.btnMinus);
        btnPlus = findViewById(R.id.btnPlus);
        btnCircle = findViewById(R.id.btnCircle);

        btnChapati = findViewById(R.id.btnChapati);
        btnBread = findViewById(R.id.btnBread);
        btnCoffee = findViewById(R.id.btnCoffee);
        btnDoughnut = findViewById(R.id.btnDoughnut);

        btnPlace = findViewById(R.id.btnPlace);

        btnCircle.setText(String.valueOf(quantity));

        // PLUS
        btnPlus.setOnClickListener(v -> {
            quantity++;
            btnCircle.setText(String.valueOf(quantity));
        });

        // MINUS
        btnMinus.setOnClickListener(v -> {
            if (quantity > 1) {
                quantity--;
                btnCircle.setText(String.valueOf(quantity));
            }
        });

        // ITEMS - Add selected item to cart
        btnChapati.setOnClickListener(v -> addToCart("Chapati"));
        btnBread.setOnClickListener(v -> addToCart("Bread"));
        btnCoffee.setOnClickListener(v -> addToCart("Coffee"));
        btnDoughnut.setOnClickListener(v -> addToCart("Doughnut"));

        // PLACE ORDER
        btnPlace.setOnClickListener(v -> {
            if (cart.isEmpty()) {
                Toast.makeText(this, "Please add items to your order first", Toast.LENGTH_SHORT).show();
                return;
            }

            DatabaseReference ref = FirebaseDatabase.getInstance().getReference("Orders");

            // Push all items in cart to Firebase
            for (Order order : cart) {
                ref.push().setValue(order);
            }

            Toast.makeText(this, "Order placed successfully!", Toast.LENGTH_SHORT).show();
            
            // Navigate to OrdersActivity to see all orders from database
            Intent intent = new Intent(MainActivity.this, OrdersActivity.class);
            startActivity(intent);
            
            // Clear cart and reset for next order
            cart.clear();
            quantity = 1;
            btnCircle.setText(String.valueOf(quantity));
            updateDisplay();
        });
    }

    private void addToCart(String itemName) {
        Order order = new Order(itemName, quantity, System.currentTimeMillis());
        cart.add(order);
        
        Toast.makeText(this, itemName + " (x" + quantity + ") added to order", Toast.LENGTH_SHORT).show();
        
        // Reset quantity for next item selection
        quantity = 1;
        btnCircle.setText(String.valueOf(quantity));
        updateDisplay();
    }

    private void updateDisplay() {
        StringBuilder sb = new StringBuilder();
        for (Order o : cart) {
            sb.append(o.getQuantity()).append(" x ").append(o.getItem()).append("\n");
        }
        displayBox.setText(sb.toString());
    }
}