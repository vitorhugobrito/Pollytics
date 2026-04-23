package com.example.pollytics.database;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import com.example.pollytics.model.Pesquisa;

import java.util.List;

@Dao
public interface PesquisaDAO {

    @Insert
    void insert(Pesquisa pesquisa);

    @Query("SELECT * FROM Pesquisa")
    List<Pesquisa> getAll();

    @Query("DELETE FROM Pesquisa")
    void deleteAll();
}
