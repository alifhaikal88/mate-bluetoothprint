/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Handler
 *  android.text.TextUtils
 *  com.apm.insight.i
 *  com.apm.insight.l.q
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 */
package com.apm.insight.j;

import android.os.Handler;
import android.text.TextUtils;
import com.apm.insight.i;
import com.apm.insight.j.a;
import com.apm.insight.l.q;

public class c
extends a {
    c(Handler handler, long l2, long l3) {
        super(handler, l2, l3);
    }

    public void run() {
        String string2;
        if (i.c().b()) {
            return;
        }
        String string3 = i.a().d();
        if (!TextUtils.isEmpty((CharSequence)string3) && !"0".equals((Object)string3)) {
            i.c().a(string3);
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("[DeviceIdTask] did is ");
            stringBuilder.append(string3);
            string2 = stringBuilder.toString();
        } else {
            this.a(this.c());
            string2 = "[DeviceIdTask] did is null, continue check.";
        }
        q.a((Object)string2);
    }
}

