/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.util.HashMap
 *  java.util.Map
 */
package com.ironsource.mediationsdk.adunit.b;

import android.text.TextUtils;
import com.ironsource.mediationsdk.adunit.b.b;
import com.ironsource.mediationsdk.adunit.b.d;
import com.ironsource.mediationsdk.adunit.b.f;
import java.util.HashMap;
import java.util.Map;

public final class e
extends f {
    public e(d d2) {
        super(d2);
    }

    public final void a() {
        this.a(b.K);
    }

    public final void a(long l2) {
        HashMap hashMap = new HashMap();
        hashMap.put((Object)"duration", (Object)l2);
        this.a(b.M, (Map<String, Object>)hashMap);
    }

    public final void a(long l2, int n2, String string2) {
        HashMap hashMap = new HashMap();
        hashMap.put((Object)"duration", (Object)l2);
        hashMap.put((Object)"errorCode", (Object)n2);
        if (!TextUtils.isEmpty((CharSequence)string2)) {
            hashMap.put((Object)"reason", (Object)string2);
        }
        this.a(b.L, (Map<String, Object>)hashMap);
    }

    public final void a(String string2) {
        HashMap hashMap = new HashMap();
        hashMap.put((Object)"ext1", (Object)string2);
        this.a(b.N, (Map<String, Object>)hashMap);
    }

    public final void b(String string2) {
        HashMap hashMap = new HashMap();
        hashMap.put((Object)"ext1", (Object)string2);
        this.a(b.O, (Map<String, Object>)hashMap);
    }

    public final void c(String string2) {
        HashMap hashMap = new HashMap();
        hashMap.put((Object)"auctionId", (Object)string2);
        this.a(b.R, (Map<String, Object>)hashMap);
    }
}

