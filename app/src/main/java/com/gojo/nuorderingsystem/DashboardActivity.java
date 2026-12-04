package com.gojo.nuorderingsystem;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class DashboardActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        TextView txtWelcome = findViewById(R.id.txtWelcome);
        RadioGroup rgFood = findViewById(R.id.rgFood);
        Button btnViewOrder = findViewById(R.id.btnViewOrder);
        Button btnLogout = findViewById(R.id.btnLogout);

        String username = getIntent().getStringExtra("username");
        if (username == null || username.isEmpty()) {
            username = "Guest";
        }
        final String customerName = username;
        txtWelcome.setText("Welcome, " + customerName + "!");

        btnViewOrder.setOnClickListener(v -> {
            int selectedId = rgFood.getCheckedRadioButtonId();
            String foodName = "1 Warp";
            String foodPrice = "₱160.00";

            if (selectedId == R.id.rb10pull) {
                foodName = "10 Warp";
                foodPrice = "₱1,600.00";
            } else if (selectedId == R.id.rbguaranteed) {
                foodName = "Guaranteed 5 Star";
                foodPrice = "₱14,400.00";
            }

            Intent intent = new Intent(DashboardActivity.this, OrderSummaryActivity.class);
            intent.putExtra("username", customerName);
            intent.putExtra("foodName", foodName);
            intent.putExtra("foodPrice", foodPrice);
            startActivity(intent);
        });

        btnLogout.setOnClickListener(v -> {
            Toast.makeText(DashboardActivity.this, "Logging out...", Toast.LENGTH_SHORT).show();

            Intent intent = new Intent(DashboardActivity.this, MainActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            finish();
        });
    }
}