package com.example.notificacionapi;

import android.Manifest;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;
import java.util.Random;

public class MainActivity extends AppCompatActivity {
    private static final String CANAL_ID = "CANAL_ID";
    private static final int CODIGO_PERMISO = 100;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        crearCanalNotificacion();
        solicitarPermisoNotificaciones();
        mostrarNotificacion();
    }

    // Crear el canal de notificaciones (API 26+)
    private void crearCanalNotificacion() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            CharSequence nombre = "Canal de prueba";
            String descripcion = "Canal para notificaciones de ejemplo";
            int importancia = NotificationManager.IMPORTANCE_DEFAULT;

            NotificationChannel canal = new NotificationChannel(
                    CANAL_ID,
                    nombre,
                    importancia
            );
            canal.setDescription(descripcion);

            NotificationManager manager = getSystemService(NotificationManager.class);
            manager.createNotificationChannel(canal);
        }
    }

    // Mostrar la notificación
    private void mostrarNotificacion() {
        // 🔢 Número aleatorio entre 1 y 99
        int numeroAleatorio = new Random().nextInt(99) + 1;

        // Intent para abrir la nueva Activity
        Intent intent = new Intent(this, DetalleActivity.class);
        intent.putExtra("numero", numeroAleatorio);

        //PendingIntent es una clase que nos permite crear un intent que se ejecutará en el futuro
        PendingIntent pendingIntent = PendingIntent.getActivity(
                this,
                0,
                intent,
                PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE
        );

        //NotificationCompat es una clase que nos permite crear notificaciones
        NotificationCompat.Builder builder = new NotificationCompat.Builder(this, CANAL_ID)
                .setSmallIcon(android.R.drawable.ic_dialog_info)
                .setContentTitle("Número notificado")
                .setContentText("Número generado = " + numeroAleatorio)
                .setContentIntent(pendingIntent)
                .setAutoCancel(true)
                .setPriority(NotificationCompat.PRIORITY_DEFAULT);

        //el metodo from nos permite obtener el servicio de notificaciones del sistema
        NotificationManagerCompat notificationManager = NotificationManagerCompat.from(this);

        // Verificación de permiso (Android 13+)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (checkSelfPermission(Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED) {
                return;
            }
        }

        notificationManager.notify(1, builder.build());
    }

    // Solicitar permiso de notificaciones (Android 13+)
    private void solicitarPermisoNotificaciones() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (checkSelfPermission(Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED) {
                requestPermissions(
                        new String[]{Manifest.permission.POST_NOTIFICATIONS},
                        CODIGO_PERMISO
                );
            }
        }
    }
}