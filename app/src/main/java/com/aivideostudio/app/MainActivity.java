package com.aivideostudio.app;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.widget.*;

public class MainActivity extends Activity {

    LinearLayout layout;

    @Override
    public void onCreate(Bundle state) {
        super.onCreate(state);

        ScrollView scroll = new ScrollView(this);
        scroll.setBackgroundColor(Color.parseColor("#090713"));
        scroll.setFitsSystemWindows(true);

        layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(40, 70, 40, 50);

        scroll.addView(layout);
        setContentView(scroll);

        title("AI VIDEO STUDIO", 30);
        title("Твоя личная киностудия", 16);

        title("Режим создания", 20);
        selector("Текст в видео", "Фото в видео");

        title("Описание сюжета", 20);

        EditText prompt = new EditText(this);
        prompt.setHint("Опиши свой фильм или мультфильм...");
        prompt.setTextColor(Color.WHITE);
        prompt.setHintTextColor(Color.GRAY);
        prompt.setMinLines(5);
        prompt.setPadding(25, 25, 25, 25);
        prompt.setBackground(card("#191426"));
        layout.addView(prompt);

        title("Стиль видео", 20);
        selector("3D мультфильм", "Кино",
                 "Аниме", "Реализм", "Фантастика");

        title("Длительность", 20);
        selector("15 секунд", "30 секунд",
                 "60 секунд", "120 секунд");

        title("Формат видео", 20);
        selector("9:16 TikTok", "16:9 YouTube",
                 "1:1 Instagram");

        title("Качество", 20);
        selector("720p HD", "1080p Full HD");

        button("СОЗДАТЬ ВИДЕО", v -> {
            if (prompt.getText().toString().trim().isEmpty()) {
                prompt.setError("Введите описание сюжета");
            } else {
                Toast.makeText(this,
                    "AI-движок пока не подключён",
                    Toast.LENGTH_LONG).show();
            }
        });

        button("МОИ ПРОЕКТЫ", v ->
            Toast.makeText(this,
                "Пока нет сохранённых видео",
                Toast.LENGTH_SHORT).show()
        );
    }

    void title(String text, int size) {
        TextView t = new TextView(this);
        t.setText(text);
        t.setTextSize(size);
        t.setTextColor(Color.WHITE);
        t.setTypeface(null, Typeface.BOLD);
        t.setPadding(0, 30, 0, 18);
        layout.addView(t);
    }

    void selector(String... items) {
        Spinner s = new Spinner(this);
        ArrayAdapter<String> adapter =
            new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item,
                items);

        adapter.setDropDownViewResource(
            android.R.layout.simple_spinner_dropdown_item);

        s.setAdapter(adapter);
        s.setPadding(20, 20, 20, 20);
        s.setBackground(card("#211735"));
        layout.addView(s);
    }

    GradientDrawable card(String color) {
        GradientDrawable d = new GradientDrawable();
        d.setColor(Color.parseColor(color));
        d.setCornerRadius(30);
        return d;
    }

    void button(String text, View.OnClickListener action) {
        Button b = new Button(this);
        b.setText(text);
        b.setTextColor(Color.WHITE);
        b.setTextSize(17);
        b.setBackground(card("#7928E8"));
        b.setOnClickListener(action);

        LinearLayout.LayoutParams p =
            new LinearLayout.LayoutParams(-1, 130);
        p.setMargins(0, 30, 0, 0);
        layout.addView(b, p);
    }
}
