package com.example.pollytics;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.pollytics.database.AppDatabase;
import com.example.pollytics.model.Problema;

public class ProblemasActivity extends AppCompatActivity {

    Button btnProximo;
    CheckBox checkSaude, checkEducacao, checkTransporte, checkViolencia;
    AppDatabase database;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_problemas);

        btnProximo = findViewById(R.id.btnProximo);
        checkSaude = findViewById(R.id.checkSaude);
        checkEducacao = findViewById(R.id.checkEducacao);
        checkTransporte = findViewById(R.id.checkTransporte);
        checkViolencia = findViewById(R.id.checkViolencia);

        database = AppDatabase.getInstance(this);

        btnProximo.setOnClickListener(v -> {
            new Thread(() -> {

                if (checkSaude.isChecked()) {
                    Problema p = new Problema();
                    p.descricao = "Saúde";
                    database.problemaDAO().insert(p);
                }

                if (checkEducacao.isChecked()) {
                    Problema p = new Problema();
                    p.descricao = "Educação";
                    database.problemaDAO().insert(p);
                }

                if (checkTransporte.isChecked()) {
                    Problema p = new Problema();
                    p.descricao = "Transporte";
                    database.problemaDAO().insert(p);
                }

                if (checkViolencia.isChecked()) {
                    Problema p = new Problema();
                    p.descricao = "Violência";
                    database.problemaDAO().insert(p);
                }

            }).start();

            String candidato = getIntent().getStringExtra("candidato");

            Intent intent = new Intent(this, DadosActivity.class);
            intent.putExtra("candidato", candidato);

            startActivity(intent);
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}