package com.example.parklocateparkingsmartfull25app;
import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
public class booking_successful2 extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_booking_successful2);
        Button FailNext = findViewById(R.id.btnFailNext);
        FailNext.setOnClickListener(v ->
               startActivity(new Intent
                       (booking_successful2.this,select_location.class)));}}
