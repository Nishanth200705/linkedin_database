package com.example.data_46;


import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    EditText etName, etEmail, etPassword, etPhone;
    Button btnSave, btnView;

    SQLiteDatabase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etName = findViewById(R.id.etName);
        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        etPhone = findViewById(R.id.etPhone);

        btnSave = findViewById(R.id.btnSave);
        btnView = findViewById(R.id.btnView);

        db = openOrCreateDatabase("LinkedInDB", MODE_PRIVATE, null);

        db.execSQL("CREATE TABLE IF NOT EXISTS users(" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "name TEXT, email TEXT, password TEXT, phone TEXT)");

        btnSave.setOnClickListener(v -> {

            String name = etName.getText().toString().trim();
            String email = etEmail.getText().toString().trim();
            String password = etPassword.getText().toString().trim();
            String phone = etPhone.getText().toString().trim();

            if(name.isEmpty() || email.isEmpty() || password.isEmpty() || phone.isEmpty()){
                Toast.makeText(this,"Enter all fields",Toast.LENGTH_SHORT).show();
            }
            else{
                db.execSQL("INSERT INTO users(name,email,password,phone) VALUES(?,?,?,?)",
                        new Object[]{name, email, password, phone});

                Toast.makeText(this,"User Registered",Toast.LENGTH_SHORT).show();

                etName.setText("");
                etEmail.setText("");
                etPassword.setText("");
                etPhone.setText("");
            }
        });

        btnView.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, MainActivity2.class));
        });
    }
}