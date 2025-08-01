/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.content.res.Configuration
 *  android.content.res.Resources
 *  android.os.Build
 *  android.os.Build$VERSION
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 *  java.util.Locale
 */
package com.bytedance.sdk.component.utils;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.component.utils.s;
import java.util.Locale;

public class i {
    private static Context a;

    public static void a(Context context, String string, String string2) {
        if (string == null) {
            string = "";
        }
        if (string2 == null) {
            string2 = "";
        }
        try {
            Configuration configuration = i.b(context, string, string2);
            if (Build.VERSION.SDK_INT >= 17) {
                a = context.createConfigurationContext(configuration);
            }
        }
        catch (Throwable throwable) {
            l.d(throwable.getMessage());
        }
        s.a(a);
    }

    private static Configuration b(Context context, String string, String string2) {
        Configuration configuration = new Configuration(context.getResources().getConfiguration());
        if (Build.VERSION.SDK_INT >= 17) {
            configuration.setLocale(new Locale(string, string2));
        }
        return configuration;
    }
}

