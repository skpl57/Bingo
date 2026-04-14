package com.example.bingosk;

import android.os.Bundle;
import android.os.CountDownTimer;
import android.os.Handler;
import android.os.Looper;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.Random;

public class MainActivity extends AppCompatActivity {

    private CountDownTimer countDownTimer;
    private Button btn1;
    private Button btn2;
    private Button btn3;
    private Button btn4;
    private Button btn5;
    private TextView textView;


    private int aktualnaLiczba;
    private long czasNaZgadniecie = 800L;
    private ArrayList<Integer> wylosowaneBtn = new ArrayList<>();
    private ArrayList<Integer> wylosowaneGlowne = new ArrayList<>();
    private Button[] buttonList = new Button[5];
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
        textView = findViewById(R.id.textView);
        for (int i = 0; i < 6; i++) {
            int liczba = losujLiczbe();
            while (wylosowaneBtn.contains(liczba)){
                liczba = losujLiczbe();
            }
            wylosowaneBtn.add(liczba);
        }
        buttonList[0] = findViewById(R.id.btn1);
        buttonList[1] = findViewById(R.id.btn2);
        buttonList[2] = findViewById(R.id.btn3);
        buttonList[3] = findViewById(R.id.btn4);
        buttonList[4] = findViewById(R.id.btn5);

        for (int i = 0; i < 5; i++) {
            buttonList[i].setText(String.valueOf(wylosowaneBtn.get(i)));
        }
        uruchomZegar();
    }
    private void uruchomZegar(){
        countDownTimer = new CountDownTimer(czasNaZgadniecie * 100,czasNaZgadniecie) {
            @Override
            public void onFinish() {

            }

            @Override
            public void onTick(long l) {
                if(wylosowaneGlowne.size() == 100) return;

                int liczba = losujLiczbe();
                while (wylosowaneGlowne.contains(liczba)){
                    liczba = losujLiczbe();
                }
                wylosowaneGlowne.add(liczba);

                textView.setText(String.valueOf(liczba));
            }
        };
        countDownTimer.start();
    }
    private int losujLiczbe(){
        Random random = new Random();
        return random.nextInt(99) + 1;
    }
}