package com.example.cw1_imageviewer;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    int[] images = {R.drawable.city, R.drawable.beach, R.drawable.forest, R.drawable.mountain};
    String[] labels = {"City View", "Sunny Beach", "Peaceful Forest", "Majestic Mountain"};
    int index = 0;

    ImageView imageView;
    TextView imageLabel;
    Animation fadeAnim;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        imageView = findViewById(R.id.imageView);
        imageLabel = findViewById(R.id.imageLabel);
        Button btnNext = findViewById(R.id.btnNext);
        Button btnPrev = findViewById(R.id.btnPrev);

        fadeAnim = AnimationUtils.loadAnimation(this, android.R.anim.fade_in);

        showImage();

        btnNext.setOnClickListener(v -> {
            index = (index + 1) % images.length;
            showImage();
        });

        btnPrev.setOnClickListener(v -> {
            index = (index - 1 + images.length) % images.length;
            showImage();
        });
    }

    private void showImage() {
        imageView.setImageResource(images[index]);
        imageLabel.setText(labels[index]);
        imageView.startAnimation(fadeAnim);
    }
}
