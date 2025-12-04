package com.example.viewimages;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;

public class MainActivity extends AppCompatActivity {

    ImageView imageView;
    Button btnNext, btnPrev;

    int[] images = {
            R.drawable.img1,
            R.drawable.img2
    };

    int index = 0; // Start from first image

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        imageView = findViewById(R.id.imageView);
        btnNext = findViewById(R.id.btnNext);
        btnPrev = findViewById(R.id.btnPrev);

        // Display first image
        imageView.setImageResource(images[index]);

        btnNext.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                index++;
                if (index == images.length) {
                    index = 0; // wrap to first
                }
                imageView.setImageResource(images[index]);
            }
        });

        btnPrev.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                index--;
                if (index < 0) {
                    index = images.length - 1; // wrap to last
                }
                imageView.setImageResource(images[index]);
            }
        });
    }
}