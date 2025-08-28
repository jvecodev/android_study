package com.meuapp;

import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    // Declaração dos botões que serão utilizados na interface
    private Button btnIniciar, btnConsultar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Define qual layout XML será usado nesta Activity
        setContentView(R.layout.activity_main);

        // Referencia os botões definidos no layout XML
        btnIniciar = findViewById(R.id.btnIniciar);
        btnConsultar = findViewById(R.id.btnConsultar);

        // O botão de consulta só é habilitado após o término do cálculo (via BroadcastReceiver)
        btnConsultar.setEnabled(true);

        // Referência para os campos de entrada numérica
        EditText edtPrimeiro = findViewById(R.id.edtPrimeiro);
        EditText edtSegundo = findViewById(R.id.edtSegundo);

        // Define a ação ao clicar no botão "Iniciar"
        btnIniciar.setOnClickListener(v -> {
            // Converte os textos dos EditTexts em números double
            double primeiro = Double.parseDouble(edtPrimeiro.getText().toString());
            double segundo = Double.parseDouble(edtSegundo.getText().toString());

            // Cria uma Intent para iniciar o serviço em segundo plano
            Intent intent = new Intent(this, MyService.class);
            intent.putExtra("primeiro", primeiro);
            intent.putExtra("segundo", segundo);

            // Inicia o serviço para realizar o cálculo
            startService(intent);
        });

        // Define a ação ao clicar no botão "Consultar"
        btnConsultar.setOnClickListener(v -> {
            // Cria uma Intent para abrir a SegundaActivity, minah inteção de agir
            Intent intent = new Intent(this, SecondActivity.class);
            startActivity(intent); // Inicia a nova Activity
        });
    }

    // Referência para o receiver que escutará quando o cálculo for finalizado
    private MyReceiver meuReceiver;


//
//    @Override
//    protected void onStop() {
//        super.onStop();
//
//        // Remove o receiver para evitar vazamento de memória quando a Activity não estiver visível
//        unregisterReceiver(meuReceiver);
//    }
}
