/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.io.InputStream
 *  java.lang.Object
 *  java.lang.String
 *  java.util.ArrayList
 *  java.util.List
 */
package com.bykv.vk.openvk.component.video.a.b.e;

import com.bykv.vk.openvk.component.video.a.b.e.a;
import com.bykv.vk.openvk.component.video.a.b.e.e;
import com.bykv.vk.openvk.component.video.a.b.i;
import com.bytedance.sdk.component.b.a.k;
import com.bytedance.sdk.component.b.a.n;
import com.bytedance.sdk.component.b.a.o;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

public class f
extends a {
    private n c;

    public f(n n2, e e2) {
        com.bytedance.sdk.component.b.a.f f2;
        this.c = n2;
        this.a = new ArrayList();
        if (n2 != null && (f2 = n2.g()) != null) {
            for (int i2 = 0; i2 < f2.a(); ++i2) {
                this.a.add((Object)new i.b(f2.a(i2), f2.b(i2)));
            }
        }
        this.b = e2;
    }

    @Override
    public int a() {
        return this.c.c();
    }

    @Override
    public String a(String string2, String string3) {
        if (this.a(string2) != null) {
            return this.a((String)string2).b;
        }
        return string3;
    }

    @Override
    public boolean b() {
        return this.c.c() >= 200 && this.c.c() < 300;
    }

    @Override
    public List<i.b> c() {
        return this.a;
    }

    @Override
    public InputStream d() {
        return this.c.f().c();
    }

    @Override
    public String e() {
        n n2 = this.c;
        if (n2 != null && n2.h() != null) {
            return this.c.h().toString();
        }
        return "http/1.1";
    }

    @Override
    public String f() {
        return this.a(this.c.c());
    }
}

