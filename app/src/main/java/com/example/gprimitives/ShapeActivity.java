package com.example.gprimitives;

import android.app.Activity;
import android.graphics.*;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.Toast;

public class ShapeActivity extends Activity {

    Bitmap bg;
    Canvas canvas;
    Paint paint;
    ImageView imageView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_shape);

        imageView = findViewById(R.id.imageView);

        bg = Bitmap.createBitmap(720, 1200, Bitmap.Config.ARGB_8888);
        imageView.setImageBitmap(bg);

        canvas = new Canvas(bg);
        paint = new Paint();
        paint.setStrokeWidth(5);

        // draw selected shape from MainActivity
        String shape = getIntent().getStringExtra("shape");
        drawShape(shape);

        // back button
        Button back = findViewById(R.id.backBtn);
        back.setOnClickListener(v -> finish());
    }

    private void clear() {
        canvas.drawColor(Color.WHITE);
    }

    private void drawShape(String shape) {
        clear();
        paint.setColor(Color.BLUE);

        if (shape == null) return;

        switch (shape) {
            case "rectangle":
                canvas.drawRect(200, 200, 600, 600, paint);
                break;

            case "circle":
                canvas.drawCircle(400, 400, 200, paint);
                break;

            case "square":
                canvas.drawRect(200, 200, 600, 600, paint);
                break;

            case "line":
                canvas.drawLine(100, 100, 700, 700, paint);
                break;

            case "triangle":
                Path path = new Path();
                path.moveTo(400, 200);
                path.lineTo(200, 600);
                path.lineTo(600, 600);
                path.close();
                canvas.drawPath(path, paint);
                break;

            default:
                Toast.makeText(this, "Can't display the shape", Toast.LENGTH_SHORT).show();
        }

        imageView.invalidate();
    }
}
