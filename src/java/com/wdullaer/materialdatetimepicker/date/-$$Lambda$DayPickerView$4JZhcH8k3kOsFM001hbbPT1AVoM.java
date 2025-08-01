/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.wdullaer.materialdatetimepicker.GravitySnapHelper
 *  com.wdullaer.materialdatetimepicker.date.DayPickerView
 *  java.lang.Object
 */
package com.wdullaer.materialdatetimepicker.date;

import com.wdullaer.materialdatetimepicker.GravitySnapHelper;
import com.wdullaer.materialdatetimepicker.date.DayPickerView;

public final class -$$Lambda$DayPickerView$4JZhcH8k3kOsFM001hbbPT1AVoM
implements GravitySnapHelper.SnapListener {
    private final /* synthetic */ DayPickerView f$0;

    public /* synthetic */ -$$Lambda$DayPickerView$4JZhcH8k3kOsFM001hbbPT1AVoM(DayPickerView dayPickerView) {
        this.f$0 = dayPickerView;
    }

    @Override
    public final void onSnap(int n) {
        this.f$0.lambda$setUpRecyclerView$0$DayPickerView(n);
    }
}

