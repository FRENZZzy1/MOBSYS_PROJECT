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

import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class Register extends AppCompatActivity {

    EditText user;
    EditText pass;
    DatabaseReference databaseReference;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_register);

        user = (EditText) findViewById(R.id.Username);
        pass = (EditText) findViewById(R.id.Password);

        databaseReference = FirebaseDatabase.getInstance().getReference("Users");


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
    public void Registered(View view){
        String name = user.getText().toString();
        String password = pass.getText().toString();

        String userId = databaseReference.push().getKey();

        User user = new User(name, password);

        databaseReference.child(userId).setValue(user)
                .addOnSuccessListener(aVoid ->
                        Toast.makeText(this,"Registered Successfully",Toast.LENGTH_SHORT).show());

        this.user.setText("");
        this.pass.setText("");
    }


    public void login(View view){
        Intent intent = new Intent(this, MainActivity.class);
        startActivity(intent);
    }

}