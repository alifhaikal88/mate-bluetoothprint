/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.bytedance.sdk.component.d.c.a.c
 *  com.bytedance.sdk.component.d.r
 *  java.lang.Object
 *  java.lang.String
 */
package com.bytedance.sdk.component.d.c.a.b;

import com.bytedance.sdk.component.d.r;

public class c
implements r {
    private int a;
    private int b;
    private int c;
    private com.bytedance.sdk.component.d.c.a.c<String, byte[]> d;

    public c(int n2, int n3) {
        this.c = n2;
        this.a = n3;
        this.d = new com.bytedance.sdk.component.d.c.a.c<String, byte[]>(n2){

            protected int a(String string, byte[] arrby) {
                if (arrby == null) {
                    return 0;
                }
                return arrby.length;
            }

            protected /* synthetic */ int b(Object object, Object object2) {
                return this.a((String)object, (byte[])object2);
            }
        };
    }

    public boolean a(String string, byte[] arrby) {
        if (string != null && arrby != null) {
            this.d.a((Object)string, (Object)arrby);
            return true;
        }
        return false;
    }

    public byte[] a(String string) {
        return (byte[])this.d.a((Object)string);
    }

    public boolean b(String string) {
        return this.d.a((Object)string) != null;
    }

}

