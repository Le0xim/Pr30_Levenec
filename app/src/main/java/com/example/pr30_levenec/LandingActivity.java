package com.example.pr30_levenec;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class LandingActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_landing);

        // Клик по правому верхнему углу (Side Menu)
        findViewById(R.id.llProfile).setOnClickListener(v -> {
            startActivity(new Intent(LandingActivity.this, SideMenuActivity.class));
        });

        // Клик по левому гамбургеру
        findViewById(R.id.btnMenuLeft).setOnClickListener(v -> {
            startActivity(new Intent(LandingActivity.this, SideMenuActivity.class));
        });

        // --- ОБРАБОТКА НИЖНЕГО МЕНЮ ---

        // Кнопки по бокам
        findViewById(R.id.navStats).setOnClickListener(v ->
                Toast.makeText(this, "Statistics", Toast.LENGTH_SHORT).show());

        findViewById(R.id.navDiscover).setOnClickListener(v ->
                Toast.makeText(this, "Discover", Toast.LENGTH_SHORT).show());

        findViewById(R.id.navChat).setOnClickListener(v ->
                Toast.makeText(this, "Chat", Toast.LENGTH_SHORT).show());

        findViewById(R.id.navProfile).setOnClickListener(v ->
                Toast.makeText(this, "Profile", Toast.LENGTH_SHORT).show());

        // ЦЕНТРАЛЬНАЯ КНОПКА (Переход на экран Schedule)
        findViewById(R.id.btnCenterSchedule).setOnClickListener(v -> {
            startActivity(new Intent(LandingActivity.this, ScheduleActivity.class));
        });
    }
}