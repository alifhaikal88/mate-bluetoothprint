/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.graphics.Bitmap
 *  android.os.Bundle
 *  android.os.Parcelable
 *  android.text.Layout
 *  android.text.Layout$Alignment
 *  android.text.Spanned
 *  android.text.SpannedString
 *  android.text.TextUtils
 *  com.applovin.exoplayer2.common.base.Objects
 *  com.applovin.exoplayer2.g
 *  com.applovin.exoplayer2.g$a
 *  com.applovin.exoplayer2.i.a$
 *  com.applovin.exoplayer2.i.a$$ExternalSyntheticLambda0
 *  com.applovin.exoplayer2.l.a
 *  java.io.Serializable
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.Float
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.String
 */
package com.applovin.exoplayer2.i;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.Layout;
import android.text.Spanned;
import android.text.SpannedString;
import android.text.TextUtils;
import com.applovin.exoplayer2.common.base.Objects;
import com.applovin.exoplayer2.g;
import com.applovin.exoplayer2.i.a$;
import java.io.Serializable;

public final class a
implements g {
    public static final a a = new a().a("").e();
    public static final g.a<a> s = $ExternalSyntheticLambda0.INSTANCE;
    public final CharSequence b;
    public final Layout.Alignment c;
    public final Layout.Alignment d;
    public final Bitmap e;
    public final float f;
    public final int g;
    public final int h;
    public final float i;
    public final int j;
    public final float k;
    public final float l;
    public final boolean m;
    public final int n;
    public final int o;
    public final float p;
    public final int q;
    public final float r;

    public static /* synthetic */ a $r8$lambda$wTlDaWH2WbU9S4kdMBzkYrfaTsw(Bundle bundle) {
        return a.a(bundle);
    }

    private a(CharSequence charSequence, Layout.Alignment alignment, Layout.Alignment alignment2, Bitmap bitmap, float f2, int n2, int n3, float f3, int n4, int n5, float f4, float f5, float f6, boolean bl, int n6, int n7, float f7) {
        if (charSequence == null) {
            com.applovin.exoplayer2.l.a.b((Object)bitmap);
        } else {
            boolean bl2 = bitmap == null;
            com.applovin.exoplayer2.l.a.a((boolean)bl2);
        }
        this.b = charSequence instanceof Spanned ? SpannedString.valueOf((CharSequence)charSequence) : (charSequence != null ? charSequence.toString() : null);
        this.c = alignment;
        this.d = alignment2;
        this.e = bitmap;
        this.f = f2;
        this.g = n2;
        this.h = n3;
        this.i = f3;
        this.j = n4;
        this.k = f5;
        this.l = f6;
        this.m = bl;
        this.n = n6;
        this.o = n5;
        this.p = f4;
        this.q = n7;
        this.r = f7;
    }

    private static final a a(Bundle bundle) {
        Bitmap bitmap;
        Layout.Alignment alignment;
        Layout.Alignment alignment2;
        a a2 = new a();
        CharSequence charSequence = bundle.getCharSequence(a.a(0));
        if (charSequence != null) {
            a2.a(charSequence);
        }
        if ((alignment = (Layout.Alignment)bundle.getSerializable(a.a(1))) != null) {
            a2.a(alignment);
        }
        if ((alignment2 = (Layout.Alignment)bundle.getSerializable(a.a(2))) != null) {
            a2.b(alignment2);
        }
        if ((bitmap = (Bitmap)bundle.getParcelable(a.a(3))) != null) {
            a2.a(bitmap);
        }
        if (bundle.containsKey(a.a(4)) && bundle.containsKey(a.a(5))) {
            a2.a(bundle.getFloat(a.a(4)), bundle.getInt(a.a(5)));
        }
        if (bundle.containsKey(a.a(6))) {
            a2.a(bundle.getInt(a.a(6)));
        }
        if (bundle.containsKey(a.a(7))) {
            a2.a(bundle.getFloat(a.a(7)));
        }
        if (bundle.containsKey(a.a(8))) {
            a2.b(bundle.getInt(a.a(8)));
        }
        if (bundle.containsKey(a.a(10)) && bundle.containsKey(a.a(9))) {
            a2.b(bundle.getFloat(a.a(10)), bundle.getInt(a.a(9)));
        }
        if (bundle.containsKey(a.a(11))) {
            a2.b(bundle.getFloat(a.a(11)));
        }
        if (bundle.containsKey(a.a(12))) {
            a2.c(bundle.getFloat(a.a(12)));
        }
        if (bundle.containsKey(a.a(13))) {
            a2.c(bundle.getInt(a.a(13)));
        }
        if (!bundle.getBoolean(a.a(14), false)) {
            a2.d();
        }
        if (bundle.containsKey(a.a(15))) {
            a2.d(bundle.getInt(a.a(15)));
        }
        if (bundle.containsKey(a.a(16))) {
            a2.d(bundle.getFloat(a.a(16)));
        }
        return a2.e();
    }

    private static String a(int n2) {
        return Integer.toString((int)n2, (int)36);
    }

    public a a() {
        return new a(this);
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object != null) {
            Bitmap bitmap;
            Bitmap bitmap2;
            if (this.getClass() != object.getClass()) {
                return false;
            }
            a a2 = (a)object;
            return TextUtils.equals((CharSequence)this.b, (CharSequence)a2.b) && this.c == a2.c && this.d == a2.d && ((bitmap = this.e) == null ? a2.e == null : (bitmap2 = a2.e) != null && bitmap.sameAs(bitmap2)) && this.f == a2.f && this.g == a2.g && this.h == a2.h && this.i == a2.i && this.j == a2.j && this.k == a2.k && this.l == a2.l && this.m == a2.m && this.n == a2.n && this.o == a2.o && this.p == a2.p && this.q == a2.q && this.r == a2.r;
        }
        return false;
    }

    public int hashCode() {
        Object[] arrobject = new Object[]{this.b, this.c, this.d, this.e, Float.valueOf((float)this.f), this.g, this.h, Float.valueOf((float)this.i), this.j, Float.valueOf((float)this.k), Float.valueOf((float)this.l), this.m, this.n, this.o, Float.valueOf((float)this.p), this.q, Float.valueOf((float)this.r)};
        return Objects.hashCode((Object[])arrobject);
    }

    public static final class a {
        private CharSequence a;
        private Bitmap b;
        private Layout.Alignment c;
        private Layout.Alignment d;
        private float e;
        private int f;
        private int g;
        private float h;
        private int i;
        private int j;
        private float k;
        private float l;
        private float m;
        private boolean n;
        private int o;
        private int p;
        private float q;

        public a() {
            this.a = null;
            this.b = null;
            this.c = null;
            this.d = null;
            this.e = -3.4028235E38f;
            this.f = Integer.MIN_VALUE;
            this.g = Integer.MIN_VALUE;
            this.h = -3.4028235E38f;
            this.i = Integer.MIN_VALUE;
            this.j = Integer.MIN_VALUE;
            this.k = -3.4028235E38f;
            this.l = -3.4028235E38f;
            this.m = -3.4028235E38f;
            this.n = false;
            this.o = -16777216;
            this.p = Integer.MIN_VALUE;
        }

        private a(a a2) {
            this.a = a2.b;
            this.b = a2.e;
            this.c = a2.c;
            this.d = a2.d;
            this.e = a2.f;
            this.f = a2.g;
            this.g = a2.h;
            this.h = a2.i;
            this.i = a2.j;
            this.j = a2.o;
            this.k = a2.p;
            this.l = a2.k;
            this.m = a2.l;
            this.n = a2.m;
            this.o = a2.n;
            this.p = a2.q;
            this.q = a2.r;
        }

        public a a(float f2) {
            this.h = f2;
            return this;
        }

        public a a(float f2, int n2) {
            this.e = f2;
            this.f = n2;
            return this;
        }

        public a a(int n2) {
            this.g = n2;
            return this;
        }

        public a a(Bitmap bitmap) {
            this.b = bitmap;
            return this;
        }

        public a a(Layout.Alignment alignment) {
            this.c = alignment;
            return this;
        }

        public a a(CharSequence charSequence) {
            this.a = charSequence;
            return this;
        }

        public CharSequence a() {
            return this.a;
        }

        public int b() {
            return this.g;
        }

        public a b(float f2) {
            this.l = f2;
            return this;
        }

        public a b(float f2, int n2) {
            this.k = f2;
            this.j = n2;
            return this;
        }

        public a b(int n2) {
            this.i = n2;
            return this;
        }

        public a b(Layout.Alignment alignment) {
            this.d = alignment;
            return this;
        }

        public int c() {
            return this.i;
        }

        public a c(float f2) {
            this.m = f2;
            return this;
        }

        public a c(int n2) {
            this.o = n2;
            this.n = true;
            return this;
        }

        public a d() {
            this.n = false;
            return this;
        }

        public a d(float f2) {
            this.q = f2;
            return this;
        }

        public a d(int n2) {
            this.p = n2;
            return this;
        }

        public a e() {
            a a2 = new a(this.a, this.c, this.d, this.b, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.p, this.q);
            return a2;
        }
    }

}

