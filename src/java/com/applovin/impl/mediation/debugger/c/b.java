/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  com.applovin.impl.sdk.e.d
 *  com.applovin.impl.sdk.e.r
 *  com.applovin.impl.sdk.o
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.Map
 *  java.util.regex.Matcher
 *  java.util.regex.Pattern
 */
package com.applovin.impl.mediation.debugger.c;

import android.text.TextUtils;
import com.applovin.impl.mediation.debugger.a;
import com.applovin.impl.sdk.e.d;
import com.applovin.impl.sdk.e.r;
import com.applovin.impl.sdk.e.x;
import com.applovin.impl.sdk.network.c;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.p;
import com.applovin.impl.sdk.q;
import com.applovin.impl.sdk.r;
import com.applovin.impl.sdk.y;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class b
extends d {
    private final a a;

    public b(o o2, a a2) {
        super("TaskFetchDeveloperUri", o2);
        this.a = a2;
    }

    public void run() {
        String string2 = this.f.M() != null ? String.valueOf((Object)this.f.L().B().d()) : String.valueOf((Object)this.f.K().h().get((Object)"package_name"));
        if (y.a()) {
            y y2 = this.h;
            String string3 = this.g;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Looking up developer URI for package name: ");
            stringBuilder.append(string2);
            y2.b(string3, stringBuilder.toString());
        }
        c.a a2 = c.a(this.f).b("GET");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("https://play.google.com/store/apps/details?id=");
        stringBuilder.append(string2);
        x<String> x2 = new x<String>(a2.a(stringBuilder.toString()).a("").d(false).a(), this.f){

            @Override
            public void a(int n2, String string2, String string3) {
                if (y.a()) {
                    y y2 = this.h;
                    String string4 = this.g;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Unable to fetch developer URI due to: ");
                    stringBuilder.append(string2);
                    stringBuilder.append(", and received error code: ");
                    stringBuilder.append(n2);
                    y2.e(string4, stringBuilder.toString());
                }
                b.this.a.a(a.b.a);
            }

            @Override
            public void a(String string2, int n2) {
                Matcher matcher;
                if (TextUtils.isEmpty((CharSequence)string2)) {
                    if (y.a()) {
                        this.h.e(this.g, "No developer URI found - response is empty");
                    }
                    b.this.a.a(a.b.a);
                }
                if ((matcher = Pattern.compile((String)"(?<=\"appstore:developer_url\" content=\").+?(?=\">)").matcher((CharSequence)string2)).find()) {
                    String string3 = matcher.group();
                    if (y.a()) {
                        y y2 = this.h;
                        String string4 = this.g;
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("Found developer URI: ");
                        stringBuilder.append(string3);
                        y2.b(string4, stringBuilder.toString());
                    }
                    b.this.a.a(string3);
                    return;
                }
                if (y.a()) {
                    this.h.e(this.g, "Unable to find developer URI from the Play Store listing metadata");
                }
                b.this.a.a(a.b.a);
            }
        };
        this.f.G().a((d)x2);
    }

    public static interface a {
        public void a(a.b var1);

        public void a(String var1);
    }

}

