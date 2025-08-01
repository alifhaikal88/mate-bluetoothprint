/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.animation.Animator
 *  android.animation.AnimatorSet
 *  android.animation.ObjectAnimator
 *  android.content.Context
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.os.Bundle
 *  android.os.Handler
 *  android.text.format.DateUtils
 *  android.util.AttributeSet
 *  android.util.Log
 *  android.view.MotionEvent
 *  android.view.View
 *  android.view.View$OnTouchListener
 *  android.view.ViewConfiguration
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.view.accessibility.AccessibilityEvent
 *  android.view.accessibility.AccessibilityManager
 *  android.view.accessibility.AccessibilityNodeInfo
 *  android.view.accessibility.AccessibilityNodeInfo$AccessibilityAction
 *  android.widget.FrameLayout
 *  androidx.core.content.ContextCompat
 *  com.wdullaer.materialdatetimepicker.time.-$
 *  com.wdullaer.materialdatetimepicker.time.-$$Lambda
 *  com.wdullaer.materialdatetimepicker.time.-$$Lambda$RadialPickerLayout
 *  com.wdullaer.materialdatetimepicker.time.-$$Lambda$RadialPickerLayout$1V77dYgM1LHs4WyezyQdlBLGVi0
 *  com.wdullaer.materialdatetimepicker.time.-$$Lambda$RadialPickerLayout$BXWPpilO8ALw5kugOdeVvK_cCZk
 *  com.wdullaer.materialdatetimepicker.time.-$$Lambda$RadialPickerLayout$cmgJ2S7ObbN8_6jdpEyHMW9HmA4
 *  com.wdullaer.materialdatetimepicker.time.TimePickerDialog
 *  java.lang.Boolean
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.Calendar
 *  java.util.List
 *  java.util.Locale
 */
package com.wdullaer.materialdatetimepicker.time;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.text.format.DateUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import androidx.core.content.ContextCompat;
import com.wdullaer.materialdatetimepicker.R;
import com.wdullaer.materialdatetimepicker.time.-$;
import com.wdullaer.materialdatetimepicker.time.-$$Lambda$RadialPickerLayout$mY137mjWBbIWqSlNAtGzTCO2g6k;
import com.wdullaer.materialdatetimepicker.time.-$$Lambda$RadialPickerLayout$vSkvYp3CAof49a6RwiVMe9J530o;
import com.wdullaer.materialdatetimepicker.time.AmPmCirclesView;
import com.wdullaer.materialdatetimepicker.time.CircleView;
import com.wdullaer.materialdatetimepicker.time.RadialSelectorView;
import com.wdullaer.materialdatetimepicker.time.RadialTextsView;
import com.wdullaer.materialdatetimepicker.time.TimePickerController;
import com.wdullaer.materialdatetimepicker.time.TimePickerDialog;
import com.wdullaer.materialdatetimepicker.time.Timepoint;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;

public class RadialPickerLayout
extends FrameLayout
implements View.OnTouchListener {
    private static final int AM = 0;
    private static final int HOUR_INDEX = 0;
    private static final int HOUR_VALUE_TO_DEGREES_STEP_SIZE = 30;
    private static final int MINUTE_INDEX = 1;
    private static final int MINUTE_VALUE_TO_DEGREES_STEP_SIZE = 6;
    private static final int PM = 1;
    private static final int SECOND_INDEX = 2;
    private static final int SECOND_VALUE_TO_DEGREES_STEP_SIZE = 6;
    private static final String TAG = "RadialPickerLayout";
    private static final int VISIBLE_DEGREES_STEP_SIZE = 30;
    private final int TAP_TIMEOUT;
    private final int TOUCH_SLOP;
    private AccessibilityManager mAccessibilityManager;
    private AmPmCirclesView mAmPmCirclesView;
    private CircleView mCircleView;
    private TimePickerController mController;
    private int mCurrentItemShowing;
    private Timepoint mCurrentTime;
    private boolean mDoingMove;
    private boolean mDoingTouch;
    private int mDownDegrees;
    private float mDownX;
    private float mDownY;
    private View mGrayBox;
    private Handler mHandler = new Handler();
    private RadialSelectorView mHourRadialSelectorView;
    private RadialTextsView mHourRadialTextsView;
    private boolean mInputEnabled;
    private boolean mIs24HourMode;
    private int mIsTouchingAmOrPm = -1;
    private Timepoint mLastValueSelected;
    private OnValueSelectedListener mListener;
    private RadialSelectorView mMinuteRadialSelectorView;
    private RadialTextsView mMinuteRadialTextsView;
    private RadialSelectorView mSecondRadialSelectorView;
    private RadialTextsView mSecondRadialTextsView;
    private int[] mSnapPrefer30sMap;
    private boolean mTimeInitialized;
    private AnimatorSet mTransition;

    public RadialPickerLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.setOnTouchListener((View.OnTouchListener)this);
        this.TOUCH_SLOP = ViewConfiguration.get((Context)context).getScaledTouchSlop();
        this.TAP_TIMEOUT = ViewConfiguration.getTapTimeout();
        this.mDoingMove = false;
        this.mCircleView = new CircleView(context);
        this.addView((View)this.mCircleView);
        this.mAmPmCirclesView = new AmPmCirclesView(context);
        this.addView((View)this.mAmPmCirclesView);
        this.mHourRadialSelectorView = new RadialSelectorView(context);
        this.addView((View)this.mHourRadialSelectorView);
        this.mMinuteRadialSelectorView = new RadialSelectorView(context);
        this.addView((View)this.mMinuteRadialSelectorView);
        this.mSecondRadialSelectorView = new RadialSelectorView(context);
        this.addView((View)this.mSecondRadialSelectorView);
        this.mHourRadialTextsView = new RadialTextsView(context);
        this.addView((View)this.mHourRadialTextsView);
        this.mMinuteRadialTextsView = new RadialTextsView(context);
        this.addView((View)this.mMinuteRadialTextsView);
        this.mSecondRadialTextsView = new RadialTextsView(context);
        this.addView((View)this.mSecondRadialTextsView);
        this.preparePrefer30sMap();
        this.mLastValueSelected = null;
        this.mInputEnabled = true;
        this.mGrayBox = new View(context);
        this.mGrayBox.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        this.mGrayBox.setBackgroundColor(ContextCompat.getColor((Context)context, (int)R.color.mdtp_transparent_black));
        this.mGrayBox.setVisibility(4);
        this.addView(this.mGrayBox);
        this.mAccessibilityManager = (AccessibilityManager)context.getSystemService("accessibility");
        this.mTimeInitialized = false;
    }

    private int getCurrentlyShowingValue() {
        int n = this.getCurrentItemShowing();
        if (n != 0) {
            if (n != 1) {
                if (n != 2) {
                    return -1;
                }
                return this.mCurrentTime.getSecond();
            }
            return this.mCurrentTime.getMinute();
        }
        return this.mCurrentTime.getHour();
    }

    private int getDegreesFromCoords(float f2, float f3, boolean bl, Boolean[] arrboolean) {
        int n = this.getCurrentItemShowing();
        if (n != 0) {
            if (n != 1) {
                if (n != 2) {
                    return -1;
                }
                return this.mSecondRadialSelectorView.getDegreesFromCoords(f2, f3, bl, arrboolean);
            }
            return this.mMinuteRadialSelectorView.getDegreesFromCoords(f2, f3, bl, arrboolean);
        }
        return this.mHourRadialSelectorView.getDegreesFromCoords(f2, f3, bl, arrboolean);
    }

    private Timepoint getTimeFromDegrees(int n, boolean bl, boolean bl2) {
        int n2;
        int n3;
        int n4;
        block18 : {
            block19 : {
                block15 : {
                    block17 : {
                        block16 : {
                            if (n == -1) {
                                return null;
                            }
                            n3 = this.getCurrentItemShowing();
                            boolean bl3 = !bl2 && (n3 == 1 || n3 == 2);
                            n2 = bl3 ? this.snapPrefer30s(n) : RadialPickerLayout.snapOnly30s(n, 0);
                            n4 = 6;
                            if (n3 == 0) {
                                n4 = 30;
                            }
                            if (n3 != 0) break block15;
                            if (!this.mIs24HourMode) break block16;
                            if (n2 == 0 && bl) break block17;
                            if (n2 != 360 || bl) break block18;
                            break block19;
                        }
                        if (n2 != 0) break block18;
                    }
                    n2 = 360;
                    break block18;
                }
                if (n2 != 360 || n3 != 1 && n3 != 2) break block18;
            }
            n2 = 0;
        }
        int n5 = n2 / n4;
        if (n3 == 0 && this.mIs24HourMode && !bl && n2 != 0) {
            n5 += 12;
        }
        if (n3 == 0 && this.mController.getVersion() != TimePickerDialog.Version.VERSION_1 && this.mIs24HourMode) {
            n5 = (n5 + 12) % 24;
        }
        if (n3 != 0) {
            if (n3 != 1) {
                if (n3 != 2) {
                    return this.mCurrentTime;
                }
                return new Timepoint(this.mCurrentTime.getHour(), this.mCurrentTime.getMinute(), n5);
            }
            return new Timepoint(this.mCurrentTime.getHour(), n5, this.mCurrentTime.getSecond());
        }
        if (!this.mIs24HourMode && this.getIsCurrentlyAmOrPm() == 1 && n2 != 360) {
            n5 += 12;
        }
        if (!this.mIs24HourMode && this.getIsCurrentlyAmOrPm() == 0 && n2 == 360) {
            n5 = 0;
        }
        return new Timepoint(n5, this.mCurrentTime.getMinute(), this.mCurrentTime.getSecond());
    }

    private boolean isHourInnerCircle(int n) {
        boolean bl = n <= 12 && n != 0;
        if (this.mController.getVersion() != TimePickerDialog.Version.VERSION_1) {
            bl ^= true;
        }
        boolean bl2 = this.mIs24HourMode;
        boolean bl3 = false;
        if (bl2) {
            bl3 = false;
            if (bl) {
                bl3 = true;
            }
        }
        return bl3;
    }

    private void preparePrefer30sMap() {
        this.mSnapPrefer30sMap = new int[361];
        int n = 0;
        int n2 = 1;
        int n3 = 8;
        for (int i = 0; i < 361; ++i) {
            this.mSnapPrefer30sMap[i] = n;
            if (n2 == n3) {
                int n4 = (n += 6) == 360 ? 7 : (n % 30 == 0 ? 14 : 4);
                n3 = n4;
                n2 = 1;
                continue;
            }
            ++n2;
        }
    }

    private void reselectSelector(Timepoint timepoint, boolean bl, int n) {
        if (n != 0) {
            if (n != 1) {
                if (n == 2) {
                    int n2 = 6 * timepoint.getSecond();
                    this.mSecondRadialSelectorView.setSelection(n2, false, bl);
                    this.mSecondRadialTextsView.setSelection(timepoint.getSecond());
                }
            } else {
                int n3 = 6 * timepoint.getMinute();
                this.mMinuteRadialSelectorView.setSelection(n3, false, bl);
                this.mMinuteRadialTextsView.setSelection(timepoint.getMinute());
                if (timepoint.getSecond() != this.mCurrentTime.getSecond()) {
                    int n4 = 6 * timepoint.getSecond();
                    this.mSecondRadialSelectorView.setSelection(n4, false, bl);
                    this.mSecondRadialTextsView.setSelection(timepoint.getSecond());
                }
            }
        } else {
            int n5 = timepoint.getHour();
            boolean bl2 = this.isHourInnerCircle(n5);
            int n6 = n5 % 12;
            int n7 = n6 * 360 / 12;
            if (!this.mIs24HourMode) {
                n5 = n6;
            }
            if (!this.mIs24HourMode && n5 == 0) {
                n5 += 12;
            }
            this.mHourRadialSelectorView.setSelection(n7, bl2, bl);
            this.mHourRadialTextsView.setSelection(n5);
            if (timepoint.getMinute() != this.mCurrentTime.getMinute()) {
                int n8 = 6 * timepoint.getMinute();
                this.mMinuteRadialSelectorView.setSelection(n8, bl2, bl);
                this.mMinuteRadialTextsView.setSelection(timepoint.getMinute());
            }
            if (timepoint.getSecond() != this.mCurrentTime.getSecond()) {
                int n9 = 6 * timepoint.getSecond();
                this.mSecondRadialSelectorView.setSelection(n9, bl2, bl);
                this.mSecondRadialTextsView.setSelection(timepoint.getSecond());
            }
        }
        int n10 = this.getCurrentItemShowing();
        if (n10 != 0) {
            if (n10 != 1) {
                if (n10 != 2) {
                    return;
                }
                this.mSecondRadialSelectorView.invalidate();
                this.mSecondRadialTextsView.invalidate();
                return;
            }
            this.mMinuteRadialSelectorView.invalidate();
            this.mMinuteRadialTextsView.invalidate();
            return;
        }
        this.mHourRadialSelectorView.invalidate();
        this.mHourRadialTextsView.invalidate();
    }

    private Timepoint roundToValidTime(Timepoint timepoint, int n) {
        if (n != 0) {
            if (n != 1) {
                return this.mController.roundToNearest(timepoint, Timepoint.TYPE.MINUTE);
            }
            return this.mController.roundToNearest(timepoint, Timepoint.TYPE.HOUR);
        }
        return this.mController.roundToNearest(timepoint, null);
    }

    private void setItem(int n, Timepoint timepoint) {
        Timepoint timepoint2;
        this.mCurrentTime = timepoint2 = this.roundToValidTime(timepoint, n);
        this.reselectSelector(timepoint2, false, n);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static int snapOnly30s(int n, int n2) {
        int n3 = 30 * (n / 30);
        int n4 = n3 + 30;
        if (n2 == 1) return n4;
        if (n2 == -1) {
            if (n != n3) return n3;
            return n3 - 30;
        }
        if (n - n3 >= n4 - n) return n4;
        return n3;
    }

    private int snapPrefer30s(int n) {
        int[] arrn = this.mSnapPrefer30sMap;
        if (arrn == null) {
            return -1;
        }
        return arrn[n];
    }

    private void transitionWithoutAnimation(int n) {
        boolean bl = n == 0;
        boolean bl2 = n == 1;
        boolean bl3 = false;
        if (n == 2) {
            bl3 = true;
        }
        RadialTextsView radialTextsView = this.mHourRadialTextsView;
        float f2 = (float)bl;
        radialTextsView.setAlpha(f2);
        this.mHourRadialSelectorView.setAlpha(f2);
        RadialTextsView radialTextsView2 = this.mMinuteRadialTextsView;
        float f3 = (float)bl2;
        radialTextsView2.setAlpha(f3);
        this.mMinuteRadialSelectorView.setAlpha(f3);
        RadialTextsView radialTextsView3 = this.mSecondRadialTextsView;
        float f4 = (float)bl3;
        radialTextsView3.setAlpha(f4);
        this.mSecondRadialSelectorView.setAlpha(f4);
    }

    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        if (accessibilityEvent.getEventType() == 32) {
            accessibilityEvent.getText().clear();
            Calendar calendar = Calendar.getInstance();
            calendar.set(10, this.getHours());
            calendar.set(12, this.getMinutes());
            calendar.set(13, this.getSeconds());
            long l = calendar.getTimeInMillis();
            int n = this.mIs24HourMode ? 129 : 1;
            String string2 = DateUtils.formatDateTime((Context)this.getContext(), (long)l, (int)n);
            accessibilityEvent.getText().add((Object)string2);
            return true;
        }
        return super.dispatchPopulateAccessibilityEvent(accessibilityEvent);
    }

    public int getCurrentItemShowing() {
        int n = this.mCurrentItemShowing;
        if (n != 0 && n != 1 && n != 2) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Current item showing was unfortunately set to ");
            stringBuilder.append(this.mCurrentItemShowing);
            Log.e((String)TAG, (String)stringBuilder.toString());
            return -1;
        }
        return this.mCurrentItemShowing;
    }

    public int getHours() {
        return this.mCurrentTime.getHour();
    }

    public int getIsCurrentlyAmOrPm() {
        if (this.mCurrentTime.isAM()) {
            return 0;
        }
        if (this.mCurrentTime.isPM()) {
            return 1;
        }
        return -1;
    }

    public int getMinutes() {
        return this.mCurrentTime.getMinute();
    }

    public int getSeconds() {
        return this.mCurrentTime.getSecond();
    }

    public Timepoint getTime() {
        return this.mCurrentTime;
    }

    public void initialize(Context context, Locale locale, TimePickerController timePickerController, Timepoint timepoint, boolean bl) {
        if (this.mTimeInitialized) {
            Log.e((String)TAG, (String)"Time has already been initialized.");
            return;
        }
        this.mController = timePickerController;
        boolean bl2 = this.mAccessibilityManager.isTouchExplorationEnabled() || bl;
        this.mIs24HourMode = bl2;
        this.mCircleView.initialize(context, this.mController);
        this.mCircleView.invalidate();
        if (!this.mIs24HourMode && this.mController.getVersion() == TimePickerDialog.Version.VERSION_1) {
            this.mAmPmCirclesView.initialize(context, locale, this.mController, true ^ timepoint.isAM());
            this.mAmPmCirclesView.invalidate();
        }
        -$.Lambda.RadialPickerLayout.BXWPpilO8ALw5kugOdeVvK_cCZk bXWPpilO8ALw5kugOdeVvK_cCZk = new -$.Lambda.RadialPickerLayout.BXWPpilO8ALw5kugOdeVvK_cCZk(this);
        -$.Lambda.RadialPickerLayout.cmgJ2S7ObbN8_6jdpEyHMW9HmA4 cmgJ2S7ObbN8_6jdpEyHMW9HmA42 = new -$.Lambda.RadialPickerLayout.cmgJ2S7ObbN8_6jdpEyHMW9HmA4(this);
        -$.Lambda.RadialPickerLayout.1V77dYgM1LHs4WyezyQdlBLGVi0 v77dYgM1LHs4WyezyQdlBLGVi0 = new -$.Lambda.RadialPickerLayout.1V77dYgM1LHs4WyezyQdlBLGVi0(this);
        int n = 12;
        int[] arrn = new int[n];
        arrn[0] = 12;
        arrn[1] = 1;
        arrn[2] = 2;
        arrn[3] = 3;
        arrn[4] = 4;
        arrn[5] = 5;
        arrn[6] = 6;
        arrn[7] = 7;
        arrn[8] = 8;
        arrn[9] = 9;
        arrn[10] = 10;
        arrn[11] = 11;
        int[] arrn2 = new int[n];
        arrn2[0] = 0;
        arrn2[1] = 13;
        arrn2[2] = 14;
        arrn2[3] = 15;
        arrn2[4] = 16;
        arrn2[5] = 17;
        arrn2[6] = 18;
        arrn2[7] = 19;
        arrn2[8] = 20;
        arrn2[9] = 21;
        arrn2[10] = 22;
        arrn2[11] = 23;
        int[] arrn3 = new int[n];
        arrn3[0] = 0;
        arrn3[1] = 5;
        arrn3[2] = 10;
        arrn3[3] = 15;
        arrn3[4] = 20;
        arrn3[5] = 25;
        arrn3[6] = 30;
        arrn3[7] = 35;
        arrn3[8] = 40;
        arrn3[9] = 45;
        arrn3[10] = 50;
        arrn3[11] = 55;
        int[] arrn4 = new int[n];
        arrn4[0] = 0;
        arrn4[1] = 5;
        arrn4[2] = 10;
        arrn4[3] = 15;
        arrn4[4] = 20;
        arrn4[5] = 25;
        arrn4[6] = 30;
        arrn4[7] = 35;
        arrn4[8] = 40;
        arrn4[9] = 45;
        arrn4[10] = 50;
        arrn4[11] = 55;
        String[] arrstring = new String[n];
        String[] arrstring2 = new String[n];
        String[] arrstring3 = new String[n];
        String[] arrstring4 = new String[n];
        for (int i = 0; i < n; ++i) {
            -$.Lambda.RadialPickerLayout.BXWPpilO8ALw5kugOdeVvK_cCZk bXWPpilO8ALw5kugOdeVvK_cCZk2;
            int n2;
            -$.Lambda.RadialPickerLayout.cmgJ2S7ObbN8_6jdpEyHMW9HmA4 cmgJ2S7ObbN8_6jdpEyHMW9HmA43;
            String string2;
            if (bl) {
                bXWPpilO8ALw5kugOdeVvK_cCZk2 = bXWPpilO8ALw5kugOdeVvK_cCZk;
                cmgJ2S7ObbN8_6jdpEyHMW9HmA43 = cmgJ2S7ObbN8_6jdpEyHMW9HmA42;
                n2 = 1;
                Object[] arrobject = new Object[n2];
                arrobject[0] = arrn2[i];
                string2 = String.format((Locale)locale, (String)"%02d", (Object[])arrobject);
            } else {
                bXWPpilO8ALw5kugOdeVvK_cCZk2 = bXWPpilO8ALw5kugOdeVvK_cCZk;
                cmgJ2S7ObbN8_6jdpEyHMW9HmA43 = cmgJ2S7ObbN8_6jdpEyHMW9HmA42;
                n2 = 1;
                Object[] arrobject = new Object[n2];
                arrobject[0] = arrn[i];
                string2 = String.format((Locale)locale, (String)"%d", (Object[])arrobject);
            }
            arrstring[i] = string2;
            Object[] arrobject = new Object[n2];
            arrobject[0] = arrn[i];
            arrstring2[i] = String.format((Locale)locale, (String)"%d", (Object[])arrobject);
            Object[] arrobject2 = new Object[n2];
            arrobject2[0] = arrn3[i];
            arrstring3[i] = String.format((Locale)locale, (String)"%02d", (Object[])arrobject2);
            Object[] arrobject3 = new Object[n2];
            arrobject3[0] = arrn4[i];
            arrstring4[i] = String.format((Locale)locale, (String)"%02d", (Object[])arrobject3);
            bXWPpilO8ALw5kugOdeVvK_cCZk = bXWPpilO8ALw5kugOdeVvK_cCZk2;
            cmgJ2S7ObbN8_6jdpEyHMW9HmA42 = cmgJ2S7ObbN8_6jdpEyHMW9HmA43;
            n = 12;
        }
        -$.Lambda.RadialPickerLayout.BXWPpilO8ALw5kugOdeVvK_cCZk bXWPpilO8ALw5kugOdeVvK_cCZk3 = bXWPpilO8ALw5kugOdeVvK_cCZk;
        -$.Lambda.RadialPickerLayout.cmgJ2S7ObbN8_6jdpEyHMW9HmA4 cmgJ2S7ObbN8_6jdpEyHMW9HmA44 = cmgJ2S7ObbN8_6jdpEyHMW9HmA42;
        if (this.mController.getVersion() != TimePickerDialog.Version.VERSION_2) {
            String[] arrstring5 = arrstring2;
            arrstring2 = arrstring;
            arrstring = arrstring5;
        }
        RadialTextsView radialTextsView = this.mHourRadialTextsView;
        Object object = bl ? arrstring : null;
        TimePickerController timePickerController2 = this.mController;
        radialTextsView.initialize(context, arrstring2, (String[])object, timePickerController2, (RadialTextsView.SelectionValidator)v77dYgM1LHs4WyezyQdlBLGVi0, true);
        RadialTextsView radialTextsView2 = this.mHourRadialTextsView;
        int n3 = timepoint.getHour();
        if (!bl) {
            n3 = arrn[n3 % 12];
        }
        radialTextsView2.setSelection(n3);
        this.mHourRadialTextsView.invalidate();
        this.mMinuteRadialTextsView.initialize(context, arrstring3, null, this.mController, (RadialTextsView.SelectionValidator)cmgJ2S7ObbN8_6jdpEyHMW9HmA44, false);
        this.mMinuteRadialTextsView.setSelection(timepoint.getMinute());
        this.mMinuteRadialTextsView.invalidate();
        this.mSecondRadialTextsView.initialize(context, arrstring4, null, this.mController, (RadialTextsView.SelectionValidator)bXWPpilO8ALw5kugOdeVvK_cCZk3, false);
        this.mSecondRadialTextsView.setSelection(timepoint.getSecond());
        this.mSecondRadialTextsView.invalidate();
        this.mCurrentTime = timepoint;
        int n4 = 30 * (timepoint.getHour() % 12);
        this.mHourRadialSelectorView.initialize(context, this.mController, bl, true, n4, this.isHourInnerCircle(timepoint.getHour()));
        int n5 = 6 * timepoint.getMinute();
        this.mMinuteRadialSelectorView.initialize(context, this.mController, false, false, n5, false);
        int n6 = 6 * timepoint.getSecond();
        this.mSecondRadialSelectorView.initialize(context, this.mController, false, false, n6, false);
        this.mTimeInitialized = true;
    }

    public /* synthetic */ boolean lambda$initialize$0$RadialPickerLayout(int n) {
        Timepoint timepoint = new Timepoint(this.mCurrentTime.getHour(), this.mCurrentTime.getMinute(), n);
        return true ^ this.mController.isOutOfRange(timepoint, 2);
    }

    public /* synthetic */ boolean lambda$initialize$1$RadialPickerLayout(int n) {
        Timepoint timepoint = new Timepoint(this.mCurrentTime.getHour(), n, this.mCurrentTime.getSecond());
        return true ^ this.mController.isOutOfRange(timepoint, 1);
    }

    public /* synthetic */ boolean lambda$initialize$2$RadialPickerLayout(int n) {
        Timepoint timepoint = new Timepoint(n, this.mCurrentTime.getMinute(), this.mCurrentTime.getSecond());
        if (!this.mIs24HourMode && this.getIsCurrentlyAmOrPm() == 1) {
            timepoint.setPM();
        }
        if (!this.mIs24HourMode && this.getIsCurrentlyAmOrPm() == 0) {
            timepoint.setAM();
        }
        return true ^ this.mController.isOutOfRange(timepoint, 0);
    }

    public /* synthetic */ void lambda$onTouch$3$RadialPickerLayout() {
        this.mAmPmCirclesView.setAmOrPmPressed(this.mIsTouchingAmOrPm);
        this.mAmPmCirclesView.invalidate();
    }

    public /* synthetic */ void lambda$onTouch$4$RadialPickerLayout(Boolean[] arrboolean) {
        this.mDoingMove = true;
        this.mLastValueSelected = this.getTimeFromDegrees(this.mDownDegrees, arrboolean[0], false);
        this.mLastValueSelected = this.roundToValidTime(this.mLastValueSelected, this.getCurrentItemShowing());
        this.reselectSelector(this.mLastValueSelected, true, this.getCurrentItemShowing());
        this.mListener.onValueSelected(this.mLastValueSelected);
    }

    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (Build.VERSION.SDK_INT >= 21) {
            accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_BACKWARD);
            accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_FORWARD);
            return;
        }
        accessibilityNodeInfo.addAction(4096);
        accessibilityNodeInfo.addAction(8192);
    }

    public boolean onTouch(View view, MotionEvent motionEvent) {
        float f2 = motionEvent.getX();
        float f3 = motionEvent.getY();
        Boolean[] arrboolean = new Boolean[]{false};
        int n = motionEvent.getAction();
        if (n != 0) {
            if (n != 1) {
                int n2;
                if (n != 2) {
                    return false;
                }
                if (!this.mInputEnabled) {
                    Log.e((String)TAG, (String)"Input was disabled, but received ACTION_MOVE.");
                    return true;
                }
                float f4 = Math.abs((float)(f3 - this.mDownY));
                float f5 = Math.abs((float)(f2 - this.mDownX));
                if (!this.mDoingMove && f5 <= (float)(n2 = this.TOUCH_SLOP) && f4 <= (float)n2) {
                    return false;
                }
                int n3 = this.mIsTouchingAmOrPm;
                if (n3 != 0 && n3 != 1) {
                    if (this.mDownDegrees == -1) {
                        return false;
                    }
                    this.mDoingMove = true;
                    this.mHandler.removeCallbacksAndMessages(null);
                    int n4 = this.getDegreesFromCoords(f2, f3, true, arrboolean);
                    if (n4 != -1) {
                        Timepoint timepoint;
                        Timepoint timepoint2 = this.roundToValidTime(this.getTimeFromDegrees(n4, arrboolean[0], false), this.getCurrentItemShowing());
                        this.reselectSelector(timepoint2, true, this.getCurrentItemShowing());
                        if (!(timepoint2 == null || (timepoint = this.mLastValueSelected) != null && timepoint.equals(timepoint2))) {
                            this.mController.tryVibrate();
                            this.mLastValueSelected = timepoint2;
                            this.mListener.onValueSelected(timepoint2);
                        }
                    }
                    return true;
                }
                this.mHandler.removeCallbacksAndMessages(null);
                if (this.mAmPmCirclesView.getIsTouchingAmOrPm(f2, f3) != this.mIsTouchingAmOrPm) {
                    this.mAmPmCirclesView.setAmOrPmPressed(-1);
                    this.mAmPmCirclesView.invalidate();
                    this.mIsTouchingAmOrPm = -1;
                    return false;
                }
            } else {
                if (!this.mInputEnabled) {
                    Log.d((String)TAG, (String)"Input was disabled, but received ACTION_UP.");
                    this.mListener.enablePicker();
                    return true;
                }
                this.mHandler.removeCallbacksAndMessages(null);
                this.mDoingTouch = false;
                int n5 = this.mIsTouchingAmOrPm;
                if (n5 != 0 && n5 != 1) {
                    int n6;
                    if (this.mDownDegrees != -1 && (n6 = this.getDegreesFromCoords(f2, f3, this.mDoingMove, arrboolean)) != -1) {
                        Timepoint timepoint = this.roundToValidTime(this.getTimeFromDegrees(n6, arrboolean[0], true ^ this.mDoingMove), this.getCurrentItemShowing());
                        this.reselectSelector(timepoint, false, this.getCurrentItemShowing());
                        this.mCurrentTime = timepoint;
                        this.mListener.onValueSelected(timepoint);
                        this.mListener.advancePicker(this.getCurrentItemShowing());
                    }
                    this.mDoingMove = false;
                    return true;
                }
                int n7 = this.mAmPmCirclesView.getIsTouchingAmOrPm(f2, f3);
                this.mAmPmCirclesView.setAmOrPmPressed(-1);
                this.mAmPmCirclesView.invalidate();
                if (n7 == this.mIsTouchingAmOrPm) {
                    this.mAmPmCirclesView.setAmOrPm(n7);
                    if (this.getIsCurrentlyAmOrPm() != n7) {
                        Timepoint timepoint = new Timepoint(this.mCurrentTime);
                        int n8 = this.mIsTouchingAmOrPm;
                        if (n8 == 0) {
                            timepoint.setAM();
                        } else if (n8 == 1) {
                            timepoint.setPM();
                        }
                        Timepoint timepoint3 = this.roundToValidTime(timepoint, 0);
                        this.reselectSelector(timepoint3, false, 0);
                        this.mCurrentTime = timepoint3;
                        this.mListener.onValueSelected(timepoint3);
                    }
                }
                this.mIsTouchingAmOrPm = -1;
            }
            return false;
        }
        if (!this.mInputEnabled) {
            return true;
        }
        this.mDownX = f2;
        this.mDownY = f3;
        this.mLastValueSelected = null;
        this.mDoingMove = false;
        this.mDoingTouch = true;
        this.mIsTouchingAmOrPm = !this.mIs24HourMode && this.mController.getVersion() == TimePickerDialog.Version.VERSION_1 ? this.mAmPmCirclesView.getIsTouchingAmOrPm(f2, f3) : -1;
        int n9 = this.mIsTouchingAmOrPm;
        if (n9 != 0 && n9 != 1) {
            this.mDownDegrees = this.getDegreesFromCoords(f2, f3, this.mAccessibilityManager.isTouchExplorationEnabled(), arrboolean);
            Timepoint timepoint = this.getTimeFromDegrees(this.mDownDegrees, arrboolean[0], false);
            if (this.mController.isOutOfRange(timepoint, this.getCurrentItemShowing())) {
                this.mDownDegrees = -1;
            }
            if (this.mDownDegrees != -1) {
                this.mController.tryVibrate();
                this.mHandler.postDelayed((Runnable)new -$$Lambda$RadialPickerLayout$vSkvYp3CAof49a6RwiVMe9J530o(this, arrboolean), (long)this.TAP_TIMEOUT);
                return true;
            }
        } else {
            this.mController.tryVibrate();
            this.mDownDegrees = -1;
            this.mHandler.postDelayed((Runnable)new -$$Lambda$RadialPickerLayout$mY137mjWBbIWqSlNAtGzTCO2g6k(this), (long)this.TAP_TIMEOUT);
        }
        return true;
    }

    public boolean performAccessibilityAction(int n, Bundle bundle) {
        if (super.performAccessibilityAction(n, bundle)) {
            return true;
        }
        int n2 = 0;
        int n3 = n == 4096 ? 1 : (n == 8192 ? -1 : 0);
        if (n3 != 0) {
            int n4;
            int n5 = this.getCurrentlyShowingValue();
            int n6 = this.getCurrentItemShowing();
            int n7 = 6;
            if (n6 == 0) {
                n7 = 30;
                n5 %= 12;
            } else if (n6 != 1 && n6 != 2) {
                n7 = 0;
            }
            int n8 = RadialPickerLayout.snapOnly30s(n5 * n7, n3) / n7;
            if (n6 == 0) {
                if (this.mIs24HourMode) {
                    n4 = 23;
                    n2 = 0;
                } else {
                    n4 = 12;
                    n2 = 1;
                }
            } else {
                n4 = 55;
            }
            if (n8 > n4) {
                n8 = n2;
            } else if (n8 < n2) {
                n8 = n4;
            }
            Timepoint timepoint = n6 != 0 ? (n6 != 1 ? (n6 != 2 ? this.mCurrentTime : new Timepoint(this.mCurrentTime.getHour(), this.mCurrentTime.getMinute(), n8)) : new Timepoint(this.mCurrentTime.getHour(), n8, this.mCurrentTime.getSecond())) : new Timepoint(n8, this.mCurrentTime.getMinute(), this.mCurrentTime.getSecond());
            this.setItem(n6, timepoint);
            this.mListener.onValueSelected(timepoint);
            return true;
        }
        return false;
    }

    public void setAmOrPm(int n) {
        this.mAmPmCirclesView.setAmOrPm(n);
        this.mAmPmCirclesView.invalidate();
        Timepoint timepoint = new Timepoint(this.mCurrentTime);
        if (n == 0) {
            timepoint.setAM();
        } else if (n == 1) {
            timepoint.setPM();
        }
        Timepoint timepoint2 = this.roundToValidTime(timepoint, 0);
        this.reselectSelector(timepoint2, false, 0);
        this.mCurrentTime = timepoint2;
        this.mListener.onValueSelected(timepoint2);
    }

    public void setCurrentItemShowing(int n, boolean bl) {
        if (n != 0 && n != 1 && n != 2) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("TimePicker does not support view at index ");
            stringBuilder.append(n);
            Log.e((String)TAG, (String)stringBuilder.toString());
            return;
        }
        int n2 = this.getCurrentItemShowing();
        this.mCurrentItemShowing = n;
        this.reselectSelector(this.getTime(), true, n);
        if (bl && n != n2) {
            ObjectAnimator[] arrobjectAnimator = new ObjectAnimator[4];
            if (n == 1 && n2 == 0) {
                arrobjectAnimator[0] = this.mHourRadialTextsView.getDisappearAnimator();
                arrobjectAnimator[1] = this.mHourRadialSelectorView.getDisappearAnimator();
                arrobjectAnimator[2] = this.mMinuteRadialTextsView.getReappearAnimator();
                arrobjectAnimator[3] = this.mMinuteRadialSelectorView.getReappearAnimator();
            } else if (n == 0 && n2 == 1) {
                arrobjectAnimator[0] = this.mHourRadialTextsView.getReappearAnimator();
                arrobjectAnimator[1] = this.mHourRadialSelectorView.getReappearAnimator();
                arrobjectAnimator[2] = this.mMinuteRadialTextsView.getDisappearAnimator();
                arrobjectAnimator[3] = this.mMinuteRadialSelectorView.getDisappearAnimator();
            } else if (n == 1 && n2 == 2) {
                arrobjectAnimator[0] = this.mSecondRadialTextsView.getDisappearAnimator();
                arrobjectAnimator[1] = this.mSecondRadialSelectorView.getDisappearAnimator();
                arrobjectAnimator[2] = this.mMinuteRadialTextsView.getReappearAnimator();
                arrobjectAnimator[3] = this.mMinuteRadialSelectorView.getReappearAnimator();
            } else if (n == 0 && n2 == 2) {
                arrobjectAnimator[0] = this.mSecondRadialTextsView.getDisappearAnimator();
                arrobjectAnimator[1] = this.mSecondRadialSelectorView.getDisappearAnimator();
                arrobjectAnimator[2] = this.mHourRadialTextsView.getReappearAnimator();
                arrobjectAnimator[3] = this.mHourRadialSelectorView.getReappearAnimator();
            } else if (n == 2 && n2 == 1) {
                arrobjectAnimator[0] = this.mSecondRadialTextsView.getReappearAnimator();
                arrobjectAnimator[1] = this.mSecondRadialSelectorView.getReappearAnimator();
                arrobjectAnimator[2] = this.mMinuteRadialTextsView.getDisappearAnimator();
                arrobjectAnimator[3] = this.mMinuteRadialSelectorView.getDisappearAnimator();
            } else if (n == 2 && n2 == 0) {
                arrobjectAnimator[0] = this.mSecondRadialTextsView.getReappearAnimator();
                arrobjectAnimator[1] = this.mSecondRadialSelectorView.getReappearAnimator();
                arrobjectAnimator[2] = this.mHourRadialTextsView.getDisappearAnimator();
                arrobjectAnimator[3] = this.mHourRadialSelectorView.getDisappearAnimator();
            }
            if (arrobjectAnimator[0] != null && arrobjectAnimator[1] != null && arrobjectAnimator[2] != null && arrobjectAnimator[3] != null) {
                AnimatorSet animatorSet = this.mTransition;
                if (animatorSet != null && animatorSet.isRunning()) {
                    this.mTransition.end();
                }
                this.mTransition = new AnimatorSet();
                this.mTransition.playTogether((Animator[])arrobjectAnimator);
                this.mTransition.start();
                return;
            }
            this.transitionWithoutAnimation(n);
            return;
        }
        this.transitionWithoutAnimation(n);
    }

    public void setOnValueSelectedListener(OnValueSelectedListener onValueSelectedListener) {
        this.mListener = onValueSelectedListener;
    }

    public void setTime(Timepoint timepoint) {
        this.setItem(0, timepoint);
    }

    public boolean trySettingInputEnabled(boolean bl) {
        if (this.mDoingTouch && !bl) {
            return false;
        }
        this.mInputEnabled = bl;
        View view = this.mGrayBox;
        int n = 0;
        if (bl) {
            n = 4;
        }
        view.setVisibility(n);
        return true;
    }

    public static interface OnValueSelectedListener {
        public void advancePicker(int var1);

        public void enablePicker();

        public void onValueSelected(Timepoint var1);
    }

}

