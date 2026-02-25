package org.techtown.project;

import android.os.Bundle;
import android.view.MenuItem;


import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;


import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;

public class qna_user extends AppCompatActivity {

    boolean isDescriptionVisible = false;
    private Button showDescriptionButton;
    private TextView descriptionTextView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.qna);

        // 툴바 설정
        Toolbar toolbar = findViewById(R.id.toolbar3);
        setSupportActionBar(toolbar);

        // 커스텀 타이틀 설정
        getSupportActionBar().setTitle("qna");
        // 뒤로 가기 버튼 활성화
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        // 뷰 초기화
        showDescriptionButton = findViewById(R.id.showDescriptionButton);
        descriptionTextView = findViewById(R.id.descriptionTextView);

        // 버튼의 초기 텍스트 가져오기
        String initialButtonText = showDescriptionButton.getText().toString();

        // 버튼에 클릭 리스너 추가
        showDescriptionButton.setOnClickListener(v -> {
            if (isDescriptionVisible) {
                // 설명이 보이는 경우, 숨김
                descriptionTextView.setText("");
            } else {
                // 설명이 보이지 않는 경우, 보임
                descriptionTextView.setText("전화번호는 00- 2345- 2434 여기로 문의 해주세요");
            }

            // 보임/숨김 상태 토글
            isDescriptionVisible = !isDescriptionVisible;
        });
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        switch (item.getItemId()) {
            case android.R.id.home:
                finish(); // 현재 액티비티 종료하여 뒤로 가기
                return true;

            default:
                return super.onOptionsItemSelected(item);
        }
    }
}