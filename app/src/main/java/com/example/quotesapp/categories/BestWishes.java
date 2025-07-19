package com.example.quotesapp.categories;

import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.cardview.widget.CardView;

import com.example.quotesapp.R;

public class BestWishes extends AppCompatActivity implements View.OnClickListener{

    TextView count_txt, quotes_txt;
    CardView back_btn, copy_btn, share_btn, next_btn;

    @Override
    protected void onPostCreate(@Nullable Bundle savedInstanceState) {
        super.onPostCreate(savedInstanceState);
        setContentView(R.layout.custom_layout);

        Toolbar toolbar = findViewById(R.id.toolBar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Best Wishes");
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
    }

    @Override
    public void onClick(View view) {
        int id = view.getId();

        if (id == R.id.bakeBtn) {
            // Handle back button
        } else if (id == R.id.copyBtn) {
            // Handle copy button
        } else if (id == R.id.shareBtn) {
            // Handle share button
        } else if (id == R.id.nextBtn) {
            // Handle next button
        }

    }
    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (item.getItemId() == android.R.id.home){
            finish();
        }
        return super.onOptionsItemSelected(item);
    }
}
