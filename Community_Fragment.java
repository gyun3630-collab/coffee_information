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


public class Community_Fragment extends Fragment {

    ArrayList<Community> list = new ArrayList<Community>();

    RecyclerView community_RecyclerView;

    EditText editTextText2;
    Community_Adapter communityAdapter = new Community_Adapter(list);
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        ViewGroup rootview = (ViewGroup) inflater.inflate(R.layout.fragment_community, container, false);

        community_RecyclerView = rootview.findViewById(R.id.ds);
        editTextText2 = rootview.findViewById(R.id.editTextText2);
        StorageReference storageRef = FirebaseStorage.getInstance().getReference();
        FirebaseFirestore db = FirebaseFirestore.getInstance();
        FirebaseUser user = FirebaseAuth.getInstance().getCurrentUser();

        db.collection("커뮤니티")
                .get()
                .addOnCompleteListener(new OnCompleteListener<QuerySnapshot>() {
                    @Override
                    public void onComplete(@NonNull Task<QuerySnapshot> task) {
                        if (task.isSuccessful()) {
                            list.clear();
                            for (QueryDocumentSnapshot document : task.getResult()) {
                                String name = document.getString("제목");
                                String local = document.getString("주소");
                                String url = document.getString("url");
                                String keyword = document.getString("키워드");
                                String ld = document.getString("경도");
                                String rd = document.getString("위도");
                                Log.e("print", name +local + url + keyword);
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
                                            addItem(name, local, downloadUrl, keyword,ld,rd);

                                            communityAdapter.notifyDataSetChanged();
                                            community_RecyclerView.setLayoutManager(new LinearLayoutManager(requireContext(),
                                                    RecyclerView.VERTICAL,
                                                    false));
                                            community_RecyclerView.setAdapter(communityAdapter);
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
                ArrayList<Community> filteredList = new ArrayList<>();

                for (Community item : list) {
                    // Adjust this condition based on your search criteria
                    if (item.getName().toLowerCase().contains(searchText.toLowerCase())) {
                        filteredList.add(item);
                    }
                }

                communityAdapter.setItem(filteredList);
                communityAdapter.notifyDataSetChanged();
            }
        });

        return rootview;
    }

    private void addItem(String name, String local, String downloadUrl, String keyword, String ld, String rd) {
        Community item = new Community();

        item.setName(name);
        item.setLocal(local);
        item.setUrl(downloadUrl);
        item.setKeyword(keyword);
        item.setLd(ld);
        item.setRd(rd);
        list.add(item);
    }

}