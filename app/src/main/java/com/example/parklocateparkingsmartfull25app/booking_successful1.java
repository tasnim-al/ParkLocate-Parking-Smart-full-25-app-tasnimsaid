package com.example.parklocateparkingsmartfull25app;
import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
public class booking_successful1 extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_booking_successful1);
       Button next1 = findViewById(R.id.btnNext1);
        next1.setOnClickListener(v ->
                startActivity(new Intent(booking_successful1.this,feedback.class)));}}
