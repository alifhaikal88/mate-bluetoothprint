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
 *  android.util.Log
 *  android.view.KeyCharacterMap
 *  android.view.KeyEvent
 *  android.view.LayoutInflater
 *  android.view.View
 *  android.view.View$OnClickListener
 *  android.view.View$OnKeyListener
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.widget.Button
 *  android.widget.RelativeLayout
 *  android.widget.RelativeLayout$LayoutParams
 *  android.widget.TextView
 *  androidx.appcompat.app.AppCompatDialogFragment
 *  androidx.core.content.ContextCompat
 *  androidx.core.content.res.ResourcesCompat
 *  androidx.fragment.app.FragmentActivity
 *  com.wdullaer.materialdatetimepicker.HapticFeedbackController
 *  com.wdullaer.materialdatetimepicker.Utils
 *  com.wdullaer.materialdatetimepicker.time.DefaultTimepointLimiter
 *  com.wdullaer.materialdatetimepicker.time.RadialPickerLayout
 *  com.wdullaer.materialdatetimepicker.time.RadialPickerLayout$OnValueSelectedListener
 *  com.wdullaer.materialdatetimepicker.time.TimePickerController
 *  com.wdullaer.materialdatetimepicker.time.TimePickerDialog$
 *  com.wdullaer.materialdatetimepicker.time.TimePickerDialog$$ExternalSyntheticLambda0
 *  com.wdullaer.materialdatetimepicker.time.TimePickerDialog$$ExternalSyntheticLambda1
 *  com.wdullaer.materialdatetimepicker.time.TimePickerDialog$$ExternalSyntheticLambda2
 *  com.wdullaer.materialdatetimepicker.time.TimePickerDialog$$ExternalSyntheticLambda3
 *  com.wdullaer.materialdatetimepicker.time.TimePickerDialog$$ExternalSyntheticLambda4
 *  com.wdullaer.materialdatetimepicker.time.TimePickerDialog$$ExternalSyntheticLambda5
 *  com.wdullaer.materialdatetimepicker.time.Timepoint
 *  com.wdullaer.materialdatetimepicker.time.Timepoint$TYPE
 *  com.wdullaer.materialdatetimepicker.time.TimepointLimiter
 *  java.io.Serializable
 *  java.lang.Boolean
 *  java.lang.CharSequence
 *  java.lang.Deprecated
 *  java.lang.Enum
 *  java.lang.Integer
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.text.DateFormatSymbols
 *  java.util.ArrayList
 *  java.util.Calendar
 *  java.util.Iterator
 *  java.util.Locale
 */
package com.wdullaer.materialdatetimepicker.time;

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
import android.util.Log;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatDialogFragment;
import androidx.core.content.ContextCompat;
import androidx.core.content.res.ResourcesCompat;
import androidx.fragment.app.FragmentActivity;
import com.wdullaer.materialdatetimepicker.HapticFeedbackController;
import com.wdullaer.materialdatetimepicker.R;
import com.wdullaer.materialdatetimepicker.Utils;
import com.wdullaer.materialdatetimepicker.time.DefaultTimepointLimiter;
import com.wdullaer.materialdatetimepicker.time.RadialPickerLayout;
import com.wdullaer.materialdatetimepicker.time.TimePickerController;
import com.wdullaer.materialdatetimepicker.time.TimePickerDialog$;
import com.wdullaer.materialdatetimepicker.time.Timepoint;
import com.wdullaer.materialdatetimepicker.time.TimepointLimiter;
import java.io.Serializable;
import java.text.DateFormatSymbols;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.Locale;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public class TimePickerDialog
extends AppCompatDialogFragment
implements RadialPickerLayout.OnValueSelectedListener,
TimePickerController {
    public static final int AM = 0;
    public static final int HOUR_INDEX = 0;
    private static final String KEY_ACCENT = "accent";
    private static final String KEY_CANCEL_COLOR = "cancel_color";
    private static final String KEY_CANCEL_RESID = "cancel_resid";
    private static final String KEY_CANCEL_STRING = "cancel_string";
    private static final String KEY_CURRENT_ITEM_SHOWING = "current_item_showing";
    private static final String KEY_DISMISS = "dismiss";
    private static final String KEY_ENABLE_MINUTES = "enable_minutes";
    private static final String KEY_ENABLE_SECONDS = "enable_seconds";
    private static final String KEY_INITIAL_TIME = "initial_time";
    private static final String KEY_IN_KB_MODE = "in_kb_mode";
    private static final String KEY_IS_24_HOUR_VIEW = "is_24_hour_view";
    private static final String KEY_LOCALE = "locale";
    private static final String KEY_OK_COLOR = "ok_color";
    private static final String KEY_OK_RESID = "ok_resid";
    private static final String KEY_OK_STRING = "ok_string";
    private static final String KEY_THEME_DARK = "theme_dark";
    private static final String KEY_THEME_DARK_CHANGED = "theme_dark_changed";
    private static final String KEY_TIMEPOINTLIMITER = "timepoint_limiter";
    private static final String KEY_TITLE = "dialog_title";
    private static final String KEY_TYPED_TIMES = "typed_times";
    private static final String KEY_VERSION = "version";
    private static final String KEY_VIBRATE = "vibrate";
    public static final int MINUTE_INDEX = 1;
    public static final int PM = 1;
    private static final int PULSE_ANIMATOR_DELAY = 300;
    public static final int SECOND_INDEX = 2;
    private static final String TAG = "TimePickerDialog";
    private Integer mAccentColor = null;
    private boolean mAllowAutoAdvance;
    private int mAmKeyCode;
    private View mAmPmLayout;
    private String mAmText;
    private TextView mAmTextView;
    private OnTimeSetListener mCallback;
    private Button mCancelButton;
    private Integer mCancelColor = null;
    private int mCancelResid;
    private String mCancelString;
    private DefaultTimepointLimiter mDefaultLimiter;
    private String mDeletedKeyFormat;
    private boolean mDismissOnPause;
    private String mDoublePlaceholderText;
    private boolean mEnableMinutes;
    private boolean mEnableSeconds;
    private HapticFeedbackController mHapticFeedbackController;
    private String mHourPickerDescription;
    private TextView mHourSpaceView;
    private TextView mHourView;
    private boolean mInKbMode;
    private Timepoint mInitialTime;
    private boolean mIs24HourMode;
    private Node mLegalTimesTree;
    private TimepointLimiter mLimiter;
    private Locale mLocale;
    private String mMinutePickerDescription;
    private TextView mMinuteSpaceView;
    private TextView mMinuteView;
    private Button mOkButton;
    private Integer mOkColor = null;
    private int mOkResid;
    private String mOkString;
    private DialogInterface.OnCancelListener mOnCancelListener;
    private DialogInterface.OnDismissListener mOnDismissListener;
    private char mPlaceholderText;
    private int mPmKeyCode;
    private String mPmText;
    private TextView mPmTextView;
    private String mSecondPickerDescription;
    private TextView mSecondSpaceView;
    private TextView mSecondView;
    private String mSelectHours;
    private String mSelectMinutes;
    private String mSelectSeconds;
    private int mSelectedColor;
    private boolean mThemeDark;
    private boolean mThemeDarkChanged;
    private RadialPickerLayout mTimePicker;
    private String mTitle;
    private ArrayList<Integer> mTypedTimes;
    private int mUnselectedColor;
    private Version mVersion;
    private boolean mVibrate;

    public TimePickerDialog() {
        DefaultTimepointLimiter defaultTimepointLimiter;
        this.mDefaultLimiter = defaultTimepointLimiter = new DefaultTimepointLimiter();
        this.mLimiter = defaultTimepointLimiter;
        this.mLocale = Locale.getDefault();
    }

    private boolean addKeyIfLegal(int n) {
        boolean bl = this.mEnableMinutes;
        int n2 = bl && !this.mEnableSeconds ? 4 : 6;
        if (!bl && !this.mEnableSeconds) {
            n2 = 2;
        }
        if (this.mIs24HourMode && this.mTypedTimes.size() == n2 || !this.mIs24HourMode && this.isTypedTimeFullyLegal()) {
            return false;
        }
        this.mTypedTimes.add((Object)n);
        if (!this.isTypedTimeLegalSoFar()) {
            this.deleteLastTypedKey();
            return false;
        }
        int n3 = TimePickerDialog.getValFromKeyCode(n);
        RadialPickerLayout radialPickerLayout = this.mTimePicker;
        Locale locale = this.mLocale;
        Object[] arrobject = new Object[]{n3};
        Utils.tryAccessibilityAnnounce((View)radialPickerLayout, (CharSequence)String.format((Locale)locale, (String)"%d", (Object[])arrobject));
        if (this.isTypedTimeFullyLegal()) {
            if (!this.mIs24HourMode && this.mTypedTimes.size() <= n2 - 1) {
                ArrayList<Integer> arrayList = this.mTypedTimes;
                arrayList.add(arrayList.size() - 1, (Object)7);
                ArrayList<Integer> arrayList2 = this.mTypedTimes;
                arrayList2.add(arrayList2.size() - 1, (Object)7);
            }
            this.mOkButton.setEnabled(true);
        }
        return true;
    }

    private int deleteLastTypedKey() {
        ArrayList<Integer> arrayList = this.mTypedTimes;
        int n = (Integer)arrayList.remove(-1 + arrayList.size());
        if (!this.isTypedTimeFullyLegal()) {
            this.mOkButton.setEnabled(false);
        }
        return n;
    }

    private void finishKbMode(boolean bl) {
        Boolean bl2 = false;
        this.mInKbMode = false;
        if (!this.mTypedTimes.isEmpty()) {
            int[] arrn = this.getEnteredTime(new Boolean[]{bl2, bl2, bl2});
            this.mTimePicker.setTime(new Timepoint(arrn[0], arrn[1], arrn[2]));
            if (!this.mIs24HourMode) {
                this.mTimePicker.setAmOrPm(arrn[3]);
            }
            this.mTypedTimes.clear();
        }
        if (bl) {
            this.updateDisplay(false);
            this.mTimePicker.trySettingInputEnabled(true);
        }
    }

    private void generateLegalTimesTree() {
        this.mLegalTimesTree = new Node(new int[0]);
        boolean bl = this.mEnableMinutes;
        if (!bl && this.mIs24HourMode) {
            Node node = new Node(7, 8);
            this.mLegalTimesTree.addChild(node);
            node.addChild(new Node(7, 8, 9, 10, 11, 12, 13, 14, 15, 16));
            Node node2 = new Node(9);
            this.mLegalTimesTree.addChild(node2);
            node2.addChild(new Node(7, 8, 9, 10));
            return;
        }
        if (!bl && !this.mIs24HourMode) {
            int[] arrn = new int[]{this.getAmOrPmKeyCode(0), this.getAmOrPmKeyCode(1)};
            Node node = new Node(arrn);
            Node node3 = new Node(8);
            this.mLegalTimesTree.addChild(node3);
            node3.addChild(node);
            Node node4 = new Node(7, 8, 9);
            node3.addChild(node4);
            node4.addChild(node);
            Node node5 = new Node(9, 10, 11, 12, 13, 14, 15, 16);
            this.mLegalTimesTree.addChild(node5);
            node5.addChild(node);
            return;
        }
        if (this.mIs24HourMode) {
            Node node = new Node(7, 8, 9, 10, 11, 12);
            Node node6 = new Node(7, 8, 9, 10, 11, 12, 13, 14, 15, 16);
            node.addChild(node6);
            if (this.mEnableSeconds) {
                Node node7 = new Node(7, 8, 9, 10, 11, 12);
                node7.addChild(new Node(7, 8, 9, 10, 11, 12, 13, 14, 15, 16));
                node6.addChild(node7);
            }
            Node node8 = new Node(7, 8);
            this.mLegalTimesTree.addChild(node8);
            Node node9 = new Node(7, 8, 9, 10, 11, 12);
            node8.addChild(node9);
            node9.addChild(node);
            node9.addChild(new Node(13, 14, 15, 16));
            Node node10 = new Node(13, 14, 15, 16);
            node8.addChild(node10);
            node10.addChild(node);
            Node node11 = new Node(9);
            this.mLegalTimesTree.addChild(node11);
            Node node12 = new Node(7, 8, 9, 10);
            node11.addChild(node12);
            node12.addChild(node);
            Node node13 = new Node(11, 12);
            node11.addChild(node13);
            node13.addChild(node6);
            Node node14 = new Node(10, 11, 12, 13, 14, 15, 16);
            this.mLegalTimesTree.addChild(node14);
            node14.addChild(node);
            return;
        }
        int[] arrn = new int[]{this.getAmOrPmKeyCode(0), this.getAmOrPmKeyCode(1)};
        Node node = new Node(arrn);
        Node node15 = new Node(7, 8, 9, 10, 11, 12);
        Node node16 = new Node(7, 8, 9, 10, 11, 12, 13, 14, 15, 16);
        node16.addChild(node);
        node15.addChild(node16);
        Node node17 = new Node(8);
        this.mLegalTimesTree.addChild(node17);
        node17.addChild(node);
        Node node18 = new Node(7, 8, 9);
        node17.addChild(node18);
        node18.addChild(node);
        Node node19 = new Node(7, 8, 9, 10, 11, 12);
        node18.addChild(node19);
        node19.addChild(node);
        Node node20 = new Node(7, 8, 9, 10, 11, 12, 13, 14, 15, 16);
        node19.addChild(node20);
        node20.addChild(node);
        if (this.mEnableSeconds) {
            node20.addChild(node15);
        }
        Node node21 = new Node(13, 14, 15, 16);
        node18.addChild(node21);
        node21.addChild(node);
        if (this.mEnableSeconds) {
            node21.addChild(node15);
        }
        Node node22 = new Node(10, 11, 12);
        node17.addChild(node22);
        Node node23 = new Node(7, 8, 9, 10, 11, 12, 13, 14, 15, 16);
        node22.addChild(node23);
        node23.addChild(node);
        if (this.mEnableSeconds) {
            node23.addChild(node15);
        }
        Node node24 = new Node(9, 10, 11, 12, 13, 14, 15, 16);
        this.mLegalTimesTree.addChild(node24);
        node24.addChild(node);
        Node node25 = new Node(7, 8, 9, 10, 11, 12);
        node24.addChild(node25);
        Node node26 = new Node(7, 8, 9, 10, 11, 12, 13, 14, 15, 16);
        node25.addChild(node26);
        node26.addChild(node);
        if (this.mEnableSeconds) {
            node26.addChild(node15);
        }
    }

    private int getAmOrPmKeyCode(int n) {
        if (this.mAmKeyCode == -1 || this.mPmKeyCode == -1) {
            KeyCharacterMap keyCharacterMap = KeyCharacterMap.load((int)-1);
            for (int i = 0; i < Math.max((int)this.mAmText.length(), (int)this.mPmText.length()); ++i) {
                char c;
                char c2 = this.mAmText.toLowerCase(this.mLocale).charAt(i);
                if (c2 == (c = this.mPmText.toLowerCase(this.mLocale).charAt(i))) continue;
                KeyEvent[] arrkeyEvent = keyCharacterMap.getEvents(new char[]{c2, c});
                if (arrkeyEvent != null && arrkeyEvent.length == 4) {
                    this.mAmKeyCode = arrkeyEvent[0].getKeyCode();
                    this.mPmKeyCode = arrkeyEvent[2].getKeyCode();
                    break;
                }
                Log.e((String)TAG, (String)"Unable to find keycodes for AM and PM.");
                break;
            }
        }
        if (n == 0) {
            return this.mAmKeyCode;
        }
        if (n == 1) {
            return this.mPmKeyCode;
        }
        return -1;
    }

    private int[] getEnteredTime(Boolean[] arrboolean) {
        int n;
        int n2;
        boolean bl = this.mIs24HourMode;
        int n3 = -1;
        Boolean bl2 = true;
        if (!bl && this.isTypedTimeFullyLegal()) {
            ArrayList<Integer> arrayList = this.mTypedTimes;
            int n4 = (Integer)arrayList.get(arrayList.size() - 1);
            n2 = n4 == this.getAmOrPmKeyCode(0) ? 0 : (n4 == this.getAmOrPmKeyCode(1) ? 1 : -1);
            n = 2;
        } else {
            n2 = -1;
            n = 1;
        }
        int n5 = this.mEnableSeconds ? 2 : 0;
        int n6 = -1;
        int n7 = 0;
        for (int i = n; i <= this.mTypedTimes.size(); ++i) {
            int n8;
            int n9;
            block17 : {
                block16 : {
                    block15 : {
                        ArrayList<Integer> arrayList = this.mTypedTimes;
                        n9 = TimePickerDialog.getValFromKeyCode((Integer)arrayList.get(arrayList.size() - i));
                        if (this.mEnableSeconds) {
                            if (i == n) {
                                n7 = n9;
                            } else if (i == n + 1) {
                                n7 += n9 * 10;
                                if (n9 == 0) {
                                    arrboolean[2] = bl2;
                                }
                            }
                        }
                        if (!this.mEnableMinutes) break block15;
                        int n10 = n + n5;
                        if (i == n10) {
                            n6 = n9;
                            continue;
                        }
                        if (i == n10 + 1) {
                            n6 += n9 * 10;
                            if (n9 != 0) continue;
                            arrboolean[1] = bl2;
                            continue;
                        }
                        if (i != n10 + 2) {
                            if (i != n10 + 3) continue;
                            n3 += n9 * 10;
                            if (n9 != 0) continue;
                            arrboolean[0] = bl2;
                            continue;
                        }
                        break block16;
                    }
                    n8 = n + n5;
                    if (i != n8) break block17;
                }
                n3 = n9;
                continue;
            }
            if (i != n8 + 1) continue;
            n3 += n9 * 10;
            if (n9 != 0) continue;
            arrboolean[0] = bl2;
        }
        return new int[]{n3, n6, n7, n2};
    }

    private static int getValFromKeyCode(int n) {
        switch (n) {
            default: {
                return -1;
            }
            case 16: {
                return 9;
            }
            case 15: {
                return 8;
            }
            case 14: {
                return 7;
            }
            case 13: {
                return 6;
            }
            case 12: {
                return 5;
            }
            case 11: {
                return 4;
            }
            case 10: {
                return 3;
            }
            case 9: {
                return 2;
            }
            case 8: {
                return 1;
            }
            case 7: 
        }
        return 0;
    }

    private boolean isTypedTimeFullyLegal() {
        boolean bl = this.mIs24HourMode;
        boolean bl2 = true;
        Boolean bl3 = false;
        if (bl) {
            Boolean[] arrboolean = new Boolean[3];
            arrboolean[0] = bl3;
            arrboolean[bl2] = bl3;
            arrboolean[2] = bl3;
            int[] arrn = this.getEnteredTime(arrboolean);
            if (arrn[0] >= 0 && arrn[bl2] >= 0 && arrn[bl2] < 60 && arrn[2] >= 0 && arrn[2] < 60) {
                return bl2;
            }
            return false;
        }
        if (!this.mTypedTimes.contains((Object)this.getAmOrPmKeyCode(0))) {
            if (this.mTypedTimes.contains((Object)this.getAmOrPmKeyCode((int)bl2))) {
                return bl2;
            }
            bl2 = false;
        }
        return bl2;
    }

    private boolean isTypedTimeLegalSoFar() {
        Node node = this.mLegalTimesTree;
        Iterator iterator = this.mTypedTimes.iterator();
        while (iterator.hasNext()) {
            if ((node = node.canReach((Integer)iterator.next())) != null) continue;
            return false;
        }
        return true;
    }

    public static TimePickerDialog newInstance(OnTimeSetListener onTimeSetListener, int n, int n2, int n3, boolean bl) {
        TimePickerDialog timePickerDialog = new TimePickerDialog();
        timePickerDialog.initialize(onTimeSetListener, n, n2, n3, bl);
        return timePickerDialog;
    }

    public static TimePickerDialog newInstance(OnTimeSetListener onTimeSetListener, int n, int n2, boolean bl) {
        return TimePickerDialog.newInstance(onTimeSetListener, n, n2, 0, bl);
    }

    public static TimePickerDialog newInstance(OnTimeSetListener onTimeSetListener, boolean bl) {
        Calendar calendar = Calendar.getInstance();
        return TimePickerDialog.newInstance(onTimeSetListener, calendar.get(11), calendar.get(12), bl);
    }

    private boolean processKeyUp(int n) {
        block21 : {
            block19 : {
                block20 : {
                    block18 : {
                        if (n != 61) break block18;
                        if (this.mInKbMode) {
                            if (this.isTypedTimeFullyLegal()) {
                                this.finishKbMode(true);
                            }
                            return true;
                        }
                        break block19;
                    }
                    if (n == 66) {
                        OnTimeSetListener onTimeSetListener;
                        if (this.mInKbMode) {
                            if (!this.isTypedTimeFullyLegal()) {
                                return true;
                            }
                            this.finishKbMode(false);
                        }
                        if ((onTimeSetListener = this.mCallback) != null) {
                            onTimeSetListener.onTimeSet(this, this.mTimePicker.getHours(), this.mTimePicker.getMinutes(), this.mTimePicker.getSeconds());
                        }
                        this.dismiss();
                        return true;
                    }
                    if (n != 67) break block20;
                    if (this.mInKbMode && !this.mTypedTimes.isEmpty()) {
                        String string2;
                        int n2 = this.deleteLastTypedKey();
                        if (n2 == this.getAmOrPmKeyCode(0)) {
                            string2 = this.mAmText;
                        } else if (n2 == this.getAmOrPmKeyCode(1)) {
                            string2 = this.mPmText;
                        } else {
                            Locale locale = this.mLocale;
                            Object[] arrobject = new Object[]{TimePickerDialog.getValFromKeyCode(n2)};
                            string2 = String.format((Locale)locale, (String)"%d", (Object[])arrobject);
                        }
                        Utils.tryAccessibilityAnnounce((View)this.mTimePicker, (CharSequence)String.format((String)this.mDeletedKeyFormat, (Object[])new Object[]{string2}));
                        this.updateDisplay(true);
                        return false;
                    }
                    break block19;
                }
                if (n == 7 || n == 8 || n == 9 || n == 10 || n == 11 || n == 12 || n == 13 || n == 14 || n == 15 || n == 16 || !this.mIs24HourMode && (n == this.getAmOrPmKeyCode(0) || n == this.getAmOrPmKeyCode(1))) break block21;
            }
            return false;
        }
        if (!this.mInKbMode) {
            if (this.mTimePicker == null) {
                Log.e((String)TAG, (String)"Unable to initiate keyboard mode, TimePicker was null.");
                return true;
            }
            this.mTypedTimes.clear();
            this.tryStartingKbMode(n);
            return true;
        }
        if (this.addKeyIfLegal(n)) {
            this.updateDisplay(false);
        }
        return true;
    }

    private Timepoint roundToNearest(Timepoint timepoint) {
        return this.roundToNearest(timepoint, null);
    }

    private void setCurrentItemShowing(int n, boolean bl, boolean bl2, boolean bl3) {
        TextView textView;
        this.mTimePicker.setCurrentItemShowing(n, bl);
        if (n != 0) {
            if (n != 1) {
                int n2 = this.mTimePicker.getSeconds();
                RadialPickerLayout radialPickerLayout = this.mTimePicker;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(this.mSecondPickerDescription);
                stringBuilder.append(": ");
                stringBuilder.append(n2);
                radialPickerLayout.setContentDescription((CharSequence)stringBuilder.toString());
                if (bl3) {
                    Utils.tryAccessibilityAnnounce((View)this.mTimePicker, (CharSequence)this.mSelectSeconds);
                }
                textView = this.mSecondView;
            } else {
                int n3 = this.mTimePicker.getMinutes();
                RadialPickerLayout radialPickerLayout = this.mTimePicker;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(this.mMinutePickerDescription);
                stringBuilder.append(": ");
                stringBuilder.append(n3);
                radialPickerLayout.setContentDescription((CharSequence)stringBuilder.toString());
                if (bl3) {
                    Utils.tryAccessibilityAnnounce((View)this.mTimePicker, (CharSequence)this.mSelectMinutes);
                }
                textView = this.mMinuteView;
            }
        } else {
            int n4 = this.mTimePicker.getHours();
            if (!this.mIs24HourMode) {
                n4 %= 12;
            }
            RadialPickerLayout radialPickerLayout = this.mTimePicker;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(this.mHourPickerDescription);
            stringBuilder.append(": ");
            stringBuilder.append(n4);
            radialPickerLayout.setContentDescription((CharSequence)stringBuilder.toString());
            if (bl3) {
                Utils.tryAccessibilityAnnounce((View)this.mTimePicker, (CharSequence)this.mSelectHours);
            }
            textView = this.mHourView;
        }
        int n5 = n == 0 ? this.mSelectedColor : this.mUnselectedColor;
        int n6 = n == 1 ? this.mSelectedColor : this.mUnselectedColor;
        int n7 = n == 2 ? this.mSelectedColor : this.mUnselectedColor;
        this.mHourView.setTextColor(n5);
        this.mMinuteView.setTextColor(n6);
        this.mSecondView.setTextColor(n7);
        ObjectAnimator objectAnimator = Utils.getPulseAnimator((View)textView, (float)0.85f, (float)1.1f);
        if (bl2) {
            objectAnimator.setStartDelay(300L);
        }
        objectAnimator.start();
    }

    private void setHour(int n, boolean bl) {
        boolean bl2 = this.mIs24HourMode;
        String string2 = "%d";
        if (bl2) {
            string2 = "%02d";
        } else if ((n %= 12) == 0) {
            n = 12;
        }
        Locale locale = this.mLocale;
        Object[] arrobject = new Object[]{n};
        String string3 = String.format((Locale)locale, (String)string2, (Object[])arrobject);
        this.mHourView.setText((CharSequence)string3);
        this.mHourSpaceView.setText((CharSequence)string3);
        if (bl) {
            Utils.tryAccessibilityAnnounce((View)this.mTimePicker, (CharSequence)string3);
        }
    }

    private void setMinute(int n) {
        if (n == 60) {
            n = 0;
        }
        Locale locale = this.mLocale;
        Object[] arrobject = new Object[]{n};
        String string2 = String.format((Locale)locale, (String)"%02d", (Object[])arrobject);
        Utils.tryAccessibilityAnnounce((View)this.mTimePicker, (CharSequence)string2);
        this.mMinuteView.setText((CharSequence)string2);
        this.mMinuteSpaceView.setText((CharSequence)string2);
    }

    private void setSecond(int n) {
        if (n == 60) {
            n = 0;
        }
        Locale locale = this.mLocale;
        Object[] arrobject = new Object[]{n};
        String string2 = String.format((Locale)locale, (String)"%02d", (Object[])arrobject);
        Utils.tryAccessibilityAnnounce((View)this.mTimePicker, (CharSequence)string2);
        this.mSecondView.setText((CharSequence)string2);
        this.mSecondSpaceView.setText((CharSequence)string2);
    }

    private void tryStartingKbMode(int n) {
        if (this.mTimePicker.trySettingInputEnabled(false) && (n == -1 || this.addKeyIfLegal(n))) {
            this.mInKbMode = true;
            this.mOkButton.setEnabled(false);
            this.updateDisplay(false);
        }
    }

    private void updateAmPmDisplay(int n) {
        if (this.mVersion == Version.VERSION_2) {
            if (n == 0) {
                this.mAmTextView.setTextColor(this.mSelectedColor);
                this.mPmTextView.setTextColor(this.mUnselectedColor);
                Utils.tryAccessibilityAnnounce((View)this.mTimePicker, (CharSequence)this.mAmText);
                return;
            }
            this.mAmTextView.setTextColor(this.mUnselectedColor);
            this.mPmTextView.setTextColor(this.mSelectedColor);
            Utils.tryAccessibilityAnnounce((View)this.mTimePicker, (CharSequence)this.mPmText);
            return;
        }
        if (n == 0) {
            this.mPmTextView.setText((CharSequence)this.mAmText);
            Utils.tryAccessibilityAnnounce((View)this.mTimePicker, (CharSequence)this.mAmText);
            this.mPmTextView.setContentDescription((CharSequence)this.mAmText);
            return;
        }
        if (n == 1) {
            this.mPmTextView.setText((CharSequence)this.mPmText);
            Utils.tryAccessibilityAnnounce((View)this.mTimePicker, (CharSequence)this.mPmText);
            this.mPmTextView.setContentDescription((CharSequence)this.mPmText);
            return;
        }
        this.mPmTextView.setText((CharSequence)this.mDoublePlaceholderText);
    }

    private void updateDisplay(boolean bl) {
        String string2;
        String string3;
        String string4;
        Boolean bl2 = false;
        if (!bl && this.mTypedTimes.isEmpty()) {
            int n = this.mTimePicker.getHours();
            int n2 = this.mTimePicker.getMinutes();
            int n3 = this.mTimePicker.getSeconds();
            this.setHour(n, true);
            this.setMinute(n2);
            this.setSecond(n3);
            if (!this.mIs24HourMode) {
                int n4 = n < 12 ? 0 : 1;
                this.updateAmPmDisplay(n4);
            }
            this.setCurrentItemShowing(this.mTimePicker.getCurrentItemShowing(), true, true, true);
            this.mOkButton.setEnabled(true);
            return;
        }
        Boolean[] arrboolean = new Boolean[]{bl2, bl2, bl2};
        int[] arrn = this.getEnteredTime(arrboolean);
        boolean bl3 = arrboolean[0];
        String string5 = "%02d";
        String string6 = bl3 ? string5 : "%2d";
        String string7 = arrboolean[1] != false ? string5 : "%2d";
        if (!arrboolean[1].booleanValue()) {
            string5 = "%2d";
        }
        if (arrn[0] == -1) {
            string3 = this.mDoublePlaceholderText;
        } else {
            Object[] arrobject = new Object[]{arrn[0]};
            string3 = String.format((String)string6, (Object[])arrobject).replace(' ', this.mPlaceholderText);
        }
        if (arrn[1] == -1) {
            string2 = this.mDoublePlaceholderText;
        } else {
            Object[] arrobject = new Object[]{arrn[1]};
            string2 = String.format((String)string7, (Object[])arrobject).replace(' ', this.mPlaceholderText);
        }
        if (arrn[2] == -1) {
            string4 = this.mDoublePlaceholderText;
        } else {
            Object[] arrobject = new Object[]{arrn[1]};
            string4 = String.format((String)string5, (Object[])arrobject).replace(' ', this.mPlaceholderText);
        }
        this.mHourView.setText((CharSequence)string3);
        this.mHourSpaceView.setText((CharSequence)string3);
        this.mHourView.setTextColor(this.mUnselectedColor);
        this.mMinuteView.setText((CharSequence)string2);
        this.mMinuteSpaceView.setText((CharSequence)string2);
        this.mMinuteView.setTextColor(this.mUnselectedColor);
        this.mSecondView.setText((CharSequence)string4);
        this.mSecondSpaceView.setText((CharSequence)string4);
        this.mSecondView.setTextColor(this.mUnselectedColor);
        if (!this.mIs24HourMode) {
            this.updateAmPmDisplay(arrn[3]);
        }
    }

    public void advancePicker(int n) {
        if (!this.mAllowAutoAdvance) {
            return;
        }
        if (n == 0 && this.mEnableMinutes) {
            this.setCurrentItemShowing(1, true, true, false);
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(this.mSelectHours);
            stringBuilder.append(". ");
            stringBuilder.append(this.mTimePicker.getMinutes());
            String string2 = stringBuilder.toString();
            Utils.tryAccessibilityAnnounce((View)this.mTimePicker, (CharSequence)string2);
            return;
        }
        if (n == 1 && this.mEnableSeconds) {
            this.setCurrentItemShowing(2, true, true, false);
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(this.mSelectMinutes);
            stringBuilder.append(". ");
            stringBuilder.append(this.mTimePicker.getSeconds());
            String string3 = stringBuilder.toString();
            Utils.tryAccessibilityAnnounce((View)this.mTimePicker, (CharSequence)string3);
        }
    }

    public void dismissOnPause(boolean bl) {
        this.mDismissOnPause = bl;
    }

    public void enableMinutes(boolean bl) {
        if (!bl) {
            this.mEnableSeconds = false;
        }
        this.mEnableMinutes = bl;
    }

    public void enablePicker() {
        if (!this.isTypedTimeFullyLegal()) {
            this.mTypedTimes.clear();
        }
        this.finishKbMode(true);
    }

    public void enableSeconds(boolean bl) {
        if (bl) {
            this.mEnableMinutes = true;
        }
        this.mEnableSeconds = bl;
    }

    public int getAccentColor() {
        return this.mAccentColor;
    }

    public OnTimeSetListener getOnTimeSetListener() {
        return this.mCallback;
    }

    Timepoint.TYPE getPickerResolution() {
        if (this.mEnableSeconds) {
            return Timepoint.TYPE.SECOND;
        }
        if (this.mEnableMinutes) {
            return Timepoint.TYPE.MINUTE;
        }
        return Timepoint.TYPE.HOUR;
    }

    public Timepoint getSelectedTime() {
        return this.mTimePicker.getTime();
    }

    public String getTitle() {
        return this.mTitle;
    }

    public Version getVersion() {
        return this.mVersion;
    }

    public void initialize(OnTimeSetListener onTimeSetListener, int n, int n2, int n3, boolean bl) {
        this.mCallback = onTimeSetListener;
        this.mInitialTime = new Timepoint(n, n2, n3);
        this.mIs24HourMode = bl;
        this.mInKbMode = false;
        this.mTitle = "";
        this.mThemeDark = false;
        this.mThemeDarkChanged = false;
        this.mVibrate = true;
        this.mDismissOnPause = false;
        this.mEnableSeconds = false;
        this.mEnableMinutes = true;
        this.mOkResid = R.string.mdtp_ok;
        this.mCancelResid = R.string.mdtp_cancel;
        Version version = Build.VERSION.SDK_INT < 23 ? Version.VERSION_1 : Version.VERSION_2;
        this.mVersion = version;
        this.mTimePicker = null;
    }

    public boolean is24HourMode() {
        return this.mIs24HourMode;
    }

    public boolean isAmDisabled() {
        return this.mLimiter.isAmDisabled();
    }

    public boolean isOutOfRange(Timepoint timepoint) {
        return this.isOutOfRange(timepoint, 2);
    }

    public boolean isOutOfRange(Timepoint timepoint, int n) {
        return this.mLimiter.isOutOfRange(timepoint, n, this.getPickerResolution());
    }

    public boolean isPmDisabled() {
        return this.mLimiter.isPmDisabled();
    }

    public boolean isThemeDark() {
        return this.mThemeDark;
    }

    public /* synthetic */ void lambda$onCreateView$0$com-wdullaer-materialdatetimepicker-time-TimePickerDialog(View view) {
        this.setCurrentItemShowing(0, true, false, true);
        this.tryVibrate();
    }

    public /* synthetic */ void lambda$onCreateView$1$com-wdullaer-materialdatetimepicker-time-TimePickerDialog(View view) {
        this.setCurrentItemShowing(1, true, false, true);
        this.tryVibrate();
    }

    public /* synthetic */ void lambda$onCreateView$2$com-wdullaer-materialdatetimepicker-time-TimePickerDialog(View view) {
        this.setCurrentItemShowing(2, true, false, true);
        this.tryVibrate();
    }

    public /* synthetic */ void lambda$onCreateView$3$com-wdullaer-materialdatetimepicker-time-TimePickerDialog(View view) {
        if (this.mInKbMode && this.isTypedTimeFullyLegal()) {
            this.finishKbMode(false);
        } else {
            this.tryVibrate();
        }
        this.notifyOnDateListener();
        this.dismiss();
    }

    public /* synthetic */ void lambda$onCreateView$4$com-wdullaer-materialdatetimepicker-time-TimePickerDialog(View view) {
        this.tryVibrate();
        if (this.getDialog() != null) {
            this.getDialog().cancel();
        }
    }

    public /* synthetic */ void lambda$onCreateView$5$com-wdullaer-materialdatetimepicker-time-TimePickerDialog(View view) {
        if (!this.isAmDisabled()) {
            if (this.isPmDisabled()) {
                return;
            }
            this.tryVibrate();
            int n = this.mTimePicker.getIsCurrentlyAmOrPm();
            if (n == 0) {
                n = 1;
            } else if (n == 1) {
                n = 0;
            }
            this.mTimePicker.setAmOrPm(n);
        }
    }

    public void notifyOnDateListener() {
        OnTimeSetListener onTimeSetListener = this.mCallback;
        if (onTimeSetListener != null) {
            onTimeSetListener.onTimeSet(this, this.mTimePicker.getHours(), this.mTimePicker.getMinutes(), this.mTimePicker.getSeconds());
        }
    }

    public void onCancel(DialogInterface dialogInterface) {
        super.onCancel(dialogInterface);
        DialogInterface.OnCancelListener onCancelListener = this.mOnCancelListener;
        if (onCancelListener != null) {
            onCancelListener.onCancel(dialogInterface);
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
        this.setStyle(1, 0);
        if (bundle != null && bundle.containsKey(KEY_INITIAL_TIME) && bundle.containsKey(KEY_IS_24_HOUR_VIEW)) {
            this.mInitialTime = (Timepoint)bundle.getParcelable(KEY_INITIAL_TIME);
            this.mIs24HourMode = bundle.getBoolean(KEY_IS_24_HOUR_VIEW);
            this.mInKbMode = bundle.getBoolean(KEY_IN_KB_MODE);
            this.mTitle = bundle.getString(KEY_TITLE);
            this.mThemeDark = bundle.getBoolean(KEY_THEME_DARK);
            this.mThemeDarkChanged = bundle.getBoolean(KEY_THEME_DARK_CHANGED);
            if (bundle.containsKey(KEY_ACCENT)) {
                this.mAccentColor = bundle.getInt(KEY_ACCENT);
            }
            this.mVibrate = bundle.getBoolean(KEY_VIBRATE);
            this.mDismissOnPause = bundle.getBoolean(KEY_DISMISS);
            this.mEnableSeconds = bundle.getBoolean(KEY_ENABLE_SECONDS);
            this.mEnableMinutes = bundle.getBoolean(KEY_ENABLE_MINUTES);
            this.mOkResid = bundle.getInt(KEY_OK_RESID);
            this.mOkString = bundle.getString(KEY_OK_STRING);
            if (bundle.containsKey(KEY_OK_COLOR)) {
                this.mOkColor = bundle.getInt(KEY_OK_COLOR);
            }
            if (this.mOkColor == Integer.MAX_VALUE) {
                this.mOkColor = null;
            }
            this.mCancelResid = bundle.getInt(KEY_CANCEL_RESID);
            this.mCancelString = bundle.getString(KEY_CANCEL_STRING);
            if (bundle.containsKey(KEY_CANCEL_COLOR)) {
                this.mCancelColor = bundle.getInt(KEY_CANCEL_COLOR);
            }
            this.mVersion = (Version)bundle.getSerializable(KEY_VERSION);
            this.mLimiter = (TimepointLimiter)bundle.getParcelable(KEY_TIMEPOINTLIMITER);
            this.mLocale = (Locale)bundle.getSerializable(KEY_LOCALE);
            TimepointLimiter timepointLimiter = this.mLimiter;
            DefaultTimepointLimiter defaultTimepointLimiter = timepointLimiter instanceof DefaultTimepointLimiter ? (DefaultTimepointLimiter)timepointLimiter : new DefaultTimepointLimiter();
            this.mDefaultLimiter = defaultTimepointLimiter;
        }
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        TextView textView;
        boolean bl;
        Button button;
        RadialPickerLayout radialPickerLayout;
        Button button2;
        TextView textView2;
        TextView textView3;
        TextView textView4;
        TextView textView5;
        int n = this.mVersion == Version.VERSION_1 ? R.layout.mdtp_time_picker_dialog : R.layout.mdtp_time_picker_dialog_v2;
        View view = layoutInflater.inflate(n, viewGroup, false);
        KeyboardListener keyboardListener = new KeyboardListener();
        view.findViewById(R.id.mdtp_time_picker_dialog).setOnKeyListener((View.OnKeyListener)keyboardListener);
        if (this.mAccentColor == null) {
            this.mAccentColor = Utils.getAccentColorFromThemeIfAvailable((Context)this.getActivity());
        }
        if (!this.mThemeDarkChanged) {
            this.mThemeDark = Utils.isDarkTheme((Context)this.getActivity(), (boolean)this.mThemeDark);
        }
        Resources resources = this.getResources();
        FragmentActivity fragmentActivity = this.requireActivity();
        this.mHourPickerDescription = resources.getString(R.string.mdtp_hour_picker_description);
        this.mSelectHours = resources.getString(R.string.mdtp_select_hours);
        this.mMinutePickerDescription = resources.getString(R.string.mdtp_minute_picker_description);
        this.mSelectMinutes = resources.getString(R.string.mdtp_select_minutes);
        this.mSecondPickerDescription = resources.getString(R.string.mdtp_second_picker_description);
        this.mSelectSeconds = resources.getString(R.string.mdtp_select_seconds);
        this.mSelectedColor = ContextCompat.getColor((Context)fragmentActivity, (int)R.color.mdtp_white);
        this.mUnselectedColor = ContextCompat.getColor((Context)fragmentActivity, (int)R.color.mdtp_accent_color_focused);
        this.mHourView = textView2 = (TextView)view.findViewById(R.id.mdtp_hours);
        textView2.setOnKeyListener((View.OnKeyListener)keyboardListener);
        this.mHourSpaceView = (TextView)view.findViewById(R.id.mdtp_hour_space);
        this.mMinuteSpaceView = (TextView)view.findViewById(R.id.mdtp_minutes_space);
        this.mMinuteView = textView5 = (TextView)view.findViewById(R.id.mdtp_minutes);
        textView5.setOnKeyListener((View.OnKeyListener)keyboardListener);
        this.mSecondSpaceView = (TextView)view.findViewById(R.id.mdtp_seconds_space);
        this.mSecondView = textView = (TextView)view.findViewById(R.id.mdtp_seconds);
        textView.setOnKeyListener((View.OnKeyListener)keyboardListener);
        this.mAmTextView = textView4 = (TextView)view.findViewById(R.id.mdtp_am_label);
        textView4.setOnKeyListener((View.OnKeyListener)keyboardListener);
        this.mPmTextView = textView3 = (TextView)view.findViewById(R.id.mdtp_pm_label);
        textView3.setOnKeyListener((View.OnKeyListener)keyboardListener);
        this.mAmPmLayout = view.findViewById(R.id.mdtp_ampm_layout);
        String[] arrstring = new DateFormatSymbols(this.mLocale).getAmPmStrings();
        this.mAmText = arrstring[0];
        this.mPmText = arrstring[1];
        this.mHapticFeedbackController = new HapticFeedbackController((Context)this.getActivity());
        if (this.mTimePicker != null) {
            this.mInitialTime = new Timepoint(this.mTimePicker.getHours(), this.mTimePicker.getMinutes(), this.mTimePicker.getSeconds());
        }
        this.mInitialTime = this.roundToNearest(this.mInitialTime);
        this.mTimePicker = radialPickerLayout = (RadialPickerLayout)view.findViewById(R.id.mdtp_time_picker);
        radialPickerLayout.setOnValueSelectedListener((RadialPickerLayout.OnValueSelectedListener)this);
        this.mTimePicker.setOnKeyListener((View.OnKeyListener)keyboardListener);
        this.mTimePicker.initialize((Context)this.getActivity(), this.mLocale, (TimePickerController)this, this.mInitialTime, this.mIs24HourMode);
        int n2 = bundle != null && bundle.containsKey(KEY_CURRENT_ITEM_SHOWING) ? bundle.getInt(KEY_CURRENT_ITEM_SHOWING) : 0;
        this.setCurrentItemShowing(n2, false, true, true);
        this.mTimePicker.invalidate();
        this.mHourView.setOnClickListener((View.OnClickListener)new $ExternalSyntheticLambda0(this));
        this.mMinuteView.setOnClickListener((View.OnClickListener)new $ExternalSyntheticLambda1(this));
        this.mSecondView.setOnClickListener((View.OnClickListener)new $ExternalSyntheticLambda2(this));
        this.mOkButton = button = (Button)view.findViewById(R.id.mdtp_ok);
        button.setOnClickListener((View.OnClickListener)new $ExternalSyntheticLambda3(this));
        this.mOkButton.setOnKeyListener((View.OnKeyListener)keyboardListener);
        this.mOkButton.setTypeface(ResourcesCompat.getFont((Context)fragmentActivity, (int)R.font.robotomedium));
        String string2 = this.mOkString;
        if (string2 != null) {
            this.mOkButton.setText((CharSequence)string2);
        } else {
            this.mOkButton.setText(this.mOkResid);
        }
        this.mCancelButton = button2 = (Button)view.findViewById(R.id.mdtp_cancel);
        button2.setOnClickListener((View.OnClickListener)new $ExternalSyntheticLambda4(this));
        this.mCancelButton.setTypeface(ResourcesCompat.getFont((Context)fragmentActivity, (int)R.font.robotomedium));
        String string3 = this.mCancelString;
        if (string3 != null) {
            this.mCancelButton.setText((CharSequence)string3);
        } else {
            this.mCancelButton.setText(this.mCancelResid);
        }
        Button button3 = this.mCancelButton;
        int n3 = this.isCancelable() ? 0 : 8;
        button3.setVisibility(n3);
        if (this.mIs24HourMode) {
            this.mAmPmLayout.setVisibility(8);
        } else {
            $ExternalSyntheticLambda5 externalSyntheticLambda5 = new $ExternalSyntheticLambda5(this);
            this.mAmTextView.setVisibility(8);
            this.mPmTextView.setVisibility(0);
            this.mAmPmLayout.setOnClickListener((View.OnClickListener)externalSyntheticLambda5);
            if (this.mVersion == Version.VERSION_2) {
                this.mAmTextView.setText((CharSequence)this.mAmText);
                this.mPmTextView.setText((CharSequence)this.mPmText);
                this.mAmTextView.setVisibility(0);
            }
            this.updateAmPmDisplay(true ^ this.mInitialTime.isAM());
        }
        if (!this.mEnableSeconds) {
            this.mSecondView.setVisibility(8);
            view.findViewById(R.id.mdtp_separator_seconds).setVisibility(8);
        }
        if (!this.mEnableMinutes) {
            this.mMinuteSpaceView.setVisibility(8);
            view.findViewById(R.id.mdtp_separator).setVisibility(8);
        }
        if (bl = this.getResources().getConfiguration().orientation == 2) {
            if (!this.mEnableMinutes && !this.mEnableSeconds) {
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
                layoutParams.addRule(2, R.id.mdtp_center_view);
                layoutParams.addRule(14);
                this.mHourSpaceView.setLayoutParams((ViewGroup.LayoutParams)layoutParams);
                if (this.mIs24HourMode) {
                    RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
                    layoutParams2.addRule(1, R.id.mdtp_hour_space);
                    this.mAmPmLayout.setLayoutParams((ViewGroup.LayoutParams)layoutParams2);
                }
            } else {
                boolean bl2 = this.mEnableSeconds;
                if (!bl2 && this.mIs24HourMode) {
                    RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
                    layoutParams.addRule(14);
                    layoutParams.addRule(2, R.id.mdtp_center_view);
                    ((TextView)view.findViewById(R.id.mdtp_separator)).setLayoutParams((ViewGroup.LayoutParams)layoutParams);
                } else if (!bl2) {
                    RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
                    layoutParams.addRule(14);
                    layoutParams.addRule(2, R.id.mdtp_center_view);
                    ((TextView)view.findViewById(R.id.mdtp_separator)).setLayoutParams((ViewGroup.LayoutParams)layoutParams);
                    RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
                    layoutParams3.addRule(13);
                    layoutParams3.addRule(3, R.id.mdtp_center_view);
                    this.mAmPmLayout.setLayoutParams((ViewGroup.LayoutParams)layoutParams3);
                } else if (this.mIs24HourMode) {
                    RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
                    layoutParams.addRule(14);
                    layoutParams.addRule(2, R.id.mdtp_seconds_space);
                    ((TextView)view.findViewById(R.id.mdtp_separator)).setLayoutParams((ViewGroup.LayoutParams)layoutParams);
                    RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-2, -2);
                    layoutParams4.addRule(13);
                    this.mSecondSpaceView.setLayoutParams((ViewGroup.LayoutParams)layoutParams4);
                } else {
                    RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
                    layoutParams.addRule(13);
                    this.mSecondSpaceView.setLayoutParams((ViewGroup.LayoutParams)layoutParams);
                    RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(-2, -2);
                    layoutParams5.addRule(14);
                    layoutParams5.addRule(2, R.id.mdtp_seconds_space);
                    ((TextView)view.findViewById(R.id.mdtp_separator)).setLayoutParams((ViewGroup.LayoutParams)layoutParams5);
                    RelativeLayout.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(-2, -2);
                    layoutParams6.addRule(14);
                    layoutParams6.addRule(3, R.id.mdtp_seconds_space);
                    this.mAmPmLayout.setLayoutParams((ViewGroup.LayoutParams)layoutParams6);
                }
            }
        } else if (this.mIs24HourMode && !this.mEnableSeconds && this.mEnableMinutes) {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams.addRule(13);
            ((TextView)view.findViewById(R.id.mdtp_separator)).setLayoutParams((ViewGroup.LayoutParams)layoutParams);
        } else if (!this.mEnableMinutes && !this.mEnableSeconds) {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams.addRule(13);
            this.mHourSpaceView.setLayoutParams((ViewGroup.LayoutParams)layoutParams);
            if (!this.mIs24HourMode) {
                RelativeLayout.LayoutParams layoutParams7 = new RelativeLayout.LayoutParams(-2, -2);
                layoutParams7.addRule(1, R.id.mdtp_hour_space);
                layoutParams7.addRule(4, R.id.mdtp_hour_space);
                this.mAmPmLayout.setLayoutParams((ViewGroup.LayoutParams)layoutParams7);
            }
        } else if (this.mEnableSeconds) {
            View view2 = view.findViewById(R.id.mdtp_separator);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams.addRule(0, R.id.mdtp_minutes_space);
            layoutParams.addRule(15, -1);
            view2.setLayoutParams((ViewGroup.LayoutParams)layoutParams);
            if (!this.mIs24HourMode) {
                RelativeLayout.LayoutParams layoutParams8 = new RelativeLayout.LayoutParams(-2, -2);
                layoutParams8.addRule(13);
                this.mMinuteSpaceView.setLayoutParams((ViewGroup.LayoutParams)layoutParams8);
            } else {
                RelativeLayout.LayoutParams layoutParams9 = new RelativeLayout.LayoutParams(-2, -2);
                layoutParams9.addRule(1, R.id.mdtp_center_view);
                this.mMinuteSpaceView.setLayoutParams((ViewGroup.LayoutParams)layoutParams9);
            }
        }
        this.mAllowAutoAdvance = true;
        this.setHour(this.mInitialTime.getHour(), true);
        this.setMinute(this.mInitialTime.getMinute());
        this.setSecond(this.mInitialTime.getSecond());
        this.mDoublePlaceholderText = resources.getString(R.string.mdtp_time_placeholder);
        this.mDeletedKeyFormat = resources.getString(R.string.mdtp_deleted_key);
        this.mPlaceholderText = this.mDoublePlaceholderText.charAt(0);
        this.mPmKeyCode = -1;
        this.mAmKeyCode = -1;
        this.generateLegalTimesTree();
        if (this.mInKbMode && bundle != null) {
            this.mTypedTimes = bundle.getIntegerArrayList(KEY_TYPED_TIMES);
            this.tryStartingKbMode(-1);
            this.mHourView.invalidate();
        } else if (this.mTypedTimes == null) {
            this.mTypedTimes = new ArrayList();
        }
        TextView textView6 = (TextView)view.findViewById(R.id.mdtp_time_picker_header);
        if (!this.mTitle.isEmpty()) {
            textView6.setVisibility(0);
            textView6.setText((CharSequence)this.mTitle);
        }
        textView6.setBackgroundColor(Utils.darkenColor((int)this.mAccentColor));
        view.findViewById(R.id.mdtp_time_display_background).setBackgroundColor(this.mAccentColor.intValue());
        view.findViewById(R.id.mdtp_time_display).setBackgroundColor(this.mAccentColor.intValue());
        if (this.mOkColor == null) {
            this.mOkColor = this.mAccentColor;
        }
        this.mOkButton.setTextColor(this.mOkColor.intValue());
        if (this.mCancelColor == null) {
            this.mCancelColor = this.mAccentColor;
        }
        this.mCancelButton.setTextColor(this.mCancelColor.intValue());
        if (this.getDialog() == null) {
            view.findViewById(R.id.mdtp_done_background).setVisibility(8);
        }
        int n4 = ContextCompat.getColor((Context)fragmentActivity, (int)R.color.mdtp_circle_background);
        int n5 = ContextCompat.getColor((Context)fragmentActivity, (int)R.color.mdtp_background_color);
        int n6 = ContextCompat.getColor((Context)fragmentActivity, (int)R.color.mdtp_light_gray);
        int n7 = ContextCompat.getColor((Context)fragmentActivity, (int)R.color.mdtp_light_gray);
        RadialPickerLayout radialPickerLayout2 = this.mTimePicker;
        if (this.mThemeDark) {
            n4 = n7;
        }
        radialPickerLayout2.setBackgroundColor(n4);
        View view3 = view.findViewById(R.id.mdtp_time_picker_dialog);
        if (this.mThemeDark) {
            n5 = n6;
        }
        view3.setBackgroundColor(n5);
        return view;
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
        RadialPickerLayout radialPickerLayout = this.mTimePicker;
        if (radialPickerLayout != null) {
            bundle.putParcelable(KEY_INITIAL_TIME, (Parcelable)radialPickerLayout.getTime());
            bundle.putBoolean(KEY_IS_24_HOUR_VIEW, this.mIs24HourMode);
            bundle.putInt(KEY_CURRENT_ITEM_SHOWING, this.mTimePicker.getCurrentItemShowing());
            bundle.putBoolean(KEY_IN_KB_MODE, this.mInKbMode);
            if (this.mInKbMode) {
                bundle.putIntegerArrayList(KEY_TYPED_TIMES, this.mTypedTimes);
            }
            bundle.putString(KEY_TITLE, this.mTitle);
            bundle.putBoolean(KEY_THEME_DARK, this.mThemeDark);
            bundle.putBoolean(KEY_THEME_DARK_CHANGED, this.mThemeDarkChanged);
            Integer n = this.mAccentColor;
            if (n != null) {
                bundle.putInt(KEY_ACCENT, n.intValue());
            }
            bundle.putBoolean(KEY_VIBRATE, this.mVibrate);
            bundle.putBoolean(KEY_DISMISS, this.mDismissOnPause);
            bundle.putBoolean(KEY_ENABLE_SECONDS, this.mEnableSeconds);
            bundle.putBoolean(KEY_ENABLE_MINUTES, this.mEnableMinutes);
            bundle.putInt(KEY_OK_RESID, this.mOkResid);
            bundle.putString(KEY_OK_STRING, this.mOkString);
            Integer n2 = this.mOkColor;
            if (n2 != null) {
                bundle.putInt(KEY_OK_COLOR, n2.intValue());
            }
            bundle.putInt(KEY_CANCEL_RESID, this.mCancelResid);
            bundle.putString(KEY_CANCEL_STRING, this.mCancelString);
            Integer n3 = this.mCancelColor;
            if (n3 != null) {
                bundle.putInt(KEY_CANCEL_COLOR, n3.intValue());
            }
            bundle.putSerializable(KEY_VERSION, (Serializable)this.mVersion);
            bundle.putParcelable(KEY_TIMEPOINTLIMITER, (Parcelable)this.mLimiter);
            bundle.putSerializable(KEY_LOCALE, (Serializable)this.mLocale);
        }
    }

    public void onValueSelected(Timepoint timepoint) {
        this.setHour(timepoint.getHour(), false);
        RadialPickerLayout radialPickerLayout = this.mTimePicker;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.mHourPickerDescription);
        stringBuilder.append(": ");
        stringBuilder.append(timepoint.getHour());
        radialPickerLayout.setContentDescription((CharSequence)stringBuilder.toString());
        this.setMinute(timepoint.getMinute());
        RadialPickerLayout radialPickerLayout2 = this.mTimePicker;
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append(this.mMinutePickerDescription);
        stringBuilder2.append(": ");
        stringBuilder2.append(timepoint.getMinute());
        radialPickerLayout2.setContentDescription((CharSequence)stringBuilder2.toString());
        this.setSecond(timepoint.getSecond());
        RadialPickerLayout radialPickerLayout3 = this.mTimePicker;
        StringBuilder stringBuilder3 = new StringBuilder();
        stringBuilder3.append(this.mSecondPickerDescription);
        stringBuilder3.append(": ");
        stringBuilder3.append(timepoint.getSecond());
        radialPickerLayout3.setContentDescription((CharSequence)stringBuilder3.toString());
        if (!this.mIs24HourMode) {
            this.updateAmPmDisplay(true ^ timepoint.isAM());
        }
    }

    public Timepoint roundToNearest(Timepoint timepoint, Timepoint.TYPE tYPE) {
        return this.mLimiter.roundToNearest(timepoint, tYPE, this.getPickerResolution());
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

    public void setDisabledTimes(Timepoint[] arrtimepoint) {
        this.mDefaultLimiter.setDisabledTimes(arrtimepoint);
    }

    public void setInitialSelection(int n, int n2) {
        this.setInitialSelection(n, n2, 0);
    }

    public void setInitialSelection(int n, int n2, int n3) {
        this.setInitialSelection(new Timepoint(n, n2, n3));
    }

    public void setInitialSelection(Timepoint timepoint) {
        this.mInitialTime = this.roundToNearest(timepoint);
        this.mInKbMode = false;
    }

    public void setLocale(Locale locale) {
        this.mLocale = locale;
    }

    public void setMaxTime(int n, int n2, int n3) {
        this.setMaxTime(new Timepoint(n, n2, n3));
    }

    public void setMaxTime(Timepoint timepoint) {
        this.mDefaultLimiter.setMaxTime(timepoint);
    }

    public void setMinTime(int n, int n2, int n3) {
        this.setMinTime(new Timepoint(n, n2, n3));
    }

    public void setMinTime(Timepoint timepoint) {
        this.mDefaultLimiter.setMinTime(timepoint);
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

    public void setOnDismissListener(DialogInterface.OnDismissListener onDismissListener) {
        this.mOnDismissListener = onDismissListener;
    }

    public void setOnTimeSetListener(OnTimeSetListener onTimeSetListener) {
        this.mCallback = onTimeSetListener;
    }

    public void setSelectableTimes(Timepoint[] arrtimepoint) {
        this.mDefaultLimiter.setSelectableTimes(arrtimepoint);
    }

    @Deprecated
    public void setStartTime(int n, int n2) {
        this.setStartTime(n, n2, 0);
    }

    @Deprecated
    public void setStartTime(int n, int n2, int n3) {
        this.mInitialTime = this.roundToNearest(new Timepoint(n, n2, n3));
        this.mInKbMode = false;
    }

    public void setThemeDark(boolean bl) {
        this.mThemeDark = bl;
        this.mThemeDarkChanged = true;
    }

    public void setTimeInterval(int n) {
        this.setTimeInterval(n, 60);
    }

    public void setTimeInterval(int n, int n2) {
        this.setTimeInterval(n, n2, 60);
    }

    public void setTimeInterval(int n, int n2, int n3) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < 24; i += n) {
            for (int j = 0; j < 60; j += n2) {
                for (int k = 0; k < 60; k += n3) {
                    arrayList.add((Object)new Timepoint(i, j, k));
                }
            }
        }
        this.setSelectableTimes((Timepoint[])arrayList.toArray((Object[])new Timepoint[arrayList.size()]));
    }

    public void setTimepointLimiter(TimepointLimiter timepointLimiter) {
        this.mLimiter = timepointLimiter;
    }

    public void setTitle(String string2) {
        this.mTitle = string2;
    }

    public void setVersion(Version version) {
        this.mVersion = version;
    }

    public void tryVibrate() {
        if (this.mVibrate) {
            this.mHapticFeedbackController.tryVibrate();
        }
    }

    public void vibrate(boolean bl) {
        this.mVibrate = bl;
    }

    private class KeyboardListener
    implements View.OnKeyListener {
        private KeyboardListener() {
        }

        public boolean onKey(View view, int n, KeyEvent keyEvent) {
            if (keyEvent.getAction() == 1) {
                return TimePickerDialog.this.processKeyUp(n);
            }
            return false;
        }
    }

    private static class Node {
        private ArrayList<Node> mChildren;
        private int[] mLegalKeys;

        public /* varargs */ Node(int ... arrn) {
            this.mLegalKeys = arrn;
            this.mChildren = new ArrayList();
        }

        public void addChild(Node node) {
            this.mChildren.add((Object)node);
        }

        public Node canReach(int n) {
            ArrayList<Node> arrayList = this.mChildren;
            if (arrayList == null) {
                return null;
            }
            for (Node node : arrayList) {
                if (!node.containsKey(n)) continue;
                return node;
            }
            return null;
        }

        public boolean containsKey(int n) {
            int[] arrn = this.mLegalKeys;
            int n2 = arrn.length;
            for (int i = 0; i < n2; ++i) {
                if (arrn[i] != n) continue;
                return true;
            }
            return false;
        }
    }

    public static interface OnTimeSetListener {
        public void onTimeSet(TimePickerDialog var1, int var2, int var3, int var4);
    }

    public static final class Version
    extends Enum<Version> {
        private static final /* synthetic */ Version[] $VALUES;
        public static final /* enum */ Version VERSION_1;
        public static final /* enum */ Version VERSION_2;

        static {
            Version version;
            Version version2;
            VERSION_1 = version = new Version();
            VERSION_2 = version2 = new Version();
            $VALUES = new Version[]{version, version2};
        }

        public static Version valueOf(String string2) {
            return (Version)Enum.valueOf(Version.class, (String)string2);
        }

        public static Version[] values() {
            return (Version[])$VALUES.clone();
        }
    }

}

