package com.example.pollytics;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.pollytics.database.AppDatabase;
import com.example.pollytics.model.Candidato;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CandidatosEspontaneosActivity extends AppCompatActivity {

    TextView txtRanking;
    Button btnVoltar;
    AppDatabase database;

    private void carregarDados() {
        new Thread(() -> {
            List<Candidato> lista = database.candidatoDAO().getAll();
            Map<String, Integer> contagem = new HashMap<>();

            for (Candidato c : lista) {
                String nome = c.getNome();

                if (nome == null || nome.trim().isEmpty()) continue;

                nome = nome.trim().toLowerCase();
                contagem.put(nome, contagem.getOrDefault(nome, 0) + 1);
            }

            List<Map.Entry<String, Integer>> ranking =
                    new ArrayList<>(contagem.entrySet());

            ranking.sort((a, b) -> b.getValue() - a.getValue());
            runOnUiThread(() -> mostrarRanking(ranking));
        }).start();
    }

    private void mostrarRanking(List<Map.Entry<String, Integer>> ranking) {
        if (ranking.isEmpty()) {
            txtRanking.setText("Nenhum dado disponível.");
            return;
        }

        StringBuilder texto = new StringBuilder();

        int posicao = 1;

        for (Map.Entry<String, Integer> entry : ranking) {

            String nome = capitalize(entry.getKey());
            int qtd = entry.getValue();

            texto.append(posicao)
                    .append("º - ")
                    .append(nome)
                    .append(" (")
                    .append(qtd)
                    .append(" votos)\n\n");

            posicao++;
        }

        txtRanking.setText(texto.toString());
    }

    private String capitalize(String nome) {
        if (nome.length() == 0) return nome;
        return nome.substring(0,1).toUpperCase() + nome.substring(1);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_candidatos_espontaneos);

        txtRanking = findViewById(R.id.txtRanking);
        btnVoltar = findViewById(R.id.btnVoltar);

        database = AppDatabase.getInstance(this);

        carregarDados();

        btnVoltar.setOnClickListener(v -> finish());

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}