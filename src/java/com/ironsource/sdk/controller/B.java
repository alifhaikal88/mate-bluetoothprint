/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Enum
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.Throwable
 *  java.util.ArrayList
 */
package com.ironsource.sdk.controller;

import java.util.ArrayList;

public final class b {
    private int a = a.a;
    private ArrayList b = new ArrayList();
    private String c;

    public b(String string) {
        this.c = string;
    }

    public final void a() {
        b b2 = this;
        synchronized (b2) {
            this.a = a.b;
            return;
        }
    }

    public final void a(Runnable runnable) {
        b b2 = this;
        synchronized (b2) {
            if (this.a != a.b) {
                this.b.add((Object)runnable);
                return;
            }
            runnable.run();
            return;
        }
    }

    public final void b() {
        b b2 = this;
        synchronized (b2) {
            this.a = a.a;
            return;
        }
    }

    public final void c() {
        b b2 = this;
        synchronized (b2) {
            Object[] arrobject = this.b.toArray();
            int n2 = 0;
            do {
                if (n2 >= arrobject.length) break;
                ((Runnable)arrobject[n2]).run();
                arrobject[n2] = null;
                ++n2;
            } while (true);
            try {
                this.b.clear();
                return;
            }
            catch (Throwable throwable) {
                throw throwable;
            }
        }
    }

    static final class a
    extends Enum<a> {
        public static final int a = 1;
        public static final int b = 2;
        private static final /* synthetic */ int[] c;

        static {
            c = new int[]{1, 2};
        }
    }

}

