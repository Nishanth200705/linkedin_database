package com.example.data_46;

import androidx.appcompat.app.AppCompatActivity;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity2 extends AppCompatActivity {

    TextView tvData;
    Button btnFirst, btnPrev, btnNext, btnLast, btnHome;

    SQLiteDatabase db;
    Cursor c;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main2);

        tvData = findViewById(R.id.tvData);

        btnFirst = findViewById(R.id.btnFirst);
        btnPrev = findViewById(R.id.btnPrev);
        btnNext = findViewById(R.id.btnNext);
        btnLast = findViewById(R.id.btnLast);
        btnHome = findViewById(R.id.btnHome);

        db = openOrCreateDatabase("LinkedInDB", MODE_PRIVATE, null);

        c = db.rawQuery("SELECT * FROM users", null);

        if(c.getCount() == 0){
            tvData.setText("No Users Found");
            return;
        }

        c.moveToFirst();
        showData();

        btnFirst.setOnClickListener(v -> {
            c.moveToFirst();
            showData();
            Toast.makeText(this,"First Record",Toast.LENGTH_SHORT).show();
        });

        btnLast.setOnClickListener(v -> {
            c.moveToLast();
            showData();
            Toast.makeText(this,"Last Record",Toast.LENGTH_SHORT).show();
        });

        btnNext.setOnClickListener(v -> {
            if(!c.isLast()){
                c.moveToNext();
                showData();
            } else {
                Toast.makeText(this,"Last Record",Toast.LENGTH_SHORT).show();
            }
        });

        btnPrev.setOnClickListener(v -> {
            if(!c.isFirst()){
                c.moveToPrevious();
                showData();
            } else {
                Toast.makeText(this,"First Record",Toast.LENGTH_SHORT).show();
            }
        });

        btnHome.setOnClickListener(v -> finish());
    }

    void showData(){
        String data =
                "Name : " + c.getString(1) + "\n" +
                        "Email : " + c.getString(2) + "\n" +
                        "Password : " + c.getString(3) + "\n" +
                        "Phone : " + c.getString(4);

        tvData.setText(data);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if(c != null) c.close();
        if(db != null) db.close();
    }
}