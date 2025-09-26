package com.example.czaszycia3gr2;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ImageButton;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {
private TextView textViewPunkty;
private ImageButton imageButtonGora;
private ImageButton imageButtondol;
private int punkty;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);


        imageButtondol = findViewById(R.id.imageButton2);
        imageButtonGora = findViewById(R.id.imageButton);
        textViewPunkty = findViewById(R.id.textViewPunkty);
        Log.i("CZAS_ZYCIA", "Wywolana onCreate");
        if(savedInstanceState !=null){
            punkty = savedInstanceState.getInt("PUNKTY");
            textViewPunkty.setText(String.valueOf(punkty));
        }
        imageButtonGora.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        punkty++;
                        textViewPunkty.setText(String.valueOf(punkty));
                    }
                }
        );
        imageButtondol.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        punkty--;
                        textViewPunkty.setText(String.valueOf(punkty));
                    }
                }
        );
    }

    @Override
    protected void onPause() {
        super.onPause();
        Log.i("CZAS_ZYCIA","Wywolana onPause");
    }

    @Override
    protected void onRestart() {
        super.onRestart();
        Log.i("CZAS_ZYCIA","Wywolana onRestart");
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        Log.i("CZAS_ZYCIA","Wywolana onDestroy");
    }

    @Override
    protected void onStop() {
        super.onStop();
        Log.i("CZAS_ZYCIA","Wywolana onStop");
    }

    @Override
    protected void onResume() {
        super.onResume();
        Log.i("CZAS_ZYCIA","Wywolana onResume");
    }

    @Override
    protected void onStart() {
        super.onStart();
        Log.i("CZAS_ZYCIA","Wywolana onStart");
    }

    @Override
    protected void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        Log.i("CZAS_ZYCIA","Wywolana onSaveInstanceState");
        outState.putInt("PUNKTY",punkty);
    }
}