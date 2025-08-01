/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.content.res.Resources
 *  android.graphics.drawable.Drawable
 *  android.graphics.drawable.StateListDrawable
 *  android.view.LayoutInflater
 *  android.view.View
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.view.accessibility.AccessibilityEvent
 *  android.widget.AdapterView
 *  android.widget.AdapterView$OnItemClickListener
 *  android.widget.BaseAdapter
 *  android.widget.ListAdapter
 *  android.widget.ListView
 *  android.widget.TextView
 *  com.wdullaer.materialdatetimepicker.date.DatePickerDialog
 *  com.wdullaer.materialdatetimepicker.date.DatePickerDialog$OnDateChangedListener
 *  com.wdullaer.materialdatetimepicker.date.DatePickerDialog$Version
 *  com.wdullaer.materialdatetimepicker.date.MonthAdapter
 *  com.wdullaer.materialdatetimepicker.date.MonthAdapter$CalendarDay
 *  com.wdullaer.materialdatetimepicker.date.TextViewWithCircularIndicator
 *  com.wdullaer.materialdatetimepicker.date.YearPickerView$
 *  com.wdullaer.materialdatetimepicker.date.YearPickerView$$ExternalSyntheticLambda0
 *  java.lang.CharSequence
 *  java.lang.IllegalArgumentException
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.util.Locale
 */
package com.wdullaer.materialdatetimepicker.date;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.wdullaer.materialdatetimepicker.R;
import com.wdullaer.materialdatetimepicker.date.DatePickerController;
import com.wdullaer.materialdatetimepicker.date.DatePickerDialog;
import com.wdullaer.materialdatetimepicker.date.MonthAdapter;
import com.wdullaer.materialdatetimepicker.date.TextViewWithCircularIndicator;
import com.wdullaer.materialdatetimepicker.date.YearPickerView$;
import java.util.Locale;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public class YearPickerView
extends ListView
implements AdapterView.OnItemClickListener,
DatePickerDialog.OnDateChangedListener {
    private YearAdapter mAdapter;
    private int mChildSize;
    private final DatePickerController mController;
    private TextViewWithCircularIndicator mSelectedView;
    private int mViewSize;

    public YearPickerView(Context context, DatePickerController datePickerController) {
        super(context);
        this.mController = datePickerController;
        datePickerController.registerOnDateChangedListener(this);
        this.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        Resources resources = context.getResources();
        int n = datePickerController.getVersion() == DatePickerDialog.Version.VERSION_1 ? resources.getDimensionPixelOffset(R.dimen.mdtp_date_picker_view_animator_height) : resources.getDimensionPixelOffset(R.dimen.mdtp_date_picker_view_animator_height_v2);
        this.mViewSize = n;
        this.mChildSize = resources.getDimensionPixelOffset(R.dimen.mdtp_year_label_height);
        this.setVerticalFadingEdgeEnabled(true);
        this.setFadingEdgeLength(this.mChildSize / 3);
        this.init();
        this.setOnItemClickListener((AdapterView.OnItemClickListener)this);
        this.setSelector((Drawable)new StateListDrawable());
        this.setDividerHeight(0);
        this.onDateChanged();
    }

    private static int getYearFromTextView(TextView textView) {
        return Integer.valueOf((String)textView.getText().toString());
    }

    private void init() {
        YearAdapter yearAdapter;
        this.mAdapter = yearAdapter = new YearAdapter(this.mController.getMinYear(), this.mController.getMaxYear());
        this.setAdapter((ListAdapter)yearAdapter);
    }

    public int getFirstPositionOffset() {
        View view = this.getChildAt(0);
        if (view == null) {
            return 0;
        }
        return view.getTop();
    }

    public /* synthetic */ void lambda$postSetSelectionFromTop$0$com-wdullaer-materialdatetimepicker-date-YearPickerView(int n, int n2) {
        this.setSelectionFromTop(n, n2);
        this.requestLayout();
    }

    public void onDateChanged() {
        this.mAdapter.notifyDataSetChanged();
        this.postSetSelectionCentered(this.mController.getSelectedDay().year - this.mController.getMinYear());
    }

    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        if (accessibilityEvent.getEventType() == 4096) {
            accessibilityEvent.setFromIndex(0);
            accessibilityEvent.setToIndex(0);
        }
    }

    public void onItemClick(AdapterView<?> adapterView, View view, int n, long l) {
        this.mController.tryVibrate();
        TextViewWithCircularIndicator textViewWithCircularIndicator = (TextViewWithCircularIndicator)view;
        if (textViewWithCircularIndicator != null) {
            TextViewWithCircularIndicator textViewWithCircularIndicator2 = this.mSelectedView;
            if (textViewWithCircularIndicator != textViewWithCircularIndicator2) {
                if (textViewWithCircularIndicator2 != null) {
                    textViewWithCircularIndicator2.drawIndicator(false);
                    this.mSelectedView.requestLayout();
                }
                textViewWithCircularIndicator.drawIndicator(true);
                textViewWithCircularIndicator.requestLayout();
                this.mSelectedView = textViewWithCircularIndicator;
            }
            this.mController.onYearSelected(YearPickerView.getYearFromTextView((TextView)textViewWithCircularIndicator));
            this.mAdapter.notifyDataSetChanged();
        }
    }

    public void postSetSelectionCentered(int n) {
        this.postSetSelectionFromTop(n, this.mViewSize / 2 - this.mChildSize / 2);
    }

    public void postSetSelectionFromTop(int n, int n2) {
        this.post((Runnable)new $ExternalSyntheticLambda0(this, n, n2));
    }

    private final class YearAdapter
    extends BaseAdapter {
        private final int mMaxYear;
        private final int mMinYear;

        YearAdapter(int n, int n2) {
            if (n <= n2) {
                this.mMinYear = n;
                this.mMaxYear = n2;
                return;
            }
            throw new IllegalArgumentException("minYear > maxYear");
        }

        public int getCount() {
            return 1 + (this.mMaxYear - this.mMinYear);
        }

        public Object getItem(int n) {
            return n + this.mMinYear;
        }

        public long getItemId(int n) {
            return n;
        }

        public View getView(int n, View view, ViewGroup viewGroup) {
            TextViewWithCircularIndicator textViewWithCircularIndicator;
            if (view != null) {
                textViewWithCircularIndicator = (TextViewWithCircularIndicator)view;
            } else {
                textViewWithCircularIndicator = (TextViewWithCircularIndicator)LayoutInflater.from((Context)viewGroup.getContext()).inflate(R.layout.mdtp_year_label_text_view, viewGroup, false);
                textViewWithCircularIndicator.setAccentColor(YearPickerView.this.mController.getAccentColor(), YearPickerView.this.mController.isThemeDark());
            }
            int n2 = n + this.mMinYear;
            boolean bl = YearPickerView.access$000((YearPickerView)YearPickerView.this).getSelectedDay().year == n2;
            Locale locale = YearPickerView.this.mController.getLocale();
            Object[] arrobject = new Object[]{n2};
            textViewWithCircularIndicator.setText((CharSequence)String.format((Locale)locale, (String)"%d", (Object[])arrobject));
            textViewWithCircularIndicator.drawIndicator(bl);
            textViewWithCircularIndicator.requestLayout();
            if (bl) {
                YearPickerView.this.mSelectedView = textViewWithCircularIndicator;
            }
            return textViewWithCircularIndicator;
        }
    }

}

