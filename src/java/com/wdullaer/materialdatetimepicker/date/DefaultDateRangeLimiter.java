/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Parcel
 *  android.os.Parcelable
 *  android.os.Parcelable$Creator
 *  java.io.Serializable
 *  java.lang.IllegalArgumentException
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Calendar
 *  java.util.HashSet
 *  java.util.TimeZone
 *  java.util.TreeSet
 */
package com.wdullaer.materialdatetimepicker.date;

import android.os.Parcel;
import android.os.Parcelable;
import com.wdullaer.materialdatetimepicker.Utils;
import com.wdullaer.materialdatetimepicker.date.DatePickerController;
import com.wdullaer.materialdatetimepicker.date.DateRangeLimiter;
import java.io.Serializable;
import java.util.Calendar;
import java.util.HashSet;
import java.util.TimeZone;
import java.util.TreeSet;

class DefaultDateRangeLimiter
implements DateRangeLimiter {
    public static final Parcelable.Creator<DefaultDateRangeLimiter> CREATOR = new Parcelable.Creator<DefaultDateRangeLimiter>(){

        public DefaultDateRangeLimiter createFromParcel(Parcel parcel) {
            return new DefaultDateRangeLimiter(parcel);
        }

        public DefaultDateRangeLimiter[] newArray(int n2) {
            return new DefaultDateRangeLimiter[n2];
        }
    };
    private static final int DEFAULT_END_YEAR = 2100;
    private static final int DEFAULT_START_YEAR = 1900;
    private HashSet<Calendar> disabledDays = new HashSet();
    private transient DatePickerController mController;
    private Calendar mMaxDate;
    private int mMaxYear = 2100;
    private Calendar mMinDate;
    private int mMinYear = 1900;
    private TreeSet<Calendar> selectableDays = new TreeSet();

    DefaultDateRangeLimiter() {
    }

    public DefaultDateRangeLimiter(Parcel parcel) {
        this.mMinYear = parcel.readInt();
        this.mMaxYear = parcel.readInt();
        this.mMinDate = (Calendar)parcel.readSerializable();
        this.mMaxDate = (Calendar)parcel.readSerializable();
        this.selectableDays = (TreeSet)parcel.readSerializable();
        this.disabledDays = (HashSet)parcel.readSerializable();
    }

    private boolean isAfterMax(Calendar calendar) {
        Calendar calendar2 = this.mMaxDate;
        boolean bl = true;
        if (calendar2 == null || !calendar.after((Object)calendar2)) {
            if (calendar.get((int)bl) > this.mMaxYear) {
                return bl;
            }
            bl = false;
        }
        return bl;
    }

    private boolean isBeforeMin(Calendar calendar) {
        Calendar calendar2 = this.mMinDate;
        boolean bl = true;
        if (calendar2 == null || !calendar.before((Object)calendar2)) {
            if (calendar.get((int)bl) < this.mMinYear) {
                return bl;
            }
            bl = false;
        }
        return bl;
    }

    private boolean isDisabled(Calendar calendar) {
        return this.disabledDays.contains((Object)Utils.trimToMidnight(calendar)) || this.isBeforeMin(calendar) || this.isAfterMax(calendar);
        {
        }
    }

    private boolean isOutOfRange(Calendar calendar) {
        Utils.trimToMidnight(calendar);
        return this.isDisabled(calendar) || !this.isSelectable(calendar);
        {
        }
    }

    private boolean isSelectable(Calendar calendar) {
        return this.selectableDays.isEmpty() || this.selectableDays.contains((Object)Utils.trimToMidnight(calendar));
        {
        }
    }

    public int describeContents() {
        return 0;
    }

    Calendar[] getDisabledDays() {
        if (this.disabledDays.isEmpty()) {
            return null;
        }
        return (Calendar[])this.disabledDays.toArray((Object[])new Calendar[0]);
    }

    @Override
    public Calendar getEndDate() {
        if (!this.selectableDays.isEmpty()) {
            return (Calendar)((Calendar)this.selectableDays.last()).clone();
        }
        Calendar calendar = this.mMaxDate;
        if (calendar != null) {
            return (Calendar)calendar.clone();
        }
        DatePickerController datePickerController = this.mController;
        TimeZone timeZone = datePickerController == null ? TimeZone.getDefault() : datePickerController.getTimeZone();
        Calendar calendar2 = Calendar.getInstance((TimeZone)timeZone);
        calendar2.set(1, this.mMaxYear);
        calendar2.set(5, 31);
        calendar2.set(2, 11);
        return calendar2;
    }

    Calendar getMaxDate() {
        return this.mMaxDate;
    }

    @Override
    public int getMaxYear() {
        if (!this.selectableDays.isEmpty()) {
            return ((Calendar)this.selectableDays.last()).get(1);
        }
        Calendar calendar = this.mMaxDate;
        if (calendar != null && calendar.get(1) < this.mMaxYear) {
            return this.mMaxDate.get(1);
        }
        return this.mMaxYear;
    }

    Calendar getMinDate() {
        return this.mMinDate;
    }

    @Override
    public int getMinYear() {
        if (!this.selectableDays.isEmpty()) {
            return ((Calendar)this.selectableDays.first()).get(1);
        }
        Calendar calendar = this.mMinDate;
        if (calendar != null && calendar.get(1) > this.mMinYear) {
            return this.mMinDate.get(1);
        }
        return this.mMinYear;
    }

    Calendar[] getSelectableDays() {
        if (this.selectableDays.isEmpty()) {
            return null;
        }
        return (Calendar[])this.selectableDays.toArray((Object[])new Calendar[0]);
    }

    @Override
    public Calendar getStartDate() {
        if (!this.selectableDays.isEmpty()) {
            return (Calendar)((Calendar)this.selectableDays.first()).clone();
        }
        Calendar calendar = this.mMinDate;
        if (calendar != null) {
            return (Calendar)calendar.clone();
        }
        DatePickerController datePickerController = this.mController;
        TimeZone timeZone = datePickerController == null ? TimeZone.getDefault() : datePickerController.getTimeZone();
        Calendar calendar2 = Calendar.getInstance((TimeZone)timeZone);
        calendar2.set(1, this.mMinYear);
        calendar2.set(5, 1);
        calendar2.set(2, 0);
        return calendar2;
    }

    @Override
    public boolean isOutOfRange(int n2, int n3, int n4) {
        DatePickerController datePickerController = this.mController;
        TimeZone timeZone = datePickerController == null ? TimeZone.getDefault() : datePickerController.getTimeZone();
        Calendar calendar = Calendar.getInstance((TimeZone)timeZone);
        calendar.set(1, n2);
        calendar.set(2, n3);
        calendar.set(5, n4);
        return this.isOutOfRange(calendar);
    }

    void setController(DatePickerController datePickerController) {
        this.mController = datePickerController;
    }

    void setDisabledDays(Calendar[] arrcalendar) {
        for (Calendar calendar : arrcalendar) {
            this.disabledDays.add((Object)Utils.trimToMidnight((Calendar)calendar.clone()));
        }
    }

    void setMaxDate(Calendar calendar) {
        this.mMaxDate = Utils.trimToMidnight((Calendar)calendar.clone());
    }

    void setMinDate(Calendar calendar) {
        this.mMinDate = Utils.trimToMidnight((Calendar)calendar.clone());
    }

    void setSelectableDays(Calendar[] arrcalendar) {
        for (Calendar calendar : arrcalendar) {
            this.selectableDays.add((Object)Utils.trimToMidnight((Calendar)calendar.clone()));
        }
    }

    @Override
    public Calendar setToNearestDate(Calendar calendar) {
        DatePickerController datePickerController;
        if (!this.selectableDays.isEmpty()) {
            Calendar calendar2;
            Calendar calendar3 = (Calendar)this.selectableDays.ceiling((Object)calendar);
            Calendar calendar4 = (Calendar)this.selectableDays.lower((Object)calendar);
            if (calendar3 == null && calendar4 != null) {
                calendar2 = calendar4;
            } else {
                calendar2 = null;
                if (calendar4 == null) {
                    calendar2 = null;
                    if (calendar3 != null) {
                        calendar2 = calendar3;
                    }
                }
            }
            if (calendar2 == null && calendar3 != null) {
                long l2 = Math.abs((long)(calendar3.getTimeInMillis() - calendar.getTimeInMillis()));
                if (Math.abs((long)(calendar.getTimeInMillis() - calendar4.getTimeInMillis())) < l2) {
                    return (Calendar)calendar4.clone();
                }
                return (Calendar)calendar3.clone();
            }
            if (calendar2 != null) {
                calendar = calendar2;
            }
            DatePickerController datePickerController2 = this.mController;
            TimeZone timeZone = datePickerController2 == null ? TimeZone.getDefault() : datePickerController2.getTimeZone();
            calendar.setTimeZone(timeZone);
            return (Calendar)calendar.clone();
        }
        if (!this.disabledDays.isEmpty()) {
            Calendar calendar5 = this.isBeforeMin(calendar) ? this.getStartDate() : (Calendar)calendar.clone();
            Calendar calendar6 = this.isAfterMax(calendar) ? this.getEndDate() : (Calendar)calendar.clone();
            while (this.isDisabled(calendar5) && this.isDisabled(calendar6)) {
                calendar5.add(5, 1);
                calendar6.add(5, -1);
            }
            if (!this.isDisabled(calendar6)) {
                return calendar6;
            }
            if (!this.isDisabled(calendar5)) {
                return calendar5;
            }
        }
        TimeZone timeZone = (datePickerController = this.mController) == null ? TimeZone.getDefault() : datePickerController.getTimeZone();
        if (this.isBeforeMin(calendar)) {
            Calendar calendar7 = this.mMinDate;
            if (calendar7 != null) {
                return (Calendar)calendar7.clone();
            }
            Calendar calendar8 = Calendar.getInstance((TimeZone)timeZone);
            calendar8.set(1, this.mMinYear);
            calendar8.set(2, 0);
            calendar8.set(5, 1);
            return Utils.trimToMidnight(calendar8);
        }
        if (this.isAfterMax(calendar)) {
            Calendar calendar9 = this.mMaxDate;
            if (calendar9 != null) {
                return (Calendar)calendar9.clone();
            }
            Calendar calendar10 = Calendar.getInstance((TimeZone)timeZone);
            calendar10.set(1, this.mMaxYear);
            calendar10.set(2, 11);
            calendar10.set(5, 31);
            calendar = Utils.trimToMidnight(calendar10);
        }
        return calendar;
    }

    void setYearRange(int n2, int n3) {
        if (n3 >= n2) {
            this.mMinYear = n2;
            this.mMaxYear = n3;
            return;
        }
        throw new IllegalArgumentException("Year end must be larger than or equal to year start");
    }

    public void writeToParcel(Parcel parcel, int n2) {
        parcel.writeInt(this.mMinYear);
        parcel.writeInt(this.mMaxYear);
        parcel.writeSerializable((Serializable)this.mMinDate);
        parcel.writeSerializable((Serializable)this.mMaxDate);
        parcel.writeSerializable(this.selectableDays);
        parcel.writeSerializable(this.disabledDays);
    }

}

