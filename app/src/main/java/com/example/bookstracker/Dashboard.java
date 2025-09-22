package com.example.bookstracker;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.bookstracker.R;

public class Dashboard extends AppCompatActivity {

    AppCompatButton button1, button2, button3, button4, button5, button6;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_dashboard);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        button1 = findViewById(R.id.button1);
        button2 = findViewById(R.id.button2);
        button3 = findViewById(R.id.button3);
        button4 = findViewById(R.id.button4);
        button5 = findViewById(R.id.button5);
        button6 = findViewById(R.id.button6);


        button1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                MainActivity.assetName = "khetehobeApp.pdf";
                Intent myIntent = new Intent(Dashboard.this, MainActivity.class);
                startActivity(myIntent);
            }
        });


        button2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                MainActivity.assetName = "Software Requirements Specification.pdf";
                Intent myIntent = new Intent(Dashboard.this, MainActivity.class);
                startActivity(myIntent);
            }
        });



        button3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                MainActivity.assetName = "Lab Report __10.pdf";
                Intent myIntent = new Intent(Dashboard.this, MainActivity.class);
                startActivity(myIntent);
            }
        });


        button4.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                MainActivity.assetName = "Lab task 5 DFD for Online Shopping System.pdf";
                Intent myIntent = new Intent(Dashboard.this, MainActivity.class);
                startActivity(myIntent);
            }
        });


        button5.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                MainActivity.assetName = "Local job Report.pdf";
                Intent myIntent = new Intent(Dashboard.this, MainActivity.class);
                startActivity(myIntent);
            }
        });




        button6.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                MainActivity.assetName = "SRS for Air ticket mangement system .pdf";
                Intent myIntent = new Intent(Dashboard.this, MainActivity.class);
                startActivity(myIntent);
            }
        });




    }
}
