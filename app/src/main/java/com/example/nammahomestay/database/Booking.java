package com.example.nammahomestay.database;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "bookings")
public class Booking {

    @PrimaryKey(autoGenerate = true)
    public int id;

    public String customerName;
    public String phone;
    public String rooms;
    public String persons;
}
