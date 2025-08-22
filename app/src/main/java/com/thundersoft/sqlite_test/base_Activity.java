package com.thundersoft.sqlite_test;

import android.content.Intent;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import database.MyDBOpenHelper;
import database.databaseMethod;

public class base_Activity extends AppCompatActivity {
    private Button addButton;
    private Button deleteButton;
    private Button UpdateButton;
    private Button showButton;
    private MyDBOpenHelper dbHelper;
    private databaseMethod databaseMethod;
    private Button searchButton;
    private SQLiteDatabase db;
    private Button updateButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_base2);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        // 初始化数据库帮助类

        dbHelper = new MyDBOpenHelper(this, "User.db", null, 1);
        databaseMethod = new databaseMethod(dbHelper);
        // 获取并保持数据库连接引用
        try {
            db = dbHelper.getWritableDatabase();
            Log.d("数据库", db.toString());
        } catch (SQLiteException e) {
            // 处理数据库打开异常
            e.printStackTrace();
            return;
        }
        showButton=findViewById(R.id.showButton);
        addButton=findViewById(R.id.addButton);
        deleteButton=findViewById(R.id.deleteButton);

        showButton.setOnClickListener(v -> {
            Intent intent=new Intent(base_Activity.this, UserListActivity.class);
            startActivity(intent);
        });
        addButton.setOnClickListener(v -> {
            Intent intent=new Intent(base_Activity.this, MainActivity.class);
            startActivity(intent);
        });
        deleteButton.setOnClickListener(v -> {
            Intent intent=new Intent(base_Activity.this, Delete_Activity.class);
            startActivity(intent);
        });
        searchButton=findViewById(R.id.searchButton);
        searchButton.setOnClickListener(v -> {
            Intent intent=new Intent(base_Activity.this, Search_Activity.class);
            startActivity(intent);
        });
        updateButton=findViewById(R.id.updateButton);
        updateButton.setOnClickListener(v -> {
            Intent intent=new Intent(base_Activity.this, Update_Activity.class);
            startActivity(intent);
        });



    }
    protected void onDestroy() {
        super.onDestroy();
        // 关闭数据库连接
        if (db != null && db.isOpen()) {
            db.close();
        }
    }
}
