package com.example.notificacionapi;


import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.activity.EdgeToEdge;

public class DetalleActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_detalle);

        TextView txtMensaje = findViewById(R.id.txtMensaje);
        int numero = getIntent().getIntExtra("numero", 0);
        txtMensaje.setText("Se le ha notificado el número: " + numero);
    }
}