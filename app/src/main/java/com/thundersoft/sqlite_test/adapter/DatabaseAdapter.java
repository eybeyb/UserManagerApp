package com.thundersoft.sqlite_test.adapter;

import android.text.NoCopySpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.thundersoft.sqlite_test.R;

import java.util.ArrayList;
import java.util.List;

import database.MyDBOpenHelper;
import database.User;

public class DatabaseAdapter extends RecyclerView.Adapter<DatabaseAdapter.DatabaseViewHolder> {
    private List<User> mUsers=new ArrayList<>();
    //连接数据库
    public DatabaseAdapter(List<User> users) {
        this.mUsers = users;
    }


    @NonNull
    @Override
    public DatabaseViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view= LayoutInflater.from(parent.getContext()).inflate(R.layout.user_adapter,parent,false);
        return new DatabaseViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull DatabaseViewHolder holder, int position) {

        User user=mUsers.get(position);
        holder.textView.setText(String.valueOf(user.getId()));
        holder.textView1.setText(user.getName());
        holder.textView2.setText(String.valueOf(user.getAge()));
    }

    @Override
    public int getItemCount() {
        return mUsers != null ? mUsers.size() : 0;
    }

    RecyclerView recyclerView;
static class DatabaseViewHolder extends RecyclerView.ViewHolder{
    TextView textView;
    TextView textView1;
    TextView textView2;
    public DatabaseViewHolder(@NonNull View itemView) {
        super(itemView);
        textView = itemView.findViewById(R.id.textView8);
         textView1 = itemView.findViewById(R.id.textView9);
     textView2 = itemView.findViewById(R.id.textView1);
    }
}
}

