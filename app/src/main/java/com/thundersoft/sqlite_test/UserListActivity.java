package com.thundersoft.sqlite_test;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.thundersoft.sqlite_test.adapter.DatabaseAdapter;

import java.util.List;

import database.MyDBOpenHelper;
import database.User;
import database.databaseMethod;

public class UserListActivity extends AppCompatActivity {
    private RecyclerView recyclerView;
    private List<User> users;
    private DatabaseAdapter adapter;
    private MyDBOpenHelper dbHelper;
    private databaseMethod databaseMethod;


    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        setContentView(R.layout.activity_user_list);
        super.onCreate(savedInstanceState);
        recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        dbHelper = new MyDBOpenHelper(this, "User.db", null, 1);
        databaseMethod=new databaseMethod(dbHelper);
        users=databaseMethod.showDatabase();
      adapter = new DatabaseAdapter(users);
        recyclerView.setAdapter(adapter);
    }
    @Override
    protected void onDestroy() {
        super.onDestroy();
        dbHelper.close();
    }

}