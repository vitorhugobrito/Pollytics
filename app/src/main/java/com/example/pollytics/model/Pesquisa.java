package com.example.pollytics.model;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity
public class Pesquisa {

    @PrimaryKey(autoGenerate = true)
    public int id;

    public String candidato;
    public String nome;
    public String celular;
    public String dataHora;
    public double latitude;
    public double longitude;
}
