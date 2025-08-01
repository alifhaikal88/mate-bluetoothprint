/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Bundle
 *  android.os.SystemClock
 *  android.text.TextUtils
 *  com.applovin.exoplayer2.ak
 *  java.io.IOException
 *  java.lang.CharSequence
 *  java.lang.Deprecated
 *  java.lang.Object
 *  java.lang.RuntimeException
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 */
package com.applovin.exoplayer2;

import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import com.applovin.exoplayer2.ak;
import com.applovin.exoplayer2.g;
import com.applovin.exoplayer2.h;
import com.applovin.exoplayer2.h.o;
import com.applovin.exoplayer2.l.a;
import com.applovin.exoplayer2.l.ai;
import com.applovin.exoplayer2.l.c;
import com.applovin.exoplayer2.p$$ExternalSyntheticLambda0;
import com.applovin.exoplayer2.v;
import java.io.IOException;

public final class p
extends ak {
    public static final g.a<p> h = p$$ExternalSyntheticLambda0.INSTANCE;
    public final int a;
    public final String b;
    public final int c;
    public final v d;
    public final int e;
    public final o f;
    final boolean g;

    public static /* synthetic */ p $r8$lambda$eNlJ4lrbvCLcY1ApNbk1B6ELKYw(Bundle bundle) {
        return new p(bundle);
    }

    private p(int n2, Throwable throwable, int n3) {
        this(n2, throwable, null, n3, null, -1, null, 4, false);
    }

    private p(int n2, Throwable throwable, String string, int n3, String string2, int n4, v v2, int n5, boolean bl) {
        this(p.a(n2, string, string2, n4, v2, n5), throwable, n3, n2, string2, n4, v2, n5, null, SystemClock.elapsedRealtime(), bl);
    }

    private p(Bundle bundle) {
        super(bundle);
        this.a = bundle.getInt(p.a((int)1001), 2);
        this.b = bundle.getString(p.a((int)1002));
        this.c = bundle.getInt(p.a((int)1003), -1);
        this.d = c.a(v.F, bundle.getBundle(p.a((int)1004)));
        this.e = bundle.getInt(p.a((int)1005), 4);
        this.g = bundle.getBoolean(p.a((int)1006), false);
        this.f = null;
    }

    private p(String string, Throwable throwable, int n2, int n3, String string2, int n4, v v2, int n5, o o2, long l2, boolean bl) {
        boolean bl2;
        block4 : {
            block3 : {
                super(string, throwable, n2, l2);
                boolean bl3 = !bl || n3 == 1;
                a.a(bl3);
                if (throwable != null) break block3;
                bl2 = false;
                if (n3 != 3) break block4;
            }
            bl2 = true;
        }
        a.a(bl2);
        this.a = n3;
        this.b = string2;
        this.c = n4;
        this.d = v2;
        this.e = n5;
        this.f = o2;
        this.g = bl;
    }

    public static p a(IOException iOException, int n2) {
        return new p(0, iOException, n2);
    }

    @Deprecated
    public static p a(RuntimeException runtimeException) {
        return p.a(runtimeException, 1000);
    }

    public static p a(RuntimeException runtimeException, int n2) {
        return new p(2, runtimeException, n2);
    }

    public static p a(Throwable throwable, String string, int n2, v v2, int n3, boolean bl, int n4) {
        int n5 = v2 == null ? 4 : n3;
        p p2 = new p(1, throwable, null, n4, string, n2, v2, n5, bl);
        return p2;
    }

    private static String a(int n2, String string, String string2, int n3, v v2, int n4) {
        String string3;
        if (n2 != 0) {
            if (n2 != 1) {
                string3 = n2 != 3 ? "Unexpected runtime error" : "Remote error";
            } else {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(string2);
                stringBuilder.append(" error, index=");
                stringBuilder.append(n3);
                stringBuilder.append(", format=");
                stringBuilder.append((Object)v2);
                stringBuilder.append(", format_supported=");
                stringBuilder.append(h.a(n4));
                string3 = stringBuilder.toString();
            }
        } else {
            string3 = "Source error";
        }
        if (!TextUtils.isEmpty((CharSequence)string)) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string3);
            stringBuilder.append(": ");
            stringBuilder.append(string);
            string3 = stringBuilder.toString();
        }
        return string3;
    }

    p a(o o2) {
        p p2 = new p(ai.a(this.getMessage()), this.getCause(), this.i, this.a, this.b, this.c, this.d, this.e, o2, this.j, this.g);
        return p2;
    }
}

