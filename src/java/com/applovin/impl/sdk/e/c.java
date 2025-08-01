/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.net.Uri
 *  android.text.TextUtils
 *  java.io.File
 *  java.lang.Boolean
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.List
 *  java.util.concurrent.atomic.AtomicBoolean
 */
package com.applovin.impl.sdk.e;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.applovin.impl.sdk.ad.e;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.u;
import com.applovin.impl.sdk.y;
import java.io.File;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

public class c
extends com.applovin.impl.sdk.e.a {
    private final String e;
    private final e f;
    private final List<String> g;
    private final boolean h;
    private final com.applovin.impl.sdk.d.e i;
    private final o j;
    private final a k;

    public c(String string2, e e2, com.applovin.impl.sdk.d.e e3, o o2, a a2) {
        this(string2, e2, e2.L(), true, e3, o2, a2);
    }

    public c(String string2, e e2, List<String> list, boolean bl, com.applovin.impl.sdk.d.e e3, o o2, a a2) {
        super("AsyncTaskCacheResource", o2);
        this.e = string2;
        this.f = e2;
        this.g = list;
        this.h = bl;
        this.i = e3;
        this.j = o2;
        this.k = a2;
    }

    private void a(Uri uri) {
        if (this.d.get()) {
            return;
        }
        a a2 = this.k;
        if (a2 != null) {
            a2.a(uri);
        }
    }

    public Boolean b() throws Exception {
        boolean bl = this.d.get();
        Boolean bl2 = false;
        if (bl) {
            return bl2;
        }
        String string2 = this.j.S().a(this.a(), this.e, this.f.O(), this.g, this.h, this.i);
        if (TextUtils.isEmpty((CharSequence)string2)) {
            this.a(null);
            return bl2;
        }
        if (this.d.get()) {
            return bl2;
        }
        File file = this.j.S().a(string2, this.a());
        if (file == null) {
            if (y.a()) {
                y y2 = this.c;
                String string3 = this.b;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unable to retrieve File for cached filename = ");
                stringBuilder.append(string2);
                y2.e(string3, stringBuilder.toString());
            }
            this.a(null);
            return bl2;
        }
        if (this.d.get()) {
            return bl2;
        }
        Uri uri = Uri.fromFile((File)file);
        if (uri == null) {
            if (y.a()) {
                this.c.e(this.b, "Unable to extract Uri from file");
            }
            this.a(null);
            return bl2;
        }
        if (this.d.get()) {
            return bl2;
        }
        this.a(uri);
        return true;
    }

    public /* synthetic */ Object call() throws Exception {
        return this.b();
    }

    public static interface a {
        public void a(Uri var1);
    }

}

