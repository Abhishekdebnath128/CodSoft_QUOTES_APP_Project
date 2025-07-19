package com.example.quotesapp.categories;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.cardview.widget.CardView;

import com.example.quotesapp.Model;
import com.example.quotesapp.R;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;
import java.util.List;

public class GoodMorning extends AppCompatActivity implements View.OnClickListener{
    TextView count_txt, quotes_txt;
    CardView back_btn, copy_btn, share_btn, next_btn;
    List<String> quotes_list;
    DatabaseReference databaseReference;
    Model myShayari;
    int position = 0;



    @Override
    protected void onPostCreate(@Nullable Bundle savedInstanceState) {
        super.onPostCreate(savedInstanceState);
        setContentView(R.layout.custom_layout);

        Toolbar toolbar = findViewById(R.id.toolBar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Good Morning");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        count_txt = findViewById(R.id.countTextView);
        quotes_txt = findViewById(R.id.quotesText);
        back_btn = findViewById(R.id.bakeBtn);
        copy_btn = findViewById(R.id.copyBtn);
        share_btn = findViewById(R.id.shareBtn);
        next_btn = findViewById(R.id.nextBtn);

        back_btn.setOnClickListener(this);
        copy_btn.setOnClickListener(this);
        share_btn.setOnClickListener(this);
        next_btn.setOnClickListener(this);

        databaseReference = FirebaseDatabase.getInstance().getReference("goodmorning");
        myShayari = new Model();
        quotes_list = new ArrayList<>();

       //event value methods
        databaseReference.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot dataSnapshot) {
                for (DataSnapshot dataSnapshot1 : dataSnapshot.getChildren()) {
                    myShayari = dataSnapshot1.getValue(Model.class);
                    if (myShayari != null) ;
                    {
                        quotes_list.add(myShayari.getTitle());

                    }

                }
                quotes_txt.setText(quotes_list.get(position));
                count_txt.setText(position+"/"+quotes_list.size());

            }
            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Toast.makeText(getApplicationContext(),"ERROR OCCURRED",Toast.LENGTH_SHORT).show();

            }
        });

    }

    @Override
    public void onClick(View view) {
        int id = view.getId();

        if (id == R.id.bakeBtn) {
            // Handle back button
            back();

        } else if (id == R.id.copyBtn) {
            // Handle copy button
            copy();

        } else if (id == R.id.shareBtn) {
            // Handle share button
            share();

        } else if (id == R.id.nextBtn) {
            // Handle next button
            next();
        }
    }
    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (item.getItemId() == android.R.id.home){
            finish();
        }
        return super.onOptionsItemSelected(item);
    }
    private void back(){
        if (position>0){
            position = (position -1) % quotes_list.size();
            quotes_txt.setText(quotes_list.get(position));
            count_txt.setText(position+"/"+ quotes_list.size());
        }
    }

    private void next(){
            position = (position +1) % quotes_list.size();
            quotes_txt.setText(quotes_list.get(position));
            count_txt.setText(position+"/"+ quotes_list.size());
    }

    private void copy(){
        ClipboardManager clipboardManager = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clipData = ClipData.newPlainText("text",quotes_txt.getText());
        if (clipboardManager != null){
            clipboardManager.setPrimaryClip(clipData);
        }
        Toast.makeText(getApplicationContext(),"copies",Toast.LENGTH_SHORT);
    }
    private void share(){
        Intent intent = new Intent(Intent.ACTION_SEND);
        intent.setType("text/plain");
        intent.putExtra(Intent.EXTRA_TEXT,quotes_txt.getText());
        startActivity(Intent.createChooser(intent,"share via"));
    }
}
