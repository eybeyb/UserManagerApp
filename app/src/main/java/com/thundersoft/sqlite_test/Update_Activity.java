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

public class Update_Activity extends AppCompatActivity {
    private MyDBOpenHelper dbHelper;
    private databaseMethod dbMethod;
    private EditText editText_newid,editText_search_id,editText_name,editText_age;
    private Button button_update,button_search,button_cancel;
    private TextView textView_id,textView_name,textView_age;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_update);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        init();
        button_search.setOnClickListener(v -> {
            //输入框输入
            if(editText_search_id.getText().toString().equals("")){
                Toast.makeText(this, "请输入id", Toast.LENGTH_SHORT).show();
                return;
            }

            int id=Integer.parseInt(editText_search_id.getText().toString());
            User user = dbMethod.queryUser(id);
            if(user == null){
                editText_name.setText("");
                editText_age.setText("");
                Toast.makeText(this, "没有此用户", Toast.LENGTH_SHORT).show();
            }else{
                textView_id.setText(String.valueOf(user.getId()));
                textView_name.setText(user.getName());
                textView_age.setText(String.valueOf(user.getAge()));
                findViewById(R.id.layout_edit).setVisibility(View.VISIBLE);
                button_update.setOnClickListener(view -> {
                    //输入age，name不能为空
                    if(editText_name.getText().toString().equals("")||editText_age.getText().toString().equals("")){
                        Toast.makeText(this, "请输入新姓名和新年龄", Toast.LENGTH_SHORT).show();
                        return;
                    }
                    dbMethod.updateUser(new User(Integer.parseInt(editText_search_id.getText().toString()),editText_name.getText().toString(),Integer.parseInt(editText_age.getText().toString())));
                    Toast.makeText(this, "更新成功", Toast.LENGTH_SHORT).show();
                });
                button_cancel=findViewById(R.id.button_cancel);
                button_cancel.setOnClickListener(view -> {
                    editText_name.setText("");
                    editText_age.setText("");
                });
            }

        });
    }
    protected void init() {
        dbHelper = new MyDBOpenHelper(this, "User.db", null, 1);
        dbMethod = new databaseMethod(dbHelper);
        editText_search_id=findViewById(R.id.editTextText_search_id);
//        editText_newid=findViewById(R.id.editTextText_newid);
        editText_name=findViewById(R.id.editTextText_newname);
        editText_age=findViewById(R.id.editTextText_newage);
        button_update=findViewById(R.id.button_update);
        button_search=findViewById(R.id.button_search);
        textView_id=findViewById(R.id.textView_id);
        textView_name=findViewById(R.id.textView_name);
        textView_age=findViewById(R.id.textView_age);
    }
    @Override
    protected void onDestroy() {
        super.onDestroy();
        dbHelper.close();
    }
}
