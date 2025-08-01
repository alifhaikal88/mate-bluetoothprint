/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.content.res.Resources
 *  android.graphics.Canvas
 *  android.graphics.Paint
 *  android.util.Log
 *  android.view.View
 *  androidx.core.content.ContextCompat
 *  com.wdullaer.materialdatetimepicker.time.TimePickerDialog
 *  java.lang.Double
 *  java.lang.Float
 *  java.lang.Math
 *  java.lang.String
 */
package com.wdullaer.materialdatetimepicker.time;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.Log;
import android.view.View;
import androidx.core.content.ContextCompat;
import com.wdullaer.materialdatetimepicker.R;
import com.wdullaer.materialdatetimepicker.time.TimePickerController;
import com.wdullaer.materialdatetimepicker.time.TimePickerDialog;

public class CircleView
extends View {
    private static final String TAG = "CircleView";
    private float mAmPmCircleRadiusMultiplier;
    private int mCircleColor;
    private int mCircleRadius;
    private float mCircleRadiusMultiplier;
    private int mDotColor;
    private boolean mDrawValuesReady;
    private boolean mIs24HourMode;
    private boolean mIsInitialized = false;
    private final Paint mPaint = new Paint();
    private int mXCenter;
    private int mYCenter;

    public CircleView(Context context) {
        super(context);
    }

    public void initialize(Context context, TimePickerController timePickerController) {
        if (this.mIsInitialized) {
            Log.e((String)TAG, (String)"CircleView may only be initialized once.");
            return;
        }
        Resources resources = context.getResources();
        int n = timePickerController.isThemeDark() ? R.color.mdtp_circle_background_dark_theme : R.color.mdtp_circle_color;
        this.mCircleColor = ContextCompat.getColor((Context)context, (int)n);
        this.mDotColor = timePickerController.getAccentColor();
        this.mPaint.setAntiAlias(true);
        this.mIs24HourMode = timePickerController.is24HourMode();
        if (!this.mIs24HourMode && timePickerController.getVersion() == TimePickerDialog.Version.VERSION_1) {
            this.mCircleRadiusMultiplier = Float.parseFloat((String)resources.getString(R.string.mdtp_circle_radius_multiplier));
            this.mAmPmCircleRadiusMultiplier = Float.parseFloat((String)resources.getString(R.string.mdtp_ampm_circle_radius_multiplier));
        } else {
            this.mCircleRadiusMultiplier = Float.parseFloat((String)resources.getString(R.string.mdtp_circle_radius_multiplier_24HourMode));
        }
        this.mIsInitialized = true;
    }

    public void onDraw(Canvas canvas) {
        if (this.getWidth() != 0) {
            if (!this.mIsInitialized) {
                return;
            }
            if (!this.mDrawValuesReady) {
                this.mXCenter = this.getWidth() / 2;
                this.mYCenter = this.getHeight() / 2;
                this.mCircleRadius = (int)((float)Math.min((int)this.mXCenter, (int)this.mYCenter) * this.mCircleRadiusMultiplier);
                if (!this.mIs24HourMode) {
                    int n = (int)((float)this.mCircleRadius * this.mAmPmCircleRadiusMultiplier);
                    double d2 = this.mYCenter;
                    double d3 = n;
                    Double.isNaN((double)d3);
                    double d4 = d3 * 0.75;
                    Double.isNaN((double)d2);
                    this.mYCenter = (int)(d2 - d4);
                }
                this.mDrawValuesReady = true;
            }
            this.mPaint.setColor(this.mCircleColor);
            canvas.drawCircle((float)this.mXCenter, (float)this.mYCenter, (float)this.mCircleRadius, this.mPaint);
            this.mPaint.setColor(this.mDotColor);
            canvas.drawCircle((float)this.mXCenter, (float)this.mYCenter, 8.0f, this.mPaint);
        }
    }
}

