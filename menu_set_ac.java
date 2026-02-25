package org.techtown.project;

import static androidx.constraintlayout.helper.widget.MotionEffect.TAG;

import androidx.appcompat.app.AppCompatActivity;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.auth.UserInfo;
import com.squareup.picasso.Picasso;

public class menu_set_ac extends AppCompatActivity {
    TextView textViewName;
    TextView textViewEmail;
    ImageView imageView;
    String name;
    String email;
    Uri photoUrl;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.header);

        textViewName = findViewById(R.id.text1);
        textViewEmail = findViewById(R.id.text2);
        imageView = findViewById(R.id.image);

        FirebaseUser user = FirebaseAuth.getInstance().getCurrentUser();
        if (user != null) {
            for (UserInfo profile : user.getProviderData()) {
                // Id of the provider (ex: google.com)


                // Name, email address, and profile photo Url
                name = profile.getDisplayName();
                email = profile.getEmail();
                photoUrl = profile.getPhotoUrl();
            }
        }
        Log.d(TAG, "onCreate: "+name+ email+photoUrl);

        Log.d("FirebaseInfo", "Name: " + name);
        Log.d("FirebaseInfo", "Email: " + email);
        Log.d("FirebaseInfo", "Photo URL: " + photoUrl);

        // Check for null values before using them
        if (name != null) {
            textViewName.setText(name);
        }

        if (email != null) {
            textViewEmail.setText(email);
        }

        // Check for null values before using Picasso
        if (photoUrl != null) {
            Picasso.get().load(photoUrl).into(imageView);
        }
    }
}