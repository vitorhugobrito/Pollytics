package com.example.pollytics;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.pollytics.database.AppDatabase;
import com.example.pollytics.model.Pesquisa;

import java.util.List;

public class EleitoresActivity extends AppCompatActivity {

    ListView listView;
    Button btnVoltar;
    AppDatabase database;

    private void carregarDados() {
        new Thread(() -> {
            List<Pesquisa> lista = database.pesquisaDAO().getAll();

            runOnUiThread(() -> {
                EleitorAdapter adapter = new EleitorAdapter(this, lista);
                listView.setAdapter(adapter);
            });

        }).start();
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_eleitores);

        listView = findViewById(R.id.listViewEleitores);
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