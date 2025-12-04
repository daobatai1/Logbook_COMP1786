package com.example.logbook3;

import androidx.appcompat.app.AppCompatActivity;

import android.content.ContentValues;
import android.content.Intent; // Đã có sẵn
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {


    private EditText edtName, edtDob, edtEmail;
    private ImageView avatarChoice1, avatarChoice2;
    private Button btnViewDetails, btnSaveDetails;

    private DatabaseHelper dbHelper;
    private int selectedAvatarId = 0;
    private ImageView selectedAvatarView = null; //

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        edtName = findViewById(R.id.edt_name);
        edtDob = findViewById(R.id.edt_dob);
        edtEmail = findViewById(R.id.edt_email);
        avatarChoice1 = findViewById(R.id.avatar_choice_1);
        avatarChoice2 = findViewById(R.id.avatar_choice_2);
        btnViewDetails = findViewById(R.id.btn_view_details);
        btnSaveDetails = findViewById(R.id.btn_save_details);


        dbHelper = new DatabaseHelper(this);


        setupClickListeners();
    }

    private void setupClickListeners() {

        btnSaveDetails.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                saveContact();
            }
        });


        avatarChoice1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                selectedAvatarId = R.drawable.avatar_1;
                highlightSelectedAvatar((ImageView) v);
            }
        });


        avatarChoice2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                selectedAvatarId = R.drawable.avatar_2;
                highlightSelectedAvatar((ImageView) v);
            }
        });



        btnViewDetails.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent intent = new Intent(MainActivity.this, ContactListActivity.class);
                startActivity(intent);
            }
        });
    }


    private void highlightSelectedAvatar(ImageView newSelectedView) {

        if (selectedAvatarView != null) {
            selectedAvatarView.setBackgroundColor(Color.TRANSPARENT);
        }


        newSelectedView.setBackgroundColor(Color.LTGRAY);


        selectedAvatarView = newSelectedView;
    }

    /**
     * Hàm chính để lưu thông tin liên hệ vào database.
     */
    private void saveContact() {
        // Lấy dữ liệu từ các ô EditText
        String name = edtName.getText().toString().trim();
        String dob = edtDob.getText().toString().trim();
        String email = edtEmail.getText().toString().trim();


        if (name.isEmpty() || dob.isEmpty() || email.isEmpty()) {
            Toast.makeText(this, "Please fill in all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        if (selectedAvatarId == 0) {
            Toast.makeText(this, "Please select an avatar", Toast.LENGTH_SHORT).show();
            return;
        }


        SQLiteDatabase db = dbHelper.getWritableDatabase();


        ContentValues values = new ContentValues();
        values.put(DatabaseHelper.COLUMN_NAME, name);
        values.put(DatabaseHelper.COLUMN_DOB, dob);
        values.put(DatabaseHelper.COLUMN_EMAIL, email);
        values.put(DatabaseHelper.COLUMN_AVATAR_ID, selectedAvatarId);


        long newRowId = db.insert(DatabaseHelper.TABLE_CONTACTS, null, values);


        if (newRowId != -1) {
            Toast.makeText(this, "Contact saved successfully!", Toast.LENGTH_LONG).show();

            clearForm();
        } else {
            Toast.makeText(this, "Error saving contact.", Toast.LENGTH_SHORT).show();
        }
    }


    private void clearForm() {
        edtName.setText("");
        edtDob.setText("");
        edtEmail.setText("");
        if (selectedAvatarView != null) {
            selectedAvatarView.setBackgroundColor(Color.TRANSPARENT);
        }
        selectedAvatarId = 0;
        selectedAvatarView = null;
        edtName.requestFocus();
    }
}
