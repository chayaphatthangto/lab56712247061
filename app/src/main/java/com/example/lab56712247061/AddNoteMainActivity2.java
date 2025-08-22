package com.example.lab56712247061;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Date;

public class AddNoteMainActivity2 extends AppCompatActivity {

    Button submitButton;
    EditText title,textContent;

    TextView display;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_add_note_main2);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        submitButton = findViewById(R.id.button2);
        title = findViewById(R.id.editTextText);
        textContent = findViewById(R.id.editTextText2);
        display = findViewById(R.id.textView);



submitButton.setOnClickListener(new View.OnClickListener() {
    @Override
    public void onClick(View view) {
         //get data from user (EditText)
        String stringOfTitle = title.getText().toString();
        String stringOfContent = textContent.getText().toString();
        String currentDate = "";


        //create date in TextNote class
        TextNote note = new TextNote();
        note.setTitle(stringOfTitle);
        note.setTextContent(stringOfContent);
        note.createdDate = currentDate;


        //show data

        display.setText(note.display());

    }
});



    }
}