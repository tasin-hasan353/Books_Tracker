package com.example.bookstracker;

import static android.view.View.INVISIBLE;
import static android.view.View.VISIBLE;
import static android.widget.Toast.LENGTH_LONG;

import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.airbnb.lottie.LottieAnimationView;
import com.example.bookstracker.R;
import com.github.barteksc.pdfviewer.PDFView;
import com.github.barteksc.pdfviewer.listener.OnLoadCompleteListener;

public class MainActivity extends AppCompatActivity {
    PDFView myPdfView;
    LottieAnimationView myLottie;

    public static String assetName = "";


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
        myPdfView = findViewById(R.id.myPdfView);
        myLottie = findViewById(R.id.myLottie);


        myLottie.setVisibility(VISIBLE);
        myPdfView.setVisibility(INVISIBLE);


        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                myPdfView.fromAsset(assetName)
                        .onLoad(new OnLoadCompleteListener() {
                            @Override
                            public void loadComplete(int nbPages) {
                                myPdfView.setVisibility(VISIBLE);
                                myLottie.setVisibility(INVISIBLE);
                                Toast.makeText(MainActivity.this, "Loaded Completed", LENGTH_LONG).show();
                            }
                        })
                        .load();

            }
        }, 4000);




    }
}
