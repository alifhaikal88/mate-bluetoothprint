/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  com.apm.insight.l.o
 *  java.io.File
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.util.HashMap
 *  java.util.Map
 */
package com.apm.insight.nativecrash;

import android.text.TextUtils;
import com.apm.insight.l.o;
import com.apm.insight.nativecrash.NativeImpl;
import java.io.File;
import java.util.HashMap;
import java.util.Map;

public class a {
    private Map<String, String> a;

    public a(File file) {
        File file2 = o.c((File)file);
        if (file2.exists()) {
            if (file2.length() == 0L) {
                return;
            }
            String string = NativeImpl.a(file2.getAbsolutePath());
            if (string == null) {
                return;
            }
            String[] arrstring = string.split("\n");
            this.a = new HashMap();
            int n2 = arrstring.length;
            for (int i2 = 0; i2 < n2; ++i2) {
                String[] arrstring2 = arrstring[i2].split("=");
                if (arrstring2.length != 2) continue;
                this.a.put((Object)arrstring2[0], (Object)arrstring2[1]);
            }
        }
    }

    public boolean a() {
        Map<String, String> map = this.a;
        if (map != null) {
            if (map.isEmpty()) {
                return false;
            }
            if (TextUtils.isEmpty((CharSequence)((CharSequence)this.a.get((Object)"process_name")))) {
                return false;
            }
            if (TextUtils.isEmpty((CharSequence)((CharSequence)this.a.get((Object)"crash_thread_name")))) {
                return false;
            }
            if (TextUtils.isEmpty((CharSequence)((CharSequence)this.a.get((Object)"pid")))) {
                return false;
            }
            if (TextUtils.isEmpty((CharSequence)((CharSequence)this.a.get((Object)"tid")))) {
                return false;
            }
            if (TextUtils.isEmpty((CharSequence)((CharSequence)this.a.get((Object)"start_time")))) {
                return false;
            }
            if (TextUtils.isEmpty((CharSequence)((CharSequence)this.a.get((Object)"crash_time")))) {
                return false;
            }
            return !TextUtils.isEmpty((CharSequence)((CharSequence)this.a.get((Object)"signal_line")));
        }
        return false;
    }

    public String b() {
        return (String)this.a.get((Object)"signal_line");
    }

    public Map<String, String> c() {
        return this.a;
    }
}

