package com.example.quotesapp;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.quotesapp.categories.Attitute;
import com.example.quotesapp.categories.BestWishes;
import com.example.quotesapp.categories.Birthday;
import com.example.quotesapp.categories.Friendship;
import com.example.quotesapp.categories.Funny;
import com.example.quotesapp.categories.GOD;
import com.example.quotesapp.categories.GoodMorning;
import com.example.quotesapp.categories.GoodNight;
import com.example.quotesapp.categories.Love;

import java.util.ArrayList;

public class MyAdapter extends RecyclerView.Adapter<MyHolder> {

    private Context c;
    private ArrayList<Model> models;

    public MyAdapter(Context c, ArrayList<Model> models) {
        this.c = c;
        this.models = models;
    }

    @NonNull
    @Override
    public MyHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.model_item, parent, false);
        return new MyHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull MyHolder holder, int position) {
        holder.img.setImageResource(models.get(position).getImage());
        holder.modelTitle.setText(models.get(position).getTitle());

        holder.setItemClickListener((view, pos) -> {
            String title = models.get(pos).getTitle();
            Intent intent = null;

            switch (title) {
                case "Good Morning":
                    intent = new Intent(c, GoodMorning.class);
                    break;
                case "Good Night":
                    intent = new Intent(c, GoodNight.class);
                    break;
                case "Love":
                    intent = new Intent(c, Love.class);
                    break;
                case "Friendship":
                    intent = new Intent(c, Friendship.class);
                    break;
                case "Birthday":
                    intent = new Intent(c, Birthday.class);
                    break;
                case "Funny":
                    intent = new Intent(c, Funny.class);
                    break;
                case "Best Wishes":
                    intent = new Intent(c, BestWishes.class);
                    break;
                case "G O D":
                    intent = new Intent(c, GOD.class);
                    break;
                case "Attitude":
                    intent = new Intent(c, Attitute.class);
                    break;
            }

            if (intent != null) {
                c.startActivity(intent);
            }
        });
    }

    @Override
    public int getItemCount() {
        return models.size();
    }
}
