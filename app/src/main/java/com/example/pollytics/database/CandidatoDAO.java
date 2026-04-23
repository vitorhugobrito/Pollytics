package com.example.pollytics.database;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import com.example.pollytics.model.Candidato;

import java.util.List;

@Dao
public interface CandidatoDAO {
    @Insert
    void insert(Candidato candidato);

    @Query("SELECT * FROM Candidato")
    List<Candidato> getAll();

    @Query("DELETE FROM Candidato")
    void deleteAll();
}
