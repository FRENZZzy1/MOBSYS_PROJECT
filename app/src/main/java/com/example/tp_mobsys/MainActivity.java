package com.example.tp_mobsys;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

public class MainActivity extends AppCompatActivity {

    DatabaseReference databaseReference;
    EditText User, Pass;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        User = (EditText) findViewById(R.id.Username);
        Pass = (EditText) findViewById(R.id.Password);
        databaseReference = FirebaseDatabase.getInstance().getReference("Users");

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    public void nextPage(View view){
        String userid = User.getText().toString();
        String pass = Pass.getText().toString();

        databaseReference.addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot snapshot) {

                for(DataSnapshot userSnapshot : snapshot.getChildren()){

                    String dbUser = userSnapshot.child("name").getValue(String.class);
                    String dbPassword = userSnapshot.child("password").getValue(String.class);

                    if(userid.equals(dbUser) && pass.equals(dbPassword)){

                        Toast.makeText(MainActivity.this,"Login Success",Toast.LENGTH_SHORT).show();
                        Hompage(null);

                        return;
                    }
                }

                Toast.makeText(MainActivity.this,"Invalid Login",Toast.LENGTH_SHORT).show();
            }

            @Override
            public void onCancelled(DatabaseError error) {

            }
        });
    }




    public void RegisterPage(View view){
        Intent intent = new Intent(this, Register.class);
        startActivity(intent);
    }


    public void Hompage(View view){
        Intent intent = new Intent(this, Homepage.class);
        startActivity(intent);
    }

}