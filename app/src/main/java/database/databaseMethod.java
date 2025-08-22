package database;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import java.util.ArrayList;
import java.util.List;

public class databaseMethod {
    private MyDBOpenHelper dbHelper;
    public databaseMethod(MyDBOpenHelper dbHelper)
    {
        this.dbHelper = dbHelper;
    }
    //建库
    public void createDatabase()
    {
        dbHelper.getWritableDatabase();
    }
    public void deleteAll()
    {
        dbHelper.getWritableDatabase().execSQL("delete from mydb.db");

    }
    public void addUser(User user) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        if (user.getId() > 0) {
            // 如果用户指定了ID，则插入指定的ID
            db.execSQL("insert into user(id, name, age) values(?, ?, ?)",
                    new Object[]{user.getId(), user.getName(), user.getAge()});
        } else {
            // 如果用户没有指定ID，则使用自增
            db.execSQL("insert into user(name, age) values(?, ?)",
                    new Object[]{user.getName(), user.getAge()});
        }
    }

    public void deleteUser(int id)
    {
        dbHelper.getWritableDatabase().execSQL("delete from user where id = ?", new Object[]{id});
    }
    public void updateUser(User user)
    {
        dbHelper.getWritableDatabase().execSQL("update user set id = ?, name = ?, age = ? where id = ?", new Object[]{user.getId(),user.getName(), user.getAge(), user.getId()});
    }
    //查询
    public List<User> showDatabase()
    {
        List<User> list = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        Cursor cursor = db.rawQuery("select id,name,age from user", null);
        if(cursor.moveToFirst())
        {
            do{
                int id = cursor.getInt(0);
                String name = cursor.getString(1);
                int age = cursor.getInt(2);
                User user = new User(id, name, age);
                list.add(user);
            }while(cursor.moveToNext());
        }
        return list;
    }

    //查询单个User
    public User queryUser(int id)
    {
        User user = null;
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.rawQuery("select * from user where id = ?", new String[]{String.valueOf(id)});
        if(cursor.moveToFirst())
        {
            id = cursor.getInt(0);
            String name = cursor.getString(1);
            int age = cursor.getInt(2);
            user = new User(id, name, age);
        }
        return user;
    }

}
