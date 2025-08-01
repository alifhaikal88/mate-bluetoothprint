/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.text.TextUtils
 *  android.util.Log
 *  java.io.ByteArrayInputStream
 *  java.io.InputStream
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Collection
 *  java.util.Iterator
 */
package com.bytedance.sdk.component.d.c;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.bytedance.sdk.component.d.c;
import com.bytedance.sdk.component.d.c.c;
import com.bytedance.sdk.component.d.c.e;
import com.bytedance.sdk.component.d.c.f;
import com.bytedance.sdk.component.d.j;
import com.bytedance.sdk.component.d.m;
import com.bytedance.sdk.component.d.n;
import com.bytedance.sdk.component.d.r;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.Collection;
import java.util.Iterator;

public class b
implements n {
    private volatile f a;

    private b() {
    }

    public static n a(Context context, m m2) {
        b b2 = new b();
        b2.b(context, m2);
        return b2;
    }

    private void b(Context context, m m2) {
        if (this.a != null) {
            Log.w((String)"ImageLoader", (String)"already init!");
        }
        if (m2 == null) {
            m2 = e.a(context);
        }
        this.a = new f(context, m2);
    }

    @Override
    public j a(String string) {
        return new c.b(this.a).c(string);
    }

    @Override
    public InputStream a(String string, String string2) {
        if (this.a != null) {
            Collection<r> collection;
            Collection<c> collection2;
            if (TextUtils.isEmpty((CharSequence)string2)) {
                if (TextUtils.isEmpty((CharSequence)string)) {
                    return null;
                }
                string2 = com.bytedance.sdk.component.d.c.c.c.a(string);
            }
            if ((collection = this.a.a()) != null) {
                Iterator iterator = collection.iterator();
                while (iterator.hasNext()) {
                    byte[] arrby = (byte[])((r)iterator.next()).a((Object)string2);
                    if (arrby == null) continue;
                    return new ByteArrayInputStream(arrby);
                }
            }
            if ((collection2 = this.a.b()) != null) {
                Iterator iterator = collection2.iterator();
                while (iterator.hasNext()) {
                    InputStream inputStream = ((c)iterator.next()).a(string2);
                    if (inputStream == null) continue;
                    return inputStream;
                }
            }
        }
        return null;
    }

    @Override
    public boolean a(String string, String string2, String string3) {
        if (this.a != null) {
            c c2;
            if (TextUtils.isEmpty((CharSequence)string3)) {
                return false;
            }
            if (TextUtils.isEmpty((CharSequence)string2)) {
                if (TextUtils.isEmpty((CharSequence)string)) {
                    return false;
                }
                string2 = com.bytedance.sdk.component.d.c.c.c.a(string);
            }
            if ((c2 = this.a.a(string3)) != null) {
                return c2.b((Object)string2);
            }
        }
        return false;
    }
}

