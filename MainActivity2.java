package org.techtown.project;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.widget.TextView;

public class MainActivity2 extends AppCompatActivity {

    TextView textView;
    TextView textView1;
    TextView textView2;
    private Intent intent; //인텐트 선언
    String mname;
    String country;
    String memo;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main2);

        Toolbar toolbar = findViewById(R.id.toolbar2);

        // Set the toolbar as the app bar
        setSupportActionBar(toolbar);

        // Set a custom title
        getSupportActionBar().setTitle("Coffee Beans");

        // Add a back button (up navigation)
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);


        intent = getIntent();// 인텐트 받아오기
        mname = intent.getStringExtra("원두명");
        country = intent.getStringExtra("나라");
        memo = intent.getStringExtra("설명");//Adapter에서 받은 키값 연결
        textView =  findViewById(R.id.mian1);
        textView1 =  findViewById(R.id.mian2);
        textView2 =  findViewById(R.id.mian3);

        textView.setText(mname);
        textView1.setText(country);
        textView2.setText(memo);
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        // Handle toolbar item clicks
        switch (item.getItemId()) {
            case android.R.id.home:
                // Handle the back button click
                finish(); // Finish the current activity to go back
                return true;
            // Add more cases for other menu items if needed

            default:
                return super.onOptionsItemSelected(item);
        }
    }
}