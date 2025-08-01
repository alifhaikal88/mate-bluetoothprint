/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.text.TextUtils
 *  com.applovin.impl.mediation.a.f
 *  com.applovin.impl.mediation.debugger.ui.testmode.c
 *  com.applovin.impl.mediation.e
 *  com.applovin.impl.sdk.c.a
 *  com.applovin.impl.sdk.c.b
 *  com.applovin.impl.sdk.e.d
 *  com.applovin.impl.sdk.e.r
 *  com.applovin.impl.sdk.e.r$b
 *  com.applovin.impl.sdk.o
 *  java.lang.Boolean
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.List
 */
package com.applovin.impl.mediation.c;

import android.app.Activity;
import android.text.TextUtils;
import com.applovin.impl.mediation.a.f;
import com.applovin.impl.mediation.debugger.ui.testmode.c;
import com.applovin.impl.mediation.e;
import com.applovin.impl.sdk.c.b;
import com.applovin.impl.sdk.e.d;
import com.applovin.impl.sdk.e.r;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.y;
import java.util.List;

public class a
extends d {
    private final List<f> a;
    private final Activity b;

    public a(List<f> list, Activity activity, o o2) {
        super("TaskAutoInitAdapters", o2, true);
        this.a = list;
        this.b = activity;
    }

    public void run() {
        if (this.a.size() > 0) {
            if (y.a()) {
                y y2 = this.h;
                String string2 = this.g;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Auto-initing ");
                stringBuilder.append(this.a.size());
                stringBuilder.append(" adapters");
                String string3 = this.f.as().a() ? " in test mode" : "";
                stringBuilder.append(string3);
                stringBuilder.append("...");
                y2.b(string2, stringBuilder.toString());
            }
            if (TextUtils.isEmpty((CharSequence)this.f.u())) {
                this.f.d("max");
            } else if (!this.f.f()) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Auto-initing adapters for non-MAX mediation provider: ");
                stringBuilder.append(this.f.u());
                y.j("AppLovinSdk", stringBuilder.toString());
            }
            if (this.b == null) {
                y.j("AppLovinSdk", "\n**********\nAttempting to init 3rd-party SDKs without an Activity instance.\n**********\n");
            }
            if (((Boolean)this.f.a(com.applovin.impl.sdk.c.a.P)).booleanValue()) {
                f f2 = (f)this.a.get(0);
                a a2 = new a(f2, this.a, this.f, this.b);
                this.f.G().a((d)a2, r.b.a, f2.ap());
                return;
            }
            for (final f f3 : this.a) {
                this.f.G().a(new Runnable(){

                    public void run() {
                        a.this.h;
                        if (y.a()) {
                            y y2 = a.this.h;
                            String string2 = a.this.g;
                            StringBuilder stringBuilder = new StringBuilder();
                            stringBuilder.append("Auto-initing adapter: ");
                            stringBuilder.append((Object)f3);
                            y2.b(string2, stringBuilder.toString());
                        }
                        a.this.f.al().a(f3, a.this.b);
                    }
                });
            }
        }
    }

    public static class a
    extends d {
        private final f a;
        private final List<f> b;
        private final Activity c;

        private a(f f2, List<f> list, o o2, Activity activity) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("TaskSequentialInitAdapter:");
            stringBuilder.append(f2.ab());
            super(stringBuilder.toString(), o2, true);
            this.c = activity;
            this.a = f2;
            this.b = list;
        }

        public void run() {
            if (y.a()) {
                y y2 = this.h;
                String string2 = this.g;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Auto-initing ");
                stringBuilder.append((Object)this.a);
                stringBuilder.append("...");
                y2.b(string2, stringBuilder.toString());
            }
            this.f.al().a(this.a, this.c, new Runnable(){

                public void run() {
                    int n2;
                    a.this.h;
                    if (y.a()) {
                        y y2 = a.this.h;
                        String string2 = a.this.g;
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("Initialization task for adapter '");
                        stringBuilder.append(a.this.a.ac());
                        stringBuilder.append("' finished");
                        y2.b(string2, stringBuilder.toString());
                    }
                    if ((n2 = a.this.b.indexOf((Object)a.this.a)) < -1 + a.this.b.size()) {
                        f f2 = (f)a.this.b.get(n2 + 1);
                        a a2 = new a(f2, a.this.b, a.this.f, a.this.c);
                        a.this.f.G().a((d)a2, r.b.a, f2.ap());
                        return;
                    }
                    a.this.h;
                    if (y.a()) {
                        a.this.h.b(a.this.g, "Finished initializing adapters");
                    }
                }
            });
        }

    }

}

