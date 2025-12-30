package com.example.parklocateparkingsmartfull25app;
import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.Toast;
public class select_location extends AppCompatActivity {
    ListView listLocations;
    Button btnNext_location;
    String selectedLocation = ":";
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_select_location);
        btnNext_location = findViewById(R.id.btnNextLca);
        listLocations=findViewById(R.id.listLocations);
        btnNext_location=findViewById(R.id.btnNextLca);
        String[] locations = {
                "in Muscat Mall",
                "in City Centre Muscat",
                "in Mall of Oman",
                "in ThePanorama Mall",
                "in TheAvenues Mall",
                "in AlAraimi Boulevard",
                "in AlSeeb Souq",
                "in AlKhoudh Souq",
                "in Mutrah Souq",
                "in AlSalalahGardens Mall"
        };
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_single_choice,
                locations );
        listLocations.setAdapter(adapter);
        listLocations.setChoiceMode(ListView.CHOICE_MODE_SINGLE);
        listLocations.setOnItemClickListener((parent, view, position, id) -> {
            selectedLocation = locations[position]; });
        btnNext_location.setOnClickListener(v -> {
            if (selectedLocation.isEmpty()) {
                Toast.makeText(this, "Please  can you select a location", Toast.LENGTH_SHORT).show();
            } else {
                Intent intent = new Intent(select_location.this, selsct_floor.class);
                intent.putExtra("the location", selectedLocation);
                startActivity(intent); } });}}
