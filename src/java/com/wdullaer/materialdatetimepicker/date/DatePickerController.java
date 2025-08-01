/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.wdullaer.materialdatetimepicker.date.DatePickerDialog
 *  com.wdullaer.materialdatetimepicker.date.DatePickerDialog$OnDateChangedListener
 *  com.wdullaer.materialdatetimepicker.date.DatePickerDialog$ScrollOrientation
 *  com.wdullaer.materialdatetimepicker.date.DatePickerDialog$Version
 *  com.wdullaer.materialdatetimepicker.date.MonthAdapter
 *  com.wdullaer.materialdatetimepicker.date.MonthAdapter$CalendarDay
 *  java.lang.Object
 *  java.util.Calendar
 *  java.util.Locale
 *  java.util.TimeZone
 */
package com.wdullaer.materialdatetimepicker.date;

import com.wdullaer.materialdatetimepicker.date.DatePickerDialog;
import com.wdullaer.materialdatetimepicker.date.MonthAdapter;
import java.util.Calendar;
import java.util.Locale;
import java.util.TimeZone;

public interface DatePickerController {
    public int getAccentColor();

    public Calendar getEndDate();

    public int getFirstDayOfWeek();

    public Locale getLocale();

    public int getMaxYear();

    public int getMinYear();

    public DatePickerDialog.ScrollOrientation getScrollOrientation();

    public MonthAdapter.CalendarDay getSelectedDay();

    public Calendar getStartDate();

    public TimeZone getTimeZone();

    public DatePickerDialog.Version getVersion();

    public boolean isHighlighted(int var1, int var2, int var3);

    public boolean isOutOfRange(int var1, int var2, int var3);

    public boolean isThemeDark();

    public void onDayOfMonthSelected(int var1, int var2, int var3);

    public void onYearSelected(int var1);

    public void registerOnDateChangedListener(DatePickerDialog.OnDateChangedListener var1);

    public void tryVibrate();

    public void unregisterOnDateChangedListener(DatePickerDialog.OnDateChangedListener var1);
}

