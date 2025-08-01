/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.ironsource.sdk.a.a
 *  com.ironsource.sdk.a.f
 *  com.ironsource.sdk.l.d
 *  com.ironsource.sdk.utils.IronSourceStorageUtils
 *  com.ironsource.sdk.utils.SDKUtils
 *  java.lang.Enum
 *  java.lang.Exception
 *  java.lang.NoSuchFieldError
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.System
 *  java.util.HashMap
 *  java.util.Map
 *  org.json.JSONObject
 */
package com.ironsource.sdk.controller;

import com.ironsource.sdk.a.h;
import com.ironsource.sdk.h.c;
import com.ironsource.sdk.l.d;
import com.ironsource.sdk.utils.IronSourceStorageUtils;
import com.ironsource.sdk.utils.SDKUtils;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

final class f {
    long a;
    int b;
    int c;
    b d = b.a;
    private String e;
    private String f;
    private d g;

    f(JSONObject jSONObject, String string, String string2, d d2) {
        int n2;
        this.b = n2 = jSONObject.optInt("controllerSourceStrategy", -1);
        int n3 = n2 != 1 ? (n2 != 2 ? a.a : a.c) : a.b;
        this.c = n3;
        this.e = string;
        this.f = string2;
        this.g = d2;
    }

    private void a(c c2) {
        if (!this.g.b()) {
            this.g.a(c2, this.f);
        }
    }

    private c g() {
        return new c(this.e, "next_mobileController.html");
    }

    private c h() {
        return new c(this.e, "fallback_mobileController.html");
    }

    private void i() {
        try {
            c c2 = this.d();
            if (!c2.exists()) {
                return;
            }
            c c3 = this.h();
            if (c3.exists()) {
                c3.delete();
            }
            IronSourceStorageUtils.renameFile((String)c2.getPath(), (String)c3.getPath());
        }
        catch (Exception exception) {}
    }

    void a(b b2) {
        com.ironsource.sdk.a.a a2 = new com.ironsource.sdk.a.a().a("generalmessage", (Object)this.b).a("controllersource", (Object)b2.g);
        if (this.a > 0L) {
            a2.a("timingvalue", (Object)(System.currentTimeMillis() - this.a));
        }
        com.ironsource.sdk.a.f.a((h.a)h.v, (Map)a2.a);
    }

    final boolean a() {
        return this.d != b.a;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    final boolean b() {
        c c2;
        int n2 = 2.a[this.c - 1];
        if (n2 != 1) {
            if (n2 != 2) {
                if (n2 != 3) {
                    return false;
                }
                try {
                    c c3 = this.d();
                    c c4 = this.g();
                    if (!c4.exists() && !c3.exists()) {
                        this.a(new c(this.e, SDKUtils.getFileName((String)this.f)));
                        return false;
                    }
                    if (!c4.exists() && c3.exists()) {
                        b b2;
                        this.d = b2 = b.d;
                        this.a(b2);
                        this.a(new c(this.e, c4.getName()));
                        return true;
                    }
                    this.i();
                    if (IronSourceStorageUtils.renameFile((String)this.g().getPath(), (String)this.d().getPath())) {
                        b b3;
                        this.d = b3 = b.b;
                        this.a(b3);
                        this.c();
                        this.a(new c(this.e, c4.getName()));
                        return true;
                    }
                    if (this.e()) {
                        b b4;
                        this.d = b4 = b.e;
                        this.a(b4);
                        this.a(new c(this.e, c4.getName()));
                        return true;
                    }
                    this.a(new c(this.e, SDKUtils.getFileName((String)this.f)));
                    return false;
                }
                catch (Exception exception) {}
                return false;
            }
            this.i();
            c2 = new c(this.e, SDKUtils.getFileName((String)this.f));
        } else {
            IronSourceStorageUtils.deleteFile((c)this.d());
            c2 = new c(this.e, SDKUtils.getFileName((String)this.f));
        }
        this.a(c2);
        return false;
    }

    void c() {
        IronSourceStorageUtils.deleteFile((c)this.h());
    }

    final c d() {
        return new c(this.e, "mobileController.html");
    }

    boolean e() {
        boolean bl;
        block3 : {
            bl = false;
            try {
                if (this.h().exists()) break block3;
                return false;
            }
            catch (Exception exception) {}
        }
        bl = IronSourceStorageUtils.renameFile((String)this.h().getPath(), (String)this.d().getPath());
        return bl;
    }

    final JSONObject f() {
        return new JSONObject(this){
            private /* synthetic */ f a;
            {
                this.a = f2;
                this.putOpt("controllerSourceStrategy", (Object)this.a.b);
                this.putOpt("controllerSourceCode", (Object)this.a.d.g);
            }
        };
    }

    public static final class a
    extends Enum<a> {
        public static final int a = 1;
        public static final int b = 2;
        public static final int c = 3;
        private static final /* synthetic */ int[] d;

        static {
            d = new int[]{1, 2, 3};
        }

        public static int[] a() {
            return (int[])d.clone();
        }
    }

    public static final class b
    extends Enum<b> {
        public static final /* enum */ b a;
        public static final /* enum */ b b;
        public static final /* enum */ b c;
        public static final /* enum */ b d;
        public static final /* enum */ b e;
        public static final /* enum */ b f;
        private static final /* synthetic */ b[] h;
        int g;

        static {
            b b2;
            b b3;
            b b4;
            b b5;
            b b6;
            b b7;
            a = b3 = new b(0);
            b = b4 = new b(1);
            c = b7 = new b(2);
            d = b2 = new b(3);
            e = b5 = new b(4);
            f = b6 = new b(5);
            h = new b[]{b3, b4, b7, b2, b5, b6};
        }

        private b(int n3) {
            this.g = n3;
        }

        public static b valueOf(String string) {
            return (b)Enum.valueOf(b.class, (String)string);
        }

        public static b[] values() {
            return (b[])h.clone();
        }
    }

}

