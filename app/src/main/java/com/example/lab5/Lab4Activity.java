package com.example.lab5;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager2.widget.ViewPager2;

public class Lab4Activity extends AppCompatActivity {

    private ViewPager2 viewPager;
    private ViewPagerAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lab4);
        
        findViewsByIds();
        initViewPager();
    }
    
    private void findViewsByIds() {
        viewPager = findViewById(R.id.view_pager);
    }
    
    private void initViewPager() {
        adapter = new ViewPagerAdapter(this);
        viewPager.setAdapter(adapter);
        
        // Optional: Add page change listener to track swipes
        viewPager.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageSelected(int position) {
                super.onPageSelected(position);
                // Can add logic here if needed
            }
        });
    }
}
