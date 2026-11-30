package com.turbogamer;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

public class MainActivity extends Activity {
    public static final String ACTION_ACTIVATE = "com.turbogamer.ACTIVATE";
    public static final String ACTION_DEACTIVATE = "com.turbogamer.DEACTIVATE";
    private TextView status;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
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
        title.setTextSize(28);
        title.setGravity(Gravity.CENTER);
        root.addView(title, new LinearLayout.LayoutParams(-1, -2));

        TextView info = new TextView(this);
        info.setText("Panel de control para tus macros de MacroDroid");
        info.setTextColor(Color.LTGRAY);
        info.setTextSize(15);
        info.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams infoParams = new LinearLayout.LayoutParams(-1, -2);
        infoParams.setMargins(0, 14, 0, 34);
        root.addView(info, infoParams);

        Button activate = new Button(this);
        activate.setText("ACTIVAR TURBO GAMER");
        root.addView(activate, new LinearLayout.LayoutParams(-1, -2));
        activate.setOnClickListener(v -> sendMode(ACTION_ACTIVATE, "Solicitud de activación enviada a MacroDroid"));

        Button deactivate = new Button(this);
        deactivate.setText("DESACTIVAR TURBO GAMER");
        LinearLayout.LayoutParams buttonParams = new LinearLayout.LayoutParams(-1, -2);
        buttonParams.setMargins(0, 16, 0, 0);
        root.addView(deactivate, buttonParams);
        deactivate.setOnClickListener(v -> sendMode(ACTION_DEACTIVATE, "Solicitud de desactivación enviada a MacroDroid"));

        status = new TextView(this);
        status.setText("Estado: esperando una acción");
        status.setTextColor(Color.WHITE);
        status.setTextSize(14);
        status.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams statusParams = new LinearLayout.LayoutParams(-1, -2);
        statusParams.setMargins(0, 30, 0, 0);
        root.addView(status, statusParams);

        TextView disclaimer = new TextView(this);
        disclaimer.setText("Nota: la app envía eventos a MacroDroid. No modifica por sí sola el rendimiento, los FPS ni los ajustes del sistema.");
        disclaimer.setTextColor(Color.GRAY);
        disclaimer.setTextSize(12);
        disclaimer.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams noteParams = new LinearLayout.LayoutParams(-1, -2);
        noteParams.setMargins(0, 24, 0, 0);
        root.addView(disclaimer, noteParams);
        setContentView(root);
    }

    private void sendMode(String action, String message) {
        sendBroadcast(new Intent(action));
        status.setText(message);
    }
}
