package com.example.pollytics;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.pollytics.database.AppDatabase;
import com.example.pollytics.model.Pesquisa;
import com.github.mikephil.charting.charts.PieChart;
import com.github.mikephil.charting.data.*;

import java.util.*;

public class ResultadoActivity extends AppCompatActivity {

    TextView txtTotal, txtInsight, txtResultados;
    PieChart pieChart;
    Button btnVoltar;

    AppDatabase database;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_resultado);

        txtTotal = findViewById(R.id.txtTotal);
        txtInsight = findViewById(R.id.txtInsight);
        txtResultados = findViewById(R.id.txtResultados);
        pieChart = findViewById(R.id.pieChart);
        btnVoltar = findViewById(R.id.btnVoltar);

        database = AppDatabase.getInstance(this);

        carregarResultados();

        btnVoltar.setOnClickListener(v -> finish());
    }

    private void carregarResultados() {

        new Thread(() -> {

            List<Pesquisa> lista = database.pesquisaDAO().getAll();

            Map<String, Integer> votos = new HashMap<>();

            for (Pesquisa p : lista) {
                String candidato = p.candidato;

                if (candidato == null) candidato = "Indefinido";

                votos.put(candidato, votos.getOrDefault(candidato, 0) + 1);
            }

            int total = lista.size();

            runOnUiThread(() -> {
                txtTotal.setText("Total de eleitores: " + total);

                StringBuilder resultadoTexto = new StringBuilder();

                for (String candidato : votos.keySet()) {
                    int qtd = votos.get(candidato);
                    int porcentagem = (qtd * 100) / total;

                    resultadoTexto.append(candidato)
                            .append(" - ")
                            .append(qtd)
                            .append(" votos (")
                            .append(porcentagem)
                            .append("%)\n\n");
                }

                txtResultados.setText(resultadoTexto.toString());

                montarGrafico(votos);
                gerarInsight(votos, total);
            });

        }).start();
    }

    private void montarGrafico(Map<String, Integer> votos) {

        List<PieEntry> entries = new ArrayList<>();

        for (String candidato : votos.keySet()) {
            entries.add(new PieEntry(votos.get(candidato), candidato));
        }

        PieDataSet dataSet = new PieDataSet(entries, "Votos");
        dataSet.setColors(new int[]{
                android.R.color.holo_blue_dark,
                android.R.color.holo_red_dark,
                android.R.color.holo_green_dark,
                android.R.color.holo_orange_dark
        }, this);

        PieData data = new PieData(dataSet);
        pieChart.setData(data);
        pieChart.invalidate();
    }

    private void gerarInsight(Map<String, Integer> votos, int total) {

        String vencedor = "";
        int maior = 0;

        for (String c : votos.keySet()) {
            if (votos.get(c) > maior) {
                maior = votos.get(c);
                vencedor = c;
            }
        }

        if (total > 0) {
            int porcentagem = (maior * 100) / total;
            txtInsight.setText("Líder: " + vencedor + " (" + porcentagem + "% dos votos)");
        }
    }
}