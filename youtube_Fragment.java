package org.techtown.project;

import static android.content.ContentValues.TAG;

import android.net.Uri;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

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

public class youtube_Fragment extends Fragment {
    ArrayList<youtube> list = new ArrayList<youtube>();

    RecyclerView youtube_RecyclerView;

    youtube_adapter youtube_adapter = new youtube_adapter(list);
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        ViewGroup rootview = (ViewGroup) inflater.inflate(R.layout.fragment_youtube_, container, false);

        youtube_RecyclerView = rootview.findViewById(R.id.youtube);

        StorageReference storageRef = FirebaseStorage.getInstance().getReference();
        FirebaseFirestore db = FirebaseFirestore.getInstance();
        FirebaseUser user = FirebaseAuth.getInstance().getCurrentUser();


        db.collection("유튜브")
                .get()
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful()) {
                        list.clear();
                        for (QueryDocumentSnapshot document : task.getResult()) {
                            String name = document.getString("제목");
                            String url = document.getString("url");
                            addItem(name, url);
                            Log.d("여기까지 읽어오나?", name + url);
                        }

                        // Notify the adapter that the data has changed after the loop
                        youtube_adapter.notifyDataSetChanged();

                        // Set the layout manager and adapter after updating the data
                        youtube_RecyclerView.setLayoutManager(new LinearLayoutManager(requireContext(),
                                RecyclerView.VERTICAL, false));
                        youtube_RecyclerView.setAdapter(youtube_adapter);
                    } else {
                        // Handle errors
                        Log.w(TAG, "Error getting documents.", task.getException());
                    }
                });
        return rootview;
    }



    private void addItem(String name, String url) {
        youtube item = new youtube();

        item.setName(name);
        item.setUrl(url);

        list.add(item);
    }

}