package com.example.database;

import androidx.appcompat.app.AppCompatActivity;

import android.database.Cursor;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {
    TextView txt;
    EditText edtxt;
    DBAdapter dbAdapter;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        txt=findViewById(R.id.txtv);
        dbAdapter=new DBAdapter(this);

    }

    public void inserAllContacts(View v)
    {
        try {
            dbAdapter.open();
            long i = dbAdapter.insertContact("Khalid", "k.said@gmail.com");
            Toast.makeText(this, "Contacts are added to the table"+i, Toast.LENGTH_SHORT).show();
            i += dbAdapter.insertContact("Mousa Saleh", "m.saleh@gmail.com");
            Toast.makeText(this, "Contacts are added to the table"+i, Toast.LENGTH_SHORT).show();
             i += dbAdapter.insertContact("ameena", "a.rabaia@gmail.com");
            Toast.makeText(this, "Contacts are added to the table"+i, Toast.LENGTH_SHORT).show();
            txt.setText("" + i);
            dbAdapter.close();
        }catch (Exception e){e.printStackTrace();}

    }
    public void getAllContacts(View v)
    {
        try {
            dbAdapter.open();
            Cursor c=dbAdapter.getAllContacts();
            Toast.makeText(this, "Before looop"+c.getCount(), Toast.LENGTH_LONG).show();
            while ( c.moveToNext()){
                String s="ID="+c.getString(0)+", Name:"+c.getString(1)+", Email:"+c.getString(2);
                // Toast.makeText(this, s, Toast.LENGTH_LONG).show();
                txt.append(s+"\n");
            }
            dbAdapter.close();
        }catch (Exception e){e.printStackTrace();}
    }
    public void UpdateContact(View v)
    {
        dbAdapter.open();
        long i=dbAdapter.updateContactByName("Khalid", "Yasir");
        Toast.makeText(this, "Number of changed rows in the table is:"+i, Toast.LENGTH_LONG).show();
        dbAdapter.close();
    }

   /* public void insertContact(){
        edtxt = findViewById(R.id.edtxtv);
        EditText emailEdit = findViewById(R.id.edtxtvemail);
        String email =  emailEdit.getText().toString();
        String name = edtxt.getText().toString();
        try {
            dbAdapter.open();
            long i = dbAdapter.insertContact(name, email);
            Toast.makeText(this, "Contacts are added to the table"+i, Toast.LENGTH_SHORT).show();
            txt.setText("" + i);
            dbAdapter.close();
        }catch (Exception e){e.printStackTrace();
        }
    }
*/
    public void delete(View v){
        dbAdapter.open();
        txt = findViewById(R.id.edtxtv);
        String name = txt.getText().toString();
        Long i = dbAdapter.deleteContactByName(name);
        Toast.makeText(this, "Contacts are deleted"+i, Toast.LENGTH_SHORT).show();
        dbAdapter.close();
    }
    public void deleteByEmail(View v){
        dbAdapter.open();
        edtxt = findViewById(R.id.edtxtvemail);
        String email = txt.getText().toString();
        Long i = dbAdapter.deleteContactByEmail(email);
        Toast.makeText(this, "Contacts are deleted"+i, Toast.LENGTH_SHORT).show();
        dbAdapter.close();
    }
    public void updateContactByEmail(View v)
    {
        dbAdapter.open();
        long i=dbAdapter.updateContactByEmail("m.saleh@gmail.com","ameena@gmail.com");
        Toast.makeText(this, "Number of changed rows in the table is:"+i, Toast.LENGTH_LONG).show();
        dbAdapter.close();
    }


}