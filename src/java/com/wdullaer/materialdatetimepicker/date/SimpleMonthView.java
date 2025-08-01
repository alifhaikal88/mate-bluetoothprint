/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.graphics.Canvas
 *  android.graphics.Paint
 *  android.graphics.Typeface
 *  android.util.AttributeSet
 *  com.wdullaer.materialdatetimepicker.date.MonthView
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Locale
 */
package com.wdullaer.materialdatetimepicker.date;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.util.AttributeSet;
import com.wdullaer.materialdatetimepicker.date.DatePickerController;
import com.wdullaer.materialdatetimepicker.date.MonthView;
import java.util.Locale;

public class SimpleMonthView
extends MonthView {
    public SimpleMonthView(Context context, AttributeSet attributeSet, DatePickerController datePickerController) {
        super(context, attributeSet, datePickerController);
    }

    public void drawMonthDay(Canvas canvas, int n2, int n3, int n4, int n5, int n6, int n7, int n8, int n9, int n10) {
        if (this.mSelectedDay == n4) {
            canvas.drawCircle((float)n5, (float)(n6 - MINI_DAY_NUMBER_TEXT_SIZE / 3), (float)DAY_SELECTED_CIRCLE_SIZE, this.mSelectedCirclePaint);
        }
        if (this.isHighlighted(n2, n3, n4) && this.mSelectedDay != n4) {
            canvas.drawCircle((float)n5, (float)(n6 + MINI_DAY_NUMBER_TEXT_SIZE - DAY_HIGHLIGHT_CIRCLE_MARGIN), (float)DAY_HIGHLIGHT_CIRCLE_SIZE, this.mSelectedCirclePaint);
            this.mMonthNumPaint.setTypeface(Typeface.create((Typeface)Typeface.DEFAULT, (int)1));
        } else {
            this.mMonthNumPaint.setTypeface(Typeface.create((Typeface)Typeface.DEFAULT, (int)0));
        }
        if (this.mController.isOutOfRange(n2, n3, n4)) {
            this.mMonthNumPaint.setColor(this.mDisabledDayTextColor);
        } else if (this.mSelectedDay == n4) {
            this.mMonthNumPaint.setTypeface(Typeface.create((Typeface)Typeface.DEFAULT, (int)1));
            this.mMonthNumPaint.setColor(this.mSelectedDayTextColor);
        } else if (this.mHasToday && this.mToday == n4) {
            this.mMonthNumPaint.setColor(this.mTodayNumberColor);
        } else {
            Paint paint = this.mMonthNumPaint;
            int n11 = this.isHighlighted(n2, n3, n4) ? this.mHighlightedDayTextColor : this.mDayTextColor;
            paint.setColor(n11);
        }
        Locale locale = this.mController.getLocale();
        Object[] arrobject = new Object[]{n4};
        canvas.drawText(String.format((Locale)locale, (String)"%d", (Object[])arrobject), (float)n5, (float)n6, this.mMonthNumPaint);
    }
}

