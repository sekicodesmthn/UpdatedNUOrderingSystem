package com.gojo.nuorderingsystem;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class OrderSummaryActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_order_summary);

        TextView txtFoodName = findViewById(R.id.txtFoodName);
        TextView txtFoodPrice = findViewById(R.id.txtFoodPrice);
        TextView txtCustomer = findViewById(R.id.txtCustomer);
        Button btnShareOrder = findViewById(R.id.btnShareOrder);
        Button btnCompleteOrder = findViewById(R.id.btnCompleteOrder);

        String username = getIntent().getStringExtra("username");
        String foodName = getIntent().getStringExtra("foodName");
        String foodPrice = getIntent().getStringExtra("foodPrice");

        if (username == null || username.isEmpty()) username = "Guest";
        if (foodName == null) foodName = "1 Warp";
        if (foodPrice == null) foodPrice = "₱160.00";

        txtFoodName.setText(foodName);
        txtFoodPrice.setText("Price: " + foodPrice);
        txtCustomer.setText("Customer: " + username);

        final String shareText = "NU Ordering System - Order Summary\n"
                + "Item: " + foodName + "\n"
                + "Price: " + foodPrice + "\n"
                + "Customer: " + username;

        btnShareOrder.setOnClickListener(v -> {
            Intent share = new Intent(Intent.ACTION_SEND);
            share.setType("text/plain");
            share.putExtra(Intent.EXTRA_TEXT, shareText);
            startActivity(Intent.createChooser(share, "Share order"));
        });

        btnCompleteOrder.setOnClickListener(v -> {
            Toast.makeText(OrderSummaryActivity.this, "Order completed! Returning to login...", Toast.LENGTH_SHORT).show();

            Intent intent = new Intent(OrderSummaryActivity.this, DashboardActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            finish();
        });
    }
}