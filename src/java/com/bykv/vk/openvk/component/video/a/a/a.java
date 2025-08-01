/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.media.MediaDataSource
 *  android.text.TextUtils
 *  com.bykv.vk.openvk.component.video.a.a.a.c
 *  com.bykv.vk.openvk.component.video.api.f.c
 *  java.io.IOException
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Thread
 *  java.util.concurrent.ConcurrentHashMap
 */
package com.bykv.vk.openvk.component.video.a.a;

import android.content.Context;
import android.media.MediaDataSource;
import android.text.TextUtils;
import com.bykv.vk.openvk.component.video.a.a.a.b;
import com.bykv.vk.openvk.component.video.a.a.a.c;
import java.io.IOException;
import java.util.concurrent.ConcurrentHashMap;

public class a
extends MediaDataSource {
    public static final ConcurrentHashMap<String, a> a = new ConcurrentHashMap();
    private final c b;
    private long c = Integer.MIN_VALUE;
    private final Context d;
    private final com.bykv.vk.openvk.component.video.api.c.c e;

    public a(Context context, com.bykv.vk.openvk.component.video.api.c.c c2) {
        this.d = context;
        this.e = c2;
        this.b = new b(context, c2);
    }

    public static a a(Context context, com.bykv.vk.openvk.component.video.api.c.c c2) {
        a a2 = new a(context, c2);
        a.put((Object)c2.n(), (Object)a2);
        return a2;
    }

    public com.bykv.vk.openvk.component.video.api.c.c a() {
        return this.e;
    }

    public void close() throws IOException {
        Object[] arrobject = new Object[]{"close: ", this.e.m()};
        com.bykv.vk.openvk.component.video.api.f.c.b((String)"SdkMediaDataSource", (Object[])arrobject);
        c c2 = this.b;
        if (c2 != null) {
            c2.b();
        }
        a.remove((Object)this.e.n());
    }

    public long getSize() throws IOException {
        if (this.c == Integer.MIN_VALUE) {
            if (this.d != null && !TextUtils.isEmpty((CharSequence)this.e.m())) {
                this.c = this.b.c();
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("getSize: ");
                stringBuilder.append(this.c);
                com.bykv.vk.openvk.component.video.api.f.c.b((String)"SdkMediaDataSource", (String)stringBuilder.toString());
            } else {
                return -1L;
            }
        }
        return this.c;
    }

    public int readAt(long l2, byte[] arrby, int n2, int n3) throws IOException {
        int n4 = this.b.a(l2, arrby, n2, n3);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("readAt: position = ");
        stringBuilder.append(l2);
        stringBuilder.append("  buffer.length =");
        stringBuilder.append(arrby.length);
        stringBuilder.append("  offset = ");
        stringBuilder.append(n2);
        stringBuilder.append(" size =");
        stringBuilder.append(n4);
        stringBuilder.append("  current = ");
        stringBuilder.append((Object)Thread.currentThread());
        com.bykv.vk.openvk.component.video.api.f.c.b((String)"SdkMediaDataSource", (String)stringBuilder.toString());
        return n4;
    }
}

