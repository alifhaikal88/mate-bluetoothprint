/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.content.res.ColorStateList
 *  android.content.res.Resources
 *  android.graphics.Canvas
 *  android.graphics.Paint
 *  android.graphics.Paint$Align
 *  android.graphics.Paint$Style
 *  android.util.AttributeSet
 *  androidx.appcompat.widget.AppCompatTextView
 *  androidx.core.content.ContextCompat
 *  java.lang.CharSequence
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.String
 */
package com.wdullaer.materialdatetimepicker.date;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.content.ContextCompat;
import com.wdullaer.materialdatetimepicker.R;

public class TextViewWithCircularIndicator
extends AppCompatTextView {
    private static final int SELECTED_CIRCLE_ALPHA = 255;
    private int mCircleColor;
    Paint mCirclePaint = new Paint();
    private boolean mDrawCircle;
    private final String mItemIsSelectedText;

    public TextViewWithCircularIndicator(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mCircleColor = ContextCompat.getColor((Context)context, (int)R.color.mdtp_accent_color);
        this.mItemIsSelectedText = context.getResources().getString(R.string.mdtp_item_is_selected);
        this.init();
    }

    private ColorStateList createTextColor(int n2, boolean bl) {
        int n3;
        int[][] arrarrn = new int[][]{{16842919}, {16842913}, new int[0]};
        int[] arrn = new int[3];
        arrn[0] = n2;
        arrn[1] = n3 = -1;
        if (!bl) {
            n3 = -16777216;
        }
        arrn[2] = n3;
        return new ColorStateList((int[][])arrarrn, arrn);
    }

    private void init() {
        this.mCirclePaint.setFakeBoldText(true);
        this.mCirclePaint.setAntiAlias(true);
        this.mCirclePaint.setColor(this.mCircleColor);
        this.mCirclePaint.setTextAlign(Paint.Align.CENTER);
        this.mCirclePaint.setStyle(Paint.Style.FILL);
        this.mCirclePaint.setAlpha(255);
    }

    public void drawIndicator(boolean bl) {
        this.mDrawCircle = bl;
    }

    public CharSequence getContentDescription() {
        CharSequence charSequence = this.getText();
        if (this.mDrawCircle) {
            charSequence = String.format((String)this.mItemIsSelectedText, (Object[])new Object[]{charSequence});
        }
        return charSequence;
    }

    public void onDraw(Canvas canvas) {
        if (this.mDrawCircle) {
            int n2 = this.getWidth();
            int n3 = this.getHeight();
            int n4 = Math.min((int)n2, (int)n3) / 2;
            canvas.drawCircle((float)(n2 / 2), (float)(n3 / 2), (float)n4, this.mCirclePaint);
        }
        this.setSelected(this.mDrawCircle);
        super.onDraw(canvas);
    }

    public void setAccentColor(int n2, boolean bl) {
        this.mCircleColor = n2;
        this.mCirclePaint.setColor(n2);
        this.setTextColor(this.createTextColor(n2, bl));
    }
}

