/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.util.AttributeSet
 *  android.util.Log
 *  android.view.View
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.view.accessibility.AccessibilityEvent
 *  androidx.recyclerview.widget.LinearLayoutManager
 *  androidx.recyclerview.widget.RecyclerView
 *  androidx.recyclerview.widget.RecyclerView$Adapter
 *  androidx.recyclerview.widget.RecyclerView$LayoutManager
 *  androidx.recyclerview.widget.RecyclerView$LayoutParams
 *  com.wdullaer.materialdatetimepicker.date.DatePickerDialog
 *  com.wdullaer.materialdatetimepicker.date.DatePickerDialog$OnDateChangedListener
 *  com.wdullaer.materialdatetimepicker.date.DatePickerDialog$ScrollOrientation
 *  com.wdullaer.materialdatetimepicker.date.DayPickerView$
 *  com.wdullaer.materialdatetimepicker.date.DayPickerView$$ExternalSyntheticLambda0
 *  com.wdullaer.materialdatetimepicker.date.DayPickerView$$ExternalSyntheticLambda1
 *  com.wdullaer.materialdatetimepicker.date.MonthAdapter
 *  com.wdullaer.materialdatetimepicker.date.MonthAdapter$CalendarDay
 *  com.wdullaer.materialdatetimepicker.date.MonthView
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.text.SimpleDateFormat
 *  java.util.Calendar
 *  java.util.Date
 *  java.util.Locale
 *  java.util.TimeZone
 */
package com.wdullaer.materialdatetimepicker.date;

import android.content.Context;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.wdullaer.materialdatetimepicker.GravitySnapHelper;
import com.wdullaer.materialdatetimepicker.Utils;
import com.wdullaer.materialdatetimepicker.date.DatePickerController;
import com.wdullaer.materialdatetimepicker.date.DatePickerDialog;
import com.wdullaer.materialdatetimepicker.date.DayPickerView$;
import com.wdullaer.materialdatetimepicker.date.MonthAdapter;
import com.wdullaer.materialdatetimepicker.date.MonthView;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public abstract class DayPickerView
extends RecyclerView
implements DatePickerDialog.OnDateChangedListener {
    private static final String TAG = "MonthFragment";
    protected MonthAdapter mAdapter;
    protected Context mContext;
    private DatePickerController mController;
    protected int mCurrentMonthDisplayed;
    protected int mPreviousScrollState = 0;
    protected MonthAdapter.CalendarDay mSelectedDay;
    protected MonthAdapter.CalendarDay mTempDay;
    private OnPageListener pageListener;

    public DayPickerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        DatePickerDialog.ScrollOrientation scrollOrientation = Build.VERSION.SDK_INT < 23 ? DatePickerDialog.ScrollOrientation.VERTICAL : DatePickerDialog.ScrollOrientation.HORIZONTAL;
        this.init(context, scrollOrientation);
    }

    public DayPickerView(Context context, DatePickerController datePickerController) {
        super(context);
        this.init(context, datePickerController.getScrollOrientation());
        this.setController(datePickerController);
    }

    private MonthAdapter.CalendarDay findAccessibilityFocus() {
        int n = this.getChildCount();
        for (int i = 0; i < n; ++i) {
            MonthAdapter.CalendarDay calendarDay;
            MonthView monthView;
            View view = this.getChildAt(i);
            if (!(view instanceof MonthView) || (calendarDay = (monthView = (MonthView)view).getAccessibilityFocus()) == null) continue;
            if (Build.VERSION.SDK_INT == 17) {
                monthView.clearAccessibilityFocus();
            }
            return calendarDay;
        }
        return null;
    }

    private static String getMonthAndYearString(int n, int n2, Locale locale) {
        Calendar calendar = Calendar.getInstance();
        calendar.set(2, n);
        calendar.set(1, n2);
        return new SimpleDateFormat("MMMM yyyy", locale).format(calendar.getTime());
    }

    private boolean restoreAccessibilityFocus(MonthAdapter.CalendarDay calendarDay) {
        if (calendarDay == null) {
            return false;
        }
        int n = this.getChildCount();
        for (int i = 0; i < n; ++i) {
            View view = this.getChildAt(i);
            if (!(view instanceof MonthView) || !((MonthView)view).restoreAccessibilityFocus(calendarDay)) continue;
            return true;
        }
        return false;
    }

    void accessibilityAnnouncePageChanged() {
        MonthView monthView = this.getMostVisibleMonth();
        if (monthView != null) {
            Utils.tryAccessibilityAnnounce((View)this, DayPickerView.getMonthAndYearString(monthView.mMonth, monthView.mYear, this.mController.getLocale()));
            return;
        }
        Log.w((String)"DayPickerView", (String)"Tried to announce before layout was initialized");
    }

    public abstract MonthAdapter createMonthAdapter(DatePickerController var1);

    public int getCount() {
        return this.mAdapter.getItemCount();
    }

    public MonthView getMostVisibleMonth() {
        boolean bl = this.mController.getScrollOrientation() == DatePickerDialog.ScrollOrientation.VERTICAL;
        int n = bl ? this.getHeight() : this.getWidth();
        MonthView monthView = null;
        int n2 = 0;
        int n3 = 0;
        int n4 = 0;
        while (n2 < n) {
            View view = this.getChildAt(n3);
            if (view == null) {
                return monthView;
            }
            int n5 = bl ? view.getBottom() : view.getRight();
            int n6 = bl ? view.getTop() : view.getLeft();
            int n7 = Math.min((int)n5, (int)n) - Math.max((int)0, (int)n6);
            if (n7 > n4) {
                monthView = (MonthView)view;
                n4 = n7;
            }
            ++n3;
            n2 = n5;
        }
        return monthView;
    }

    public int getMostVisiblePosition() {
        return this.getChildAdapterPosition((View)this.getMostVisibleMonth());
    }

    public OnPageListener getOnPageListener() {
        return this.pageListener;
    }

    public boolean goTo(MonthAdapter.CalendarDay calendarDay, boolean bl, boolean bl2, boolean bl3) {
        if (bl2) {
            this.mSelectedDay.set(calendarDay);
        }
        this.mTempDay.set(calendarDay);
        int n = this.mController.getStartDate().get(2);
        int n2 = 12 * (calendarDay.year - this.mController.getMinYear()) + calendarDay.month - n;
        int n3 = 0;
        do {
            int n4;
            block14 : {
                View view;
                block13 : {
                    n4 = n3 + 1;
                    view = this.getChildAt(n3);
                    if (view == null) break block13;
                    int n5 = view.getTop();
                    if (Log.isLoggable((String)"MonthFragment", (int)3)) {
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("child at ");
                        stringBuilder.append(n4 - 1);
                        stringBuilder.append(" has top ");
                        stringBuilder.append(n5);
                        Log.d((String)"MonthFragment", (String)stringBuilder.toString());
                    }
                    if (n5 < 0) break block14;
                }
                int n6 = view != null ? this.getChildAdapterPosition(view) : 0;
                if (bl2) {
                    this.mAdapter.setSelectedDay(this.mSelectedDay);
                }
                if (Log.isLoggable((String)"MonthFragment", (int)3)) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("GoTo position ");
                    stringBuilder.append(n2);
                    Log.d((String)"MonthFragment", (String)stringBuilder.toString());
                }
                if (n2 == n6 && !bl3) {
                    if (bl2) {
                        this.setMonthDisplayed(this.mSelectedDay);
                        return false;
                    }
                } else {
                    this.setMonthDisplayed(this.mTempDay);
                    this.mPreviousScrollState = 1;
                    if (bl) {
                        this.smoothScrollToPosition(n2);
                        OnPageListener onPageListener = this.pageListener;
                        if (onPageListener != null) {
                            onPageListener.onPageChanged(n2);
                        }
                        return true;
                    }
                    this.postSetSelection(n2);
                }
                return false;
            }
            n3 = n4;
        } while (true);
    }

    public void init(Context context, DatePickerDialog.ScrollOrientation scrollOrientation) {
        int n = scrollOrientation == DatePickerDialog.ScrollOrientation.VERTICAL ? 1 : 0;
        this.setLayoutManager((RecyclerView.LayoutManager)new LinearLayoutManager(context, n, false));
        this.setLayoutParams((ViewGroup.LayoutParams)new RecyclerView.LayoutParams(-1, -1));
        this.setVerticalScrollBarEnabled(false);
        this.setHorizontalScrollBarEnabled(false);
        this.setClipChildren(false);
        this.mContext = context;
        this.setUpRecyclerView(scrollOrientation);
    }

    public /* synthetic */ void lambda$postSetSelection$1$com-wdullaer-materialdatetimepicker-date-DayPickerView(int n) {
        ((LinearLayoutManager)this.getLayoutManager()).scrollToPositionWithOffset(n, 0);
        this.restoreAccessibilityFocus(this.mSelectedDay);
        OnPageListener onPageListener = this.pageListener;
        if (onPageListener != null) {
            onPageListener.onPageChanged(n);
        }
    }

    public /* synthetic */ void lambda$setUpRecyclerView$0$com-wdullaer-materialdatetimepicker-date-DayPickerView(int n) {
        OnPageListener onPageListener = this.pageListener;
        if (onPageListener != null) {
            onPageListener.onPageChanged(n);
        }
    }

    public void onChange() {
        this.refreshAdapter();
    }

    public void onDateChanged() {
        this.goTo(this.mController.getSelectedDay(), false, true, true);
    }

    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setItemCount(-1);
    }

    protected void onLayout(boolean bl, int n, int n2, int n3, int n4) {
        super.onLayout(bl, n, n2, n3, n4);
        this.restoreAccessibilityFocus(this.findAccessibilityFocus());
    }

    public void postSetSelection(int n) {
        this.clearFocus();
        this.post((Runnable)new $ExternalSyntheticLambda1(this, n));
    }

    protected void refreshAdapter() {
        MonthAdapter monthAdapter = this.mAdapter;
        if (monthAdapter == null) {
            this.mAdapter = this.createMonthAdapter(this.mController);
        } else {
            monthAdapter.setSelectedDay(this.mSelectedDay);
            OnPageListener onPageListener = this.pageListener;
            if (onPageListener != null) {
                onPageListener.onPageChanged(this.getMostVisiblePosition());
            }
        }
        this.setAdapter((RecyclerView.Adapter)this.mAdapter);
    }

    protected void setController(DatePickerController datePickerController) {
        this.mController = datePickerController;
        datePickerController.registerOnDateChangedListener(this);
        this.mSelectedDay = new MonthAdapter.CalendarDay(this.mController.getTimeZone());
        this.mTempDay = new MonthAdapter.CalendarDay(this.mController.getTimeZone());
        this.refreshAdapter();
    }

    protected void setMonthDisplayed(MonthAdapter.CalendarDay calendarDay) {
        this.mCurrentMonthDisplayed = calendarDay.month;
    }

    public void setOnPageListener(OnPageListener onPageListener) {
        this.pageListener = onPageListener;
    }

    protected void setUpRecyclerView(DatePickerDialog.ScrollOrientation scrollOrientation) {
        this.setVerticalScrollBarEnabled(false);
        this.setFadingEdgeLength(0);
        int n = scrollOrientation == DatePickerDialog.ScrollOrientation.VERTICAL ? 48 : 8388611;
        new GravitySnapHelper(n, (GravitySnapHelper.SnapListener)new $ExternalSyntheticLambda0(this)).attachToRecyclerView(this);
    }

    public static interface OnPageListener {
        public void onPageChanged(int var1);
    }

}

