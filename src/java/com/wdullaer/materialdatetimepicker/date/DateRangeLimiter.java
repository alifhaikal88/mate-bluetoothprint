/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Parcelable
 *  java.lang.Object
 *  java.util.Calendar
 */
package com.wdullaer.materialdatetimepicker.date;

import android.os.Parcelable;
import java.util.Calendar;

public interface DateRangeLimiter
extends Parcelable {
    public Calendar getEndDate();

    public int getMaxYear();

    public int getMinYear();

    public Calendar getStartDate();

    public boolean isOutOfRange(int var1, int var2, int var3);

    public Calendar setToNearestDate(Calendar var1);
}

