/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.wdullaer.materialdatetimepicker.time.TimePickerDialog
 *  java.lang.Object
 */
package com.wdullaer.materialdatetimepicker.time;

import com.wdullaer.materialdatetimepicker.time.TimePickerDialog;
import com.wdullaer.materialdatetimepicker.time.Timepoint;

interface TimePickerController {
    public int getAccentColor();

    public TimePickerDialog.Version getVersion();

    public boolean is24HourMode();

    public boolean isAmDisabled();

    public boolean isOutOfRange(Timepoint var1, int var2);

    public boolean isPmDisabled();

    public boolean isThemeDark();

    public Timepoint roundToNearest(Timepoint var1, Timepoint.TYPE var2);

    public void tryVibrate();
}

