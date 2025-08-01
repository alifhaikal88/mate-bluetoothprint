/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.content.res.Resources
 *  android.text.TextUtils
 *  android.util.AttributeSet
 *  android.util.DisplayMetrics
 *  android.view.View
 *  com.mbridge.msdk.dycreator.binding.b
 *  com.mbridge.msdk.foundation.tools.aa
 *  java.lang.Boolean
 *  java.lang.CharSequence
 *  java.lang.Double
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.math.BigDecimal
 *  java.util.HashMap
 *  java.util.Map
 */
package com.mbridge.msdk.dycreator.e;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.View;
import com.mbridge.msdk.dycreator.e.b;
import com.mbridge.msdk.foundation.tools.aa;
import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

public final class c {
    public static double a(double d2, double d3, int n2) {
        if (n2 < 0) {
            return 1.0;
        }
        try {
            double d4 = new BigDecimal(Double.toString((double)d2)).divide(new BigDecimal(Double.toString((double)d3)), n2, 4).doubleValue();
            return d4;
        }
        catch (Exception exception) {
            aa.d((String)"CommUtil", (String)exception.getMessage());
            return 1.0;
        }
    }

    public static int a(Context context, float f2) {
        Resources resources;
        block4 : {
            if (context == null) {
                return 0;
            }
            try {
                resources = context.getResources();
                if (resources != null) break block4;
                return 0;
            }
            catch (Exception exception) {
                aa.d((String)"CommUtil", (String)exception.getMessage());
                return 0;
            }
        }
        float f3 = resources.getDisplayMetrics().density;
        return (int)(0.5f + f2 * f3);
    }

    public static Map<String, String> a(Context context, AttributeSet attributeSet) {
        HashMap hashMap = new HashMap();
        if (context != null && attributeSet != null) {
            int n2 = attributeSet.getAttributeCount();
            for (int i2 = 0; i2 < n2; ++i2) {
                String string2 = attributeSet.getAttributeName(i2);
                if (TextUtils.isEmpty((CharSequence)string2)) continue;
                if (string2.equals((Object)"mbridge_data")) {
                    String string3 = attributeSet.getAttributeValue(i2);
                    try {
                        hashMap.put((Object)"mbridgeData", (Object)((String)b.a.get((Object)string3.substring(8))));
                    }
                    catch (Exception exception) {
                        exception.printStackTrace();
                    }
                }
                if (string2.equals((Object)"mbridge_click")) {
                    String string4 = attributeSet.getAttributeValue(i2);
                    try {
                        hashMap.put((Object)"mbridgeAction", (Object)((String)b.a.get((Object)string4.substring(8))));
                    }
                    catch (Exception exception) {
                        exception.printStackTrace();
                    }
                }
                if (string2.equals((Object)"mbridge_strategy")) {
                    String string5 = attributeSet.getAttributeValue(i2);
                    try {
                        hashMap.put((Object)"mbridgeStrategy", (Object)((String)b.a.get((Object)string5.substring(8))));
                    }
                    catch (Exception exception) {
                        exception.printStackTrace();
                    }
                }
                if (string2.equals((Object)"mbridge_effect")) {
                    String string6 = attributeSet.getAttributeValue(i2);
                    try {
                        hashMap.put((Object)"mbridgeEffect", (Object)((String)b.a.get((Object)string6.substring(8))));
                    }
                    catch (Exception exception) {
                        exception.printStackTrace();
                    }
                }
                if (!string2.equals((Object)"mbridge_report")) continue;
                String string7 = attributeSet.getAttributeValue(i2);
                try {
                    hashMap.put((Object)"mbridgeReport", (Object)string7);
                    continue;
                }
                catch (Exception exception) {
                    exception.printStackTrace();
                }
            }
        }
        return hashMap;
    }

    public static Map<String, Boolean> a(String string2) {
        HashMap hashMap = new HashMap();
        if (!TextUtils.isEmpty((CharSequence)string2)) {
            String[] arrstring = string2.split("\\|");
            if (arrstring != null && arrstring.length > 0) {
                for (String string3 : arrstring) {
                    if (string3.equals((Object)"mbridgeAttached")) {
                        hashMap.put((Object)"mbridgeAttached", (Object)true);
                    }
                    if (!string3.equals((Object)"mbridgeDetached")) continue;
                    hashMap.put((Object)"mbridgeDetached", (Object)true);
                }
            } else {
                if (string2.equals((Object)"mbridgeAttached")) {
                    hashMap.put((Object)"mbridgeAttached", (Object)true);
                }
                if (string2.equals((Object)"mbridgeDetached")) {
                    hashMap.put((Object)"mbridgeDetached", (Object)true);
                }
            }
        }
        return hashMap;
    }

    public static void a(Map<String, String> map, View view) {
        if (map != null && view != null) {
            if (map.containsKey((Object)"mbridgeData")) {
                com.mbridge.msdk.dycreator.binding.b.a().c(view);
            }
            if (map.containsKey((Object)"mbridgeAction")) {
                com.mbridge.msdk.dycreator.binding.b.a().d(view);
            }
            if (map.containsKey((Object)"mbridgeEffect")) {
                com.mbridge.msdk.dycreator.binding.b.a().b(view);
            }
            if (map.containsKey((Object)"mbridgeReport")) {
                com.mbridge.msdk.dycreator.binding.b.a().a(view);
            }
        }
    }
}

