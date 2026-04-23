package com.example.pollytics;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.pollytics.database.AppDatabase;

public class HomeAdminActivity extends AppCompatActivity {

    Button btnEleitores, btnEspontanea, btnProblemas,btnResultado, btnLimpar, btnFinalizar;
    AppDatabase database;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_home_admin);

        btnEleitores = findViewById(R.id.btnEleitores);
        btnEspontanea = findViewById(R.id.btnEspontanea);
        btnProblemas = findViewById(R.id.btnProblemas);
        btnResultado = findViewById(R.id.btnResultado);
        btnLimpar = findViewById(R.id.btnLimpar);
        btnFinalizar = findViewById(R.id.btnFinalizar);

        database = AppDatabase.getInstance(this);

        btnEleitores.setOnClickListener(v -> {
            Intent intent = new Intent(HomeAdminActivity.this, EleitoresActivity.class);
            startActivity(intent);
        });

        btnEspontanea.setOnClickListener(v -> {
            Intent intent = new Intent(HomeAdminActivity.this, CandidatosEspontaneosActivity.class);
            startActivity(intent);
        });

        btnProblemas.setOnClickListener(v -> {
            Intent intent = new Intent(HomeAdminActivity.this, ResultadoProblemasActivity.class);
            startActivity(intent);
        });

        btnResultado.setOnClickListener(v -> {
            Intent intent = new Intent(HomeAdminActivity.this, ResultadoActivity.class);
            startActivity(intent);
        });

        btnFinalizar.setOnClickListener(v -> {
            Intent intent = new Intent(HomeAdminActivity.this, SigninActivity.class);
            startActivity(intent);
            finish();
        });

        btnLimpar.setOnClickListener(v -> {
            new AlertDialog.Builder(this)
                    .setTitle("Confirmar")
                    .setMessage("Deseja realmente apagar todos os dados?")
                    .setPositiveButton("Sim", (dialog, which) -> {

                        new Thread(() -> {

                            database.pesquisaDAO().deleteAll();
                            database.candidatoDAO().deleteAll();
                            database.problemaDAO().deleteAll();

                            runOnUiThread(() -> {
                                Toast.makeText(this, "Dados apagados!", Toast.LENGTH_SHORT).show();
                            });

                        }).start();

                    })
                    .setNegativeButton("Cancelar", null)
                    .show();
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}