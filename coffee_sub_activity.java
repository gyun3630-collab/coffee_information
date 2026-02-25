package org.techtown.project;

import static androidx.constraintlayout.helper.widget.MotionEffect.TAG;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.content.ContextCompat;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.auth.UserInfo;
import com.google.firebase.firestore.FirebaseFirestore;
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.YouTubePlayer;
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.listeners.AbstractYouTubePlayerListener;
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.views.YouTubePlayerView;
import com.squareup.picasso.Picasso;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

public class coffee_sub_activity extends AppCompatActivity {

    TextView textView;
    TextView textView1;

    TextView textView2;

    TextView textView3;

    TextView textView4;
    ImageView imageView;
    String uid;
    YouTubePlayerView youTubePlayerView;

    FirebaseFirestore db = FirebaseFirestore.getInstance();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_coffee_sub);
        Button button = findViewById(R.id.button2);

        Toolbar toolbar = findViewById(R.id.toolbar3);

        // Set the toolbar as the app bar
        setSupportActionBar(toolbar);

        // Set a custom title
        getSupportActionBar().setTitle("Coffee");

        // Add a back button (up navigation)
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);


        textView = findViewById(R.id.ct);
        textView1 = findViewById(R.id.ec);
        textView2 = findViewById(R.id.memo);
        textView3 = findViewById(R.id.exmemo);
        textView4 = findViewById(R.id.re);
        imageView = findViewById(R.id.imageView2);
        Intent intent = getIntent(); // or getActivity().getIntent() if in a fragment

        String name = intent.getStringExtra("커피");
        String country = intent.getStringExtra("영어 커피");
        String imageUrl = intent.getStringExtra("url");
        String memo = intent.getStringExtra("간략 설명");
        String exmemo = intent.getStringExtra("설명");
        String youtube = intent.getStringExtra("유튜브");
        String re = intent.getStringExtra("레시피");

        textView.setText("["+name+"]");
        textView1.setText(country);
        textView2.setText(memo);
        textView3.setText(exmemo);
        textView4.setText(re);
        int targetWidth = 400;
        int targetHeight = 400;
        Picasso.get()
                .load(imageUrl)
                .resize(targetWidth, targetHeight)
                .centerCrop()
                .into(imageView);
        Log.d("onCreate: ",youtube);
        youTubePlayerView = findViewById(R.id.youtube_player);
        youTubePlayerView.addYouTubePlayerListener(new AbstractYouTubePlayerListener() {
            @Override
            public void onReady(@NonNull YouTubePlayer youTubePlayer) {
                youTubePlayer.loadVideo(youtube, 0);
            }
        });

        FirebaseUser user = FirebaseAuth.getInstance().getCurrentUser();
        if (user != null) {
            for (UserInfo profile : user.getProviderData()) {
                uid = profile.getUid();
            }
        }
        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Toast.makeText(coffee_sub_activity.this, "나의 창고에 보관함", Toast.LENGTH_SHORT).show();

                Map<String, Object> comment = new HashMap<>();
                comment.put("커피", name);
                comment.put("영어 커피", country);
                comment.put("url", imageUrl);
                comment.put("간략 설명", memo);
                comment.put("설명", exmemo);
                comment.put("유튜브", youtube);
                comment.put("레시피", re);
                Date currentDate = new Date();
                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault());
                String formattedDate = sdf.format(currentDate);

                // 사용자의 UID를 기반으로 문서 ID를 만들어 댓글을 저장
                db.collection("나의 창고").document(uid+formattedDate+ "coffee")
                        .set(comment)
                        .addOnSuccessListener(new OnSuccessListener<Void>() {
                            @Override
                            public void onSuccess(Void aVoid) {
                                Log.d(TAG, "DocumentSnapshot successfully written!");
                            }
                        })
                        .addOnFailureListener(new OnFailureListener() {
                            @Override
                            public void onFailure(@NonNull Exception e) {
                                Log.w(TAG, "Error writing document", e);
                            }
                        });
            }
        });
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