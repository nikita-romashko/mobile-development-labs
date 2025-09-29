package com.example.educationapplication;

import android.media.Image;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
private Button showOrHideButton;
private TextView fullNameText;
private TextView groupText;
private ImageButton imageVisibleButton;
private ImageView butterflyImage;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        showOrHideButton = findViewById(R.id.hideOrShow);
        fullNameText = findViewById(R.id.fullName);
        groupText = findViewById(R.id.group);

        imageVisibleButton = findViewById(R.id.imageVisible);
        butterflyImage = findViewById(R.id.butterfly);

        showOrHideButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int newVisibility = (fullNameText.getVisibility() == View.VISIBLE)
                        ? View.GONE : View.VISIBLE;

                fullNameText.setVisibility(newVisibility);
                groupText.setVisibility(newVisibility);
                showOrHideButton.setText(newVisibility == View.GONE ? "Показать" : "Скрыть");
            }
        });

        imageVisibleButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int newVisibility = (butterflyImage.getVisibility() == View.VISIBLE)
                        ? View.GONE : View.VISIBLE;

                butterflyImage.setVisibility(newVisibility);
            }
        });
    }
}