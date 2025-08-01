/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.text.SpannedString
 *  android.text.TextUtils
 *  com.applovin.impl.sdk.utils.g
 *  com.applovin.sdk.R
 *  com.applovin.sdk.R$color
 *  com.applovin.sdk.R$drawable
 *  com.applovin.sdk.R$layout
 *  java.lang.CharSequence
 *  java.lang.Enum
 *  java.lang.Object
 *  java.lang.String
 */
package com.applovin.impl.mediation.debugger.ui.d;

import android.content.Context;
import android.text.SpannedString;
import android.text.TextUtils;
import com.applovin.impl.sdk.utils.g;
import com.applovin.sdk.R;

public class c {
    protected b b;
    protected boolean c;
    protected SpannedString d;
    protected SpannedString e;
    protected String f;
    protected String g;
    protected int h = 0;
    protected int i = 0;
    protected int j = -16777216;
    protected int k = -16777216;
    protected int l = 0;
    protected int m = 0;
    protected boolean n;

    private c(a a2) {
        this.b = a2.a;
        this.c = a2.b;
        this.d = a2.c;
        this.e = a2.d;
        this.f = a2.e;
        this.g = a2.f;
        this.h = a2.g;
        this.i = a2.h;
        this.j = a2.i;
        this.k = a2.j;
        this.l = a2.k;
        this.m = a2.l;
        this.n = a2.m;
    }

    protected c(b b2) {
        this.b = b2;
    }

    public static a a(b b2) {
        return new a(b2);
    }

    public static int h() {
        return b.f.a();
    }

    public static a p() {
        return c.a(b.e);
    }

    public int a() {
        return this.i;
    }

    public int b() {
        return this.m;
    }

    public boolean c() {
        return this.c;
    }

    public SpannedString d() {
        return this.e;
    }

    public int e() {
        return this.k;
    }

    public int g() {
        return this.h;
    }

    public int i() {
        return this.b.a();
    }

    public int j() {
        return this.b.b();
    }

    public boolean j_() {
        return this.n;
    }

    public SpannedString k() {
        return this.d;
    }

    public String l() {
        return this.f;
    }

    public String m() {
        return this.g;
    }

    public int n() {
        return this.j;
    }

    public int o() {
        return this.l;
    }

    public static class a {
        final b a;
        boolean b;
        SpannedString c;
        SpannedString d;
        String e;
        String f;
        int g = 0;
        int h = 0;
        int i = -16777216;
        int j = -16777216;
        int k = 0;
        int l = 0;
        boolean m;

        public a(b b2) {
            this.a = b2;
        }

        public a a(int n2) {
            this.h = n2;
            return this;
        }

        public a a(Context context) {
            this.h = R.drawable.applovin_ic_disclosure_arrow;
            this.l = g.a((int)R.color.applovin_sdk_disclosureButtonColor, (Context)context);
            return this;
        }

        public a a(SpannedString spannedString) {
            this.c = spannedString;
            return this;
        }

        public a a(String string) {
            SpannedString spannedString = !TextUtils.isEmpty((CharSequence)string) ? new SpannedString((CharSequence)string) : null;
            return this.a(spannedString);
        }

        public a a(boolean bl) {
            this.b = bl;
            return this;
        }

        public c a() {
            return new c(this);
        }

        public a b(int n2) {
            this.j = n2;
            return this;
        }

        public a b(SpannedString spannedString) {
            this.d = spannedString;
            return this;
        }

        public a b(String string) {
            SpannedString spannedString = !TextUtils.isEmpty((CharSequence)string) ? new SpannedString((CharSequence)string) : null;
            return this.b(spannedString);
        }

        public a b(boolean bl) {
            this.m = bl;
            return this;
        }

        public a c(int n2) {
            this.l = n2;
            return this;
        }

        public a c(String string) {
            this.e = string;
            return this;
        }

        public a d(String string) {
            this.f = string;
            return this;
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
        private final int g;

        static {
            b b2;
            b b3;
            b b4;
            b b5;
            b b6;
            b b7;
            a = b6 = new b(0);
            b = b7 = new b(1);
            c = b3 = new b(2);
            d = b2 = new b(3);
            e = b5 = new b(4);
            f = b4 = new b(5);
            h = new b[]{b6, b7, b3, b2, b5, b4};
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

        public int a() {
            return this.g;
        }

        public int b() {
            if (this == a) {
                return R.layout.mediation_debugger_list_section;
            }
            if (this == b) {
                return R.layout.mediation_debugger_list_section_centered;
            }
            if (this == c) {
                return 17367043;
            }
            if (this == d) {
                return R.layout.applovin_debugger_list_item_detail;
            }
            return R.layout.mediation_debugger_list_item_right_detail;
        }
    }

}

