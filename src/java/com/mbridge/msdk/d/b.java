/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.c.c
 *  com.mbridge.msdk.c.d
 *  com.mbridge.msdk.d.a
 *  com.mbridge.msdk.d.a$a
 *  com.mbridge.msdk.foundation.tools.aa
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 */
package com.mbridge.msdk.d;

import com.mbridge.msdk.c.c;
import com.mbridge.msdk.c.d;
import com.mbridge.msdk.d.a;
import com.mbridge.msdk.foundation.tools.aa;

public class b {
    private b() {
    }

    public static b getInstance() {
        return a.a;
    }

    public void addInterstitialList(String string2, String string3) {
        try {
            a.a.a.b(string2, string3);
            return;
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("addInterstitialList error:");
            stringBuilder.append(exception.getMessage());
            aa.d((String)"TimerController", (String)stringBuilder.toString());
            return;
        }
    }

    public void addRewardList(String string2, String string3) {
        try {
            a.a.a.a(string2, string3);
            return;
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("addRewardList error:");
            stringBuilder.append(exception.getMessage());
            aa.d((String)"TimerController", (String)stringBuilder.toString());
            return;
        }
    }

    public void start() {
        int n2;
        c c2 = d.a().b(com.mbridge.msdk.foundation.controller.b.d().h());
        if (c2 == null) {
            c2 = d.a().b();
        }
        if ((n2 = c2.e()) > 0) {
            a.a.a.a((long)(n2 * 1000));
        }
    }

    static final class a {
        static b a = new b();
    }

}

