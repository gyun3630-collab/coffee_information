package org.techtown.project;

import static android.content.ContentValues.TAG;

import android.net.Uri;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;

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

public class beans_fragment extends Fragment {

    ArrayList<beans> list = new ArrayList<>();
    RecyclerView coffee_RecyclerView;
    EditText editTextText2;
    beansAdapter coffee_beansAdapter = new beansAdapter(list);

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        ViewGroup rootview = (ViewGroup) inflater.inflate(R.layout.fragment_blank, container, false);

        coffee_RecyclerView = rootview.findViewById(R.id.dd);
        editTextText2 = rootview.findViewById(R.id.editTextText2); // Assuming you have an EditText in your layout for search
        StorageReference storageRef = FirebaseStorage.getInstance().getReference();
        FirebaseFirestore db = FirebaseFirestore.getInstance();
        FirebaseUser user = FirebaseAuth.getInstance().getCurrentUser();

        coffee_RecyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
        coffee_RecyclerView.setAdapter(coffee_beansAdapter);

        db.collection("원두")
                .get()
                .addOnCompleteListener(new OnCompleteListener<QuerySnapshot>() {
                    @Override
                    public void onComplete(@NonNull Task<QuerySnapshot> task) {
                        if (task.isSuccessful()) {
                            list.clear();
                            for (QueryDocumentSnapshot document : task.getResult()) {
                                String name = document.getString("원두명");
                                String country = document.getString("나라");
                                String url = document.getString("url");
                                String memo = document.getString("설명");

                                Log.e("print", name + country + url);

                                if (url != null && !url.isEmpty()) {
                                    // 공백 존재 가능성 제거
                                    url = url.trim();

                                    // Construct StorageReference
                                    StorageReference storageRef = FirebaseStorage.getInstance().getReferenceFromUrl(url);

                                    // Continue with the download URL retrieval
                                    storageRef.getDownloadUrl().addOnSuccessListener(new OnSuccessListener<Uri>() {
                                        @Override
                                        public void onSuccess(Uri uri) {
                                            String downloadUrl = uri.toString();
                                            addItem(country, name, downloadUrl, memo);

                                            coffee_beansAdapter.notifyDataSetChanged();
                                        }
                                    }).addOnFailureListener(new OnFailureListener() {
                                        @Override
                                        public void onFailure(@NonNull Exception exception) {
                                            // Handle any errors
                                            Log.e(TAG, "Error getting download URL", exception);
                                        }
                                    });
                                } else {
                                    Log.d(TAG, "URL is empty or null");
                                }
                            }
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
                String searchText = editable.toString().trim();
                ArrayList<beans> filteredList = new ArrayList<>();

                for (beans item : list) {
                    // Adjust this condition based on your search criteria
                    if (item.getName().toLowerCase().contains(searchText.toLowerCase()) ||
                            item.getCountry().toLowerCase().contains(searchText.toLowerCase())) {
                        filteredList.add(item);
                    }
                }

                coffee_beansAdapter.setItem(filteredList);
                coffee_beansAdapter.notifyDataSetChanged();
            }
        });

        return rootview;
    }

    private void addItem(String name, String countuy, String downloadUrl, String memo) {
        beans item = new beans();

        item.setName(name);
        item.setCountry(countuy);
        item.setUrl(downloadUrl);
        item.setMomo(memo);

        list.add(item);
    }
}