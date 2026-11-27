package com.example.labact1;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    private static final String TAG = "Giray";
    private int count= 0;
    private TextView countText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        countText = findViewById(R.id.count_text);
        Button countButton = findViewById(R.id.count_button);

        if (savedInstanceState != null) {
            count = savedInstanceState.getInt("count");
        }
        countText.setText("Joseph's Count" + count);

        countButton.setOnClickListener(v -> {
            count++;
            countText.setText("Joseph's Count: " + count);
        });
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putInt("count", count);
    }

    @Override protected void onStart() {
        super.onStart(); Log.d(TAG, "onStart");
    }
}