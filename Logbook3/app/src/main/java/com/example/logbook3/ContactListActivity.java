package com.example.logbook3;

import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.List;

public class ContactListActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private TextView txtEmptyList;
    private ContactAdapter adapter;
    private List<Contact> contactList;
    private DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_contact_list);

        ActionBar actionBar = getSupportActionBar();
        if (actionBar != null) {
            actionBar.setTitle("Contact List");
            actionBar.setDisplayHomeAsUpEnabled(true);
        }


        recyclerView = findViewById(R.id.recycler_view_contacts);
        txtEmptyList = findViewById(R.id.txt_empty_list);


        dbHelper = new DatabaseHelper(this);
        contactList = new ArrayList<>();


        recyclerView.setLayoutManager(new LinearLayoutManager(this));


        loadContactsFromDatabase();
    }

    private void loadContactsFromDatabase() {

        SQLiteDatabase db = dbHelper.getReadableDatabase();


        Cursor cursor = db.query(DatabaseHelper.TABLE_CONTACTS, null, null, null, null, null, null);


        contactList.clear();


        if (cursor.moveToFirst()) {
            do {

                Contact contact = new Contact();

                contact.setId(cursor.getInt(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_ID)));
                contact.setName(cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_NAME)));
                contact.setDob(cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_DOB)));
                contact.setEmail(cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_EMAIL)));
                contact.setAvatarId(cursor.getInt(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_AVATAR_ID)));


                contactList.add(contact);
            } while (cursor.moveToNext());
        }


        cursor.close();
        db.close();

        if (contactList.isEmpty()) {
            recyclerView.setVisibility(View.GONE);
            txtEmptyList.setVisibility(View.VISIBLE);
        } else {
            recyclerView.setVisibility(View.VISIBLE);
            txtEmptyList.setVisibility(View.GONE);


            adapter = new ContactAdapter(this, contactList);
            recyclerView.setAdapter(adapter);
        }
    }


    /**
     * Hàm này được gọi khi một item trên menu (bao gồm cả nút Up/Back) được nhấn.
     */
    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {

        if (item.getItemId() == android.R.id.home) {

            finish();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

}

