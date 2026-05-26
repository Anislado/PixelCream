package com.example.pixelcream;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;

import java.util.Random;

public class SnowView extends View {

    private int numSnowflakes = 100;
    private float[] x, y, speedY, size;
    private Paint paint;
    private Random random;

    public SnowView(Context context) {
        super(context);
        init();
    }

    public SnowView(Context context, AttributeSet attrs) {
        super(context, attrs);
        init();
    }

    private void init() {
        paint = new Paint();
        paint.setColor(Color.WHITE);

        random = new Random();

        x = new float[numSnowflakes];
        y = new float[numSnowflakes];
        speedY = new float[numSnowflakes];
        size = new float[numSnowflakes];

        for (int i = 0; i < numSnowflakes; i++) {
            x[i] = random.nextInt(1000);
            y[i] = random.nextInt(2000);
            speedY[i] = 2 + random.nextFloat() * 8;
            size[i] = 5 + random.nextFloat() * 10;
        }
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);

        for (int i = 0; i < numSnowflakes; i++) {
            canvas.drawCircle(x[i], y[i], size[i], paint);

            y[i] += speedY[i];

            if (y[i] > getHeight()) {
                y[i] = 0;
                x[i] = random.nextInt(getWidth());
            }
        }

        invalidate();
    }
}