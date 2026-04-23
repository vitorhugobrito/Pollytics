package com.example.pollytics;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class AssistidaActivity extends AppCompatActivity {

    RadioGroup radioGroup;
    Button btnProximo;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_assistida);

        radioGroup = findViewById(R.id.radioGroupCandidatos);
        btnProximo = findViewById(R.id.btnProximo);

        btnProximo.setOnClickListener(v -> {
            int id = radioGroup.getCheckedRadioButtonId();

            if (id != -1) {
                RadioButton selected = findViewById(id);
                String candidato = selected.getText().toString();

                Intent intent = new Intent(this, ProblemasActivity.class);
                intent.putExtra("candidato", candidato);
                startActivity(intent);
            }
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}