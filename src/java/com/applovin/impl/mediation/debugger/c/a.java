/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.net.Uri
 *  android.net.Uri$Builder
 *  android.text.TextUtils
 *  com.applovin.impl.sdk.e.d
 *  com.applovin.impl.sdk.e.r
 *  com.applovin.impl.sdk.e.x
 *  com.applovin.impl.sdk.network.c
 *  com.applovin.impl.sdk.network.c$a
 *  com.applovin.impl.sdk.o
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 */
package com.applovin.impl.mediation.debugger.c;

import android.net.Uri;
import android.text.TextUtils;
import com.applovin.impl.mediation.debugger.a;
import com.applovin.impl.sdk.e.d;
import com.applovin.impl.sdk.e.r;
import com.applovin.impl.sdk.e.x;
import com.applovin.impl.sdk.network.c;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.y;

public class a
extends d {
    private final a a;
    private final String b;
    private String c;

    public a(o o2, String string, a a2) {
        super("TaskFetchAppAdsContent", o2);
        this.b = string;
        this.a = a2;
    }

    public void run() {
        Uri uri = Uri.parse((String)this.b);
        Uri uri2 = new Uri.Builder().scheme("https").authority(uri.getAuthority()).appendPath("app-ads.txt").build();
        Uri uri3 = new Uri.Builder().scheme("http").authority(uri.getAuthority()).appendPath("app-ads.txt").build();
        c c2 = c.a((o)this.f).b("GET").a(uri2.toString()).c(uri3.toString()).a((Object)"").d(false).a();
        this.c = uri2.toString();
        if (y.a()) {
            y y2 = this.h;
            String string = this.g;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Looking up app-ads.txt at ");
            stringBuilder.append(this.c);
            y2.b(string, stringBuilder.toString());
        }
        x<String> x2 = new x<String>(c2, this.f){

            public void a(int n2, String string, String string2) {
                if (y.a()) {
                    y y2 = this.h;
                    String string3 = this.g;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Unable to fetch app-ads.txt due to: ");
                    stringBuilder.append(string);
                    stringBuilder.append(", and received error code: ");
                    stringBuilder.append(n2);
                    y2.e(string3, stringBuilder.toString());
                }
                a.this.a.a(a.b.b, a.this.c);
            }

            public void a(String string, int n2) {
                if (TextUtils.isEmpty((CharSequence)string)) {
                    if (y.a()) {
                        this.h.e(this.g, "No app-ads.txt found");
                    }
                    a.this.a.a(a.b.b, a.this.c);
                    return;
                }
                if (y.a()) {
                    this.h.b(this.g, "Found app-ads.txt");
                }
                a.this.a.a(string, a.this.c);
            }
        };
        this.f.G().a((d)x2);
    }

    public static interface a {
        public void a(a.b var1, String var2);

        public void a(String var1, String var2);
    }

}

