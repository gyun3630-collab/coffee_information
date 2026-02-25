package org.techtown.project;

import static androidx.constraintlayout.helper.widget.MotionEffect.TAG;
import static androidx.core.content.ContentProviderCompat.requireContext;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;

import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.MapView;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.MarkerOptions;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.auth.UserInfo;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;
import com.google.firebase.firestore.QuerySnapshot;
import com.google.firebase.storage.FirebaseStorage;
import com.google.firebase.storage.StorageReference;
import com.google.protobuf.StringValue;
import com.google.protobuf.Value;
import com.squareup.picasso.Picasso;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

public class community_sub_Activity extends AppCompatActivity implements OnMapReadyCallback {

    ImageView imageView1;
    TextView local1;
    TextView keyword1;
    TextView textView1;

    String local;
    String keyword;
    String imageView6;
    String imageView;
    EditText editText;
    Button btn;
    String name;
    String email;
    Uri photoUrl;
    String uid;

    private MapView mapView;  // Assuming this is the View for the map

    ArrayList<user> list = new ArrayList<user>();

    RecyclerView user_RecyclerView;

    user_adapter userAdapter = new user_adapter(list);
    FirebaseFirestore db = FirebaseFirestore.getInstance();
    String ld;
    String rd;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_community_sub);

        mapView = findViewById(R.id.mapView);
        mapView.onCreate(savedInstanceState);
        mapView.getMapAsync(this);
        editText = findViewById(R.id.replecna);
        btn = findViewById(R.id.reple);
        user_RecyclerView = findViewById(R.id.recyclerView2425);
        user_RecyclerView.setLayoutManager(new LinearLayoutManager(this));
        user_RecyclerView.setAdapter(userAdapter);

        viewed();

        FirebaseUser user = FirebaseAuth.getInstance().getCurrentUser();
        if (user != null) {
            for (UserInfo profile : user.getProviderData()) {
                // Id of the provider (ex: google.com)
                // UID specific to the provider
                uid = profile.getUid();

                // Name, email address, and profile photo Url
                name = profile.getDisplayName();
                email = profile.getEmail();
                photoUrl = profile.getPhotoUrl();
            }
        }
        Log.d(TAG, "onCreate: "+name+email+photoUrl+uid);

        btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String memo = editText.getText().toString(); // editText.toString() 대신 editText.getText().toString() 사용
                Date currentDate = new Date();


                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault());
                String formattedDate = sdf.format(currentDate);

                Map<String, Object> comment = new HashMap<>();
                comment.put("name", name);
                comment.put("memo", memo);
                comment.put("date", formattedDate);
                comment.put("url", photoUrl.toString()); // Uri를 String으로 변환

                // 사용자의 UID를 기반으로 문서 ID를 만들어 댓글을 저장
                db.collection("댓글").document(uid +formattedDate)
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
                viewed();

            }
        });




        Toolbar toolbar = findViewById(R.id.toolbar4);

        mapView = findViewById(R.id.mapView);  // Assuming this is the View for the map
        local1 = findViewById(R.id.local);
        keyword1 = findViewById(R.id.keyword);
        textView1 = findViewById(R.id.textView6);
        imageView1 = findViewById(R.id.imageView6);

        Intent intent = getIntent(); // or getActivity().getIntent() if in a fragment

        imageView6 = intent.getStringExtra("제목");
        local = intent.getStringExtra("주소");
        imageView = intent.getStringExtra("url");
        keyword = intent.getStringExtra("키워드");
        ld = intent.getStringExtra("위도");
        rd = intent.getStringExtra("경도");
        textView1.setText("[" + imageView6 + "]");
        local1.setText(local);
        keyword1.setText(keyword);

        setSupportActionBar(toolbar);

        // Set a custom title
        getSupportActionBar().setTitle(imageView6);

        // Add a back button (up navigation)
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        int targetWidth = 800;
        int targetHeight = 800;
        Picasso.get()
                .load(imageView)
                .resize(targetWidth, targetHeight)
                .centerCrop()
                .into(imageView1);
    }
    public void viewed(){
        db.collection("댓글")
                .get()
                .addOnCompleteListener(new OnCompleteListener<QuerySnapshot>() {
                    @Override
                    public void onComplete(@NonNull Task<QuerySnapshot> task) {
                        if (task.isSuccessful()) {
                            list.clear();
                            for (QueryDocumentSnapshot document : task.getResult()) {
                                String name = document.getString("name");
                                String memo = document.getString("memo");
                                String date = document.getString("date");
                                String url = document.getString("url");

                                // 어댑터 갱신 및 레이아웃 매니저 설정은 비동기 작업이 완료된 후에 이루어져야 함
                                addItem(name, memo, date, url);
                                userAdapter.notifyDataSetChanged();
                                user_RecyclerView.setLayoutManager(new LinearLayoutManager(community_sub_Activity.this, RecyclerView.VERTICAL, false));
                                user_RecyclerView.setAdapter(userAdapter);
                            }
                        } else {
                            Log.d(TAG, "URL is empty or null");
                        }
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
    @Override
    public void onResume() {
        super.onResume();
        mapView.onResume();
    }

    @Override
    public void onPause() {
        super.onPause();
        mapView.onPause();
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        mapView.onDestroy();
    }

    @Override
    public void onLowMemory() {
        super.onLowMemory();
        mapView.onLowMemory();
    }

    @Override
    public void onMapReady(GoogleMap googleMap) {
        // Add a marker in your desired location and move the camera
        LatLng location = new LatLng(Double.parseDouble(ld), Double.parseDouble(rd));

        googleMap.addMarker(new MarkerOptions().position(location).title("Marker Title"));
        googleMap.moveCamera(CameraUpdateFactory.newLatLngZoom(location, 15));
    }

    private void addItem(String name, String memo, String date, String downloadUrl) {
        user item = new user();

        item.setuserID(name);
        item.setMemo(memo);
        item.setUrl(downloadUrl);
        item.setDate(date);


        list.add(item);
    }

}