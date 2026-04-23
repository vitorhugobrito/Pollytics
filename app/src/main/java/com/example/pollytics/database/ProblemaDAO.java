package com.example.pollytics.database;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import com.example.pollytics.model.Problema;

import java.util.List;

@Dao
public interface ProblemaDAO {

    @Insert
    void insert(Problema problema);

    @Query("SELECT * FROM Problema")
    List<Problema> getAll();

    @Query("DELETE FROM Problema")
    void deleteAll();
}
