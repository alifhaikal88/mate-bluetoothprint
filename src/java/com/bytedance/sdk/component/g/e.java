/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.bytedance.sdk.component.g.i
 *  com.bytedance.sdk.component.g.j
 *  java.lang.Object
 *  java.lang.String
 */
package com.bytedance.sdk.component.g;

import com.bytedance.sdk.component.g.i;
import com.bytedance.sdk.component.g.j;

public class e {
    private static j a = new j(){

        public i createThreadFactory(int n2, String string2) {
            return new i(n2, string2);
        }
    };

    public static j a() {
        return a;
    }

    public static void a(j j2) {
        a = j2;
    }

}

