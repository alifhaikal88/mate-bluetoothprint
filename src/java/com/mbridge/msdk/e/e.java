/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.io.Serializable
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.System
 *  java.util.UUID
 *  org.json.JSONObject
 */
package com.mbridge.msdk.e;

import com.mbridge.msdk.e.h;
import java.io.Serializable;
import java.util.UUID;
import org.json.JSONObject;

public final class e
implements Serializable {
    private String a;
    private int b = 0;
    private int c = 0;
    private JSONObject d;
    private String e;
    private long f;
    private long g = 0L;
    private long h = 604800000L;
    private h i;
    private boolean j = false;
    private boolean k = false;

    public e(String string2) {
        this.a = string2;
        this.f = System.currentTimeMillis();
        this.e = UUID.randomUUID().toString();
    }

    public final String a() {
        return this.a;
    }

    public final void a(int n2) {
        this.b = n2;
    }

    public final void a(long l2) {
        this.f = l2;
    }

    public final void a(h h2) {
        this.i = h2;
    }

    final void a(String string2) {
        this.e = string2;
    }

    public final void a(JSONObject jSONObject) {
        this.d = jSONObject;
    }

    public final void a(boolean bl) {
        this.k = bl;
    }

    public final int b() {
        return this.b;
    }

    public final void b(int n2) {
        this.c = n2;
    }

    public final void b(long l2) {
        this.g = l2;
    }

    public final int c() {
        return this.c;
    }

    final void c(long l2) {
        this.h = l2;
    }

    public final JSONObject d() {
        return this.d;
    }

    public final String e() {
        return this.e;
    }

    public final long f() {
        return this.f;
    }

    public final long g() {
        return this.g;
    }

    public final long h() {
        return this.h;
    }

    public final h i() {
        return this.i;
    }

    public final boolean j() {
        return this.j;
    }

    public final boolean k() {
        return this.k;
    }
}

