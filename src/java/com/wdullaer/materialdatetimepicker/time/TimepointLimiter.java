/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Parcelable
 *  java.lang.Object
 */
package com.wdullaer.materialdatetimepicker.time;

import android.os.Parcelable;
import com.wdullaer.materialdatetimepicker.time.Timepoint;

public interface TimepointLimiter
extends Parcelable {
    public boolean isAmDisabled();

    public boolean isOutOfRange(Timepoint var1, int var2, Timepoint.TYPE var3);

    public boolean isPmDisabled();

    public Timepoint roundToNearest(Timepoint var1, Timepoint.TYPE var2, Timepoint.TYPE var3);
}

