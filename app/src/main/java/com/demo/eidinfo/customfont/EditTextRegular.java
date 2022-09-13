package com.demo.eidinfo.customfont;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.widget.EditText;

@SuppressLint("AppCompatCustomView")
public class EditTextRegular extends EditText {
    public static Typeface FONT_NAME;

    public EditTextRegular(Context context) {
        super(context);
        if (FONT_NAME == null)
            FONT_NAME = Typeface.createFromAsset(context.getAssets(), "fonts/Poppins-Regular.ttf");
        this.setTypeface(FONT_NAME);
    }

    public EditTextRegular(Context context, AttributeSet attrs) {
        super(context, attrs);
        if (FONT_NAME == null)
            FONT_NAME = Typeface.createFromAsset(context.getAssets(), "fonts/Poppins-Regular.ttf");
        this.setTypeface(FONT_NAME);
    }

    public EditTextRegular(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        if (FONT_NAME == null)
            FONT_NAME = Typeface.createFromAsset(context.getAssets(), "fonts/Poppins-Regular.ttf");
        this.setTypeface(FONT_NAME);
    }
}
