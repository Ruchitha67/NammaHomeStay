package com.example.nammahomestay.database;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "homestays")
public class Homestay {

    @PrimaryKey(autoGenerate = true)
    public int id;

    public String name;
    public String place;
    public String menu;
    public String nearbyPlaces;
    public int price;
}