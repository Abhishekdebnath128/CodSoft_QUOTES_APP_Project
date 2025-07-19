package com.example.quotesapp;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

public class MyHolder extends RecyclerView.ViewHolder implements View.OnClickListener {

    ImageView img;
    TextView modelTitle;
    private itemClickListener itemClickListener;

    public MyHolder(@NonNull View itemView) {
        super(itemView);
        img = itemView.findViewById(R.id.modelImage);
        modelTitle = itemView.findViewById(R.id.modelTitle);
        itemView.setOnClickListener(this);
    }

    @Override
    public void onClick(View view) {
     this.itemClickListener.onItemClick(view,getLayoutPosition());
    }

    public void setItemClickListener(itemClickListener ic) {
        this.itemClickListener = ic;
    }
}
