package com.example.projetointegradomemo;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

class tela04 extends AppCompatActivity implements View.OnClickListener {

    TextView contaJogo;
    Button btn;

    @SuppressLint({"WrongViewCast", "MissingInflatedId"})
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.tela04);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        contaJogo = findViewById(R.id.textView6);
        btn = findViewById(R.id.button3);
        btn.setOnClickListener(this);
        Intent i = getIntent();
        if(i != null){
            Bundle jogo = new Bundle();
            jogo = i.getExtras();
            if(jogo != null){
                contaJogo.setText(Integer.toString(jogo.getInt("Tentativa")));
            }
        }
    }

    @Override
    public void onClick(View view) {
        if (view == btn)
        {
            Intent i = new Intent(this, MainActivity.class);
            startActivity(i);
        }
    }

}