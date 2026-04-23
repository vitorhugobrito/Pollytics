package com.example.pollytics;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.pollytics.database.AppDatabase;
import com.example.pollytics.model.Candidato;

import java.util.ArrayList;

public class EspontaneaActivity extends AppCompatActivity {

    EditText edNome;
    ListView listViewCandidatos;
    Button btnAdicionar, btnFinalizar;

    ArrayList<Candidato> candidatos = new ArrayList<>();
    ArrayList<String> nomes = new ArrayList<>();
    ArrayAdapter<String> adapter;

    AppDatabase database;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_espontanea);

        edNome = findViewById(R.id.edNome);
        listViewCandidatos = findViewById(R.id.listViewCandidatos);
        btnAdicionar = findViewById(R.id.btnAdicionar);
        btnFinalizar = findViewById(R.id.btnFinalizar);

        candidatos = new ArrayList<>();
        nomes = new ArrayList<>();

        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, nomes);
        listViewCandidatos.setAdapter(adapter);

        database = AppDatabase.getInstance(this);

        btnAdicionar.setOnClickListener(v -> {
            String nome = edNome.getText().toString().toUpperCase();
            if (!nome.isEmpty()) {
                Candidato candidato = new Candidato(nome);
                candidatos.add(candidato);
                nomes.add(nome);
                adapter.notifyDataSetChanged();
                edNome.setText("");
            }
        });

        btnFinalizar.setOnClickListener(v -> {
            new Thread(() -> {
                for (Candidato c : candidatos) {
                    database.candidatoDAO().insert(c);
                }
                
                runOnUiThread(() -> {
                    Intent intent = new Intent(EspontaneaActivity.this, AssistidaActivity.class);
                    startActivity(intent);
                    finish();
                });
            }).start();
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}