package com.example.bingosk;

import android.graphics.Color;
import android.os.Bundle;
import android.os.CountDownTimer;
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
    private TextView textView;

    private int aktualnaLiczba;
    private int poprzedniaLiczba;
    private int dobrzeKliknieto = 0;

    private long INTERWAL = 1000L;
    private int ILOSC_LICZB = 10;

    private ArrayList<Integer> wylosowaneBtn = new ArrayList<>();
    private ArrayList<Integer> wylosowaneGlowne = new ArrayList<>();
    private ArrayList<Boolean> czyMoznaKliknac = new ArrayList<>();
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
        for (int i = 0; i < 5; i++) {
            czyMoznaKliknac.add(true);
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
            Button temp = buttonList[i];
            int index = i;
            temp.setText(String.valueOf(wylosowaneBtn.get(i)));
            temp.setOnClickListener(
                    v -> {
                        if (!czyMoznaKliknac.get(index)) return;
                        if(aktualnaLiczba == Integer.parseInt(temp.getText().toString())){
                            temp.setBackgroundColor(Color.parseColor("#00FF00"));
                            dobrzeKliknieto++;
                            if(dobrzeKliknieto == 5) wygrana();
                        }
                        else temp.setBackgroundColor(Color.parseColor("#FF0000"));
                        czyMoznaKliknac.set(index, false);
                        czyKoniec();
                    }
            );
        }
        uruchomZegar();
    }
    private void uruchomZegar(){
        countDownTimer = new CountDownTimer(INTERWAL * ILOSC_LICZB, INTERWAL) {
            @Override
            public void onFinish() {
                poprzedniaLiczba = aktualnaLiczba;
                czyByla();
                textView.setText("Koniec Gry\n Zdobyto: "+  dobrzeKliknieto +"pkt");
            }
            @Override
            public void onTick(long l) {
                int liczba = losujLiczbe();
                while (wylosowaneGlowne.contains(liczba)) liczba = losujLiczbe();
                wylosowaneGlowne.add(liczba);

                textView.setText(String.valueOf(liczba));

                if(wylosowaneGlowne.size() >= 2) poprzedniaLiczba = aktualnaLiczba;

                aktualnaLiczba = liczba;
                czyByla();
            }
        };
        countDownTimer.start();
    }
    private int losujLiczbe(){
        Random random = new Random();
        return random.nextInt(ILOSC_LICZB) + 1;
    }
    private void czyByla(){
        for (int i = 0; i < 5; i++) {
            Button temp = buttonList[i];
            if(Integer.parseInt(temp.getText().toString()) == poprzedniaLiczba && czyMoznaKliknac.get(i)){
                czyMoznaKliknac.set(i, false);
                temp.setBackgroundColor(Color.parseColor("#FF0000"));
            }
        }
        czyKoniec();
    }
    private void czyKoniec(){
        int liczbaKliknietych = 0;
        for (int i = 0; i < 5; i++) {
            if(!czyMoznaKliknac.get(i)) liczbaKliknietych++;
        }
        if(liczbaKliknietych == 5) {
            countDownTimer.cancel();
            textView.setText("Koniec Gry\n Zdobyto: "+  dobrzeKliknieto +"pkt");
        }
    }
    private void wygrana(){
        countDownTimer.cancel();
        textView.setText("Wygrana!!!\n Zdobyto: "+  dobrzeKliknieto +"pkt");
    }
}