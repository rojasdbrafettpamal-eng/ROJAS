package com.turbogamer;

import android.app.Activity;
import android.app.NotificationManager;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.media.AudioManager;
import android.os.Bundle;
import android.provider.Settings;
import android.view.Gravity;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

public class MainActivity extends Activity {
    private static final String PREFS = "turbo_gamer_state";
    private static final String ACTIVE = "active";
    private static final int[] STREAMS = {
        AudioManager.STREAM_MUSIC,
        AudioManager.STREAM_RING,
        AudioManager.STREAM_NOTIFICATION,
        AudioManager.STREAM_SYSTEM
    };
    private AudioManager audio;
    private NotificationManager notifications;
    private Button toggle;
    private TextView status;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        audio = (AudioManager) getSystemService(Context.AUDIO_SERVICE);
        notifications = (NotificationManager) getSystemService(Context.NOTIFICATION_SERVICE);

        getWindow().setStatusBarColor(Color.rgb(12, 18, 32));
        getWindow().setNavigationBarColor(Color.rgb(12, 18, 32));

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setGravity(Gravity.CENTER_HORIZONTAL);
        root.setPadding(28, 48, 28, 28);
        root.setBackgroundColor(Color.rgb(12, 18, 32));

        TextView title = new TextView(this);
        title.setText("TURBO GAMER");
        title.setTextColor(Color.WHITE);
        title.setTextSize(29);
        title.setGravity(Gravity.CENTER);
        root.addView(title, new LinearLayout.LayoutParams(-1, -2));

        TextView info = new TextView(this);
        info.setText("Modo de juego: silencio y menos interrupciones");
        info.setTextColor(Color.LTGRAY);
        info.setTextSize(15);
        info.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams infoParams = new LinearLayout.LayoutParams(-1, -2);
        infoParams.setMargins(0, 18, 0, 36);
        root.addView(info, infoParams);

        toggle = new Button(this);
        root.addView(toggle, new LinearLayout.LayoutParams(-1, -2));
        toggle.setOnClickListener(v -> {
            if (isActive()) {
                deactivateMode();
            } else {
                activateMode();
            }
        });

        status = new TextView(this);
        status.setTextColor(Color.WHITE);
        status.setTextSize(14);
        status.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams statusParams = new LinearLayout.LayoutParams(-1, -2);
        statusParams.setMargins(0, 28, 0, 0);
        root.addView(status, statusParams);

        TextView note = new TextView(this);
        note.setText("Silencia multimedia, tono, notificaciones y sonidos del sistema. Las alarmas se dejan sin modificar. No aumenta los FPS.");
        note.setTextColor(Color.GRAY);
        note.setTextSize(12);
        note.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams noteParams = new LinearLayout.LayoutParams(-1, -2);
        noteParams.setMargins(0, 26, 0, 0);
        root.addView(note, noteParams);

        setContentView(root);
        refreshUi();
    }

    @Override
    protected void onResume() {
        super.onResume();
        refreshUi();
    }

    private boolean isActive() {
        return getSharedPreferences(PREFS, MODE_PRIVATE).getBoolean(ACTIVE, false);
    }

    private void activateMode() {
        if (!notifications.isNotificationPolicyAccessGranted()) {
            status.setText("Primero permite a Turbo Gamer controlar No molestar. Luego vuelve y toca el botón.");
            try {
                startActivity(new Intent(Settings.ACTION_NOTIFICATION_POLICY_ACCESS_SETTINGS));
            } catch (Exception e) {
                status.setText("No se pudo abrir el permiso. Busca 'Acceso a No molestar' en Ajustes.");
            }
            return;
        }

        android.content.SharedPreferences prefs = getSharedPreferences(PREFS, MODE_PRIVATE);
        android.content.SharedPreferences.Editor edit = prefs.edit();
        for (int stream : STREAMS) {
            edit.putInt("volume_" + stream, audio.getStreamVolume(stream));
        }
        edit.putInt("previous_dnd", notifications.getCurrentInterruptionFilter());
        edit.putBoolean(ACTIVE, true);
        edit.apply();

        for (int stream : STREAMS) {
            audio.setStreamVolume(stream, 0, 0);
        }
        notifications.setInterruptionFilter(NotificationManager.INTERRUPTION_FILTER_NONE);

        sendBroadcast(new Intent("com.turbogamer.ACTIVATE"));
        refreshUi();
        status.setText("Modo activado: sonido multimedia y sonidos de avisos silenciados.");
    }

    private void deactivateMode() {
        if (!notifications.isNotificationPolicyAccessGranted()) {
            status.setText("Hace falta el permiso de No molestar para restaurar el modo anterior.");
            try {
                startActivity(new Intent(Settings.ACTION_NOTIFICATION_POLICY_ACCESS_SETTINGS));
            } catch (Exception ignored) { }
            return;
        }

        android.content.SharedPreferences prefs = getSharedPreferences(PREFS, MODE_PRIVATE);
        for (int stream : STREAMS) {
            int previous = prefs.getInt("volume_" + stream, -1);
            if (previous >= 0) {
                int max = audio.getStreamMaxVolume(stream);
                audio.setStreamVolume(stream, Math.min(previous, max), 0);
            }
        }
        int previousDnd = prefs.getInt("previous_dnd", NotificationManager.INTERRUPTION_FILTER_ALL);
        notifications.setInterruptionFilter(previousDnd);
        prefs.edit().putBoolean(ACTIVE, false).apply();

        sendBroadcast(new Intent("com.turbogamer.DEACTIVATE"));
        refreshUi();
        status.setText("Modo desactivado: se restauraron los niveles de sonido anteriores.");
    }

    private void refreshUi() {
        if (toggle == null || status == null) return;
        boolean active = isActive();
        toggle.setText(active ? "DESACTIVAR MODO JUEGO" : "ACTIVAR MODO JUEGO");
        status.setText(active ? "Estado: ACTIVADO" : "Estado: DESACTIVADO");
    }
}
