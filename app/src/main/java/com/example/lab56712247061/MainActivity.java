package com.example.lab56712247061;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    Button aboutMeButton, addNoteButton;
    ImageView logo;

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


        aboutMeButton = findViewById(R.id.button);
        logo = findViewById(R.id.imageView);
        logo.setImageResource(R.drawable.notelogo);

        addNoteButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                System.out.println("Cickkkkkkk");
                Intent aboutMeAct = new Intent(getApplicationContext(), AboutMeMainActivity2.class);
                startActivity(aboutMeAct);


            }
        });
        addNoteButton = findViewById(R.id.button);
        addNoteButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                System.out.println("clickkkkkk");
                Intent aboutMeAct = new Intent(getApplicationContext(), AddNoteMainActivity2.class);
                startActivity(aboutMeAct);
            }


        });

    }

}


