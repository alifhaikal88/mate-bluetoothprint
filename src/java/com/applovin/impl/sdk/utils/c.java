/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.content.res.Resources
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.util.AttributeSet
 *  android.view.View
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.view.WindowManager
 *  android.view.WindowManager$LayoutParams
 *  com.applovin.mediation.MaxAdFormat
 *  com.applovin.sdk.AppLovinSdkUtils
 *  java.lang.Object
 *  java.lang.String
 */
package com.applovin.impl.sdk.utils;

import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.sdk.AppLovinAdSize;
import com.applovin.sdk.AppLovinSdkUtils;

public class c {
    public static MaxAdFormat a(Context context) {
        if (!AppLovinSdkUtils.isTablet((Context)context) && !AppLovinSdkUtils.isTv((Context)context)) {
            return MaxAdFormat.BANNER;
        }
        return MaxAdFormat.LEADER;
    }

    public static AppLovinAdSize a(AttributeSet attributeSet) {
        if (attributeSet == null) {
            return null;
        }
        String string2 = attributeSet.getAttributeValue("http://schemas.applovin.com/android/1.0", "size");
        boolean bl = StringUtils.isValidString(string2);
        AppLovinAdSize appLovinAdSize = null;
        if (bl) {
            appLovinAdSize = AppLovinAdSize.fromString(string2);
        }
        return appLovinAdSize;
    }

    public static String a(Context context, AttributeSet attributeSet, String string2, String string3) {
        if (context != null && attributeSet != null && string2 != null && string3 != null) {
            int n2 = attributeSet.getAttributeResourceValue(string2, string3, 0);
            if (n2 == 0) {
                return attributeSet.getAttributeValue(string2, string3);
            }
            return context.getResources().getString(n2);
        }
        return null;
    }

    public static void a(ViewGroup viewGroup, View view) {
        if (viewGroup == null) {
            return;
        }
        int n2 = viewGroup.indexOfChild(view);
        if (n2 == -1) {
            viewGroup.removeAllViews();
            return;
        }
        viewGroup.removeViews(0, n2);
        viewGroup.removeViews(1, viewGroup.getChildCount() - 1);
    }

    public static boolean a(View view) {
        boolean bl;
        block2 : {
            block3 : {
                bl = false;
                if (view == null) break block2;
                View view2 = view.getRootView();
                bl = false;
                if (view2 == null) break block2;
                boolean bl2 = view.getRootView().getLayoutParams() instanceof WindowManager.LayoutParams;
                bl = false;
                if (!bl2) break block2;
                int n2 = ((WindowManager.LayoutParams)view.getRootView().getLayoutParams()).type;
                if (n2 == 2002 || n2 == 2007 || n2 == 2003 || n2 == 2010 || n2 == 2006) break block3;
                int n3 = Build.VERSION.SDK_INT;
                bl = false;
                if (n3 < 26) break block2;
                bl = false;
                if (n2 != 2038) break block2;
            }
            bl = true;
        }
        return bl;
    }

    public static boolean b(AttributeSet attributeSet) {
        boolean bl = false;
        if (attributeSet != null) {
            boolean bl2 = attributeSet.getAttributeBooleanValue("http://schemas.applovin.com/android/1.0", "loadAdOnCreate", false);
            bl = false;
            if (bl2) {
                bl = true;
            }
        }
        return bl;
    }
}

