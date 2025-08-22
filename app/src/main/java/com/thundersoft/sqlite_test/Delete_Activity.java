package com.thundersoft.sqlite_test;

import android.os.Bundle;
import android.util.Log;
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

public class Delete_Activity extends AppCompatActivity {
    private MyDBOpenHelper dbHelper;
    private EditText idEdit;
    private TextView ageEdit,nameEdit;
    private Button deleteButton,seatchButton;
    private databaseMethod databaseMethod;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_delete);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        dbHelper = new MyDBOpenHelper(this, "User.db", null, 1);
        databaseMethod = new databaseMethod(dbHelper);
        idEdit = findViewById(R.id.editTextText);
        nameEdit = findViewById(R.id.textView3);
        ageEdit = findViewById(R.id.textView4);
        deleteButton = findViewById(R.id.button2);
        seatchButton = findViewById(R.id.button7);
        seatchButton.setOnClickListener(v -> {
            try {
                String idStr = idEdit.getText().toString().trim();
                if (idStr.isEmpty()) {
                    Toast.makeText(this, "请输入用户ID", Toast.LENGTH_SHORT).show();
                    return;
                }
                int userId = Integer.parseInt(idStr);
                User user = databaseMethod.queryUser(userId);

                if (user != null) {

                            nameEdit.setText(user.getName());
                            ageEdit.setText(String.valueOf(user.getAge())); // 转换为String
                            Toast.makeText(Delete_Activity.this, "查询成功", Toast.LENGTH_SHORT).show();
                    findViewById(R.id.resultCard).setVisibility(View.VISIBLE);

                } else {
                    nameEdit.setText("");
                    ageEdit.setText("");
                    Toast.makeText(this, "没有此用户", Toast.LENGTH_SHORT).show();
                }
            } catch (NumberFormatException e) {
                Toast.makeText(this, "请输入有效的数字ID", Toast.LENGTH_SHORT).show();
            }
        });

        deleteButton.setOnClickListener(v -> {
            databaseMethod.deleteUser(Integer.parseInt(idEdit.getText().toString()));
            Toast.makeText(this, "删除成功", Toast.LENGTH_SHORT).show();
            findViewById(R.id.resultCard).setVisibility(View.GONE);        });
    }
    @Override
    protected void onDestroy() {
        super.onDestroy();
        dbHelper.close();
    }
}