package org.techtown.project;

import static android.content.ContentValues.TAG;

import android.net.Uri;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.MenuItem;
import android.widget.EditText;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;
import com.google.firebase.firestore.QuerySnapshot;
import com.google.firebase.storage.FirebaseStorage;
import com.google.firebase.storage.StorageReference;

import java.util.ArrayList;

public class juice_activity extends AppCompatActivity {

    private static final String TAG = "JuiceActivity";

    private ArrayList<juice> list = new ArrayList<>();
    private RecyclerView coffee_RecyclerView;
    private EditText editTextText2;
    private juice_Adapter coffeeAdapter = new juice_Adapter(list);

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_juice);

        Toolbar toolbar = findViewById(R.id.toolbar3);
        setSupportActionBar(toolbar);
        getSupportActionBar().setTitle("juice");
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        StorageReference storageRef = FirebaseStorage.getInstance().getReference();
        FirebaseFirestore db = FirebaseFirestore.getInstance();
        FirebaseUser user = FirebaseAuth.getInstance().getCurrentUser();

        coffee_RecyclerView = findViewById(R.id.coffee);
        editTextText2 = findViewById(R.id.editTextText2);

        coffee_RecyclerView.setLayoutManager(new LinearLayoutManager(this));
        coffee_RecyclerView.setAdapter(coffeeAdapter);

        db.collection("쥬스")
                .get()
                .addOnCompleteListener(new OnCompleteListener<QuerySnapshot>() {
                    @Override
                    public void onComplete(@NonNull Task<QuerySnapshot> task) {
                        if (task.isSuccessful()) {
                            list.clear();
                            for (QueryDocumentSnapshot document : task.getResult()) {
                                String name = document.getString("쥬스");
                                String Engname = document.getString("영어 쥬스");
                                String url = document.getString("url");
                                String Explanation = document.getString("간략 설명");
                                String exmemo = document.getString("설명");
                                String youtube = document.getString("유튜브");
                                String re = document.getString("레시피");

                                // Check for null values
                                if (name != null && Engname != null && url != null && Explanation != null
                                        && exmemo != null && youtube != null && re != null) {

                                    // 공백 존재 가능성 제거
                                    url = url.trim();

                                    // Construct StorageReference
                                    StorageReference storageRef = FirebaseStorage.getInstance().getReferenceFromUrl(url);

                                    // Continue with the download URL retrieval
                                    storageRef.getDownloadUrl().addOnSuccessListener(new OnSuccessListener<Uri>() {
                                        @Override
                                        public void onSuccess(Uri uri) {
                                            String downloadUrl = uri.toString();
                                            addItem(name, Engname, downloadUrl, Explanation, exmemo, youtube, re);

                                            // Move UI updates to the main thread
                                            runOnUiThread(new Runnable() {
                                                @Override
                                                public void run() {
                                                    coffeeAdapter.notifyDataSetChanged();
                                                }
                                            });
                                        }
                                    }).addOnFailureListener(new OnFailureListener() {
                                        @Override
                                        public void onFailure(@NonNull Exception exception) {
                                            // Handle any errors
                                            Log.e(TAG, "Error getting download URL", exception);
                                        }
                                    });
                                } else {
                                    Log.d(TAG, "One or more fields are null");
                                }
                            }

                            // Move layout manager and adapter settings outside the loop
                            runOnUiThread(new Runnable() {
                                @Override
                                public void run() {
                                    coffee_RecyclerView.setLayoutManager(new LinearLayoutManager(getApplicationContext(), RecyclerView.VERTICAL, false));
                                    coffee_RecyclerView.setAdapter(coffeeAdapter);
                                }
                            });
                        }
                    }
                });
        editTextText2.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {
                // Not needed for this example
            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {
                // Not needed for this example
            }

            @Override
            public void afterTextChanged(Editable editable) {
                String searchText = editable.toString().trim().toLowerCase();
                ArrayList<juice> filteredList = new ArrayList<>();

                for (juice item : list) {
                    // Adjust this condition based on your search criteria
                    if (item.getCoffeename().toLowerCase().contains(searchText)) {
                        filteredList.add(item);
                    }
                }

                coffeeAdapter.setItem(filteredList);
                coffeeAdapter.notifyDataSetChanged();
            }
        });

    }

    private void addItem(String name, String Engname, String downloadUrl, String Explanation, String exmemo, String youtube, String re) {
        juice item = new juice();

        item.setCoffeename(name);
        item.setEngname(Engname);
        item.setUrl(downloadUrl);
        item.setExplanation(Explanation);
        item.setExmemo(exmemo);
        item.setYoutube(youtube);
        item.setRe(re);

        list.add(item);
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        switch (item.getItemId()) {
            case android.R.id.home:
                finish();
                return true;
            default:
                return super.onOptionsItemSelected(item);
        }
    }
}