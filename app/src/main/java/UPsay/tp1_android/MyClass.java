package UPsay.tp1_android;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.view.View;

import androidx.annotation.NonNull;

public class MyClass extends View {

    public MyClass(Context context) {
        super(context);
    }

    @Override
    protected void onDraw(@NonNull Canvas canvas) {
        @SuppressLint("DrawAllocation") Paint p = new Paint();
        p.setColor(Color.BLACK);
        p.setStyle(Paint.Style.FILL);
        canvas.drawRect(0 , 0 , getWidth() , getHeight() , p);
        p.setColor(Color.GREEN);
        p.setTextSize(100);
        p.setTextAlign(Paint.Align.CENTER);
        String texte = "Hello, World...!";
        canvas.drawText(texte , getWidth()/2 , getHeight()/2 , p);
        super.onDraw(canvas);
    }
}
