/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.bytedance.sdk.component.b.a.m
 *  java.lang.Object
 *  java.lang.String
 *  java.util.ArrayList
 *  java.util.List
 */
package com.bytedance.sdk.component.b.a;

import com.bytedance.sdk.component.b.a.m;
import java.util.ArrayList;
import java.util.List;

public final class e
extends m {
    List<String> a;
    List<String> b;

    e(List<String> list, List<String> list2) {
        this.a = list;
        this.b = list2;
    }

    public static final class a {
        private final List<String> a = new ArrayList();
        private final List<String> b = new ArrayList();

        public a a(String string2, String string3) {
            this.a.add((Object)string2);
            this.b.add((Object)string3);
            return this;
        }

        public e a() {
            return new e(this.a, this.b);
        }
    }

}

