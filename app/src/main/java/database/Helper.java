package database;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.view.View;

public class Helper extends MyDBOpenHelper {
    public Helper(Context context, String name, SQLiteDatabase.CursorFactory factory, int version) {
        super(context, name, factory, version);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
           db.execSQL("create table Note(_id integer primary key autoincrement,text note,text title)");

    }

}
