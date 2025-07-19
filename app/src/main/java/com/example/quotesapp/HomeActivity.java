package com.example.quotesapp;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.animation.AnimationUtils;
import android.view.animation.LayoutAnimationController;

import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.quotesapp.NavigationDrawerItems.Facebook;
import com.example.quotesapp.NavigationDrawerItems.Instagram;
import com.example.quotesapp.NavigationDrawerItems.PrivacyPolicy;
import com.example.quotesapp.NavigationDrawerItems.TermsConditions;
import com.example.quotesapp.NavigationDrawerItems.Youtube;
import com.google.android.material.navigation.NavigationView;

import java.util.ArrayList;

public class HomeActivity extends AppCompatActivity {

    private NavigationView navigationView;
    private ActionBarDrawerToggle actionBarDrawerToggle;
    private DrawerLayout drawerLayout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        Toolbar toolbar = findViewById(R.id.toolBar);
        setSupportActionBar(toolbar);

        navigationView = findViewById(R.id.navigation_menu);
        drawerLayout = findViewById(R.id.main);

        actionBarDrawerToggle = new ActionBarDrawerToggle(
                this,
                drawerLayout,
                toolbar,
                R.string.open,
                R.string.close
        );

        drawerLayout.addDrawerListener(actionBarDrawerToggle);
        actionBarDrawerToggle.syncState();

        navigationView.setNavigationItemSelectedListener(new NavigationView.OnNavigationItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                int id = item.getItemId();

                if (id == R.id.youtube) {
                    startActivity(new Intent(HomeActivity.this, Youtube.class));
                } else if (id == R.id.facebookpage) {
                    startActivity(new Intent(HomeActivity.this, Facebook.class));
                } else if (id == R.id.instagrampage) {
                    startActivity(new Intent(HomeActivity.this, Instagram.class));
                } else if (id == R.id.nav_rate) {
                    try {
                        startActivity(new Intent(Intent.ACTION_VIEW,
                                Uri.parse("market://details?id=" + getPackageName())));
                    } catch (ActivityNotFoundException e) {
                        startActivity(new Intent(Intent.ACTION_VIEW,
                                Uri.parse("https://play.google.com/store/apps/details?id=" + getPackageName())));
                    }
                } else if (id == R.id.nav_share) {
                    Intent myIntent = new Intent(Intent.ACTION_SEND);
                    myIntent.setType("text/plain");
                    String shareBody = "Hindi Shayari - Get all types of quotes:\n" +
                            "https://play.google.com/store/apps/details?id=com.click2code";
                    String shareSub = "Check out this amazing app!";
                    myIntent.putExtra(Intent.EXTRA_SUBJECT, shareSub);
                    myIntent.putExtra(Intent.EXTRA_TEXT, shareBody);
                    startActivity(Intent.createChooser(myIntent, "Share using"));
                } else if (id == R.id.nav_privacy_policy) {
                    startActivity(new Intent(HomeActivity.this, PrivacyPolicy.class));
                } else if (id == R.id.nav_terms_conditions) {
                    startActivity(new Intent(HomeActivity.this, TermsConditions.class));
                }

                drawerLayout.closeDrawer(GravityCompat.START);
                return true;
            }
        });

        // RecyclerView
        RecyclerView mRecyclerview = findViewById(R.id.recyclerView);
        mRecyclerview.setLayoutManager(new GridLayoutManager(this, 1));
        mRecyclerview.setItemAnimator(new DefaultItemAnimator());

        MyAdapter mAdapter = new MyAdapter(this, getModels());
        mRecyclerview.setAdapter(mAdapter);

        layoutAnimation(mRecyclerview);
    }

    private ArrayList<Model> getModels() {
        ArrayList<Model> models = new ArrayList<>();
        Model p;

        p = new Model();
        p.setTitle("Good Morning");
        p.setImage(R.drawable.goodmorning);
        models.add(p);

        p = new Model();
        p.setTitle("Good Night");
        p.setImage(R.drawable.goodnight);
        models.add(p);

        p = new Model();
        p.setTitle("Love");
        p.setImage(R.drawable.love);
        models.add(p);

        p = new Model();
        p.setTitle("Friendship");
        p.setImage(R.drawable.friend);
        models.add(p);

        p = new Model();
        p.setTitle("Birthday");
        p.setImage(R.drawable.birthday);
        models.add(p);

        p = new Model();
        p.setTitle("Funny");
        p.setImage(R.drawable.funny);
        models.add(p);

        p = new Model();
        p.setTitle("Best Wishes");
        p.setImage(R.drawable.best);
        models.add(p);

        p = new Model();
        p.setTitle("G O D");
        p.setImage(R.drawable.bhagwan);
        models.add(p);

        p = new Model();
        p.setTitle("Attitude");
        p.setImage(R.drawable.attitute);
        models.add(p);

        return models;
    }

    private void layoutAnimation(RecyclerView recyclerView) {
        Context context = recyclerView.getContext();
        LayoutAnimationController layoutAnimationController =
                AnimationUtils.loadLayoutAnimation(context, R.anim.layout_animation_slide_right);
        recyclerView.setLayoutAnimation(layoutAnimationController);
        recyclerView.getAdapter().notifyDataSetChanged();
        recyclerView.scheduleLayoutAnimation();
    }
}
