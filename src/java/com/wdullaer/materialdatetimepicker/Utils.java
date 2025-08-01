/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.animation.Keyframe
 *  android.animation.ObjectAnimator
 *  android.animation.PropertyValuesHolder
 *  android.content.Context
 *  android.content.res.Resources
 *  android.content.res.Resources$Theme
 *  android.content.res.TypedArray
 *  android.graphics.Color
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.util.DisplayMetrics
 *  android.util.TypedValue
 *  android.view.View
 *  androidx.core.content.ContextCompat
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Calendar
 */
package com.wdullaer.materialdatetimepicker;

import android.animation.Keyframe;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.os.Build;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import androidx.core.content.ContextCompat;
import com.wdullaer.materialdatetimepicker.R;
import java.util.Calendar;

public class Utils {
    public static final int FULL_ALPHA = 255;
    public static final int PULSE_ANIMATOR_DURATION = 544;
    public static final int SELECTED_ALPHA = 255;
    public static final int SELECTED_ALPHA_THEME_DARK = 255;

    public static int darkenColor(int n) {
        float[] arrf = new float[3];
        Color.colorToHSV((int)n, (float[])arrf);
        arrf[2] = 0.8f * arrf[2];
        return Color.HSVToColor((float[])arrf);
    }

    public static int dpToPx(float f, Resources resources) {
        return (int)TypedValue.applyDimension((int)1, (float)f, (DisplayMetrics)resources.getDisplayMetrics());
    }

    public static int getAccentColorFromThemeIfAvailable(Context context) {
        TypedValue typedValue = new TypedValue();
        if (Build.VERSION.SDK_INT >= 21) {
            context.getTheme().resolveAttribute(16843829, typedValue, true);
            return typedValue.data;
        }
        int n = context.getResources().getIdentifier("colorAccent", "attr", context.getPackageName());
        if (n != 0 && context.getTheme().resolveAttribute(n, typedValue, true)) {
            return typedValue.data;
        }
        return ContextCompat.getColor((Context)context, (int)R.color.mdtp_accent_color);
    }

    public static ObjectAnimator getPulseAnimator(View view, float f, float f2) {
        Keyframe keyframe = Keyframe.ofFloat((float)0.0f, (float)1.0f);
        Keyframe keyframe2 = Keyframe.ofFloat((float)0.275f, (float)f);
        Keyframe keyframe3 = Keyframe.ofFloat((float)0.69f, (float)f2);
        Keyframe keyframe4 = Keyframe.ofFloat((float)1.0f, (float)1.0f);
        ObjectAnimator objectAnimator = ObjectAnimator.ofPropertyValuesHolder((Object)view, (PropertyValuesHolder[])new PropertyValuesHolder[]{PropertyValuesHolder.ofKeyframe((String)"scaleX", (Keyframe[])new Keyframe[]{keyframe, keyframe2, keyframe3, keyframe4}), PropertyValuesHolder.ofKeyframe((String)"scaleY", (Keyframe[])new Keyframe[]{keyframe, keyframe2, keyframe3, keyframe4})});
        objectAnimator.setDuration(544L);
        return objectAnimator;
    }

    public static boolean isDarkTheme(Context context, boolean bl) {
        return Utils.resolveBoolean(context, R.attr.mdtp_theme_dark, bl);
    }

    private static boolean resolveBoolean(Context context, int n, boolean bl) {
        TypedArray typedArray = context.getTheme().obtainStyledAttributes(new int[]{n});
        try {
            boolean bl2 = typedArray.getBoolean(0, bl);
            return bl2;
        }
        finally {
            typedArray.recycle();
        }
    }

    public static Calendar trimToMidnight(Calendar calendar) {
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        return calendar;
    }

    public static void tryAccessibilityAnnounce(View view, CharSequence charSequence) {
        if (view != null && charSequence != null) {
            view.announceForAccessibility(charSequence);
        }
    }
}

