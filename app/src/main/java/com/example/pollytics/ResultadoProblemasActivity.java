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
import com.example.pollytics.model.Problema;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ResultadoProblemasActivity extends AppCompatActivity {

    TextView txtProblemas;
    Button btnVoltar;
    AppDatabase database;

    private void carregarDados() {
        new Thread(() -> {

            List<Problema> lista = database.problemaDAO().getAll();

            Map<String, Integer> contagem = new HashMap<>();

            for (Problema p : lista) {
                String desc = p.descricao;

                if (desc == null || desc.trim().isEmpty()) continue;

                desc = desc.trim().toLowerCase();

                contagem.put(desc, contagem.getOrDefault(desc, 0) + 1);
            }

            List<Map.Entry<String, Integer>> ranking =
                    new ArrayList<>(contagem.entrySet());

            ranking.sort((a, b) -> b.getValue() - a.getValue());
            runOnUiThread(() -> mostrarRanking(ranking));
        }).start();
    }

    private void mostrarRanking(List<Map.Entry<String, Integer>> ranking) {

        if (ranking.isEmpty()) {
            txtProblemas.setText("Nenhum problema registrado.");
            return;
        }

        StringBuilder texto = new StringBuilder();

        int posicao = 1;

        for (Map.Entry<String, Integer> entry : ranking) {

            String problema = capitalize(entry.getKey());
            int qtd = entry.getValue();

            texto.append(posicao)
                    .append("º - ")
                    .append(problema)
                    .append(" (")
                    .append(qtd)
                    .append(" citações)\n\n");

            posicao++;
        }

        txtProblemas.setText(texto.toString());
    }

    private String capitalize(String texto) {
        if (texto.length() == 0) return texto;
        return texto.substring(0,1).toUpperCase() + texto.substring(1);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_resultado_problemas);

        txtProblemas = findViewById(R.id.txtProblemas);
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