/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.text.TextUtils
 *  com.apm.insight.i
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 */
package com.apm.insight.runtime;

import android.content.Context;
import android.text.TextUtils;
import com.apm.insight.i;
import com.apm.insight.runtime.s;

public final class t {
    private String a = null;
    private int b = -1;

    public t(Context context) {
    }

    public String a() {
        String string;
        String string2;
        if (!TextUtils.isEmpty((CharSequence)this.a) && !"0".equals((Object)this.a)) {
            return this.a;
        }
        this.a = string2 = i.a().d();
        if (!TextUtils.isEmpty((CharSequence)string2) && !"0".equals((Object)this.a)) {
            return this.a;
        }
        this.a = string = s.a().b();
        return string;
    }

    public void a(String string) {
        this.a = string;
        s.a().b(string);
    }

    public boolean b() {
        return this.a != null;
    }
}

