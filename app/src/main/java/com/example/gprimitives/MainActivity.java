package com.example.gprimitives;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.speech.RecognizerIntent;
import android.widget.Toast;

import java.util.ArrayList;
import java.util.Locale;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        findViewById(R.id.rectBtn).setOnClickListener(v -> open("rectangle"));
        findViewById(R.id.circleBtn).setOnClickListener(v -> open("circle"));
        findViewById(R.id.squareBtn).setOnClickListener(v -> open("square"));
        findViewById(R.id.lineBtn).setOnClickListener(v -> open("line"));
        findViewById(R.id.triangleBtn).setOnClickListener(v -> open("triangle"));

        findViewById(R.id.micBtn).setOnClickListener(v -> speak());
    }

    private void open(String shape) {
        Intent i = new Intent(MainActivity.this, ShapeActivity.class);
        i.putExtra("shape", shape);
        startActivity(i);
    }

    private void speak() {
        Intent intent = new Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH);
        intent.putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL,
                RecognizerIntent.LANGUAGE_MODEL_FREE_FORM);
        intent.putExtra(RecognizerIntent.EXTRA_LANGUAGE, Locale.getDefault());
        startActivityForResult(intent, 1);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        if (requestCode == 1 && resultCode == RESULT_OK && data != null) {

            ArrayList<String> result = data.getStringArrayListExtra(
                    RecognizerIntent.EXTRA_RESULTS);

            String command = result.get(0).toLowerCase();

            if (command.contains("rectangle")) open("rectangle");
            else if (command.contains("circle")) open("circle");
            else if (command.contains("square")) open("square");
            else if (command.contains("line")) open("line");
            else if (command.contains("triangle")) open("triangle");
            else Toast.makeText(this, "Can't display the shape", Toast.LENGTH_SHORT).show();
        }

        super.onActivityResult(requestCode, resultCode, data);
    }
}
