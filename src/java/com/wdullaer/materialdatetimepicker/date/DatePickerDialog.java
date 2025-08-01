/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.animation.ObjectAnimator
 *  android.app.Dialog
 *  android.content.Context
 *  android.content.DialogInterface
 *  android.content.DialogInterface$OnCancelListener
 *  android.content.DialogInterface$OnDismissListener
 *  android.content.res.Configuration
 *  android.content.res.Resources
 *  android.graphics.Color
 *  android.graphics.Typeface
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.os.Bundle
 *  android.os.Parcelable
 *  android.text.format.DateFormat
 *  android.text.format.DateUtils
 *  android.view.LayoutInflater
 *  android.view.View
 *  android.view.View$OnClickListener
 *  android.view.ViewGroup
 *  android.view.Window
 *  android.view.animation.AlphaAnimation
 *  android.view.animation.Animation
 *  android.widget.Button
 *  android.widget.LinearLayout
 *  android.widget.TextView
 *  androidx.appcompat.app.AppCompatDialogFragment
 *  androidx.core.content.ContextCompat
 *  androidx.core.content.res.ResourcesCompat
 *  androidx.fragment.app.FragmentActivity
 *  java.io.Serializable
 *  java.lang.CharSequence
 *  java.lang.Deprecated
 *  java.lang.Enum
 *  java.lang.IllegalArgumentException
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.text.SimpleDateFormat
 *  java.util.Arrays
 *  java.util.Calendar
 *  java.util.Date
 *  java.util.HashSet
 *  java.util.Iterator
 *  java.util.Locale
 *  java.util.TimeZone
 */
package com.wdullaer.materialdatetimepicker.date;

import android.animation.ObjectAnimator;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.format.DateFormat;
import android.text.format.DateUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatDialogFragment;
import androidx.core.content.ContextCompat;
import androidx.core.content.res.ResourcesCompat;
import androidx.fragment.app.FragmentActivity;
import com.wdullaer.materialdatetimepicker.HapticFeedbackController;
import com.wdullaer.materialdatetimepicker.R;
import com.wdullaer.materialdatetimepicker.Utils;
import com.wdullaer.materialdatetimepicker.date.-$$Lambda$DatePickerDialog$fM-88CLlny7ODbgx2veuAZzWK-c;
import com.wdullaer.materialdatetimepicker.date.-$$Lambda$DatePickerDialog$my9HXQMtLebs2d6ZtsjyasS__Rk;
import com.wdullaer.materialdatetimepicker.date.AccessibleDateAnimator;
import com.wdullaer.materialdatetimepicker.date.DatePickerController;
import com.wdullaer.materialdatetimepicker.date.DateRangeLimiter;
import com.wdullaer.materialdatetimepicker.date.DayPickerGroup;
import com.wdullaer.materialdatetimepicker.date.DefaultDateRangeLimiter;
import com.wdullaer.materialdatetimepicker.date.MonthAdapter;
import com.wdullaer.materialdatetimepicker.date.YearPickerView;
import java.io.Serializable;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.TimeZone;

public class DatePickerDialog
extends AppCompatDialogFragment
implements View.OnClickListener,
DatePickerController {
    private static final int ANIMATION_DELAY = 500;
    private static final int ANIMATION_DURATION = 300;
    private static SimpleDateFormat DAY_FORMAT;
    private static final String KEY_ACCENT = "accent";
    private static final String KEY_AUTO_DISMISS = "auto_dismiss";
    private static final String KEY_CANCEL_COLOR = "cancel_color";
    private static final String KEY_CANCEL_RESID = "cancel_resid";
    private static final String KEY_CANCEL_STRING = "cancel_string";
    private static final String KEY_CURRENT_VIEW = "current_view";
    private static final String KEY_DATERANGELIMITER = "daterangelimiter";
    private static final String KEY_DEFAULT_VIEW = "default_view";
    private static final String KEY_DISMISS = "dismiss";
    private static final String KEY_HIGHLIGHTED_DAYS = "highlighted_days";
    private static final String KEY_LIST_POSITION = "list_position";
    private static final String KEY_LIST_POSITION_OFFSET = "list_position_offset";
    private static final String KEY_LOCALE = "locale";
    private static final String KEY_OK_COLOR = "ok_color";
    private static final String KEY_OK_RESID = "ok_resid";
    private static final String KEY_OK_STRING = "ok_string";
    private static final String KEY_SCROLL_ORIENTATION = "scrollorientation";
    private static final String KEY_SELECTED_DAY = "day";
    private static final String KEY_SELECTED_MONTH = "month";
    private static final String KEY_SELECTED_YEAR = "year";
    private static final String KEY_THEME_DARK = "theme_dark";
    private static final String KEY_THEME_DARK_CHANGED = "theme_dark_changed";
    private static final String KEY_TIMEZONE = "timezone";
    private static final String KEY_TITLE = "title";
    private static final String KEY_VERSION = "version";
    private static final String KEY_VIBRATE = "vibrate";
    private static final String KEY_WEEK_START = "week_start";
    private static final int MONTH_AND_DAY_VIEW = 0;
    private static SimpleDateFormat MONTH_FORMAT;
    private static final int UNINITIALIZED = -1;
    private static SimpleDateFormat VERSION_2_FORMAT;
    private static SimpleDateFormat YEAR_FORMAT;
    private static final int YEAR_VIEW = 1;
    private HashSet<Calendar> highlightedDays = new HashSet();
    private Integer mAccentColor = null;
    private AccessibleDateAnimator mAnimator;
    private boolean mAutoDismiss = false;
    private Calendar mCalendar = Utils.trimToMidnight(Calendar.getInstance((TimeZone)this.getTimeZone()));
    private OnDateSetListener mCallBack;
    private Integer mCancelColor = null;
    private int mCancelResid = R.string.mdtp_cancel;
    private String mCancelString;
    private int mCurrentView = -1;
    private TextView mDatePickerHeaderView;
    private DateRangeLimiter mDateRangeLimiter = this.mDefaultLimiter;
    private String mDayPickerDescription;
    private DayPickerGroup mDayPickerView;
    private DefaultDateRangeLimiter mDefaultLimiter = new DefaultDateRangeLimiter();
    private int mDefaultView = 0;
    private boolean mDelayAnimation = true;
    private boolean mDismissOnPause = false;
    private HapticFeedbackController mHapticFeedbackController;
    private HashSet<OnDateChangedListener> mListeners = new HashSet();
    private Locale mLocale = Locale.getDefault();
    private LinearLayout mMonthAndDayView;
    private Integer mOkColor = null;
    private int mOkResid = R.string.mdtp_ok;
    private String mOkString;
    private DialogInterface.OnCancelListener mOnCancelListener;
    private DialogInterface.OnDismissListener mOnDismissListener;
    private ScrollOrientation mScrollOrientation;
    private String mSelectDay;
    private String mSelectYear;
    private TextView mSelectedDayTextView;
    private TextView mSelectedMonthTextView;
    private boolean mThemeDark = false;
    private boolean mThemeDarkChanged = false;
    private TimeZone mTimezone;
    private String mTitle;
    private Version mVersion;
    private boolean mVibrate = true;
    private int mWeekStart = this.mCalendar.getFirstDayOfWeek();
    private String mYearPickerDescription;
    private YearPickerView mYearPickerView;
    private TextView mYearView;

    static {
        YEAR_FORMAT = new SimpleDateFormat("yyyy", Locale.getDefault());
        MONTH_FORMAT = new SimpleDateFormat("MMM", Locale.getDefault());
        DAY_FORMAT = new SimpleDateFormat("dd", Locale.getDefault());
    }

    private Calendar adjustDayInMonthIfNeeded(Calendar calendar) {
        int n;
        int n2 = calendar.get(5);
        if (n2 > (n = calendar.getActualMaximum(5))) {
            calendar.set(5, n);
        }
        return this.mDateRangeLimiter.setToNearestDate(calendar);
    }

    public static DatePickerDialog newInstance(OnDateSetListener onDateSetListener) {
        return DatePickerDialog.newInstance(onDateSetListener, Calendar.getInstance());
    }

    public static DatePickerDialog newInstance(OnDateSetListener onDateSetListener, int n, int n2, int n3) {
        DatePickerDialog datePickerDialog = new DatePickerDialog();
        datePickerDialog.initialize(onDateSetListener, n, n2, n3);
        return datePickerDialog;
    }

    public static DatePickerDialog newInstance(OnDateSetListener onDateSetListener, Calendar calendar) {
        DatePickerDialog datePickerDialog = new DatePickerDialog();
        datePickerDialog.initialize(onDateSetListener, calendar);
        return datePickerDialog;
    }

    private void setCurrentView(int n) {
        long l = this.mCalendar.getTimeInMillis();
        if (n != 0) {
            if (n != 1) {
                return;
            }
            if (this.mVersion == Version.VERSION_1) {
                ObjectAnimator objectAnimator = Utils.getPulseAnimator((View)this.mYearView, 0.85f, 1.1f);
                if (this.mDelayAnimation) {
                    objectAnimator.setStartDelay(500L);
                    this.mDelayAnimation = false;
                }
                this.mYearPickerView.onDateChanged();
                if (this.mCurrentView != n) {
                    this.mMonthAndDayView.setSelected(false);
                    this.mYearView.setSelected(true);
                    this.mAnimator.setDisplayedChild(1);
                    this.mCurrentView = n;
                }
                objectAnimator.start();
            } else {
                this.mYearPickerView.onDateChanged();
                if (this.mCurrentView != n) {
                    this.mMonthAndDayView.setSelected(false);
                    this.mYearView.setSelected(true);
                    this.mAnimator.setDisplayedChild(1);
                    this.mCurrentView = n;
                }
            }
            String string2 = YEAR_FORMAT.format((Object)l);
            AccessibleDateAnimator accessibleDateAnimator = this.mAnimator;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(this.mYearPickerDescription);
            stringBuilder.append(": ");
            stringBuilder.append((Object)string2);
            accessibleDateAnimator.setContentDescription((CharSequence)stringBuilder.toString());
            Utils.tryAccessibilityAnnounce((View)this.mAnimator, this.mSelectYear);
            return;
        }
        if (this.mVersion == Version.VERSION_1) {
            ObjectAnimator objectAnimator = Utils.getPulseAnimator((View)this.mMonthAndDayView, 0.9f, 1.05f);
            if (this.mDelayAnimation) {
                objectAnimator.setStartDelay(500L);
                this.mDelayAnimation = false;
            }
            if (this.mCurrentView != n) {
                this.mMonthAndDayView.setSelected(true);
                this.mYearView.setSelected(false);
                this.mAnimator.setDisplayedChild(0);
                this.mCurrentView = n;
            }
            this.mDayPickerView.onDateChanged();
            objectAnimator.start();
        } else {
            if (this.mCurrentView != n) {
                this.mMonthAndDayView.setSelected(true);
                this.mYearView.setSelected(false);
                this.mAnimator.setDisplayedChild(0);
                this.mCurrentView = n;
            }
            this.mDayPickerView.onDateChanged();
        }
        String string3 = DateUtils.formatDateTime((Context)this.getActivity(), (long)l, (int)16);
        AccessibleDateAnimator accessibleDateAnimator = this.mAnimator;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.mDayPickerDescription);
        stringBuilder.append(": ");
        stringBuilder.append(string3);
        accessibleDateAnimator.setContentDescription((CharSequence)stringBuilder.toString());
        Utils.tryAccessibilityAnnounce((View)this.mAnimator, this.mSelectDay);
    }

    private void updateDisplay(boolean bl) {
        this.mYearView.setText((CharSequence)YEAR_FORMAT.format(this.mCalendar.getTime()));
        if (this.mVersion == Version.VERSION_1) {
            TextView textView = this.mDatePickerHeaderView;
            if (textView != null) {
                String string2 = this.mTitle;
                if (string2 != null) {
                    textView.setText((CharSequence)string2);
                } else {
                    textView.setText((CharSequence)this.mCalendar.getDisplayName(7, 2, this.mLocale));
                }
            }
            this.mSelectedMonthTextView.setText((CharSequence)MONTH_FORMAT.format(this.mCalendar.getTime()));
            this.mSelectedDayTextView.setText((CharSequence)DAY_FORMAT.format(this.mCalendar.getTime()));
        }
        if (this.mVersion == Version.VERSION_2) {
            this.mSelectedDayTextView.setText((CharSequence)VERSION_2_FORMAT.format(this.mCalendar.getTime()));
            String string3 = this.mTitle;
            if (string3 != null) {
                this.mDatePickerHeaderView.setText((CharSequence)string3.toUpperCase(this.mLocale));
            } else {
                this.mDatePickerHeaderView.setVisibility(8);
            }
        }
        long l = this.mCalendar.getTimeInMillis();
        this.mAnimator.setDateMillis(l);
        String string4 = DateUtils.formatDateTime((Context)this.getActivity(), (long)l, (int)24);
        this.mMonthAndDayView.setContentDescription((CharSequence)string4);
        if (bl) {
            String string5 = DateUtils.formatDateTime((Context)this.getActivity(), (long)l, (int)20);
            Utils.tryAccessibilityAnnounce((View)this.mAnimator, string5);
        }
    }

    private void updatePickers() {
        Iterator iterator = this.mListeners.iterator();
        while (iterator.hasNext()) {
            (iterator.next()).onDateChanged();
        }
    }

    public void autoDismiss(boolean bl) {
        this.mAutoDismiss = bl;
    }

    public void dismissOnPause(boolean bl) {
        this.mDismissOnPause = bl;
    }

    @Override
    public int getAccentColor() {
        return this.mAccentColor;
    }

    public Calendar[] getDisabledDays() {
        return this.mDefaultLimiter.getDisabledDays();
    }

    @Override
    public Calendar getEndDate() {
        return this.mDateRangeLimiter.getEndDate();
    }

    @Override
    public int getFirstDayOfWeek() {
        return this.mWeekStart;
    }

    public Calendar[] getHighlightedDays() {
        if (this.highlightedDays.isEmpty()) {
            return null;
        }
        Object[] arrobject = (Calendar[])this.highlightedDays.toArray((Object[])new Calendar[0]);
        Arrays.sort((Object[])arrobject);
        return arrobject;
    }

    @Override
    public Locale getLocale() {
        return this.mLocale;
    }

    public Calendar getMaxDate() {
        return this.mDefaultLimiter.getMaxDate();
    }

    @Override
    public int getMaxYear() {
        return this.mDateRangeLimiter.getMaxYear();
    }

    public Calendar getMinDate() {
        return this.mDefaultLimiter.getMinDate();
    }

    @Override
    public int getMinYear() {
        return this.mDateRangeLimiter.getMinYear();
    }

    public OnDateSetListener getOnDateSetListener() {
        return this.mCallBack;
    }

    @Override
    public ScrollOrientation getScrollOrientation() {
        return this.mScrollOrientation;
    }

    public Calendar[] getSelectableDays() {
        return this.mDefaultLimiter.getSelectableDays();
    }

    @Override
    public MonthAdapter.CalendarDay getSelectedDay() {
        return new MonthAdapter.CalendarDay(this.mCalendar, this.getTimeZone());
    }

    @Override
    public Calendar getStartDate() {
        return this.mDateRangeLimiter.getStartDate();
    }

    @Override
    public TimeZone getTimeZone() {
        TimeZone timeZone = this.mTimezone;
        if (timeZone == null) {
            timeZone = TimeZone.getDefault();
        }
        return timeZone;
    }

    @Override
    public Version getVersion() {
        return this.mVersion;
    }

    public void initialize(OnDateSetListener onDateSetListener, int n, int n2, int n3) {
        Calendar calendar = Calendar.getInstance((TimeZone)this.getTimeZone());
        calendar.set(1, n);
        calendar.set(2, n2);
        calendar.set(5, n3);
        this.initialize(onDateSetListener, calendar);
    }

    public void initialize(OnDateSetListener onDateSetListener, Calendar calendar) {
        this.mCallBack = onDateSetListener;
        this.mCalendar = Utils.trimToMidnight((Calendar)calendar.clone());
        this.mScrollOrientation = null;
        this.setTimeZone(this.mCalendar.getTimeZone());
        Version version = Build.VERSION.SDK_INT < 23 ? Version.VERSION_1 : Version.VERSION_2;
        this.mVersion = version;
    }

    @Override
    public boolean isHighlighted(int n, int n2, int n3) {
        Calendar calendar = Calendar.getInstance((TimeZone)this.getTimeZone());
        calendar.set(1, n);
        calendar.set(2, n2);
        calendar.set(5, n3);
        Utils.trimToMidnight(calendar);
        return this.highlightedDays.contains((Object)calendar);
    }

    @Override
    public boolean isOutOfRange(int n, int n2, int n3) {
        return this.mDateRangeLimiter.isOutOfRange(n, n2, n3);
    }

    @Override
    public boolean isThemeDark() {
        return this.mThemeDark;
    }

    public /* synthetic */ void lambda$onCreateView$0$DatePickerDialog(View view) {
        this.tryVibrate();
        this.notifyOnDateListener();
        this.dismiss();
    }

    public /* synthetic */ void lambda$onCreateView$1$DatePickerDialog(View view) {
        this.tryVibrate();
        if (this.getDialog() != null) {
            this.getDialog().cancel();
        }
    }

    public void notifyOnDateListener() {
        OnDateSetListener onDateSetListener = this.mCallBack;
        if (onDateSetListener != null) {
            onDateSetListener.onDateSet(this, this.mCalendar.get(1), this.mCalendar.get(2), this.mCalendar.get(5));
        }
    }

    public void onCancel(DialogInterface dialogInterface) {
        super.onCancel(dialogInterface);
        DialogInterface.OnCancelListener onCancelListener = this.mOnCancelListener;
        if (onCancelListener != null) {
            onCancelListener.onCancel(dialogInterface);
        }
    }

    public void onClick(View view) {
        this.tryVibrate();
        if (view.getId() == R.id.mdtp_date_picker_year) {
            this.setCurrentView(1);
            return;
        }
        if (view.getId() == R.id.mdtp_date_picker_month_and_day) {
            this.setCurrentView(0);
        }
    }

    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        ViewGroup viewGroup = (ViewGroup)this.getView();
        if (viewGroup != null) {
            viewGroup.removeAllViewsInLayout();
            viewGroup.addView(this.onCreateView(this.requireActivity().getLayoutInflater(), viewGroup, null));
        }
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        FragmentActivity fragmentActivity = this.requireActivity();
        fragmentActivity.getWindow().setSoftInputMode(3);
        this.setStyle(1, 0);
        this.mCurrentView = -1;
        if (bundle != null) {
            this.mCalendar.set(1, bundle.getInt(KEY_SELECTED_YEAR));
            this.mCalendar.set(2, bundle.getInt(KEY_SELECTED_MONTH));
            this.mCalendar.set(5, bundle.getInt(KEY_SELECTED_DAY));
            this.mDefaultView = bundle.getInt(KEY_DEFAULT_VIEW);
        }
        VERSION_2_FORMAT = Build.VERSION.SDK_INT < 18 ? new SimpleDateFormat(fragmentActivity.getResources().getString(R.string.mdtp_date_v2_daymonthyear), this.mLocale) : new SimpleDateFormat(DateFormat.getBestDateTimePattern((Locale)this.mLocale, (String)"EEEMMMdd"), this.mLocale);
        VERSION_2_FORMAT.setTimeZone(this.getTimeZone());
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int n;
        int n2;
        TextView textView;
        int n3 = this.mDefaultView;
        if (this.mScrollOrientation == null) {
            ScrollOrientation scrollOrientation = this.mVersion == Version.VERSION_1 ? ScrollOrientation.VERTICAL : ScrollOrientation.HORIZONTAL;
            this.mScrollOrientation = scrollOrientation;
        }
        if (bundle != null) {
            this.mWeekStart = bundle.getInt(KEY_WEEK_START);
            n3 = bundle.getInt(KEY_CURRENT_VIEW);
            n2 = bundle.getInt(KEY_LIST_POSITION);
            n = bundle.getInt(KEY_LIST_POSITION_OFFSET);
            this.highlightedDays = (HashSet)bundle.getSerializable(KEY_HIGHLIGHTED_DAYS);
            this.mThemeDark = bundle.getBoolean(KEY_THEME_DARK);
            this.mThemeDarkChanged = bundle.getBoolean(KEY_THEME_DARK_CHANGED);
            if (bundle.containsKey(KEY_ACCENT)) {
                this.mAccentColor = bundle.getInt(KEY_ACCENT);
            }
            this.mVibrate = bundle.getBoolean(KEY_VIBRATE);
            this.mDismissOnPause = bundle.getBoolean(KEY_DISMISS);
            this.mAutoDismiss = bundle.getBoolean(KEY_AUTO_DISMISS);
            this.mTitle = bundle.getString(KEY_TITLE);
            this.mOkResid = bundle.getInt(KEY_OK_RESID);
            this.mOkString = bundle.getString(KEY_OK_STRING);
            if (bundle.containsKey(KEY_OK_COLOR)) {
                this.mOkColor = bundle.getInt(KEY_OK_COLOR);
            }
            this.mCancelResid = bundle.getInt(KEY_CANCEL_RESID);
            this.mCancelString = bundle.getString(KEY_CANCEL_STRING);
            if (bundle.containsKey(KEY_CANCEL_COLOR)) {
                this.mCancelColor = bundle.getInt(KEY_CANCEL_COLOR);
            }
            this.mVersion = bundle.getSerializable(KEY_VERSION);
            this.mScrollOrientation = bundle.getSerializable(KEY_SCROLL_ORIENTATION);
            this.mTimezone = (TimeZone)bundle.getSerializable(KEY_TIMEZONE);
            this.mDateRangeLimiter = (DateRangeLimiter)bundle.getParcelable(KEY_DATERANGELIMITER);
            this.setLocale((Locale)bundle.getSerializable(KEY_LOCALE));
            DateRangeLimiter dateRangeLimiter = this.mDateRangeLimiter;
            this.mDefaultLimiter = dateRangeLimiter instanceof DefaultDateRangeLimiter ? (DefaultDateRangeLimiter)dateRangeLimiter : new DefaultDateRangeLimiter();
        } else {
            n2 = -1;
            n = 0;
        }
        this.mDefaultLimiter.setController(this);
        int n4 = this.mVersion == Version.VERSION_1 ? R.layout.mdtp_date_picker_dialog : R.layout.mdtp_date_picker_dialog_v2;
        View view = layoutInflater.inflate(n4, viewGroup, false);
        this.mCalendar = this.mDateRangeLimiter.setToNearestDate(this.mCalendar);
        this.mDatePickerHeaderView = (TextView)view.findViewById(R.id.mdtp_date_picker_header);
        this.mMonthAndDayView = (LinearLayout)view.findViewById(R.id.mdtp_date_picker_month_and_day);
        this.mMonthAndDayView.setOnClickListener((View.OnClickListener)this);
        this.mSelectedMonthTextView = (TextView)view.findViewById(R.id.mdtp_date_picker_month);
        this.mSelectedDayTextView = (TextView)view.findViewById(R.id.mdtp_date_picker_day);
        this.mYearView = (TextView)view.findViewById(R.id.mdtp_date_picker_year);
        this.mYearView.setOnClickListener((View.OnClickListener)this);
        FragmentActivity fragmentActivity = this.requireActivity();
        this.mDayPickerView = new DayPickerGroup((Context)fragmentActivity, this);
        this.mYearPickerView = new YearPickerView((Context)fragmentActivity, this);
        if (!this.mThemeDarkChanged) {
            this.mThemeDark = Utils.isDarkTheme((Context)fragmentActivity, this.mThemeDark);
        }
        Resources resources = this.getResources();
        this.mDayPickerDescription = resources.getString(R.string.mdtp_day_picker_description);
        this.mSelectDay = resources.getString(R.string.mdtp_select_day);
        this.mYearPickerDescription = resources.getString(R.string.mdtp_year_picker_description);
        this.mSelectYear = resources.getString(R.string.mdtp_select_year);
        int n5 = this.mThemeDark ? R.color.mdtp_date_picker_view_animator_dark_theme : R.color.mdtp_date_picker_view_animator;
        view.setBackgroundColor(ContextCompat.getColor((Context)fragmentActivity, (int)n5));
        this.mAnimator = (AccessibleDateAnimator)view.findViewById(R.id.mdtp_animator);
        this.mAnimator.addView((View)this.mDayPickerView);
        this.mAnimator.addView((View)this.mYearPickerView);
        this.mAnimator.setDateMillis(this.mCalendar.getTimeInMillis());
        AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
        alphaAnimation.setDuration(300L);
        this.mAnimator.setInAnimation((Animation)alphaAnimation);
        AlphaAnimation alphaAnimation2 = new AlphaAnimation(1.0f, 0.0f);
        alphaAnimation2.setDuration(300L);
        this.mAnimator.setOutAnimation((Animation)alphaAnimation2);
        Button button = (Button)view.findViewById(R.id.mdtp_ok);
        button.setOnClickListener((View.OnClickListener)new -$$Lambda$DatePickerDialog$my9HXQMtLebs2d6ZtsjyasS__Rk(this));
        button.setTypeface(ResourcesCompat.getFont((Context)fragmentActivity, (int)R.font.robotomedium));
        String string2 = this.mOkString;
        if (string2 != null) {
            button.setText((CharSequence)string2);
        } else {
            button.setText(this.mOkResid);
        }
        Button button2 = (Button)view.findViewById(R.id.mdtp_cancel);
        button2.setOnClickListener((View.OnClickListener)new -$$Lambda$DatePickerDialog$fM-88CLlny7ODbgx2veuAZzWK-c(this));
        button2.setTypeface(ResourcesCompat.getFont((Context)fragmentActivity, (int)R.font.robotomedium));
        String string3 = this.mCancelString;
        if (string3 != null) {
            button2.setText((CharSequence)string3);
        } else {
            button2.setText(this.mCancelResid);
        }
        int n6 = this.isCancelable() ? 0 : 8;
        button2.setVisibility(n6);
        if (this.mAccentColor == null) {
            this.mAccentColor = Utils.getAccentColorFromThemeIfAvailable((Context)this.getActivity());
        }
        if ((textView = this.mDatePickerHeaderView) != null) {
            textView.setBackgroundColor(Utils.darkenColor(this.mAccentColor));
        }
        view.findViewById(R.id.mdtp_day_picker_selected_date_layout).setBackgroundColor(this.mAccentColor.intValue());
        if (this.mOkColor == null) {
            this.mOkColor = this.mAccentColor;
        }
        button.setTextColor(this.mOkColor.intValue());
        if (this.mCancelColor == null) {
            this.mCancelColor = this.mAccentColor;
        }
        button2.setTextColor(this.mCancelColor.intValue());
        if (this.getDialog() == null) {
            view.findViewById(R.id.mdtp_done_background).setVisibility(8);
        }
        this.updateDisplay(false);
        this.setCurrentView(n3);
        if (n2 != -1) {
            if (n3 == 0) {
                this.mDayPickerView.postSetSelection(n2);
            } else if (n3 == 1) {
                this.mYearPickerView.postSetSelectionFromTop(n2, n);
            }
        }
        this.mHapticFeedbackController = new HapticFeedbackController((Context)fragmentActivity);
        return view;
    }

    @Override
    public void onDayOfMonthSelected(int n, int n2, int n3) {
        this.mCalendar.set(1, n);
        this.mCalendar.set(2, n2);
        this.mCalendar.set(5, n3);
        this.updatePickers();
        this.updateDisplay(true);
        if (this.mAutoDismiss) {
            this.notifyOnDateListener();
            this.dismiss();
        }
    }

    public void onDismiss(DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
        DialogInterface.OnDismissListener onDismissListener = this.mOnDismissListener;
        if (onDismissListener != null) {
            onDismissListener.onDismiss(dialogInterface);
        }
    }

    public void onPause() {
        super.onPause();
        this.mHapticFeedbackController.stop();
        if (this.mDismissOnPause) {
            this.dismiss();
        }
    }

    public void onResume() {
        super.onResume();
        this.mHapticFeedbackController.start();
    }

    public void onSaveInstanceState(Bundle bundle) {
        int n;
        super.onSaveInstanceState(bundle);
        bundle.putInt(KEY_SELECTED_YEAR, this.mCalendar.get(1));
        bundle.putInt(KEY_SELECTED_MONTH, this.mCalendar.get(2));
        bundle.putInt(KEY_SELECTED_DAY, this.mCalendar.get(5));
        bundle.putInt(KEY_WEEK_START, this.mWeekStart);
        bundle.putInt(KEY_CURRENT_VIEW, this.mCurrentView);
        int n2 = this.mCurrentView;
        if (n2 == 0) {
            n = this.mDayPickerView.getMostVisiblePosition();
        } else if (n2 == 1) {
            n = this.mYearPickerView.getFirstVisiblePosition();
            bundle.putInt(KEY_LIST_POSITION_OFFSET, this.mYearPickerView.getFirstPositionOffset());
        } else {
            n = -1;
        }
        bundle.putInt(KEY_LIST_POSITION, n);
        bundle.putSerializable(KEY_HIGHLIGHTED_DAYS, this.highlightedDays);
        bundle.putBoolean(KEY_THEME_DARK, this.mThemeDark);
        bundle.putBoolean(KEY_THEME_DARK_CHANGED, this.mThemeDarkChanged);
        Integer n3 = this.mAccentColor;
        if (n3 != null) {
            bundle.putInt(KEY_ACCENT, n3.intValue());
        }
        bundle.putBoolean(KEY_VIBRATE, this.mVibrate);
        bundle.putBoolean(KEY_DISMISS, this.mDismissOnPause);
        bundle.putBoolean(KEY_AUTO_DISMISS, this.mAutoDismiss);
        bundle.putInt(KEY_DEFAULT_VIEW, this.mDefaultView);
        bundle.putString(KEY_TITLE, this.mTitle);
        bundle.putInt(KEY_OK_RESID, this.mOkResid);
        bundle.putString(KEY_OK_STRING, this.mOkString);
        Integer n4 = this.mOkColor;
        if (n4 != null) {
            bundle.putInt(KEY_OK_COLOR, n4.intValue());
        }
        bundle.putInt(KEY_CANCEL_RESID, this.mCancelResid);
        bundle.putString(KEY_CANCEL_STRING, this.mCancelString);
        Integer n5 = this.mCancelColor;
        if (n5 != null) {
            bundle.putInt(KEY_CANCEL_COLOR, n5.intValue());
        }
        bundle.putSerializable(KEY_VERSION, (Serializable)this.mVersion);
        bundle.putSerializable(KEY_SCROLL_ORIENTATION, (Serializable)this.mScrollOrientation);
        bundle.putSerializable(KEY_TIMEZONE, (Serializable)this.mTimezone);
        bundle.putParcelable(KEY_DATERANGELIMITER, (Parcelable)this.mDateRangeLimiter);
        bundle.putSerializable(KEY_LOCALE, (Serializable)this.mLocale);
    }

    @Override
    public void onYearSelected(int n) {
        this.mCalendar.set(1, n);
        this.mCalendar = this.adjustDayInMonthIfNeeded(this.mCalendar);
        this.updatePickers();
        this.setCurrentView(0);
        this.updateDisplay(true);
    }

    @Override
    public void registerOnDateChangedListener(OnDateChangedListener onDateChangedListener) {
        this.mListeners.add((Object)onDateChangedListener);
    }

    public void setAccentColor(int n) {
        this.mAccentColor = Color.argb((int)255, (int)Color.red((int)n), (int)Color.green((int)n), (int)Color.blue((int)n));
    }

    public void setAccentColor(String string2) {
        this.mAccentColor = Color.parseColor((String)string2);
    }

    public void setCancelColor(int n) {
        this.mCancelColor = Color.argb((int)255, (int)Color.red((int)n), (int)Color.green((int)n), (int)Color.blue((int)n));
    }

    public void setCancelColor(String string2) {
        this.mCancelColor = Color.parseColor((String)string2);
    }

    public void setCancelText(int n) {
        this.mCancelString = null;
        this.mCancelResid = n;
    }

    public void setCancelText(String string2) {
        this.mCancelString = string2;
    }

    public void setDateRangeLimiter(DateRangeLimiter dateRangeLimiter) {
        this.mDateRangeLimiter = dateRangeLimiter;
    }

    public void setDisabledDays(Calendar[] arrcalendar) {
        this.mDefaultLimiter.setDisabledDays(arrcalendar);
        DayPickerGroup dayPickerGroup = this.mDayPickerView;
        if (dayPickerGroup != null) {
            dayPickerGroup.onChange();
        }
    }

    public void setFirstDayOfWeek(int n) {
        if (n >= 1 && n <= 7) {
            this.mWeekStart = n;
            DayPickerGroup dayPickerGroup = this.mDayPickerView;
            if (dayPickerGroup != null) {
                dayPickerGroup.onChange();
            }
            return;
        }
        throw new IllegalArgumentException("Value must be between Calendar.SUNDAY and Calendar.SATURDAY");
    }

    public void setHighlightedDays(Calendar[] arrcalendar) {
        for (Calendar calendar : arrcalendar) {
            this.highlightedDays.add((Object)Utils.trimToMidnight((Calendar)calendar.clone()));
        }
        DayPickerGroup dayPickerGroup = this.mDayPickerView;
        if (dayPickerGroup != null) {
            dayPickerGroup.onChange();
        }
    }

    public void setLocale(Locale locale) {
        this.mLocale = locale;
        this.mWeekStart = Calendar.getInstance((TimeZone)this.mTimezone, (Locale)this.mLocale).getFirstDayOfWeek();
        YEAR_FORMAT = new SimpleDateFormat("yyyy", locale);
        MONTH_FORMAT = new SimpleDateFormat("MMM", locale);
        DAY_FORMAT = new SimpleDateFormat("dd", locale);
    }

    public void setMaxDate(Calendar calendar) {
        this.mDefaultLimiter.setMaxDate(calendar);
        DayPickerGroup dayPickerGroup = this.mDayPickerView;
        if (dayPickerGroup != null) {
            dayPickerGroup.onChange();
        }
    }

    public void setMinDate(Calendar calendar) {
        this.mDefaultLimiter.setMinDate(calendar);
        DayPickerGroup dayPickerGroup = this.mDayPickerView;
        if (dayPickerGroup != null) {
            dayPickerGroup.onChange();
        }
    }

    public void setOkColor(int n) {
        this.mOkColor = Color.argb((int)255, (int)Color.red((int)n), (int)Color.green((int)n), (int)Color.blue((int)n));
    }

    public void setOkColor(String string2) {
        this.mOkColor = Color.parseColor((String)string2);
    }

    public void setOkText(int n) {
        this.mOkString = null;
        this.mOkResid = n;
    }

    public void setOkText(String string2) {
        this.mOkString = string2;
    }

    public void setOnCancelListener(DialogInterface.OnCancelListener onCancelListener) {
        this.mOnCancelListener = onCancelListener;
    }

    public void setOnDateSetListener(OnDateSetListener onDateSetListener) {
        this.mCallBack = onDateSetListener;
    }

    public void setOnDismissListener(DialogInterface.OnDismissListener onDismissListener) {
        this.mOnDismissListener = onDismissListener;
    }

    public void setScrollOrientation(ScrollOrientation scrollOrientation) {
        this.mScrollOrientation = scrollOrientation;
    }

    public void setSelectableDays(Calendar[] arrcalendar) {
        this.mDefaultLimiter.setSelectableDays(arrcalendar);
        DayPickerGroup dayPickerGroup = this.mDayPickerView;
        if (dayPickerGroup != null) {
            dayPickerGroup.onChange();
        }
    }

    public void setThemeDark(boolean bl) {
        this.mThemeDark = bl;
        this.mThemeDarkChanged = true;
    }

    @Deprecated
    public void setTimeZone(TimeZone timeZone) {
        this.mTimezone = timeZone;
        this.mCalendar.setTimeZone(timeZone);
        YEAR_FORMAT.setTimeZone(timeZone);
        MONTH_FORMAT.setTimeZone(timeZone);
        DAY_FORMAT.setTimeZone(timeZone);
    }

    public void setTitle(String string2) {
        this.mTitle = string2;
    }

    public void setVersion(Version version) {
        this.mVersion = version;
    }

    public void setYearRange(int n, int n2) {
        this.mDefaultLimiter.setYearRange(n, n2);
        DayPickerGroup dayPickerGroup = this.mDayPickerView;
        if (dayPickerGroup != null) {
            dayPickerGroup.onChange();
        }
    }

    public void showYearPickerFirst(boolean bl) {
        this.mDefaultView = bl ? 1 : 0;
    }

    @Override
    public void tryVibrate() {
        if (this.mVibrate) {
            this.mHapticFeedbackController.tryVibrate();
        }
    }

    @Override
    public void unregisterOnDateChangedListener(OnDateChangedListener onDateChangedListener) {
        this.mListeners.remove((Object)onDateChangedListener);
    }

    public void vibrate(boolean bl) {
        this.mVibrate = bl;
    }

}

