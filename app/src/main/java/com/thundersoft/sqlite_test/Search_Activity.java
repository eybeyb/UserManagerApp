package com.thundersoft.sqlite_test;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import database.MyDBOpenHelper;
import database.User;
import database.databaseMethod;

public class Search_Activity extends AppCompatActivity {
    private EditText idEditText;
    private TextView nameTextView;
    private TextView ageTextView;
    private TextView idTextView;
    private databaseMethod dbMethod;
    private MyDBOpenHelper dbHelper;
    private Button searchButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_search);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        idEditText = findViewById(R.id.editTextText2);
        idTextView = findViewById(R.id.idResult);
        nameTextView = findViewById(R.id.nameResult);
        ageTextView = findViewById(R.id.ageResult);
        searchButton=findViewById(R.id.button9);
        searchButton.setOnClickListener(v -> {
            int id = Integer.parseInt(idEditText.getText().toString());
            User user=dbMethod.queryUser(id);
            if(user!=null){
                idTextView.setText(String.valueOf(user.getId()));
                nameTextView.setText(user.getName());
                ageTextView.setText(String.valueOf(user.getAge()));
//                findViewById(R.id.resultLayout).setVisibility(View.VISIBLE);
                findViewById(R.id.resultCard).setVisibility(View.VISIBLE);
                Toast.makeText(this, "查询成功", Toast.LENGTH_SHORT).show();
            }
            else{
                idTextView.setText("id不存在");
                nameTextView.setText("");
                ageTextView.setText("");
                findViewById(R.id.resultCard).setVisibility(View.VISIBLE);
                Toast.makeText(this, "查询失败,id不存在", Toast.LENGTH_SHORT).show();
            }
        });
        dbHelper = new MyDBOpenHelper(this, "User.db", null, 1);
        dbMethod = new databaseMethod(dbHelper);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
    }
}