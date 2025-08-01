/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.util.SparseArray
 *  com.bytedance.sdk.component.adexpress.c
 *  com.bytedance.sdk.openadsdk.core.b.c
 *  com.bytedance.sdk.openadsdk.core.b.c$a
 *  java.lang.Object
 *  java.lang.String
 *  org.json.JSONObject
 */
package com.bytedance.sdk.openadsdk.core.model;

import android.util.SparseArray;
import com.bytedance.sdk.openadsdk.core.b.c;
import org.json.JSONObject;

public class m
implements com.bytedance.sdk.component.adexpress.c {
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final long e;
    public final long f;
    public final int g;
    public final int h;
    public final int i;
    public final int j;
    public final String k;
    public int l;
    public JSONObject m;
    public SparseArray<c.a> n;
    public final boolean o;
    public int p;

    private m(a a2) {
        this.a = a2.g;
        this.b = a2.f;
        this.c = a2.e;
        this.d = a2.d;
        this.e = a2.c;
        this.f = a2.b;
        this.g = a2.h;
        this.h = a2.i;
        this.i = a2.j;
        this.j = a2.k;
        this.k = a2.l;
        this.n = a2.a;
        this.o = a2.p;
        this.l = a2.m;
        this.m = a2.n;
        this.p = a2.o;
    }

    public static class a {
        protected SparseArray<c.a> a = new SparseArray();
        private long b;
        private long c;
        private float d;
        private float e;
        private float f;
        private float g;
        private int h;
        private int i;
        private int j;
        private int k;
        private String l;
        private int m;
        private JSONObject n;
        private int o;
        private boolean p;

        public a a(float f2) {
            this.d = f2;
            return this;
        }

        public a a(int n2) {
            this.o = n2;
            return this;
        }

        public a a(long l2) {
            this.b = l2;
            return this;
        }

        public a a(SparseArray<c.a> sparseArray) {
            this.a = sparseArray;
            return this;
        }

        public a a(String string) {
            this.l = string;
            return this;
        }

        public a a(JSONObject jSONObject) {
            this.n = jSONObject;
            return this;
        }

        public a a(boolean bl) {
            this.p = bl;
            return this;
        }

        public m a() {
            return new m(this);
        }

        public a b(float f2) {
            this.e = f2;
            return this;
        }

        public a b(int n2) {
            this.m = n2;
            return this;
        }

        public a b(long l2) {
            this.c = l2;
            return this;
        }

        public a c(float f2) {
            this.f = f2;
            return this;
        }

        public a c(int n2) {
            this.h = n2;
            return this;
        }

        public a d(float f2) {
            this.g = f2;
            return this;
        }

        public a d(int n2) {
            this.i = n2;
            return this;
        }

        public a e(int n2) {
            this.j = n2;
            return this;
        }

        public a f(int n2) {
            this.k = n2;
            return this;
        }
    }

}

