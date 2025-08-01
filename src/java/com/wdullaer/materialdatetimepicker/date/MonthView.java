/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.content.res.Resources
 *  android.graphics.Canvas
 *  android.graphics.Paint
 *  android.graphics.Paint$Align
 *  android.graphics.Paint$Style
 *  android.graphics.Typeface
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.text.format.DateFormat
 *  android.util.AttributeSet
 *  android.view.MotionEvent
 *  android.view.View
 *  android.view.View$AccessibilityDelegate
 *  android.view.View$MeasureSpec
 *  androidx.core.content.ContextCompat
 *  androidx.core.view.AccessibilityDelegateCompat
 *  androidx.core.view.ViewCompat
 *  com.wdullaer.materialdatetimepicker.date.DatePickerDialog
 *  com.wdullaer.materialdatetimepicker.date.MonthAdapter
 *  com.wdullaer.materialdatetimepicker.date.MonthView$MonthViewTouchHelper
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.security.InvalidParameterException
 *  java.text.SimpleDateFormat
 *  java.util.Calendar
 *  java.util.Date
 *  java.util.Locale
 *  java.util.TimeZone
 */
package com.wdullaer.materialdatetimepicker.date;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.os.Build;
import android.text.format.DateFormat;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.content.ContextCompat;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import com.wdullaer.materialdatetimepicker.R;
import com.wdullaer.materialdatetimepicker.date.DatePickerController;
import com.wdullaer.materialdatetimepicker.date.DatePickerDialog;
import com.wdullaer.materialdatetimepicker.date.MonthAdapter;
import com.wdullaer.materialdatetimepicker.date.MonthView;
import java.security.InvalidParameterException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;

/*
 * Exception performing whole class analysis.
 */
public abstract class MonthView
extends View {
    protected static int DAY_HIGHLIGHT_CIRCLE_MARGIN = 0;
    protected static int DAY_HIGHLIGHT_CIRCLE_SIZE = 0;
    protected static int DAY_SELECTED_CIRCLE_SIZE = 0;
    protected static int DAY_SEPARATOR_WIDTH = 1;
    protected static int DEFAULT_HEIGHT = 32;
    protected static final int DEFAULT_NUM_DAYS = 7;
    protected static final int DEFAULT_NUM_ROWS = 6;
    protected static final int DEFAULT_SELECTED_DAY = -1;
    protected static final int DEFAULT_WEEK_START = 1;
    protected static final int MAX_NUM_ROWS = 6;
    protected static int MINI_DAY_NUMBER_TEXT_SIZE = 0;
    protected static int MONTH_DAY_LABEL_TEXT_SIZE = 0;
    protected static int MONTH_HEADER_SIZE = 0;
    protected static int MONTH_HEADER_SIZE_V2 = 0;
    protected static int MONTH_LABEL_TEXT_SIZE = 0;
    private static final int SELECTED_CIRCLE_ALPHA = 255;
    private final Calendar mCalendar;
    protected DatePickerController mController;
    protected final Calendar mDayLabelCalendar;
    private int mDayOfWeekStart;
    private String mDayOfWeekTypeface;
    protected int mDayTextColor;
    protected int mDisabledDayTextColor;
    protected int mEdgePadding;
    protected boolean mHasToday;
    protected int mHighlightedDayTextColor;
    private boolean mLockAccessibilityDelegate;
    protected int mMonth;
    protected Paint mMonthDayLabelPaint;
    protected int mMonthDayTextColor;
    protected Paint mMonthNumPaint;
    protected int mMonthTitleColor;
    protected Paint mMonthTitlePaint;
    private String mMonthTitleTypeface;
    protected int mNumCells;
    protected int mNumDays;
    protected int mNumRows;
    protected OnDayClickListener mOnDayClickListener;
    protected int mRowHeight;
    protected Paint mSelectedCirclePaint;
    protected int mSelectedDay;
    protected int mSelectedDayTextColor;
    private final StringBuilder mStringBuilder;
    protected int mToday;
    protected int mTodayNumberColor;
    private final MonthViewTouchHelper mTouchHelper;
    protected int mWeekStart;
    protected int mWidth;
    protected int mYear;
    private SimpleDateFormat weekDayLabelFormatter;

    public MonthView(Context context) {
        this(context, null, null);
    }

    public MonthView(Context context, AttributeSet attributeSet, DatePickerController datePickerController) {
        super(context, attributeSet);
        this.mEdgePadding = 0;
        this.mRowHeight = DEFAULT_HEIGHT;
        this.mHasToday = false;
        this.mSelectedDay = -1;
        this.mToday = -1;
        this.mWeekStart = 1;
        this.mNumCells = this.mNumDays = 7;
        this.mNumRows = 6;
        this.mDayOfWeekStart = 0;
        this.mController = datePickerController;
        Resources resources = context.getResources();
        this.mDayLabelCalendar = Calendar.getInstance((TimeZone)this.mController.getTimeZone(), (Locale)this.mController.getLocale());
        this.mCalendar = Calendar.getInstance((TimeZone)this.mController.getTimeZone(), (Locale)this.mController.getLocale());
        this.mDayOfWeekTypeface = resources.getString(R.string.mdtp_day_of_week_label_typeface);
        this.mMonthTitleTypeface = resources.getString(R.string.mdtp_sans_serif);
        DatePickerController datePickerController2 = this.mController;
        boolean bl = datePickerController2 != null && datePickerController2.isThemeDark();
        if (bl) {
            this.mDayTextColor = ContextCompat.getColor((Context)context, (int)R.color.mdtp_date_picker_text_normal_dark_theme);
            this.mMonthDayTextColor = ContextCompat.getColor((Context)context, (int)R.color.mdtp_date_picker_month_day_dark_theme);
            this.mDisabledDayTextColor = ContextCompat.getColor((Context)context, (int)R.color.mdtp_date_picker_text_disabled_dark_theme);
            this.mHighlightedDayTextColor = ContextCompat.getColor((Context)context, (int)R.color.mdtp_date_picker_text_highlighted_dark_theme);
        } else {
            this.mDayTextColor = ContextCompat.getColor((Context)context, (int)R.color.mdtp_date_picker_text_normal);
            this.mMonthDayTextColor = ContextCompat.getColor((Context)context, (int)R.color.mdtp_date_picker_month_day);
            this.mDisabledDayTextColor = ContextCompat.getColor((Context)context, (int)R.color.mdtp_date_picker_text_disabled);
            this.mHighlightedDayTextColor = ContextCompat.getColor((Context)context, (int)R.color.mdtp_date_picker_text_highlighted);
        }
        this.mSelectedDayTextColor = ContextCompat.getColor((Context)context, (int)R.color.mdtp_white);
        this.mTodayNumberColor = this.mController.getAccentColor();
        this.mMonthTitleColor = ContextCompat.getColor((Context)context, (int)R.color.mdtp_white);
        this.mStringBuilder = new StringBuilder(50);
        MINI_DAY_NUMBER_TEXT_SIZE = resources.getDimensionPixelSize(R.dimen.mdtp_day_number_size);
        MONTH_LABEL_TEXT_SIZE = resources.getDimensionPixelSize(R.dimen.mdtp_month_label_size);
        MONTH_DAY_LABEL_TEXT_SIZE = resources.getDimensionPixelSize(R.dimen.mdtp_month_day_label_text_size);
        MONTH_HEADER_SIZE = resources.getDimensionPixelOffset(R.dimen.mdtp_month_list_item_header_height);
        MONTH_HEADER_SIZE_V2 = resources.getDimensionPixelOffset(R.dimen.mdtp_month_list_item_header_height_v2);
        int n = this.mController.getVersion() == DatePickerDialog.Version.VERSION_1 ? resources.getDimensionPixelSize(R.dimen.mdtp_day_number_select_circle_radius) : resources.getDimensionPixelSize(R.dimen.mdtp_day_number_select_circle_radius_v2);
        DAY_SELECTED_CIRCLE_SIZE = n;
        DAY_HIGHLIGHT_CIRCLE_SIZE = resources.getDimensionPixelSize(R.dimen.mdtp_day_highlight_circle_radius);
        DAY_HIGHLIGHT_CIRCLE_MARGIN = resources.getDimensionPixelSize(R.dimen.mdtp_day_highlight_circle_margin);
        this.mRowHeight = this.mController.getVersion() == DatePickerDialog.Version.VERSION_1 ? (resources.getDimensionPixelOffset(R.dimen.mdtp_date_picker_view_animator_height) - this.getMonthHeaderSize()) / 6 : (resources.getDimensionPixelOffset(R.dimen.mdtp_date_picker_view_animator_height_v2) - this.getMonthHeaderSize() - 2 * MONTH_DAY_LABEL_TEXT_SIZE) / 6;
        int n2 = this.mController.getVersion() == DatePickerDialog.Version.VERSION_1 ? 0 : context.getResources().getDimensionPixelSize(R.dimen.mdtp_date_picker_view_animator_padding_v2);
        this.mEdgePadding = n2;
        this.mTouchHelper = this.getMonthViewTouchHelper();
        ViewCompat.setAccessibilityDelegate((View)this, (AccessibilityDelegateCompat)this.mTouchHelper);
        ViewCompat.setImportantForAccessibility((View)this, (int)1);
        this.mLockAccessibilityDelegate = true;
        this.initView();
    }

    static /* synthetic */ void access$000(MonthView monthView, int n) {
        monthView.onDayClick(n);
    }

    private int calculateNumRows() {
        int n = this.findDayOffset();
        int n2 = this.mNumCells;
        int n3 = n + n2;
        int n4 = this.mNumDays;
        int n5 = n3 / n4;
        int n6 = (n + n2) % n4 > 0 ? 1 : 0;
        return n5 + n6;
    }

    private String getMonthAndYearString() {
        Locale locale = this.mController.getLocale();
        String string2 = Build.VERSION.SDK_INT < 18 ? this.getContext().getResources().getString(R.string.mdtp_date_v1_monthyear) : DateFormat.getBestDateTimePattern((Locale)locale, (String)"MMMM yyyy");
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(string2, locale);
        simpleDateFormat.setTimeZone(this.mController.getTimeZone());
        simpleDateFormat.applyLocalizedPattern(string2);
        this.mStringBuilder.setLength(0);
        return simpleDateFormat.format(this.mCalendar.getTime());
    }

    private String getWeekDayLabel(Calendar calendar) {
        Locale locale = this.mController.getLocale();
        if (Build.VERSION.SDK_INT < 18) {
            String string2 = new SimpleDateFormat("E", locale).format(calendar.getTime());
            String string3 = string2.toUpperCase(locale).substring(0, 1);
            if (locale.equals((Object)Locale.CHINA) || locale.equals((Object)Locale.CHINESE) || locale.equals((Object)Locale.SIMPLIFIED_CHINESE) || locale.equals((Object)Locale.TRADITIONAL_CHINESE)) {
                int n = string2.length();
                string3 = string2.substring(n - 1, n);
            }
            if (locale.getLanguage().equals((Object)"he") || locale.getLanguage().equals((Object)"iw")) {
                if (this.mDayLabelCalendar.get(7) != 7) {
                    int n = string2.length();
                    string3 = string2.substring(n - 2, n - 1);
                } else {
                    string3 = string2.toUpperCase(locale).substring(0, 1);
                }
            }
            if (locale.getLanguage().equals((Object)"ca")) {
                string3 = string2.toLowerCase().substring(0, 2);
            }
            if (locale.getLanguage().equals((Object)"es") && calendar.get(7) == 4) {
                string3 = "X";
            }
            return string3;
        }
        if (this.weekDayLabelFormatter == null) {
            this.weekDayLabelFormatter = new SimpleDateFormat("EEEEE", locale);
        }
        return this.weekDayLabelFormatter.format(calendar.getTime());
    }

    private void onDayClick(int n) {
        if (this.mController.isOutOfRange(this.mYear, this.mMonth, n)) {
            return;
        }
        OnDayClickListener onDayClickListener = this.mOnDayClickListener;
        if (onDayClickListener != null) {
            onDayClickListener.onDayClick(this, new MonthAdapter.CalendarDay(this.mYear, this.mMonth, n, this.mController.getTimeZone()));
        }
        this.mTouchHelper.sendEventForVirtualView(n, 1);
    }

    private boolean sameDay(int n, Calendar calendar) {
        return this.mYear == calendar.get(1) && this.mMonth == calendar.get(2) && n == calendar.get(5);
    }

    public void clearAccessibilityFocus() {
        this.mTouchHelper.clearFocusedVirtualView();
    }

    public boolean dispatchHoverEvent(MotionEvent motionEvent) {
        return this.mTouchHelper.dispatchHoverEvent(motionEvent) || super.dispatchHoverEvent(motionEvent);
        {
        }
    }

    public abstract void drawMonthDay(Canvas var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9, int var10);

    protected void drawMonthDayLabels(Canvas canvas) {
        int n;
        int n2 = this.getMonthHeaderSize() - MONTH_DAY_LABEL_TEXT_SIZE / 2;
        int n3 = (this.mWidth - 2 * this.mEdgePadding) / (2 * this.mNumDays);
        for (int i = 0; i < (n = this.mNumDays); ++i) {
            int n4 = n3 * (1 + i * 2) + this.mEdgePadding;
            int n5 = (i + this.mWeekStart) % n;
            this.mDayLabelCalendar.set(7, n5);
            canvas.drawText(this.getWeekDayLabel(this.mDayLabelCalendar), (float)n4, (float)n2, this.mMonthDayLabelPaint);
        }
    }

    protected void drawMonthNums(Canvas canvas) {
        int n = (this.mRowHeight + MINI_DAY_NUMBER_TEXT_SIZE) / 2 - DAY_SEPARATOR_WIDTH + this.getMonthHeaderSize();
        int n2 = (this.mWidth - 2 * this.mEdgePadding) / (2 * this.mNumDays);
        int n3 = this.findDayOffset();
        int n4 = n;
        int n5 = n3;
        for (int i = 1; i <= this.mNumCells; ++i) {
            int n6 = n2 * (1 + n5 * 2) + this.mEdgePadding;
            int n7 = this.mRowHeight;
            int n8 = (n7 + MINI_DAY_NUMBER_TEXT_SIZE) / 2 - DAY_SEPARATOR_WIDTH;
            int n9 = n6 - n2;
            int n10 = n6 + n2;
            int n11 = n4 - n8;
            int n12 = n11 + n7;
            this.drawMonthDay(canvas, this.mYear, this.mMonth, i, n6, n4, n9, n10, n11, n12);
            if (++n5 != this.mNumDays) continue;
            n4 += this.mRowHeight;
            n5 = 0;
        }
    }

    protected void drawMonthTitle(Canvas canvas) {
        int n = this.mWidth / 2;
        int n2 = this.mController.getVersion() == DatePickerDialog.Version.VERSION_1 ? (this.getMonthHeaderSize() - MONTH_DAY_LABEL_TEXT_SIZE) / 2 : this.getMonthHeaderSize() / 2 - MONTH_DAY_LABEL_TEXT_SIZE;
        canvas.drawText(this.getMonthAndYearString(), (float)n, (float)n2, this.mMonthTitlePaint);
    }

    protected int findDayOffset() {
        int n = this.mDayOfWeekStart;
        if (n < this.mWeekStart) {
            n += this.mNumDays;
        }
        return n - this.mWeekStart;
    }

    public MonthAdapter.CalendarDay getAccessibilityFocus() {
        int n = this.mTouchHelper.getAccessibilityFocusedVirtualViewId();
        if (n >= 0) {
            return new MonthAdapter.CalendarDay(this.mYear, this.mMonth, n, this.mController.getTimeZone());
        }
        return null;
    }

    public int getCellWidth() {
        return (this.mWidth - 2 * this.mEdgePadding) / this.mNumDays;
    }

    public int getDayFromLocation(float f2, float f3) {
        int n = this.getInternalDayFromLocation(f2, f3);
        if (n >= 1 && n <= this.mNumCells) {
            return n;
        }
        return -1;
    }

    public int getEdgePadding() {
        return this.mEdgePadding;
    }

    protected int getInternalDayFromLocation(float f2, float f3) {
        int n = this.mEdgePadding;
        float f4 = n;
        if (!(f2 < f4) && !(f2 > (float)(this.mWidth - n))) {
            int n2 = (int)(f3 - (float)this.getMonthHeaderSize()) / this.mRowHeight;
            return 1 + ((int)((f2 - f4) * (float)this.mNumDays / (float)(this.mWidth - n - this.mEdgePadding)) - this.findDayOffset()) + n2 * this.mNumDays;
        }
        return -1;
    }

    public int getMonth() {
        return this.mMonth;
    }

    protected int getMonthHeaderSize() {
        if (this.mController.getVersion() == DatePickerDialog.Version.VERSION_1) {
            return MONTH_HEADER_SIZE;
        }
        return MONTH_HEADER_SIZE_V2;
    }

    public int getMonthHeight() {
        int n = this.mController.getVersion() == DatePickerDialog.Version.VERSION_1 ? 2 : 3;
        return this.getMonthHeaderSize() - n * MONTH_DAY_LABEL_TEXT_SIZE;
    }

    protected MonthViewTouchHelper getMonthViewTouchHelper() {
        return new /* Unavailable Anonymous Inner Class!! */;
    }

    public int getYear() {
        return this.mYear;
    }

    protected void initView() {
        this.mMonthTitlePaint = new Paint();
        if (this.mController.getVersion() == DatePickerDialog.Version.VERSION_1) {
            this.mMonthTitlePaint.setFakeBoldText(true);
        }
        this.mMonthTitlePaint.setAntiAlias(true);
        this.mMonthTitlePaint.setTextSize((float)MONTH_LABEL_TEXT_SIZE);
        this.mMonthTitlePaint.setTypeface(Typeface.create((String)this.mMonthTitleTypeface, (int)1));
        this.mMonthTitlePaint.setColor(this.mDayTextColor);
        this.mMonthTitlePaint.setTextAlign(Paint.Align.CENTER);
        this.mMonthTitlePaint.setStyle(Paint.Style.FILL);
        this.mSelectedCirclePaint = new Paint();
        this.mSelectedCirclePaint.setFakeBoldText(true);
        this.mSelectedCirclePaint.setAntiAlias(true);
        this.mSelectedCirclePaint.setColor(this.mTodayNumberColor);
        this.mSelectedCirclePaint.setTextAlign(Paint.Align.CENTER);
        this.mSelectedCirclePaint.setStyle(Paint.Style.FILL);
        this.mSelectedCirclePaint.setAlpha(255);
        this.mMonthDayLabelPaint = new Paint();
        this.mMonthDayLabelPaint.setAntiAlias(true);
        this.mMonthDayLabelPaint.setTextSize((float)MONTH_DAY_LABEL_TEXT_SIZE);
        this.mMonthDayLabelPaint.setColor(this.mMonthDayTextColor);
        this.mMonthTitlePaint.setTypeface(Typeface.create((String)this.mDayOfWeekTypeface, (int)1));
        this.mMonthDayLabelPaint.setStyle(Paint.Style.FILL);
        this.mMonthDayLabelPaint.setTextAlign(Paint.Align.CENTER);
        this.mMonthDayLabelPaint.setFakeBoldText(true);
        this.mMonthNumPaint = new Paint();
        this.mMonthNumPaint.setAntiAlias(true);
        this.mMonthNumPaint.setTextSize((float)MINI_DAY_NUMBER_TEXT_SIZE);
        this.mMonthNumPaint.setStyle(Paint.Style.FILL);
        this.mMonthNumPaint.setTextAlign(Paint.Align.CENTER);
        this.mMonthNumPaint.setFakeBoldText(false);
    }

    protected boolean isHighlighted(int n, int n2, int n3) {
        return this.mController.isHighlighted(n, n2, n3);
    }

    protected void onDraw(Canvas canvas) {
        this.drawMonthTitle(canvas);
        this.drawMonthDayLabels(canvas);
        this.drawMonthNums(canvas);
    }

    protected void onMeasure(int n, int n2) {
        this.setMeasuredDimension(View.MeasureSpec.getSize((int)n), this.mRowHeight * this.mNumRows + this.getMonthHeaderSize());
    }

    protected void onSizeChanged(int n, int n2, int n3, int n4) {
        this.mWidth = n;
        this.mTouchHelper.invalidateRoot();
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() != 1) {
            return true;
        }
        int n = this.getDayFromLocation(motionEvent.getX(), motionEvent.getY());
        if (n >= 0) {
            this.onDayClick(n);
        }
        return true;
    }

    public boolean restoreAccessibilityFocus(MonthAdapter.CalendarDay calendarDay) {
        if (calendarDay.year == this.mYear && calendarDay.month == this.mMonth && calendarDay.day <= this.mNumCells) {
            this.mTouchHelper.setFocusedVirtualView(calendarDay.day);
            return true;
        }
        return false;
    }

    public void setAccessibilityDelegate(View.AccessibilityDelegate accessibilityDelegate) {
        if (!this.mLockAccessibilityDelegate) {
            super.setAccessibilityDelegate(accessibilityDelegate);
        }
    }

    public void setMonthParams(int n, int n2, int n3, int n4) {
        if (n3 == -1 && n2 == -1) {
            throw new InvalidParameterException("You must specify month and year for this view");
        }
        this.mSelectedDay = n;
        this.mMonth = n3;
        this.mYear = n2;
        Calendar calendar = Calendar.getInstance((TimeZone)this.mController.getTimeZone(), (Locale)this.mController.getLocale());
        int n5 = 0;
        this.mHasToday = false;
        this.mToday = -1;
        this.mCalendar.set(2, this.mMonth);
        this.mCalendar.set(1, this.mYear);
        this.mCalendar.set(5, 1);
        this.mDayOfWeekStart = this.mCalendar.get(7);
        this.mWeekStart = n4 != -1 ? n4 : this.mCalendar.getFirstDayOfWeek();
        this.mNumCells = this.mCalendar.getActualMaximum(5);
        while (n5 < this.mNumCells) {
            if (!this.sameDay(++n5, calendar)) continue;
            this.mHasToday = true;
            this.mToday = n5;
        }
        this.mNumRows = this.calculateNumRows();
        this.mTouchHelper.invalidateRoot();
    }

    public void setOnDayClickListener(OnDayClickListener onDayClickListener) {
        this.mOnDayClickListener = onDayClickListener;
    }

    public void setSelectedDay(int n) {
        this.mSelectedDay = n;
    }

    public static interface OnDayClickListener {
        public void onDayClick(MonthView var1, MonthAdapter.CalendarDay var2);
    }

}

