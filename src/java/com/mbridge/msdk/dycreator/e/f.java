/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.text.TextUtils
 *  android.view.View
 *  android.view.ViewGroup
 *  com.mbridge.msdk.dycreator.a.b
 *  java.io.File
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.Object
 *  java.lang.String
 */
package com.mbridge.msdk.dycreator.e;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.mbridge.msdk.dycreator.a.b;
import java.io.File;

public class f {
    private static volatile f a;
    private b b = null;

    private f(Context context) {
        b b2;
        this.b = b2 = b.a();
        b2.a(context, "");
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static f a(Context context) {
        if (a != null) return a;
        Class<f> class_ = f.class;
        synchronized (f.class) {
            if (a != null) return a;
            a = new f(context.getApplicationContext());
            // ** MonitorExit[var2_1] (shouldn't be in output)
            return a;
        }
    }

    public final View a(ViewGroup viewGroup, String string2) {
        if (viewGroup != null) {
            if (TextUtils.isEmpty((CharSequence)string2)) {
                return null;
            }
            if (viewGroup.getId() == string2.hashCode()) {
                return viewGroup;
            }
            int n2 = viewGroup.getChildCount();
            for (int i2 = 0; i2 < n2; ++i2) {
                View view = viewGroup.getChildAt(i2);
                if (view.getId() == string2.hashCode()) {
                    return view;
                }
                if (!(view instanceof ViewGroup)) continue;
                this.a((ViewGroup)view, string2);
            }
        }
        return null;
    }

    public final View a(String string2) {
        if (new File(string2).exists()) {
            return this.b.f(string2);
        }
        return null;
    }
}

