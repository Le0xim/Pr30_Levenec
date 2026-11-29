package com.example.pr30_levenec;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class SideMenuActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_side_menu);

        // Закрытие меню (крестик)
        findViewById(R.id.btnClose).setOnClickListener(v -> finish());

        // Обработка кликов по пунктам меню
        findViewById(R.id.menuProfile).setOnClickListener(v -> Toast.makeText(this, "Profile", Toast.LENGTH_SHORT).show());

        findViewById(R.id.menuSchedule).setOnClickListener(v -> {
            startActivity(new Intent(this, ScheduleActivity.class));
            finish(); // Закрываем меню при переходе
        });

        findViewById(R.id.menuStats).setOnClickListener(v -> Toast.makeText(this, "Statistics", Toast.LENGTH_SHORT).show());
        findViewById(R.id.menuDiscover).setOnClickListener(v -> Toast.makeText(this, "Discover Combat", Toast.LENGTH_SHORT).show());
        findViewById(R.id.menuChat).setOnClickListener(v -> Toast.makeText(this, "Chat", Toast.LENGTH_SHORT).show());
        findViewById(R.id.menuLang).setOnClickListener(v -> Toast.makeText(this, "Change Language", Toast.LENGTH_SHORT).show());
        findViewById(R.id.menuSkin).setOnClickListener(v -> Toast.makeText(this, "Change App Skin", Toast.LENGTH_SHORT).show());

        // Logout
        findViewById(R.id.menuLogout).setOnClickListener(v -> {
            // Возвращаемся на экран логина (MainActivity) и очищаем стек активности
            Intent intent = new Intent(this, MainActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            finish();
        });
    }
}