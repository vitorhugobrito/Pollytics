package com.example.pollytics;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.location.Location;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.pollytics.database.AppDatabase;
import com.example.pollytics.model.Pesquisa;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.location.Priority;
import com.google.android.gms.tasks.OnSuccessListener;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class DadosActivity extends AppCompatActivity {

    EditText edNome, edCelular;
    Button btnFinalizar, btnPular;
    AppDatabase database;
    FusedLocationProviderClient fusedLocationClient;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_dados);

        edNome = findViewById(R.id.edNome);
        edCelular = findViewById(R.id.edCelular);
        btnFinalizar = findViewById(R.id.btnFinalizar);
        btnPular = findViewById(R.id.btnPular);

        database = AppDatabase.getInstance(this);
        fusedLocationClient = LocationServices.getFusedLocationProviderClient(this);

        btnFinalizar.setOnClickListener(v -> {
            salvarPesquisa(false);
        });

        btnPular.setOnClickListener(v -> {
            salvarPesquisa(true);
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    private void salvarPesquisa(boolean pular) {
        String nome = pular ? "" : edNome.getText().toString();
        String celular = pular ? " " : edCelular.getText().toString();

        String candidato = getIntent().getStringExtra("candidato");
        if (candidato == null) candidato = "Não informado";

        String dataHora = new SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault())
                .format(new Date());

        Pesquisa p = new Pesquisa();
        p.nome = nome;
        p.celular = celular;
        p.candidato = candidato;
        p.dataHora = dataHora;

        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED &&
                ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
            
            ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.ACCESS_FINE_LOCATION}, 100);
            return;
        }

        fusedLocationClient.getCurrentLocation(Priority.PRIORITY_HIGH_ACCURACY, null)
                .addOnSuccessListener(this, location -> {
                    if (location != null) {
                        p.latitude = location.getLatitude();
                        p.longitude = location.getLongitude();
                    }
                    persistirPesquisa(p);
                })
                .addOnFailureListener(e -> {
                    persistirPesquisa(p);
                });
    }

    private void persistirPesquisa(Pesquisa p) {
        new Thread(() -> {
            database.pesquisaDAO().insert(p);
            runOnUiThread(() -> {
                Toast.makeText(this, "Pesquisa finalizada com sucesso!", Toast.LENGTH_SHORT).show();
                Intent intent = new Intent(this, HomeActivity.class);
                intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                startActivity(intent);
                finish();
            });
        }).start();
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == 100) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                salvarPesquisa(false);
            } else {
                Toast.makeText(this, "Permissão de localização negada. A localização não será salva.", Toast.LENGTH_SHORT).show();
                salvarPesquisa(false); 
            }
        }
    }
}