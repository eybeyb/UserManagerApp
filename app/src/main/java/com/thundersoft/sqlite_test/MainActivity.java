package com.thundersoft.sqlite_test;

import android.content.ContentValues;
import android.content.Intent;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.List;

import database.MyDBOpenHelper;
import database.User;
import database.databaseMethod;

public class MainActivity extends AppCompatActivity {
    List<User> userList=new ArrayList<>() ;
    private EditText nameEditText, ageEditText, idEditText=null;
    private Button addButton,searchButton;

    private MyDBOpenHelper dbHelper;
    private databaseMethod databaseMethod;
//    private SQLiteDatabase db;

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
        idEditText = findViewById(R.id.id_editTextText);
        nameEditText = findViewById(R.id.name_editTextText2);
        ageEditText = findViewById(R.id.age_editTextText);


        // 初始化数据库帮助类
        dbHelper = new MyDBOpenHelper(this, "User.db", null, 1);
        databaseMethod = new databaseMethod(dbHelper);
//        // 获取并保持数据库连接引用
//        try {
//            db = dbHelper.getWritableDatabase();
//            Log.d("数据库", db.toString());
//        } catch (SQLiteException e) {
//            // 处理数据库打开异常
//            e.printStackTrace();
//            return;
//        }
//        //展示数据库
//        Log.d("数据库", "用户列表: " + userList);
        // 数据库操作
        addButton.setOnClickListener(v -> {
            //输入age， name，id不能为空
            if (nameEditText.getText().toString().isEmpty() || ageEditText.getText().toString().isEmpty()) {
                Toast.makeText(this, "请输入姓名和年龄", Toast.LENGTH_SHORT).show();
                return;
            }
            //输入id不能为空
            if (idEditText.getText().toString().isEmpty()) {
                Toast.makeText(this, "请输入id", Toast.LENGTH_SHORT).show();
                return;
            }

            String name=nameEditText.getText().toString();
            int age=Integer.parseInt(ageEditText.getText().toString());
            String id = idEditText.getText().toString();
            if (id.isEmpty()) {
                databaseMethod.addUser(new User(name, age));
            }
            //id已存在
            else if(databaseMethod.queryUser(Integer.parseInt(id))!=null){
                Toast.makeText(this, "id已存在", Toast.LENGTH_SHORT).show();
            }
            else {
                databaseMethod.addUser(new User(Integer.parseInt(id), name, age));
            }
            Toast.makeText(this, "添加成功", Toast.LENGTH_SHORT).show();
        });
//
//        databaseMethod.addUser(new User("yb", 30));
//        databaseMethod.deleteUser(14);
//        databaseMethod.updateUser(new User(15, "ydsadab", 30));
//        userList=dbHelper.showDatabase();
//        databaseMethod.showDatabase();
//        Log.d("数据库", "用户列表: " + userList);
//        databaseMethod.queryUser(15);
//        Log.d("数据库", "查询用户: " + databaseMethod.queryUser(15));
//      // performDatabaseOperations();
    }

//    private void performDatabaseOperations() {
//        if (db == null || !db.isOpen()) {
//            // 检查数据库连接是否有效
//            try {
//                db = dbHelper.getWritableDatabase();
//            } catch (SQLiteException e) {
//                e.printStackTrace();
//                return;
//            }
//        }
//
//        ContentValues values = new ContentValues();
//        values.put("name", "张三");
//        values.put("age", 18);
//
//        try {
//            // 使用同一个数据库连接执行操作
//            db.insert("user", null, values);
//            db.update("user", values, "name = ?", new String[]{"张三"});
//            //db.delete("user", "name = ?", new String[]{"张三"});
//        } catch (SQLiteException e) {
//            // 处理数据库操作异常
//            e.printStackTrace();
//            Toast.makeText(this, "数据库操作异常", Toast.LENGTH_SHORT).show();
//        }
//    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        // 关闭数据库连接
//        if (db != null && db.isOpen()) {
//            db.close();
        }
    }

