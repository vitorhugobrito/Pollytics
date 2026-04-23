package com.example.pollytics.model;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity
public class Candidato {
    @PrimaryKey(autoGenerate = true)
    private int id;
    private String nome;

    public Candidato(String nome) {
        this.nome = nome;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
}