/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.util.Calendar
 */
package com.wdullaer.materialdatetimepicker.date;

import com.wdullaer.materialdatetimepicker.date.DateRangeLimiter;
import java.util.Calendar;

public final class DateRangeLimiter$-CC {
    public static int $default$getMaxYear(DateRangeLimiter dateRangeLimiter) {
        return dateRangeLimiter.getEndDate().get(1);
    }

    public static int $default$getMinYear(DateRangeLimiter dateRangeLimiter) {
        return dateRangeLimiter.getStartDate().get(1);
    }
}

