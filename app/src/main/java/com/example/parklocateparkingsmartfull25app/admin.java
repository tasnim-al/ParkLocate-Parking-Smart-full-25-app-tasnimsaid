package com.example.parklocateparkingsmartfull25app;
import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
public class admin extends AppCompatActivity {
    EditText edtLocationName, edtStatus;
   Button btnAdd, btnUpdate, btnDelete;
    DatabaseReference databaseRef;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin);
        databaseRef = FirebaseDatabase.getInstance()
                .getReference("hello in ParkLocate")
                .child("Locations");
        DatabaseReference rootRef = FirebaseDatabase.getInstance()
                .getReference("ParkLocate");
        rootRef.child("The Locations is ").child("Muscat Mall").setValue("is Available");
        rootRef.child("the Locations").child("City Centre Muscat").setValue("sorry a Full");
        rootRef.child("the Locations").child("Mall of Oman").setValue("is Available");
        edtLocationName =findViewById(R.id.edtLN);
        edtStatus = findViewById(R.id.edtS);
        btnAdd = findViewById(R.id.Add);
        btnUpdate = findViewById(R.id.Update);
        btnDelete = findViewById(R.id.Delete);
        btnAdd.setOnClickListener(v -> {
            String location = edtLocationName.getText().toString().trim();
            String status = edtStatus.getText().toString().trim();
            if (location.isEmpty() || status.isEmpty()) {
                Toast.makeText(this, "Please get the all  fields", Toast.LENGTH_SHORT).show();
                return;}
            databaseRef.child (location).setValue(status);
            Toast.makeText(this, "is a Parking Successfully", Toast.LENGTH_SHORT).show();});
        btnUpdate.setOnClickListener(v -> {
            String location = edtLocationName.getText().toString().trim();
            String status = edtStatus.getText().toString().trim();
            if (location.isEmpty() || status.isEmpty()) {
                Toast.makeText(this, "Please get the all  fields", Toast.LENGTH_SHORT).show();
                return;}
            databaseRef.child(location).setValue(status);
            Toast.makeText(this, "is a Parking Successfully", Toast.LENGTH_SHORT).show();});
        btnDelete.setOnClickListener(v -> {
            String location = edtLocationName.getText().toString().trim();
            if (location.isEmpty()) {
                Toast.makeText(this, " can Enter the location for a  name", Toast.LENGTH_SHORT).show();
                return;}
            databaseRef.child (location).removeValue();
            Toast.makeText(this, "Parking can a Deleted Successfully", Toast.LENGTH_SHORT).show();});}}
