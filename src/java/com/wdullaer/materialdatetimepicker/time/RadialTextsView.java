/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.animation.Keyframe
 *  android.animation.ObjectAnimator
 *  android.animation.PropertyValuesHolder
 *  android.animation.ValueAnimator
 *  android.animation.ValueAnimator$AnimatorUpdateListener
 *  android.content.Context
 *  android.content.res.Resources
 *  android.graphics.Canvas
 *  android.graphics.Paint
 *  android.graphics.Paint$Align
 *  android.graphics.Typeface
 *  android.util.Log
 *  android.view.View
 *  androidx.core.content.ContextCompat
 *  com.wdullaer.materialdatetimepicker.time.TimePickerController
 *  java.lang.Double
 *  java.lang.Float
 *  java.lang.Integer
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.String
 */
package com.wdullaer.materialdatetimepicker.time;

import android.animation.Keyframe;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.util.Log;
import android.view.View;
import androidx.core.content.ContextCompat;
import com.wdullaer.materialdatetimepicker.R;
import com.wdullaer.materialdatetimepicker.time.TimePickerController;
import com.wdullaer.materialdatetimepicker.time.TimePickerDialog;

public class RadialTextsView
extends View {
    private static final String TAG = "RadialTextsView";
    private float mAmPmCircleRadiusMultiplier;
    private float mAnimationRadiusMultiplier;
    private float mCircleRadius;
    private float mCircleRadiusMultiplier;
    ObjectAnimator mDisappearAnimator;
    private boolean mDrawValuesReady;
    private boolean mHasInnerCircle;
    private final Paint mInactivePaint = new Paint();
    private float mInnerNumbersRadiusMultiplier;
    private float[] mInnerTextGridHeights;
    private float[] mInnerTextGridWidths;
    private float mInnerTextSize;
    private float mInnerTextSizeMultiplier;
    private String[] mInnerTexts;
    private InvalidateUpdateListener mInvalidateUpdateListener;
    private boolean mIs24HourMode;
    private boolean mIsInitialized = false;
    private float mNumbersRadiusMultiplier;
    private final Paint mPaint = new Paint();
    ObjectAnimator mReappearAnimator;
    private final Paint mSelectedPaint = new Paint();
    private float[] mTextGridHeights;
    private boolean mTextGridValuesDirty;
    private float[] mTextGridWidths;
    private float mTextSize;
    private float mTextSizeMultiplier;
    private String[] mTexts;
    private float mTransitionEndRadiusMultiplier;
    private float mTransitionMidRadiusMultiplier;
    private Typeface mTypefaceLight;
    private Typeface mTypefaceRegular;
    private SelectionValidator mValidator;
    private int mXCenter;
    private int mYCenter;
    private int selection = -1;

    public RadialTextsView(Context context) {
        super(context);
    }

    private Paint[] assignTextColors(String[] arrstring) {
        Paint[] arrpaint = new Paint[arrstring.length];
        for (int i = 0; i < arrstring.length; ++i) {
            int n = Integer.parseInt((String)arrstring[i]);
            arrpaint[i] = n == this.selection ? this.mSelectedPaint : (this.mValidator.isValidSelection(n) ? this.mPaint : this.mInactivePaint);
        }
        return arrpaint;
    }

    private void calculateGridSizes(float f, float f2, float f3, float f4, float[] arrf, float[] arrf2) {
        float f5 = f * (float)Math.sqrt((double)3.0) / 2.0f;
        float f6 = f / 2.0f;
        this.mPaint.setTextSize(f4);
        this.mSelectedPaint.setTextSize(f4);
        this.mInactivePaint.setTextSize(f4);
        float f7 = f3 - (this.mPaint.descent() + this.mPaint.ascent()) / 2.0f;
        arrf[0] = f7 - f;
        arrf2[0] = f2 - f;
        arrf[1] = f7 - f5;
        arrf2[1] = f2 - f5;
        arrf[2] = f7 - f6;
        arrf2[2] = f2 - f6;
        arrf[3] = f7;
        arrf2[3] = f2;
        arrf[4] = f7 + f6;
        arrf2[4] = f6 + f2;
        arrf[5] = f7 + f5;
        arrf2[5] = f5 + f2;
        arrf[6] = f7 + f;
        arrf2[6] = f2 + f;
    }

    private void drawTexts(Canvas canvas, float f, Typeface typeface, String[] arrstring, float[] arrf, float[] arrf2) {
        this.mPaint.setTextSize(f);
        this.mPaint.setTypeface(typeface);
        Paint[] arrpaint = this.assignTextColors(arrstring);
        canvas.drawText(arrstring[0], arrf[3], arrf2[0], arrpaint[0]);
        canvas.drawText(arrstring[1], arrf[4], arrf2[1], arrpaint[1]);
        canvas.drawText(arrstring[2], arrf[5], arrf2[2], arrpaint[2]);
        canvas.drawText(arrstring[3], arrf[6], arrf2[3], arrpaint[3]);
        canvas.drawText(arrstring[4], arrf[5], arrf2[4], arrpaint[4]);
        canvas.drawText(arrstring[5], arrf[4], arrf2[5], arrpaint[5]);
        canvas.drawText(arrstring[6], arrf[3], arrf2[6], arrpaint[6]);
        canvas.drawText(arrstring[7], arrf[2], arrf2[5], arrpaint[7]);
        canvas.drawText(arrstring[8], arrf[1], arrf2[4], arrpaint[8]);
        canvas.drawText(arrstring[9], arrf[0], arrf2[3], arrpaint[9]);
        canvas.drawText(arrstring[10], arrf[1], arrf2[2], arrpaint[10]);
        canvas.drawText(arrstring[11], arrf[2], arrf2[1], arrpaint[11]);
    }

    private void renderAnimations() {
        ObjectAnimator objectAnimator;
        ObjectAnimator objectAnimator2;
        this.mDisappearAnimator = objectAnimator2 = ObjectAnimator.ofPropertyValuesHolder((Object)((Object)this), (PropertyValuesHolder[])new PropertyValuesHolder[]{PropertyValuesHolder.ofKeyframe((String)"animationRadiusMultiplier", (Keyframe[])new Keyframe[]{Keyframe.ofFloat((float)0.0f, (float)1.0f), Keyframe.ofFloat((float)0.2f, (float)this.mTransitionMidRadiusMultiplier), Keyframe.ofFloat((float)1.0f, (float)this.mTransitionEndRadiusMultiplier)}), PropertyValuesHolder.ofKeyframe((String)"alpha", (Keyframe[])new Keyframe[]{Keyframe.ofFloat((float)0.0f, (float)1.0f), Keyframe.ofFloat((float)1.0f, (float)0.0f)})}).setDuration((long)500);
        objectAnimator2.addUpdateListener((ValueAnimator.AnimatorUpdateListener)this.mInvalidateUpdateListener);
        float f = 500;
        int n = (int)(1.25f * f);
        float f2 = f * 0.25f / (float)n;
        float f3 = 1.0f - 0.2f * (1.0f - f2);
        this.mReappearAnimator = objectAnimator = ObjectAnimator.ofPropertyValuesHolder((Object)((Object)this), (PropertyValuesHolder[])new PropertyValuesHolder[]{PropertyValuesHolder.ofKeyframe((String)"animationRadiusMultiplier", (Keyframe[])new Keyframe[]{Keyframe.ofFloat((float)0.0f, (float)this.mTransitionEndRadiusMultiplier), Keyframe.ofFloat((float)f2, (float)this.mTransitionEndRadiusMultiplier), Keyframe.ofFloat((float)f3, (float)this.mTransitionMidRadiusMultiplier), Keyframe.ofFloat((float)1.0f, (float)1.0f)}), PropertyValuesHolder.ofKeyframe((String)"alpha", (Keyframe[])new Keyframe[]{Keyframe.ofFloat((float)0.0f, (float)0.0f), Keyframe.ofFloat((float)f2, (float)0.0f), Keyframe.ofFloat((float)1.0f, (float)1.0f)})}).setDuration((long)n);
        objectAnimator.addUpdateListener((ValueAnimator.AnimatorUpdateListener)this.mInvalidateUpdateListener);
    }

    public ObjectAnimator getDisappearAnimator() {
        ObjectAnimator objectAnimator;
        if (this.mIsInitialized && this.mDrawValuesReady && (objectAnimator = this.mDisappearAnimator) != null) {
            return objectAnimator;
        }
        Log.e((String)TAG, (String)"RadialTextView was not ready for animation.");
        return null;
    }

    public ObjectAnimator getReappearAnimator() {
        ObjectAnimator objectAnimator;
        if (this.mIsInitialized && this.mDrawValuesReady && (objectAnimator = this.mReappearAnimator) != null) {
            return objectAnimator;
        }
        Log.e((String)TAG, (String)"RadialTextView was not ready for animation.");
        return null;
    }

    public boolean hasOverlappingRendering() {
        return false;
    }

    public void initialize(Context context, String[] arrstring, String[] arrstring2, TimePickerController timePickerController, SelectionValidator selectionValidator, boolean bl) {
        boolean bl2;
        if (this.mIsInitialized) {
            Log.e((String)TAG, (String)"This RadialTextsView may only be initialized once.");
            return;
        }
        Resources resources = context.getResources();
        int n = timePickerController.isThemeDark() ? R.color.mdtp_white : R.color.mdtp_numbers_text_color;
        this.mPaint.setColor(ContextCompat.getColor((Context)context, (int)n));
        this.mTypefaceLight = Typeface.create((String)resources.getString(R.string.mdtp_radial_numbers_typeface), (int)0);
        this.mTypefaceRegular = Typeface.create((String)resources.getString(R.string.mdtp_sans_serif), (int)0);
        this.mPaint.setAntiAlias(true);
        this.mPaint.setTextAlign(Paint.Align.CENTER);
        int n2 = ContextCompat.getColor((Context)context, (int)R.color.mdtp_white);
        this.mSelectedPaint.setColor(n2);
        this.mSelectedPaint.setAntiAlias(true);
        this.mSelectedPaint.setTextAlign(Paint.Align.CENTER);
        int n3 = timePickerController.isThemeDark() ? R.color.mdtp_date_picker_text_disabled_dark_theme : R.color.mdtp_date_picker_text_disabled;
        this.mInactivePaint.setColor(ContextCompat.getColor((Context)context, (int)n3));
        this.mInactivePaint.setAntiAlias(true);
        this.mInactivePaint.setTextAlign(Paint.Align.CENTER);
        this.mTexts = arrstring;
        this.mInnerTexts = arrstring2;
        this.mIs24HourMode = bl2 = timePickerController.is24HourMode();
        boolean bl3 = false;
        if (arrstring2 != null) {
            bl3 = true;
        }
        this.mHasInnerCircle = bl3;
        if (!bl2 && timePickerController.getVersion() == TimePickerDialog.Version.VERSION_1) {
            this.mCircleRadiusMultiplier = Float.parseFloat((String)resources.getString(R.string.mdtp_circle_radius_multiplier));
            this.mAmPmCircleRadiusMultiplier = Float.parseFloat((String)resources.getString(R.string.mdtp_ampm_circle_radius_multiplier));
        } else {
            this.mCircleRadiusMultiplier = Float.parseFloat((String)resources.getString(R.string.mdtp_circle_radius_multiplier_24HourMode));
        }
        this.mTextGridHeights = new float[7];
        this.mTextGridWidths = new float[7];
        if (this.mHasInnerCircle) {
            this.mNumbersRadiusMultiplier = Float.parseFloat((String)resources.getString(R.string.mdtp_numbers_radius_multiplier_outer));
            this.mInnerNumbersRadiusMultiplier = Float.parseFloat((String)resources.getString(R.string.mdtp_numbers_radius_multiplier_inner));
            if (timePickerController.getVersion() == TimePickerDialog.Version.VERSION_1) {
                this.mTextSizeMultiplier = Float.parseFloat((String)resources.getString(R.string.mdtp_text_size_multiplier_outer));
                this.mInnerTextSizeMultiplier = Float.parseFloat((String)resources.getString(R.string.mdtp_text_size_multiplier_inner));
            } else {
                this.mTextSizeMultiplier = Float.parseFloat((String)resources.getString(R.string.mdtp_text_size_multiplier_outer_v2));
                this.mInnerTextSizeMultiplier = Float.parseFloat((String)resources.getString(R.string.mdtp_text_size_multiplier_inner_v2));
            }
            this.mInnerTextGridHeights = new float[7];
            this.mInnerTextGridWidths = new float[7];
        } else {
            this.mNumbersRadiusMultiplier = Float.parseFloat((String)resources.getString(R.string.mdtp_numbers_radius_multiplier_normal));
            this.mTextSizeMultiplier = Float.parseFloat((String)resources.getString(R.string.mdtp_text_size_multiplier_normal));
        }
        this.mAnimationRadiusMultiplier = 1.0f;
        int n4 = -1;
        int n5 = bl ? -1 : 1;
        this.mTransitionMidRadiusMultiplier = 1.0f + 0.05f * (float)n5;
        if (bl) {
            n4 = 1;
        }
        this.mTransitionEndRadiusMultiplier = 1.0f + 0.3f * (float)n4;
        this.mInvalidateUpdateListener = new InvalidateUpdateListener();
        this.mValidator = selectionValidator;
        this.mTextGridValuesDirty = true;
        this.mIsInitialized = true;
    }

    public void onDraw(Canvas canvas) {
        if (this.getWidth() != 0) {
            if (!this.mIsInitialized) {
                return;
            }
            if (!this.mDrawValuesReady) {
                int n;
                float f;
                this.mXCenter = this.getWidth() / 2;
                this.mYCenter = n = this.getHeight() / 2;
                this.mCircleRadius = f = (float)Math.min((int)this.mXCenter, (int)n) * this.mCircleRadiusMultiplier;
                if (!this.mIs24HourMode) {
                    float f2 = f * this.mAmPmCircleRadiusMultiplier;
                    double d = this.mYCenter;
                    double d2 = f2;
                    Double.isNaN((double)d2);
                    double d3 = d2 * 0.75;
                    Double.isNaN((double)d);
                    this.mYCenter = (int)(d - d3);
                }
                this.mTextSize = f * this.mTextSizeMultiplier;
                if (this.mHasInnerCircle) {
                    this.mInnerTextSize = f * this.mInnerTextSizeMultiplier;
                }
                this.renderAnimations();
                this.mTextGridValuesDirty = true;
                this.mDrawValuesReady = true;
            }
            if (this.mTextGridValuesDirty) {
                this.calculateGridSizes(this.mCircleRadius * this.mNumbersRadiusMultiplier * this.mAnimationRadiusMultiplier, this.mXCenter, this.mYCenter, this.mTextSize, this.mTextGridHeights, this.mTextGridWidths);
                if (this.mHasInnerCircle) {
                    this.calculateGridSizes(this.mCircleRadius * this.mInnerNumbersRadiusMultiplier * this.mAnimationRadiusMultiplier, this.mXCenter, this.mYCenter, this.mInnerTextSize, this.mInnerTextGridHeights, this.mInnerTextGridWidths);
                }
                this.mTextGridValuesDirty = false;
            }
            this.drawTexts(canvas, this.mTextSize, this.mTypefaceLight, this.mTexts, this.mTextGridWidths, this.mTextGridHeights);
            if (this.mHasInnerCircle) {
                this.drawTexts(canvas, this.mInnerTextSize, this.mTypefaceRegular, this.mInnerTexts, this.mInnerTextGridWidths, this.mInnerTextGridHeights);
            }
        }
    }

    public void setAnimationRadiusMultiplier(float f) {
        this.mAnimationRadiusMultiplier = f;
        this.mTextGridValuesDirty = true;
    }

    protected void setSelection(int n) {
        this.selection = n;
    }

    private class InvalidateUpdateListener
    implements ValueAnimator.AnimatorUpdateListener {
        private InvalidateUpdateListener() {
        }

        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            RadialTextsView.this.invalidate();
        }
    }

    static interface SelectionValidator {
        public boolean isValidSelection(int var1);
    }

}

