package com.example.fastfoodorderapp;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class ResumenPedidoActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_resumen_pedido);

        TextView tvResumen = findViewById(R.id.tvResumen);
        Button btnConfirmar = findViewById(R.id.btnConfirmar);
        Button btnCancelar = findViewById(R.id.btnCancelar); // 👈 nuevo

        String resumen = getIntent().getStringExtra("pedido_resumen");
        tvResumen.setText(resumen);

        // CONFIRMAR
        btnConfirmar.setOnClickListener(v -> {
            Toast.makeText(this, "Pedido confirmado ✅", Toast.LENGTH_LONG).show();
            Log.d("PEDIDO", "Pedido confirmado");

            Intent intent = new Intent(this, MainActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(intent);
            finish();
        });

        // CANCELAR
        btnCancelar.setOnClickListener(v -> {
            Toast.makeText(this, "Pedido cancelado ❌", Toast.LENGTH_SHORT).show();
            Log.d("PEDIDO", "Pedido cancelado");
            finish();
        });
    }
}