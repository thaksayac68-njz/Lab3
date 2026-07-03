package com.example.lab3;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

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

        Note note1 = new Note();
        Note note2 = new Note();
        User User1 = new User();
        User User2 = new User();

        note1.title = " Woking Lab3 " ;
        note1.content = " class and object " ;
        note1.createdDate = " 3 july 2026 " ;
        note1.getSummary();

        note2.title = " github ";
        note1.content = " share to github " ;
        note1.createdDate = " 15 july 2026 " ;
        note1.getSummary();

        User1.username = " AIMMY " ;
        User1.age = " 19 " ;
        User1.gender = " female " ;
        User1.login();

        User2.username = " Gus " ;
        User2.age = " 19 " ;
        User2.gender = " female " ;
        User2.login();

    }
}