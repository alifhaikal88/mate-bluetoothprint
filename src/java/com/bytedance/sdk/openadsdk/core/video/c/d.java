/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.bykv.vk.openvk.component.video.a.d.d
 *  com.bykv.vk.openvk.component.video.api.a
 *  com.bykv.vk.openvk.component.video.api.a$a
 *  com.bykv.vk.openvk.component.video.api.c.a
 *  java.lang.Math
 *  java.lang.Object
 *  java.util.ArrayList
 *  java.util.Collections
 *  java.util.Iterator
 *  java.util.List
 */
package com.bytedance.sdk.openadsdk.core.video.c;

import com.bykv.vk.openvk.component.video.api.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

public class d
extends com.bykv.vk.openvk.component.video.a.d.d {
    private final List<b> a = Collections.synchronizedList((List)new ArrayList());
    private int b = 1;
    private int c = 1;
    private final a d;

    public d() {
        a a2;
        this.d = a2 = new a();
        super.a((a.a)a2);
        this.a(500);
    }

    static /* synthetic */ int a(d d2) {
        int n2 = d2.c;
        d2.c = n2 + 1;
        return n2;
    }

    public void a(a.a a2) {
        if (a2 instanceof b) {
            if (this.a.contains((Object)a2)) {
                return;
            }
            this.a.add((Object)((b)a2));
            return;
        }
        super.a(a2);
    }

    public void c(int n2) {
        this.b = Math.max((int)1, (int)n2);
    }

    public long p() {
        return super.p() * (long)this.b;
    }

    public long q() {
        return super.q() + (long)(-1 + this.c) * super.p();
    }

    public int t() {
        return this.c;
    }

    private class a
    implements a.a {
        private a() {
        }

        public void a(com.bykv.vk.openvk.component.video.api.a a2) {
            d.a(d.this);
            if (d.this.c <= d.this.b) {
                Iterator iterator = d.this.a.iterator();
                while (iterator.hasNext()) {
                    ((b)iterator.next()).a(d.this.c, d.this.b);
                }
                d.this.i();
                return;
            }
            Iterator iterator = d.this.a.iterator();
            while (iterator.hasNext()) {
                ((b)iterator.next()).a(a2);
            }
        }

        public void a(com.bykv.vk.openvk.component.video.api.a a2, int n2) {
            Iterator iterator = d.this.a.iterator();
            while (iterator.hasNext()) {
                ((b)iterator.next()).a(a2, n2);
            }
        }

        public void a(com.bykv.vk.openvk.component.video.api.a a2, int n2, int n3) {
            Iterator iterator = d.this.a.iterator();
            while (iterator.hasNext()) {
                ((b)iterator.next()).a(a2, n2, n3);
            }
        }

        public void a(com.bykv.vk.openvk.component.video.api.a a2, int n2, int n3, int n4) {
            Iterator iterator = d.this.a.iterator();
            while (iterator.hasNext()) {
                ((b)iterator.next()).a(a2, n2, n3, n4);
            }
        }

        public void a(com.bykv.vk.openvk.component.video.api.a a2, long l2) {
            Iterator iterator = d.this.a.iterator();
            while (iterator.hasNext()) {
                ((b)iterator.next()).a(a2, l2);
            }
        }

        public void a(com.bykv.vk.openvk.component.video.api.a a2, long l2, long l3) {
            Iterator iterator = d.this.a.iterator();
            while (iterator.hasNext()) {
                ((b)iterator.next()).a(a2, l2, l3);
            }
        }

        public void a(com.bykv.vk.openvk.component.video.api.a a2, com.bykv.vk.openvk.component.video.api.c.a a3) {
            Iterator iterator = d.this.a.iterator();
            while (iterator.hasNext()) {
                ((b)iterator.next()).a(a2, a3);
            }
        }

        public void a(com.bykv.vk.openvk.component.video.api.a a2, boolean bl) {
            Iterator iterator = d.this.a.iterator();
            while (iterator.hasNext()) {
                ((b)iterator.next()).a(a2, bl);
            }
        }

        public void b(com.bykv.vk.openvk.component.video.api.a a2) {
            Iterator iterator = d.this.a.iterator();
            while (iterator.hasNext()) {
                ((b)iterator.next()).b(a2);
            }
        }

        public void b(com.bykv.vk.openvk.component.video.api.a a2, int n2) {
            Iterator iterator = d.this.a.iterator();
            while (iterator.hasNext()) {
                ((b)iterator.next()).b(a2, n2);
            }
        }

        public void c(com.bykv.vk.openvk.component.video.api.a a2) {
            Iterator iterator = d.this.a.iterator();
            while (iterator.hasNext()) {
                ((b)iterator.next()).c(a2);
            }
        }

        public void d(com.bykv.vk.openvk.component.video.api.a a2) {
            Iterator iterator = d.this.a.iterator();
            while (iterator.hasNext()) {
                ((b)iterator.next()).d(a2);
            }
        }

        public void e(com.bykv.vk.openvk.component.video.api.a a2) {
            Iterator iterator = d.this.a.iterator();
            while (iterator.hasNext()) {
                ((b)iterator.next()).e(a2);
            }
        }
    }

    public static interface b
    extends a.a {
        public void a(int var1, int var2);
    }

}

