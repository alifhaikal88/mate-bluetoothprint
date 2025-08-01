/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.graphics.Canvas
 *  android.graphics.Paint
 *  android.graphics.Paint$Style
 *  android.graphics.Path
 *  android.graphics.PointF
 *  android.graphics.RectF
 *  android.view.View
 *  com.applovin.impl.sdk.utils.g
 *  com.applovin.sdk.AppLovinSdkUtils
 *  com.applovin.sdk.R
 *  com.applovin.sdk.R$color
 *  java.lang.Double
 *  java.lang.Math
 *  java.lang.Object
 *  java.util.ArrayList
 *  java.util.List
 */
package com.applovin.impl.sdk.nativeAd;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import android.view.View;
import com.applovin.impl.sdk.utils.g;
import com.applovin.sdk.AppLovinSdkUtils;
import com.applovin.sdk.R;
import java.util.ArrayList;
import java.util.List;

public class AppLovinStarRatingView
extends View {
    private static final int DEFAULT_PADDING_DP = 2;
    private static final float DEFAULT_STROKE_WIDTH = 0.5f;
    private static final int DEFAULT_TOTAL_NUMBER_OF_STARS = 5;
    private static final float INTERNAL_ANGLE_OF_PENTAGON_RADIANS = 1.8849556f;
    private static final float SUM_OF_CENTRAL_ANGLES_IN_CIRCLE_RADIANS = 6.2831855f;
    private static final float TWELVE_OCLOCK_POSITION_RADIANS = 4.712389f;
    private static final Paint emptyStarPaint = new Paint(1);
    private static final Paint filledStarPaint = new Paint(1);
    private final float interStarsSpacingDp;
    private final float paddingDp;
    private float sideLength;
    private final Double starRating;

    public AppLovinStarRatingView(Double d2, Context context) {
        super(context);
        this.starRating = d2;
        this.paddingDp = AppLovinSdkUtils.dpToPx((Context)context, (int)2);
        this.interStarsSpacingDp = AppLovinSdkUtils.dpToPx((Context)context, (int)2);
        this.setupPaints();
    }

    private void drawEmptyStars(Canvas canvas, Path path) {
        canvas.drawPath(path, emptyStarPaint);
    }

    private void drawFilledStars(Canvas canvas, Path path) {
        if (this.starRating == 0.0) {
            return;
        }
        float f2 = (float)this.roundUpToNearestHalfInt(this.starRating);
        float f3 = f2 / 5.0f;
        double d2 = this.paddingDp;
        double d3 = Math.ceil((double)(f2 - 1.0f));
        double d4 = this.interStarsSpacingDp;
        Double.isNaN((double)d4);
        double d5 = d3 * d4;
        Double.isNaN((double)d2);
        float f4 = (float)(d2 + d5);
        canvas.clipPath(path);
        canvas.drawRect(new RectF(0.0f, 0.0f, f4 + f3 * 5.0f * this.sideLength, (float)this.getHeight()), filledStarPaint);
    }

    private Path getCombinedPathForAllStarsWithSide(float f2) {
        PointF pointF = new PointF(0.0f, this.paddingDp);
        float f3 = pointF.x + this.paddingDp;
        Path path = new Path();
        for (int i2 = 0; i2 < 5; ++i2) {
            Path path2 = this.getStarPath(new RectF(f3, pointF.y, f3 + f2, f2 + pointF.y));
            f3 += f2 + this.interStarsSpacingDp;
            path.addPath(path2);
        }
        return path;
    }

    private static float getDistanceBetweenPoints(PointF pointF, PointF pointF2) {
        return (float)Math.sqrt((double)(Math.pow((double)(pointF.x - pointF2.x), (double)2.0) + Math.pow((double)(pointF.y - pointF2.y), (double)2.0)));
    }

    private static PointF getMidpointBetweenPoints(PointF pointF, PointF pointF2) {
        float f2 = pointF2.x - pointF.x;
        float f3 = pointF2.y - pointF.y;
        double d2 = pointF.x;
        double d3 = f2;
        Double.isNaN((double)d3);
        double d4 = d3 * 0.5;
        Double.isNaN((double)d2);
        float f4 = (float)(d2 + d4);
        double d5 = pointF.y;
        double d6 = f3;
        Double.isNaN((double)d6);
        double d7 = d6 * 0.5;
        Double.isNaN((double)d5);
        return new PointF(f4, (float)(d5 + d7));
    }

    private Path getStarPath(RectF rectF) {
        PointF pointF = new PointF(rectF.centerX(), rectF.centerY());
        double d2 = rectF.width();
        Double.isNaN((double)d2);
        List<PointF> list = this.getStarPointsOnACircle(pointF, (float)(d2 * 0.5), 4.712389f);
        PointF pointF2 = (PointF)list.get(0);
        PointF pointF3 = AppLovinStarRatingView.getMidpointBetweenPoints(pointF2, (PointF)list.get(1));
        double d3 = AppLovinStarRatingView.getDistanceBetweenPoints(pointF2, pointF3);
        double d4 = Math.tan((double)0.9424778f);
        Double.isNaN((double)d3);
        float f2 = (float)(d3 / d4);
        List<PointF> list2 = this.getStarPointsOnACircle(pointF, AppLovinStarRatingView.getDistanceBetweenPoints(pointF, pointF3) - f2, 5.340708f);
        Path path = new Path();
        path.moveTo(pointF2.x, pointF2.y);
        for (int i2 = 0; i2 < 5; ++i2) {
            PointF pointF4 = (PointF)list.get(i2);
            PointF pointF5 = (PointF)list2.get(i2);
            path.lineTo(pointF4.x, pointF4.y);
            path.lineTo(pointF5.x, pointF5.y);
        }
        path.close();
        return path;
    }

    private List<PointF> getStarPointsOnACircle(PointF pointF, float f2, float f3) {
        float f4 = 6.2831855f / (float)5;
        ArrayList arrayList = new ArrayList(5);
        for (int i2 = 0; i2 < 5; ++i2) {
            double d2 = pointF.x;
            double d3 = f2;
            double d4 = f3;
            double d5 = Math.cos((double)d4);
            Double.isNaN((double)d3);
            double d6 = d5 * d3;
            Double.isNaN((double)d2);
            float f5 = (float)(d2 + d6);
            double d7 = pointF.y;
            double d8 = Math.sin((double)d4);
            Double.isNaN((double)d3);
            double d9 = d3 * d8;
            Double.isNaN((double)d7);
            arrayList.add((Object)new PointF(f5, (float)(d7 + d9)));
            f3 += f4;
        }
        return arrayList;
    }

    private double getTotalHorizontalSpacing() {
        return 2.0f * this.paddingDp + 4.0f * this.interStarsSpacingDp;
    }

    private double roundUpToNearestHalfInt(double d2) {
        return Math.ceil((double)(d2 * 2.0)) / 2.0;
    }

    private void setupPaints() {
        Paint paint = emptyStarPaint;
        paint.setColor(g.a((int)R.color.applovin_sdk_starColor, (Context)this.getContext()));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(0.5f);
        Paint paint2 = filledStarPaint;
        paint2.setColor(g.a((int)R.color.applovin_sdk_starColor, (Context)this.getContext()));
        paint2.setStyle(Paint.Style.FILL);
    }

    protected void onDraw(Canvas canvas) {
        float f2;
        if (this.starRating == null) {
            return;
        }
        int n2 = this.getWidth();
        int n3 = this.getHeight();
        double d2 = n2;
        double d3 = this.getTotalHorizontalSpacing();
        Double.isNaN((double)d2);
        this.sideLength = f2 = (float)Math.min((double)((d2 - d3) / 5.0), (double)((float)n3 - 2.0f * this.paddingDp));
        if (f2 <= 0.0f) {
            return;
        }
        Path path = this.getCombinedPathForAllStarsWithSide(f2);
        this.drawEmptyStars(canvas, path);
        this.drawFilledStars(canvas, path);
    }

    protected void onMeasure(int n2, int n3) {
        if (!true) {
            this.setMeasuredDimension(0, 0);
            return;
        }
        super.onMeasure(n2, n3);
    }
}

