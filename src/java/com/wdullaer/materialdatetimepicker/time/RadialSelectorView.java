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
 *  android.util.Log
 *  android.view.View
 *  com.wdullaer.materialdatetimepicker.time.TimePickerController
 *  java.lang.Boolean
 *  java.lang.Double
 *  java.lang.Float
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.ref.WeakReference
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
import android.util.Log;
import android.view.View;
import com.wdullaer.materialdatetimepicker.R;
import com.wdullaer.materialdatetimepicker.time.TimePickerController;
import com.wdullaer.materialdatetimepicker.time.TimePickerDialog;
import java.lang.ref.WeakReference;

public class RadialSelectorView
extends View {
    private static final int FULL_ALPHA = 255;
    private static final int SELECTED_ALPHA = 255;
    private static final int SELECTED_ALPHA_THEME_DARK = 255;
    private static final String TAG = "RadialSelectorView";
    private float mAmPmCircleRadiusMultiplier;
    private float mAnimationRadiusMultiplier;
    private int mCircleRadius;
    private float mCircleRadiusMultiplier;
    private boolean mDrawValuesReady;
    private boolean mForceDrawDot;
    private boolean mHasInnerCircle;
    private float mInnerNumbersRadiusMultiplier;
    private InvalidateUpdateListener mInvalidateUpdateListener;
    private boolean mIs24HourMode;
    private boolean mIsInitialized = false;
    private int mLineLength;
    private float mNumbersRadiusMultiplier;
    private float mOuterNumbersRadiusMultiplier;
    private final Paint mPaint = new Paint();
    private int mSelectionAlpha;
    private int mSelectionDegrees;
    private double mSelectionRadians;
    private int mSelectionRadius;
    private float mSelectionRadiusMultiplier;
    private float mTransitionEndRadiusMultiplier;
    private float mTransitionMidRadiusMultiplier;
    private int mXCenter;
    private int mYCenter;

    public RadialSelectorView(Context context) {
        super(context);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public int getDegreesFromCoords(float f2, float f3, boolean bl, Boolean[] arrboolean) {
        if (!this.mDrawValuesReady) {
            return -1;
        }
        int n2 = this.mYCenter;
        float f4 = (f3 - (float)n2) * (f3 - (float)n2);
        int n3 = this.mXCenter;
        double d2 = Math.sqrt((double)(f4 + (f2 - (float)n3) * (f2 - (float)n3)));
        boolean bl2 = this.mHasInnerCircle;
        boolean bl3 = true;
        if (bl2) {
            if (bl) {
                double d3 = (int)((float)this.mCircleRadius * this.mInnerNumbersRadiusMultiplier);
                Double.isNaN((double)d3);
                int n4 = (int)Math.abs((double)(d2 - d3));
                double d4 = (int)((float)this.mCircleRadius * this.mOuterNumbersRadiusMultiplier);
                Double.isNaN((double)d4);
                boolean bl4 = n4 <= (int)Math.abs((double)(d2 - d4));
                arrboolean[0] = bl4;
            } else {
                int n5 = this.mCircleRadius;
                float f5 = n5;
                float f6 = this.mInnerNumbersRadiusMultiplier;
                int n6 = (int)(f5 * f6);
                int n7 = this.mSelectionRadius;
                int n8 = n6 - n7;
                float f7 = n5;
                float f8 = this.mOuterNumbersRadiusMultiplier;
                int n9 = n7 + (int)(f7 * f8);
                int n10 = (int)((float)n5 * ((f8 + f6) / 2.0f));
                if (d2 >= (double)n8 && d2 <= (double)n10) {
                    arrboolean[0] = bl3;
                } else {
                    if (!(d2 <= (double)n9) || !(d2 >= (double)n10)) return -1;
                    arrboolean[0] = false;
                }
            }
        } else if (!bl) {
            double d5 = this.mLineLength;
            Double.isNaN((double)d5);
            if ((int)Math.abs((double)(d2 - d5)) > (int)((float)this.mCircleRadius * (1.0f - this.mNumbersRadiusMultiplier))) {
                return -1;
            }
        }
        double d6 = Math.abs((float)(f3 - (float)this.mYCenter));
        Double.isNaN((double)d6);
        int n11 = (int)(180.0 * Math.asin((double)(d6 / d2)) / 3.141592653589793);
        boolean bl5 = f2 > (float)this.mXCenter;
        if (!(f3 < (float)this.mYCenter)) {
            bl3 = false;
        }
        if (bl5 && bl3) {
            return 90 - n11;
        }
        if (bl5 && !bl3) {
            return n11 + 90;
        }
        if (!bl5 && !bl3) {
            return 270 - n11;
        }
        if (bl5 || !bl3) return n11;
        n11 += 270;
        return n11;
    }

    public ObjectAnimator getDisappearAnimator() {
        if (this.mIsInitialized && this.mDrawValuesReady) {
            ObjectAnimator objectAnimator = ObjectAnimator.ofPropertyValuesHolder((Object)((Object)this), (PropertyValuesHolder[])new PropertyValuesHolder[]{PropertyValuesHolder.ofKeyframe((String)"animationRadiusMultiplier", (Keyframe[])new Keyframe[]{Keyframe.ofFloat((float)0.0f, (float)1.0f), Keyframe.ofFloat((float)0.2f, (float)this.mTransitionMidRadiusMultiplier), Keyframe.ofFloat((float)1.0f, (float)this.mTransitionEndRadiusMultiplier)}), PropertyValuesHolder.ofKeyframe((String)"alpha", (Keyframe[])new Keyframe[]{Keyframe.ofFloat((float)0.0f, (float)1.0f), Keyframe.ofFloat((float)1.0f, (float)0.0f)})}).setDuration((long)500);
            objectAnimator.addUpdateListener((ValueAnimator.AnimatorUpdateListener)this.mInvalidateUpdateListener);
            return objectAnimator;
        }
        Log.e((String)TAG, (String)"RadialSelectorView was not ready for animation.");
        return null;
    }

    public ObjectAnimator getReappearAnimator() {
        if (this.mIsInitialized && this.mDrawValuesReady) {
            float f2 = 500;
            int n2 = (int)(1.25f * f2);
            float f3 = f2 * 0.25f / (float)n2;
            float f4 = 1.0f - 0.2f * (1.0f - f3);
            ObjectAnimator objectAnimator = ObjectAnimator.ofPropertyValuesHolder((Object)((Object)this), (PropertyValuesHolder[])new PropertyValuesHolder[]{PropertyValuesHolder.ofKeyframe((String)"animationRadiusMultiplier", (Keyframe[])new Keyframe[]{Keyframe.ofFloat((float)0.0f, (float)this.mTransitionEndRadiusMultiplier), Keyframe.ofFloat((float)f3, (float)this.mTransitionEndRadiusMultiplier), Keyframe.ofFloat((float)f4, (float)this.mTransitionMidRadiusMultiplier), Keyframe.ofFloat((float)1.0f, (float)1.0f)}), PropertyValuesHolder.ofKeyframe((String)"alpha", (Keyframe[])new Keyframe[]{Keyframe.ofFloat((float)0.0f, (float)0.0f), Keyframe.ofFloat((float)f3, (float)0.0f), Keyframe.ofFloat((float)1.0f, (float)1.0f)})}).setDuration((long)n2);
            objectAnimator.addUpdateListener((ValueAnimator.AnimatorUpdateListener)this.mInvalidateUpdateListener);
            return objectAnimator;
        }
        Log.e((String)TAG, (String)"RadialSelectorView was not ready for animation.");
        return null;
    }

    public boolean hasOverlappingRendering() {
        return false;
    }

    public void initialize(Context context, TimePickerController timePickerController, boolean bl, boolean bl2, int n2, boolean bl3) {
        boolean bl4;
        if (this.mIsInitialized) {
            Log.e((String)TAG, (String)"This RadialSelectorView may only be initialized once.");
            return;
        }
        Resources resources = context.getResources();
        int n3 = timePickerController.getAccentColor();
        this.mPaint.setColor(n3);
        this.mPaint.setAntiAlias(true);
        timePickerController.isThemeDark();
        this.mSelectionAlpha = 255;
        this.mIs24HourMode = bl4 = timePickerController.is24HourMode();
        if (!bl4 && timePickerController.getVersion() == TimePickerDialog.Version.VERSION_1) {
            this.mCircleRadiusMultiplier = Float.parseFloat((String)resources.getString(R.string.mdtp_circle_radius_multiplier));
            this.mAmPmCircleRadiusMultiplier = Float.parseFloat((String)resources.getString(R.string.mdtp_ampm_circle_radius_multiplier));
        } else {
            this.mCircleRadiusMultiplier = Float.parseFloat((String)resources.getString(R.string.mdtp_circle_radius_multiplier_24HourMode));
        }
        this.mHasInnerCircle = bl;
        if (bl) {
            this.mInnerNumbersRadiusMultiplier = Float.parseFloat((String)resources.getString(R.string.mdtp_numbers_radius_multiplier_inner));
            this.mOuterNumbersRadiusMultiplier = Float.parseFloat((String)resources.getString(R.string.mdtp_numbers_radius_multiplier_outer));
        } else {
            this.mNumbersRadiusMultiplier = Float.parseFloat((String)resources.getString(R.string.mdtp_numbers_radius_multiplier_normal));
        }
        this.mSelectionRadiusMultiplier = Float.parseFloat((String)resources.getString(R.string.mdtp_selection_radius_multiplier));
        this.mAnimationRadiusMultiplier = 1.0f;
        int n4 = -1;
        int n5 = bl2 ? -1 : 1;
        this.mTransitionMidRadiusMultiplier = 1.0f + 0.05f * (float)n5;
        if (bl2) {
            n4 = 1;
        }
        this.mTransitionEndRadiusMultiplier = 1.0f + 0.3f * (float)n4;
        this.mInvalidateUpdateListener = new InvalidateUpdateListener(this);
        this.setSelection(n2, bl3, false);
        this.mIsInitialized = true;
    }

    public void onDraw(Canvas canvas) {
        if (this.getWidth() != 0) {
            int n2;
            if (!this.mIsInitialized) {
                return;
            }
            boolean bl = this.mDrawValuesReady;
            boolean bl2 = true;
            if (!bl) {
                int n3;
                int n4;
                this.mXCenter = this.getWidth() / 2;
                this.mYCenter = n4 = this.getHeight() / 2;
                this.mCircleRadius = n3 = (int)((float)Math.min((int)this.mXCenter, (int)n4) * this.mCircleRadiusMultiplier);
                if (!this.mIs24HourMode) {
                    int n5 = (int)((float)n3 * this.mAmPmCircleRadiusMultiplier);
                    double d2 = this.mYCenter;
                    double d3 = n5;
                    Double.isNaN((double)d3);
                    double d4 = d3 * 0.75;
                    Double.isNaN((double)d2);
                    this.mYCenter = (int)(d2 - d4);
                }
                this.mSelectionRadius = (int)((float)n3 * this.mSelectionRadiusMultiplier);
                this.mDrawValuesReady = bl2;
            }
            this.mLineLength = n2 = (int)((float)this.mCircleRadius * this.mNumbersRadiusMultiplier * this.mAnimationRadiusMultiplier);
            int n6 = this.mXCenter;
            double d5 = n2;
            double d6 = Math.sin((double)this.mSelectionRadians);
            Double.isNaN((double)d5);
            int n7 = n6 + (int)(d5 * d6);
            int n8 = this.mYCenter;
            double d7 = this.mLineLength;
            double d8 = Math.cos((double)this.mSelectionRadians);
            Double.isNaN((double)d7);
            int n9 = n8 - (int)(d7 * d8);
            this.mPaint.setAlpha(this.mSelectionAlpha);
            float f2 = n7;
            float f3 = n9;
            canvas.drawCircle(f2, f3, (float)this.mSelectionRadius, this.mPaint);
            boolean bl3 = this.mForceDrawDot;
            if (this.mSelectionDegrees % 30 == 0) {
                bl2 = false;
            }
            if (bl2 | bl3) {
                this.mPaint.setAlpha(255);
                canvas.drawCircle(f2, f3, (float)(2 * this.mSelectionRadius / 7), this.mPaint);
            } else {
                int n10 = this.mLineLength - this.mSelectionRadius;
                int n11 = this.mXCenter;
                double d9 = n10;
                double d10 = Math.sin((double)this.mSelectionRadians);
                Double.isNaN((double)d9);
                int n12 = n11 + (int)(d10 * d9);
                int n13 = this.mYCenter;
                double d11 = Math.cos((double)this.mSelectionRadians);
                Double.isNaN((double)d9);
                int n14 = n13 - (int)(d9 * d11);
                n7 = n12;
                n9 = n14;
            }
            this.mPaint.setAlpha(255);
            this.mPaint.setStrokeWidth(3.0f);
            canvas.drawLine((float)this.mXCenter, (float)this.mYCenter, (float)n7, (float)n9, this.mPaint);
        }
    }

    public void setAnimationRadiusMultiplier(float f2) {
        this.mAnimationRadiusMultiplier = f2;
    }

    public void setSelection(int n2, boolean bl, boolean bl2) {
        this.mSelectionDegrees = n2;
        double d2 = n2;
        Double.isNaN((double)d2);
        this.mSelectionRadians = d2 * 3.141592653589793 / 180.0;
        this.mForceDrawDot = bl2;
        if (this.mHasInnerCircle) {
            if (bl) {
                this.mNumbersRadiusMultiplier = this.mInnerNumbersRadiusMultiplier;
                return;
            }
            this.mNumbersRadiusMultiplier = this.mOuterNumbersRadiusMultiplier;
        }
    }

    private static class InvalidateUpdateListener
    implements ValueAnimator.AnimatorUpdateListener {
        private final WeakReference<RadialSelectorView> selectorRef;

        InvalidateUpdateListener(RadialSelectorView radialSelectorView) {
            this.selectorRef = new WeakReference((Object)radialSelectorView);
        }

        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            RadialSelectorView radialSelectorView = (RadialSelectorView)((Object)this.selectorRef.get());
            if (radialSelectorView != null) {
                radialSelectorView.invalidate();
            }
        }
    }

}

