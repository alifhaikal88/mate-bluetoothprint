/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.content.res.Resources
 *  android.graphics.Canvas
 *  android.graphics.Paint
 *  android.graphics.Paint$Align
 *  android.graphics.Typeface
 *  android.util.Log
 *  android.view.View
 *  androidx.core.content.ContextCompat
 *  java.lang.Double
 *  java.lang.Float
 *  java.lang.Math
 *  java.lang.String
 *  java.text.DateFormatSymbols
 *  java.util.Locale
 */
package com.wdullaer.materialdatetimepicker.time;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.util.Log;
import android.view.View;
import androidx.core.content.ContextCompat;
import com.wdullaer.materialdatetimepicker.R;
import com.wdullaer.materialdatetimepicker.Utils;
import com.wdullaer.materialdatetimepicker.time.TimePickerController;
import java.text.DateFormatSymbols;
import java.util.Locale;

public class AmPmCirclesView
extends View {
    private static final int AM = 0;
    private static final int PM = 1;
    private static final int SELECTED_ALPHA = 255;
    private static final int SELECTED_ALPHA_THEME_DARK = 255;
    private static final String TAG = "AmPmCirclesView";
    private boolean mAmDisabled;
    private int mAmOrPm;
    private int mAmOrPmPressed;
    private int mAmPmCircleRadius;
    private float mAmPmCircleRadiusMultiplier;
    private int mAmPmDisabledTextColor;
    private int mAmPmSelectedTextColor;
    private int mAmPmTextColor;
    private int mAmPmYCenter;
    private String mAmText;
    private int mAmXCenter;
    private float mCircleRadiusMultiplier;
    private boolean mDrawValuesReady;
    private boolean mIsInitialized = false;
    private final Paint mPaint = new Paint();
    private boolean mPmDisabled;
    private String mPmText;
    private int mPmXCenter;
    private int mSelectedAlpha;
    private int mSelectedColor;
    private int mTouchedColor;
    private int mUnselectedColor;

    public AmPmCirclesView(Context context) {
        super(context);
    }

    public int getIsTouchingAmOrPm(float f2, float f3) {
        if (!this.mDrawValuesReady) {
            return -1;
        }
        int n = this.mAmXCenter;
        float f4 = (f2 - (float)n) * (f2 - (float)n);
        int n2 = this.mAmPmYCenter;
        int n3 = (int)((f3 - (float)n2) * (f3 - (float)n2));
        float f5 = n3;
        if ((int)Math.sqrt((double)(f4 + f5)) <= this.mAmPmCircleRadius && !this.mAmDisabled) {
            return 0;
        }
        int n4 = this.mPmXCenter;
        if ((int)Math.sqrt((double)(f5 + (f2 - (float)n4) * (f2 - (float)n4))) <= this.mAmPmCircleRadius && !this.mPmDisabled) {
            return 1;
        }
        return -1;
    }

    public void initialize(Context context, Locale locale, TimePickerController timePickerController, int n) {
        if (this.mIsInitialized) {
            Log.e((String)TAG, (String)"AmPmCirclesView may only be initialized once.");
            return;
        }
        Resources resources = context.getResources();
        if (timePickerController.isThemeDark()) {
            this.mUnselectedColor = ContextCompat.getColor((Context)context, (int)R.color.mdtp_circle_background_dark_theme);
            this.mAmPmTextColor = ContextCompat.getColor((Context)context, (int)R.color.mdtp_white);
            this.mAmPmDisabledTextColor = ContextCompat.getColor((Context)context, (int)R.color.mdtp_date_picker_text_disabled_dark_theme);
            this.mSelectedAlpha = 255;
        } else {
            this.mUnselectedColor = ContextCompat.getColor((Context)context, (int)R.color.mdtp_white);
            this.mAmPmTextColor = ContextCompat.getColor((Context)context, (int)R.color.mdtp_ampm_text_color);
            this.mAmPmDisabledTextColor = ContextCompat.getColor((Context)context, (int)R.color.mdtp_date_picker_text_disabled);
            this.mSelectedAlpha = 255;
        }
        this.mSelectedColor = timePickerController.getAccentColor();
        this.mTouchedColor = Utils.darkenColor(this.mSelectedColor);
        this.mAmPmSelectedTextColor = ContextCompat.getColor((Context)context, (int)R.color.mdtp_white);
        Typeface typeface = Typeface.create((String)resources.getString(R.string.mdtp_sans_serif), (int)0);
        this.mPaint.setTypeface(typeface);
        this.mPaint.setAntiAlias(true);
        this.mPaint.setTextAlign(Paint.Align.CENTER);
        this.mCircleRadiusMultiplier = Float.parseFloat((String)resources.getString(R.string.mdtp_circle_radius_multiplier));
        this.mAmPmCircleRadiusMultiplier = Float.parseFloat((String)resources.getString(R.string.mdtp_ampm_circle_radius_multiplier));
        String[] arrstring = new DateFormatSymbols(locale).getAmPmStrings();
        this.mAmText = arrstring[0];
        this.mPmText = arrstring[1];
        this.mAmDisabled = timePickerController.isAmDisabled();
        this.mPmDisabled = timePickerController.isPmDisabled();
        this.setAmOrPm(n);
        this.mAmOrPmPressed = -1;
        this.mIsInitialized = true;
    }

    public void onDraw(Canvas canvas) {
        if (this.getWidth() != 0) {
            int n;
            int n2;
            int n3;
            if (!this.mIsInitialized) {
                return;
            }
            if (!this.mDrawValuesReady) {
                int n4 = this.getWidth() / 2;
                int n5 = this.getHeight() / 2;
                int n6 = (int)((float)Math.min((int)n4, (int)n5) * this.mCircleRadiusMultiplier);
                this.mAmPmCircleRadius = (int)((float)n6 * this.mAmPmCircleRadiusMultiplier);
                double d2 = n5;
                int n7 = this.mAmPmCircleRadius;
                double d3 = n7;
                Double.isNaN((double)d3);
                double d4 = d3 * 0.75;
                Double.isNaN((double)d2);
                int n8 = (int)(d2 + d4);
                int n9 = n7 * 3 / 4;
                this.mPaint.setTextSize((float)n9);
                int n10 = this.mAmPmCircleRadius;
                this.mAmPmYCenter = n6 + (n8 - n10 / 2);
                this.mAmXCenter = n10 + (n4 - n6);
                this.mPmXCenter = n4 + n6 - n10;
                this.mDrawValuesReady = true;
            }
            int n11 = this.mUnselectedColor;
            int n12 = this.mAmPmTextColor;
            int n13 = this.mAmOrPm;
            int n14 = 255;
            if (n13 == 0) {
                n3 = this.mSelectedColor;
                n2 = this.mSelectedAlpha;
                n = this.mAmPmSelectedTextColor;
            } else if (n13 == 1) {
                int n15 = this.mSelectedColor;
                int n16 = this.mSelectedAlpha;
                int n17 = this.mAmPmSelectedTextColor;
                n14 = n16;
                n2 = 255;
                n3 = n11;
                n11 = n15;
                n = n12;
                n12 = n17;
            } else {
                n3 = n11;
                n = n12;
                n2 = 255;
            }
            int n18 = this.mAmOrPmPressed;
            if (n18 == 0) {
                n3 = this.mTouchedColor;
                n2 = this.mSelectedAlpha;
            } else if (n18 == 1) {
                n11 = this.mTouchedColor;
                n14 = this.mSelectedAlpha;
            }
            if (this.mAmDisabled) {
                n3 = this.mUnselectedColor;
                n = this.mAmPmDisabledTextColor;
            }
            if (this.mPmDisabled) {
                n11 = this.mUnselectedColor;
                n12 = this.mAmPmDisabledTextColor;
            }
            this.mPaint.setColor(n3);
            this.mPaint.setAlpha(n2);
            canvas.drawCircle((float)this.mAmXCenter, (float)this.mAmPmYCenter, (float)this.mAmPmCircleRadius, this.mPaint);
            this.mPaint.setColor(n11);
            this.mPaint.setAlpha(n14);
            canvas.drawCircle((float)this.mPmXCenter, (float)this.mAmPmYCenter, (float)this.mAmPmCircleRadius, this.mPaint);
            this.mPaint.setColor(n);
            int n19 = this.mAmPmYCenter - (int)(this.mPaint.descent() + this.mPaint.ascent()) / 2;
            String string2 = this.mAmText;
            float f2 = this.mAmXCenter;
            float f3 = n19;
            canvas.drawText(string2, f2, f3, this.mPaint);
            this.mPaint.setColor(n12);
            canvas.drawText(this.mPmText, (float)this.mPmXCenter, f3, this.mPaint);
        }
    }

    public void setAmOrPm(int n) {
        this.mAmOrPm = n;
    }

    public void setAmOrPmPressed(int n) {
        this.mAmOrPmPressed = n;
    }
}

