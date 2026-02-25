package org.techtown.project;


import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.GestureDetector;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.Fragment;

import com.google.android.material.navigation.NavigationView;
import com.google.android.material.tabs.TabLayout;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.squareup.picasso.Picasso;

public class MainActivity extends AppCompatActivity implements NavigationView.OnNavigationItemSelectedListener {

    private NavigationView navigationView;
    private DrawerLayout drawerLayout;
    private GestureDetector gestureDetector;

    beans_fragment fragment1;

    coffee_Fragment fragment;

    Community_Fragment fragment2;

    youtube_Fragment fragment3;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Toolbar toolbar = findViewById(R.id.toolbar); // ToolBar를 통해 App Bar 생성
        setSupportActionBar(toolbar); // 툴바 적용

        fragment1 = new beans_fragment();
        fragment = new coffee_Fragment();
        fragment2 = new Community_Fragment();
        fragment3 = new youtube_Fragment();
        getSupportFragmentManager().beginTransaction().replace(R.id.tou_container, fragment).commit();



        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true); // 드로어를 꺼낼 홈 버튼 활성화
            getSupportActionBar().setHomeAsUpIndicator(R.drawable.baseline_dehaze_24); // 홈버튼 이미지 변경
            getSupportActionBar().setDisplayShowTitleEnabled(false); // 툴바에 타이틀 안보이게
        }

        // 네비게이션 드로어 생성
        drawerLayout = findViewById(R.id.drawer_layout);

        // 네비게이션 드로어 내에 있는 화면의 이벤트를 처리하기 위해 생성
        navigationView = findViewById(R.id.nav_view);
        navigationView.setNavigationItemSelectedListener(this);

        TabLayout tabs = findViewById(R.id.tabs);
        tabs.addTab(tabs.newTab().setText("커피"));
        tabs.addTab(tabs.newTab().setText("원두"));
        tabs.addTab(tabs.newTab().setText("커뮤니티"));
        tabs.addTab(tabs.newTab().setText("바리스타/제과"));

        tabs.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
            @Override
            public void onTabSelected(TabLayout.Tab tab) {
                int position = tab.getPosition();
                Log.d("MainActivity", "선택된 탭: " + position);

                Fragment selected = null;
                if (position == 0) {
                    selected = fragment;

                } else if (position == 1) {
                    selected = fragment1;

                } else if (position == 2){
                    selected = fragment2;
                } else if (position == 3){
                    selected = fragment3;
                }
                getSupportFragmentManager().beginTransaction().replace(R.id.tou_container, selected).commit();
            }

            @Override
            public void onTabUnselected(TabLayout.Tab tab) {

            }

            @Override
            public void onTabReselected(TabLayout.Tab tab) {

            }
        });



    }


    // 툴바 메뉴 버튼이 클릭 됐을 때 실행하는 함수
    public boolean onOptionsItemSelected(MenuItem item) {

        // 클릭한 툴바 메뉴 아이템 id 마다 다르게 실행하도록 설정
        switch (item.getItemId()) {
            case android.R.id.home:
                // 햄버거 버튼 클릭시 네비게이션 드로어 열기
                drawerLayout.openDrawer(GravityCompat.START);
                updateDrawerHeader();
                return true;
        }
        return super.onOptionsItemSelected(item);
    }
    private void updateDrawerHeader() {
        FirebaseUser currentUser = FirebaseAuth.getInstance().getCurrentUser();

        if (currentUser != null) {
            NavigationView navigationView = findViewById(R.id.nav_view);
            View headerView = navigationView.getHeaderView(0);

            TextView userNameTextView = headerView.findViewById(R.id.text1);
            TextView userEmailTextView = headerView.findViewById(R.id.text2);
            ImageView userImageView = headerView.findViewById(R.id.image);

            String userName = currentUser.getDisplayName();
            String userEmail = currentUser.getEmail();
            Uri userPhotoUrl = currentUser.getPhotoUrl();

            if (userNameTextView != null) {
                userNameTextView.setText(userName);
            }

            if (userEmailTextView != null) {
                userEmailTextView.setText(userEmail);
            }

            if (userImageView != null && userPhotoUrl != null) {
                Picasso.get().load(userPhotoUrl).into(userImageView);
            }
        }
    }


    @Override
    public boolean onNavigationItemSelected(@NonNull MenuItem item) {
        int itemId = item.getItemId();

        if (itemId == R.id.menu_item1) {
            Log.d("MainActivity", "커피 메뉴 클릭됨");
            Intent intent = new Intent(this, MY_house.class);
            startActivity(intent);
        } else if (itemId == R.id.menu_item2) {
            Log.d("MainActivity", "바리스타 메뉴 클릭됨");
            Intent intent = new Intent(this, juice_activity.class);
            startActivity(intent);
        } else if (itemId == R.id.menu_item3) {
            Log.d("MainActivity", "원두 메뉴 클릭됨");
            Intent intent = new Intent(this, qna_user.class);
            startActivity(intent);
        } else if (itemId == R.id.menu_item4) {
            Intent intent = new Intent(this, youtube_site.class);
            startActivity(intent);
        } else if (itemId == R.id.menu_item5) {
            Log.d("MainActivity", "로그아웃 메뉴 클릭됨");
            Intent intent = new Intent(this, instart_site.class);
            startActivity(intent);
        } else if (itemId == R.id.menu_item6){
            Intent intent = new Intent(this, fece_site.class);
            startActivity(intent);
        } else if (itemId == R.id.menu_item7){
            Intent intent = new Intent(this, beans_site.class);
            startActivity(intent);
        } else if (itemId == R.id.menu_item8){
            FirebaseAuth.getInstance().signOut();
            Intent intent = new Intent(this, login_Activity.class);
            startActivity(intent);
        }


        drawerLayout.closeDrawer(GravityCompat.START);
        return true;
    }
}
