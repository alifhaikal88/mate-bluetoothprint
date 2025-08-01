/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  com.mbridge.msdk.c.c
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  org.json.JSONArray
 */
package com.mbridge.msdk.foundation.same.report;

import android.text.TextUtils;
import com.mbridge.msdk.c.c;
import com.mbridge.msdk.foundation.tools.aa;
import org.json.JSONArray;

public class g {
    private static String a = "DomainReport";

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean a(c c2, String string2) {
        JSONArray jSONArray;
        int n2;
        block5 : {
            JSONArray jSONArray2;
            if (c2 == null) return true;
            try {
                if (TextUtils.isEmpty((CharSequence)string2)) return true;
                n2 = c2.aq();
                jSONArray = c2.w();
                jSONArray2 = c2.x();
                if (jSONArray2 == null) break block5;
            }
            catch (Exception exception) {
                aa.d(a, exception.getMessage());
                return true;
            }
            for (int i2 = 0; i2 < jSONArray2.length(); ++i2) {
                if (!string2.contains((CharSequence)jSONArray2.getString(i2))) continue;
                return false;
            }
        }
        if (n2 != 2) return true;
        boolean bl = false;
        if (jSONArray == null) return bl;
        int n3 = 0;
        do {
            int n4 = jSONArray.length();
            bl = false;
            if (n3 >= n4) return bl;
            boolean bl2 = string2.contains((CharSequence)jSONArray.getString(n3));
            if (bl2) {
                return true;
            }
            ++n3;
        } while (true);
    }
}

