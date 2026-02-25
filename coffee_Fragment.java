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


public class coffee_Fragment extends Fragment{

    ArrayList<coffee> list = new ArrayList<coffee>();

    RecyclerView coffee_RecyclerView;
    EditText editTextText2;
    coffee_Adapter coffee_Adapter = new coffee_Adapter(list);
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        ViewGroup rootview = (ViewGroup) inflater.inflate(R.layout.fragment_coffee_, container, false);

        coffee_RecyclerView = rootview.findViewById(R.id.coffee);
        editTextText2 = rootview.findViewById(R.id.editTextText2);
        StorageReference storageRef = FirebaseStorage.getInstance().getReference();
        FirebaseFirestore db = FirebaseFirestore.getInstance();
        FirebaseUser user = FirebaseAuth.getInstance().getCurrentUser();

        coffee_RecyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
        coffee_RecyclerView.setAdapter(coffee_Adapter);

        db.collection("커피")
                .get()
                .addOnCompleteListener(new OnCompleteListener<QuerySnapshot>() {
                    @Override
                    public void onComplete(@NonNull Task<QuerySnapshot> task) {
                        if (task.isSuccessful()) {
                            list.clear();
                            for (QueryDocumentSnapshot document : task.getResult()) {
                                String name = document.getString("커피");
                                String Engname = document.getString("영어 커피");
                                String url = document.getString("url");
                                String Explanation = document.getString("간략 설명");
                                String exmemo = document.getString("설명");
                                String youtube = document.getString("유튜브");
                                String re = document.getString("레시피");
                                Log.e("print", name +Engname + url + Explanation + exmemo+ youtube + re);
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
                                            addItem(name, Engname,downloadUrl, Explanation, exmemo, youtube, re);

                                            coffee_Adapter.notifyDataSetChanged();
                                            coffee_RecyclerView.setLayoutManager(new LinearLayoutManager(requireContext(),
                                                    RecyclerView.VERTICAL,
                                                    false));
                                            coffee_RecyclerView.setAdapter(coffee_Adapter);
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
                ArrayList<coffee> filteredList = new ArrayList<>();

                for (coffee item : list) {
                    // Adjust this condition based on your search criteria
                    if (item.getCoffeename().toLowerCase().contains(searchText.toLowerCase())) {
                        filteredList.add(item);
                    }
                }

                coffee_Adapter.setItem(filteredList);
                coffee_Adapter.notifyDataSetChanged();
            }
        });


        return rootview;
    }




    private void addItem(String name, String Engname, String downloadUrl, String Explanation, String exmemo, String youtube, String re) {
        coffee item = new coffee();

        item.setCoffeename(name);
        item.setEngname(Engname);
        item.setUrl(downloadUrl);
        item.setExplanation(Explanation);
        item.setExmemo(exmemo);
        item.setYoutube(youtube);
        item.setRe(re);

        list.add(item);
    }



}