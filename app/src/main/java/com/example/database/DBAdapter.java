package com.example.database;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;

import java.nio.DoubleBuffer;

public class DBAdapter {
    static final String Key_RowID="_id";
    static final String Key_Name="name";
    static final String Key_email="email";

    static final String Tag="DBAdapter";
    static final String Database_Name="MyDB";
    static final String Database_Table="contacts";
    static final int Database_Version=1;

    static final String Create_Databse="create table contacts (_id integer primary key autoincrement," +
            " name text not null, email text not null);";
    final Context context;
    DatabaseHelper DBHelper;
    static SQLiteDatabase db;

    public DBAdapter (Context ctx){
        context=ctx;
        DBHelper= new DatabaseHelper(ctx);
    }
    private static class DatabaseHelper extends SQLiteOpenHelper {
        DatabaseHelper(Context ctx)
        {super(ctx, Database_Name, null, Database_Version);}
        @Override
        public void onCreate(SQLiteDatabase sqLiteDatabase) {
            try {
                sqLiteDatabase.execSQL(Create_Databse);
            }catch (SQLException e){e.printStackTrace();}

        }

        @Override
        public void onUpgrade(SQLiteDatabase sqLiteDatabase, int oldVersion, int newVersion) {
            Log.w(Tag, "Upgrading Database from  version 1 to version 2");
            sqLiteDatabase.execSQL("DROP TABLE IF EXISTS contacts");

        }
    }//end of DatabaseHelper
    public DBAdapter open () throws SQLException{
        db=DBHelper.getWritableDatabase();
        return this;
    }
    public void close()
    {DBHelper.close();}

    public long insertContact(String name, String email)
    {
        ContentValues val= new ContentValues();
        val.put(Key_Name, name);
        val.put(Key_email, email);
        return db.insert(Database_Table, null, val);
    }
    public boolean deleteContact(long rowId){
        return db.delete(Database_Table, Key_RowID+"="+rowId, null)>0;
    }
     public long deleteContactByName(String n){
         return db.delete(Database_Table, Key_Name + "=?", new String[]{n});
     }
     public long deleteContactByEmail(String em){
         return db.delete(Database_Table, Key_email+"=?", new String[]{em});
     }

     public long deleteContactByNameAndEmail(String em,String n){
         return db.delete(Database_Table, Key_Name+"="+n+"AND"+ Key_email+"="+em, null);

     }

    public Cursor getContact(long rowId) throws SQLException
    {
        Cursor mCursor= db.query(true, Database_Table, new String[] {Key_RowID, Key_Name, Key_email}, Key_RowID+"="+rowId, null, null,null,null,null);
        if(mCursor!=null)
            mCursor.moveToFirst();
        return mCursor;
    }

    public Cursor getContactByName(String n) throws SQLException
    {
        Cursor mCursor= db.query(true, Database_Table, new String[] {Key_RowID, Key_Name, Key_email}, Key_Name+"="+n, null, null,null,null,null);
        if(mCursor!=null)
            mCursor.moveToFirst();
        return mCursor;
    }
    public Cursor getContactByEmail(String em) throws SQLException
    {
        Cursor mCursor= db.query(true, Database_Table, new String[] {Key_RowID, Key_Name, Key_email}, Key_email+"="+em, null, null,null,null,null);
        if(mCursor!=null)
            mCursor.moveToFirst();
        return mCursor;
    }

    public Cursor getContactByNameandEmail(String n, String em) throws SQLException
    {
        Cursor mCursor= db.query(true, Database_Table, new String[] {Key_RowID, Key_Name, Key_email}, Key_Name+"="+n+"AND"+ Key_email+"="+em, null, null,null,null,null);
        if(mCursor!=null)
            mCursor.moveToFirst();
        return mCursor;
    }


    public Cursor getAllContacts(){
        return  db.query(Database_Table, new String[]{Key_RowID, Key_Name, Key_email}, null, null, null, null, null);
    }
    public boolean updateContactByID(long id, String n, String em )
    {
        ContentValues val= new ContentValues();
        val.put(Key_Name, n);
        val.put(Key_email, em);
        return db.update(Database_Table, val, Key_RowID+"="+id, null)>0;
    }
    public long updateContactByName( String oldName, String newName )
    {
        ContentValues val= new ContentValues();
        val.put(Key_Name, newName);
        String[] whereArg={oldName};
        return db.update(Database_Table, val, Key_Name+"=?", whereArg);
    }

    public long updateContactByEmail( String oldEmail, String newEmail)
    {
        ContentValues val= new ContentValues();
        val.put(Key_email, newEmail);
        String[] whereArg={newEmail};
        return db.update(Database_Table, val, Key_email+"=?", whereArg);
    }

    public long updateContactByNameAndEmail( String oldName, String newName, String oldemail, String newEmail )
    {
        ContentValues val= new ContentValues();
        val.put(Key_Name, newName);
        val.put(Key_email, newEmail);
        String[] whereArg={oldName,oldemail};
        return db.update(Database_Table, val, Key_Name + "=? AND " + Key_email + "=?", whereArg);
    }

}
