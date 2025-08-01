/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.view.View
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.widget.AbsListView
 *  android.widget.AbsListView$LayoutParams
 *  androidx.recyclerview.widget.RecyclerView
 *  androidx.recyclerview.widget.RecyclerView$Adapter
 *  androidx.recyclerview.widget.RecyclerView$ViewHolder
 *  java.lang.Object
 *  java.lang.System
 *  java.util.Calendar
 *  java.util.TimeZone
 */
package com.wdullaer.materialdatetimepicker.date;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import androidx.recyclerview.widget.RecyclerView;
import com.wdullaer.materialdatetimepicker.date.DatePickerController;
import com.wdullaer.materialdatetimepicker.date.MonthView;
import java.util.Calendar;
import java.util.TimeZone;

public abstract class MonthAdapter
extends RecyclerView.Adapter<MonthViewHolder>
implements MonthView.OnDayClickListener {
    protected static final int MONTHS_IN_YEAR = 12;
    protected final DatePickerController mController;
    private CalendarDay mSelectedDay;

    public MonthAdapter(DatePickerController datePickerController) {
        this.mController = datePickerController;
        this.init();
        this.setSelectedDay(this.mController.getSelectedDay());
        this.setHasStableIds(true);
    }

    public abstract MonthView createMonthView(Context var1);

    public int getItemCount() {
        Calendar calendar = this.mController.getEndDate();
        Calendar calendar2 = this.mController.getStartDate();
        return 1 + (12 * calendar.get(1) + calendar.get(2) - (12 * calendar2.get(1) + calendar2.get(2)));
    }

    public long getItemId(int n) {
        return n;
    }

    public CalendarDay getSelectedDay() {
        return this.mSelectedDay;
    }

    protected void init() {
        this.mSelectedDay = new Object(System.currentTimeMillis(), this.mController.getTimeZone()){
            private Calendar calendar;
            int day;
            TimeZone mTimeZone;
            int month;
            int year;
            {
                this.setDay(n, n2, n3);
            }
            {
                this.mTimeZone = timeZone;
                this.setDay(n, n2, n3);
            }
            {
                this.mTimeZone = timeZone;
                this.setTime(l);
            }
            {
                this.mTimeZone = timeZone;
                this.year = calendar.get(1);
                this.month = calendar.get(2);
                this.day = calendar.get(5);
            }
            {
                this.mTimeZone = timeZone;
                this.setTime(System.currentTimeMillis());
            }

            private void setTime(long l) {
                if (this.calendar == null) {
                    this.calendar = Calendar.getInstance((TimeZone)this.mTimeZone);
                }
                this.calendar.setTimeInMillis(l);
                this.month = this.calendar.get(2);
                this.year = this.calendar.get(1);
                this.day = this.calendar.get(5);
            }

            public int getDay() {
                return this.day;
            }

            public int getMonth() {
                return this.month;
            }

            public int getYear() {
                return this.year;
            }

            public void set(CalendarDay calendarDay) {
                this.year = calendarDay.year;
                this.month = calendarDay.month;
                this.day = calendarDay.day;
            }

            public void setDay(int n, int n2, int n3) {
                this.year = n;
                this.month = n2;
                this.day = n3;
            }
        };
    }

    public void onBindViewHolder(MonthViewHolder monthViewHolder, int n) {
        monthViewHolder.bind(n, this.mController, this.mSelectedDay);
    }

    public MonthViewHolder onCreateViewHolder(ViewGroup viewGroup, int n) {
        MonthView monthView = this.createMonthView(viewGroup.getContext());
        monthView.setLayoutParams((ViewGroup.LayoutParams)new AbsListView.LayoutParams(-1, -1));
        monthView.setClickable(true);
        monthView.setOnDayClickListener(this);
        return new MonthViewHolder(monthView);
    }

    @Override
    public void onDayClick(MonthView monthView, CalendarDay calendarDay) {
        if (calendarDay != null) {
            this.onDayTapped(calendarDay);
        }
    }

    protected void onDayTapped(CalendarDay calendarDay) {
        this.mController.tryVibrate();
        this.mController.onDayOfMonthSelected(calendarDay.year, calendarDay.month, calendarDay.day);
        this.setSelectedDay(calendarDay);
    }

    public void setSelectedDay(CalendarDay calendarDay) {
        this.mSelectedDay = calendarDay;
        this.notifyDataSetChanged();
    }

    static class MonthViewHolder
    extends RecyclerView.ViewHolder {
        public MonthViewHolder(MonthView monthView) {
            super((View)monthView);
        }

        private boolean isSelectedDayInMonth(CalendarDay calendarDay, int n, int n2) {
            return calendarDay.year == n && calendarDay.month == n2;
        }

        void bind(int n, DatePickerController datePickerController, CalendarDay calendarDay) {
            int n2 = (n + datePickerController.getStartDate().get(2)) % 12;
            int n3 = (n + datePickerController.getStartDate().get(2)) / 12 + datePickerController.getMinYear();
            int n4 = this.isSelectedDayInMonth(calendarDay, n3, n2) ? calendarDay.day : -1;
            ((MonthView)this.itemView).setMonthParams(n4, n3, n2, datePickerController.getFirstDayOfWeek());
            this.itemView.invalidate();
        }
    }

}

