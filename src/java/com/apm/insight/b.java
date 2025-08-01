/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  com.apm.insight.h
 *  com.apm.insight.l.l
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Thread
 *  java.lang.Throwable
 *  org.json.JSONArray
 *  org.json.JSONObject
 */
package com.apm.insight;

import android.text.TextUtils;
import com.apm.insight.CrashType;
import com.apm.insight.ICrashCallback;
import com.apm.insight.IOOMCallback;
import com.apm.insight.h;
import com.apm.insight.l.l;
import org.json.JSONArray;
import org.json.JSONObject;

public class b
implements ICrashCallback,
IOOMCallback {
    private IOOMCallback a;
    private ICrashCallback b;
    private String c;

    public b(String string, ICrashCallback iCrashCallback) {
        this.c = string;
        this.b = iCrashCallback;
    }

    public b(String string, IOOMCallback iOOMCallback) {
        this.c = string;
        this.a = iOOMCallback;
    }

    public void a(CrashType crashType, String string, String string2, String string3) {
        if (this.b == null) {
            return;
        }
        h h2 = h.a((String)this.c);
        if (h2 != null && h2.a(string3, string2)) {
            this.b.onCrash(crashType, string, null);
        }
    }

    public void a(CrashType crashType, String string, Thread thread, JSONArray jSONArray) {
        if (this.b == null) {
            return;
        }
        if (jSONArray != null) {
            for (int i2 = 0; i2 < jSONArray.length(); ++i2) {
                if (!TextUtils.equals((CharSequence)l.b((JSONObject)jSONArray.optJSONObject(i2), (String[])new String[]{"header", "aid"}), (CharSequence)this.c)) continue;
                this.b.onCrash(crashType, string, thread);
            }
        }
    }

    public void a(CrashType crashType, Throwable throwable, Thread thread, long l2, JSONArray jSONArray) {
        if (this.a == null) {
            return;
        }
        if (jSONArray != null) {
            for (int i2 = 0; i2 < jSONArray.length(); ++i2) {
                if (!TextUtils.equals((CharSequence)l.b((JSONObject)jSONArray.optJSONObject(i2), (String[])new String[]{"header", "aid"}), (CharSequence)this.c)) continue;
                this.a.onCrash(crashType, throwable, thread, l2);
            }
        }
    }

    @Override
    public void onCrash(CrashType crashType, String string, Thread thread) {
    }

    @Override
    public void onCrash(CrashType crashType, Throwable throwable, Thread thread, long l2) {
    }
}

