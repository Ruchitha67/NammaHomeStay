package com.example.nammahomestay.database;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import java.util.List;

@Dao
public interface HomestayDao {

    @Insert
    void insert(Homestay homestay);

    @Query("SELECT * FROM homestays")
    List<Homestay> getAllHomestays();
}