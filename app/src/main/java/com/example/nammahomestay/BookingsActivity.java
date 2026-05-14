package com.example.nammahomestay;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.nammahomestay.database.AppDatabase;
import com.example.nammahomestay.database.Booking;

public class BookingsActivity extends AppCompatActivity {

    EditText etName, etPhone, etRooms, etPersons;
    Button btnConfirm;

    AppDatabase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bookings);


        etName = findViewById(R.id.etName);
        etPhone = findViewById(R.id.etPhone);
        etRooms = findViewById(R.id.etRooms);
        etPersons = findViewById(R.id.etPersons);

        btnConfirm = findViewById(R.id.btnConfirm);

        // Using the singleton instance which handles destructive migration
        db = AppDatabase.getInstance(this);

        btnConfirm.setOnClickListener(v -> saveBooking());
    }

    private void saveBooking() {
        Booking booking = new Booking();
        booking.customerName = etName.getText().toString();
        booking.phone = etPhone.getText().toString();
        booking.rooms = etRooms.getText().toString();
        booking.persons = etPersons.getText().toString();

        db.bookingDao().insertBooking(booking);

        Toast.makeText(this,
                "Booking Saved Successfully!",
                Toast.LENGTH_LONG).show();

        finish();
    }
}
