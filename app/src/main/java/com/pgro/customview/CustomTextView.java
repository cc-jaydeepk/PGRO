package com.pgro.customview;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.util.Log;

import com.pgro.app.R;
import com.pgro.util.Utils;

public class CustomTextView extends androidx.appcompat.widget.AppCompatTextView {

    public CustomTextView(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        setCustomFont(context, attrs);

    }

    public CustomTextView(Context context, AttributeSet attrs) {
        super(context, attrs);
        setCustomFont(context, attrs);
    }

    public CustomTextView(Context context) {
        super(context);
    }


    private void setCustomFont(Context ctx, AttributeSet attrs) {
        TypedArray a = ctx.obtainStyledAttributes(attrs, R.styleable.custom_textview);
        int fontType = a.getInt(R.styleable.custom_textview_fonttype, 0);
        setTypeface(selectTypeface(ctx, fontType));
        a.recycle();
    }

    public static Typeface selectTypeface(Context context, int fontType) {
        try {
            if (fontType == Utils.REGULAR) {
                return Typeface.createFromAsset(context.getAssets(), "font/Montserrat-Regular.ttf");
            } else if (fontType == Utils.BOLD) {
                return Typeface.createFromAsset(context.getAssets(), "font/Montserrat-Bold.ttf");
            } else if (fontType == Utils.LIGHT) {
                return Typeface.createFromAsset(context.getAssets(), "font/Montserrat-Light.ttf");
            } else {
                return Typeface.createFromAsset(context.getAssets(), "font/Montserrat-Regular.ttf");
            }
        } catch (Exception e) {
            Log.e("CustomTextView", "Could not get typeface: " + e.getMessage());
            return Typeface.createFromAsset(context.getAssets(), "fonts/Montserrat-Regular.ttf");
        }

    }


}
