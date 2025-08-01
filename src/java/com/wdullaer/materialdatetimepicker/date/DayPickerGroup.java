/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.content.res.Resources
 *  android.util.AttributeSet
 *  android.view.LayoutInflater
 *  android.view.View
 *  android.view.View$MeasureSpec
 *  android.view.View$OnClickListener
 *  android.view.ViewGroup
 *  android.widget.ImageButton
 *  androidx.core.content.ContextCompat
 *  androidx.core.view.ViewCompat
 *  com.wdullaer.materialdatetimepicker.date.DatePickerDialog
 *  com.wdullaer.materialdatetimepicker.date.DatePickerDialog$ScrollOrientation
 *  com.wdullaer.materialdatetimepicker.date.DatePickerDialog$Version
 *  com.wdullaer.materialdatetimepicker.date.SimpleDayPickerView
 *  com.wdullaer.materialdatetimepicker.date.SimpleMonthView
 */
package com.wdullaer.materialdatetimepicker.date;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import com.wdullaer.materialdatetimepicker.R;
import com.wdullaer.materialdatetimepicker.Utils;
import com.wdullaer.materialdatetimepicker.date.DatePickerController;
import com.wdullaer.materialdatetimepicker.date.DatePickerDialog;
import com.wdullaer.materialdatetimepicker.date.DayPickerView;
import com.wdullaer.materialdatetimepicker.date.SimpleDayPickerView;
import com.wdullaer.materialdatetimepicker.date.SimpleMonthView;

public class DayPickerGroup
extends ViewGroup
implements View.OnClickListener,
DayPickerView.OnPageListener {
    private DatePickerController controller;
    private DayPickerView dayPickerView;
    private ImageButton nextButton;
    private ImageButton prevButton;

    public DayPickerGroup(Context context) {
        super(context);
        this.init();
    }

    public DayPickerGroup(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.init();
    }

    public DayPickerGroup(Context context, AttributeSet attributeSet, int n) {
        super(context, attributeSet, n);
        this.init();
    }

    public DayPickerGroup(Context context, DatePickerController datePickerController) {
        super(context);
        this.controller = datePickerController;
        this.init();
    }

    private void init() {
        SimpleDayPickerView simpleDayPickerView = new SimpleDayPickerView(this.getContext(), this.controller);
        this.dayPickerView = simpleDayPickerView;
        this.addView((View)simpleDayPickerView);
        ViewGroup viewGroup = (ViewGroup)LayoutInflater.from((Context)this.getContext()).inflate(R.layout.mdtp_daypicker_group, (ViewGroup)this, false);
        while (viewGroup.getChildCount() > 0) {
            View view = viewGroup.getChildAt(0);
            viewGroup.removeViewAt(0);
            this.addView(view);
        }
        this.prevButton = (ImageButton)this.findViewById(R.id.mdtp_previous_month_arrow);
        this.nextButton = (ImageButton)this.findViewById(R.id.mdtp_next_month_arrow);
        if (this.controller.getVersion() == DatePickerDialog.Version.VERSION_1) {
            int n = Utils.dpToPx(16.0f, this.getResources());
            this.prevButton.setMinimumHeight(n);
            this.prevButton.setMinimumWidth(n);
            this.nextButton.setMinimumHeight(n);
            this.nextButton.setMinimumWidth(n);
        }
        if (this.controller.isThemeDark()) {
            int n = ContextCompat.getColor((Context)this.getContext(), (int)R.color.mdtp_date_picker_text_normal_dark_theme);
            this.prevButton.setColorFilter(n);
            this.nextButton.setColorFilter(n);
        }
        this.prevButton.setOnClickListener((View.OnClickListener)this);
        this.nextButton.setOnClickListener((View.OnClickListener)this);
        this.dayPickerView.setOnPageListener(this);
    }

    private void updateButtonVisibility(int n) {
        DatePickerDialog.ScrollOrientation scrollOrientation = this.controller.getScrollOrientation();
        DatePickerDialog.ScrollOrientation scrollOrientation2 = DatePickerDialog.ScrollOrientation.HORIZONTAL;
        int n2 = 1;
        boolean bl = scrollOrientation == scrollOrientation2;
        boolean bl2 = n > 0;
        if (n >= this.dayPickerView.getCount() - n2) {
            n2 = 0;
        }
        ImageButton imageButton = this.prevButton;
        int n3 = bl && bl2 ? 0 : 4;
        imageButton.setVisibility(n3);
        ImageButton imageButton2 = this.nextButton;
        int n4 = bl && n2 != 0 ? 0 : 4;
        imageButton2.setVisibility(n4);
    }

    public int getMostVisiblePosition() {
        return this.dayPickerView.getMostVisiblePosition();
    }

    public void onChange() {
        this.dayPickerView.onChange();
    }

    public void onClick(View view) {
        block6 : {
            int n;
            block5 : {
                block4 : {
                    if (this.nextButton != view) break block4;
                    n = 1;
                    break block5;
                }
                if (this.prevButton != view) break block6;
                n = -1;
            }
            int n2 = n + this.dayPickerView.getMostVisiblePosition();
            if (n2 >= 0 && n2 < this.dayPickerView.getCount()) {
                this.dayPickerView.smoothScrollToPosition(n2);
                this.updateButtonVisibility(n2);
            }
        }
    }

    public void onDateChanged() {
        this.dayPickerView.onDateChanged();
    }

    protected void onLayout(boolean bl, int n, int n2, int n3, int n4) {
        ImageButton imageButton;
        ImageButton imageButton2;
        if (ViewCompat.getLayoutDirection((View)this) == 1) {
            imageButton = this.nextButton;
            imageButton2 = this.prevButton;
        } else {
            imageButton = this.prevButton;
            imageButton2 = this.nextButton;
        }
        int n5 = this.controller.getVersion() == DatePickerDialog.Version.VERSION_1 ? 0 : this.getContext().getResources().getDimensionPixelSize(R.dimen.mdtp_date_picker_view_animator_padding_v2);
        int n6 = n3 - n;
        int n7 = n4 - n2;
        this.dayPickerView.layout(0, n5, n6, n7);
        SimpleMonthView simpleMonthView = (SimpleMonthView)this.dayPickerView.getChildAt(0);
        int n8 = simpleMonthView.getMonthHeight();
        int n9 = simpleMonthView.getCellWidth();
        int n10 = simpleMonthView.getEdgePadding();
        int n11 = imageButton.getMeasuredWidth();
        int n12 = imageButton.getMeasuredHeight();
        int n13 = n5 + simpleMonthView.getPaddingTop() + (n8 - n12) / 2;
        int n14 = n10 + (n9 - n11) / 2;
        imageButton.layout(n14, n13, n11 + n14, n12 + n13);
        int n15 = imageButton2.getMeasuredWidth();
        int n16 = imageButton2.getMeasuredHeight();
        int n17 = n5 + simpleMonthView.getPaddingTop() + (n8 - n16) / 2;
        int n18 = -2 + (n6 - n10 - (n9 - n15) / 2);
        imageButton2.layout(n18 - n15, n17, n18, n16 + n17);
    }

    protected void onMeasure(int n, int n2) {
        this.measureChild((View)this.dayPickerView, n, n2);
        this.setMeasuredDimension(this.dayPickerView.getMeasuredWidthAndState(), this.dayPickerView.getMeasuredHeightAndState());
        int n3 = this.dayPickerView.getMeasuredWidth();
        int n4 = this.dayPickerView.getMeasuredHeight();
        int n5 = View.MeasureSpec.makeMeasureSpec((int)n3, (int)Integer.MIN_VALUE);
        int n6 = View.MeasureSpec.makeMeasureSpec((int)n4, (int)Integer.MIN_VALUE);
        this.prevButton.measure(n5, n6);
        this.nextButton.measure(n5, n6);
    }

    @Override
    public void onPageChanged(int n) {
        this.updateButtonVisibility(n);
        this.dayPickerView.accessibilityAnnouncePageChanged();
    }

    public void postSetSelection(int n) {
        this.dayPickerView.postSetSelection(n);
    }
}

