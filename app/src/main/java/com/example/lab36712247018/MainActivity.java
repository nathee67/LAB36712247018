package com.example.lab36712247018;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    Button addButton;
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
        addButton = findViewById(R.id.button);
        addButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                System.out.println("Click!!!!");
                Intent addNoteAct = new Intent(getApplicationContext(),AddNoteActivity.class);
                startActivity(addNoteAct);
            }
        });

    }

 //   public static void main(String[] args) {
//        Note note1 = new Note();
//        note1. title = "OPP homework";
//        note1. content ="Home";
//        note1.createdDate = "11/02/2025";
//
//        note1.getSummary();
//
//        Note note2 = new Note();
//        note2.title = "cat";
//        note2.content = "Cuteness";
//        note2.createdDate = "01/01/2022";
//
//        note2.getSummary();
//
//        User user1 = new User();
//        user1.usageFrequency = "Weekly";
//        user1.displaySettings = "Dark Mode";
//        user1.deviceType = "PC";
//
//        user1.usageFrequency();
//
//        User user2 = new User();
//        user2.usageFrequency = "Daily";
//        user2.displaySettings = "Large Text";
//        user2.deviceType = "Mobile";
//
//        user1.usageFrequency();

      //  TexNote texNote1 = new TexNote();
      //  texNote1.title = "OOP";
      //  texNote1.createdDate = "1/1/1111";
      //  texNote1.setTextContent("Lab4");
      //  texNote1.getSummary();

      //  User user1 = new Student();
     //   user1.setName("Nathee");
      //  user1.setPassword("1234");
     //   user1.setAge(12);
     //   System.out.println(user1.getName());
     //   System.out.println("Age: " + user1.getAge());
     //   user1.showRole();

    }
//}