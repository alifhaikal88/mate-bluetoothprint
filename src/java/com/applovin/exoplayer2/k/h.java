/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.net.Uri
 *  android.util.Base64
 *  com.applovin.exoplayer2.ai
 *  com.applovin.exoplayer2.common.base.Charsets
 *  java.io.IOException
 *  java.lang.CharSequence
 *  java.lang.IllegalArgumentException
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.lang.Throwable
 *  java.net.URLDecoder
 *  java.nio.charset.Charset
 */
package com.applovin.exoplayer2.k;

import android.net.Uri;
import android.util.Base64;
import com.applovin.exoplayer2.ai;
import com.applovin.exoplayer2.common.base.Charsets;
import com.applovin.exoplayer2.k.e;
import com.applovin.exoplayer2.k.j;
import com.applovin.exoplayer2.k.l;
import com.applovin.exoplayer2.l.a;
import java.io.IOException;
import java.net.URLDecoder;
import java.nio.charset.Charset;

public final class h
extends e {
    private l a;
    private byte[] b;
    private int c;
    private int d;

    public h() {
        super(false);
    }

    public int a(byte[] arrby, int n2, int n3) {
        if (n3 == 0) {
            return 0;
        }
        int n4 = this.d;
        if (n4 == 0) {
            return -1;
        }
        int n5 = Math.min((int)n3, (int)n4);
        System.arraycopy((Object)com.applovin.exoplayer2.l.ai.a(this.b), (int)this.c, (Object)arrby, (int)n2, (int)n5);
        this.c = n5 + this.c;
        this.d -= n5;
        this.a(n5);
        return n5;
    }

    public long a(l l2) throws IOException {
        this.b(l2);
        this.a = l2;
        Uri uri = l2.a;
        String string = uri.getScheme();
        boolean bl = "data".equals((Object)string);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Unsupported scheme: ");
        stringBuilder.append(string);
        a.a(bl, (Object)stringBuilder.toString());
        String[] arrstring = com.applovin.exoplayer2.l.ai.a(uri.getSchemeSpecificPart(), ",");
        if (arrstring.length == 2) {
            String string2 = arrstring[1];
            if (arrstring[0].contains((CharSequence)";base64")) {
                try {
                    this.b = Base64.decode((String)string2, (int)0);
                }
                catch (IllegalArgumentException illegalArgumentException) {
                    StringBuilder stringBuilder2 = new StringBuilder();
                    stringBuilder2.append("Error while parsing Base64 encoded string: ");
                    stringBuilder2.append(string2);
                    throw ai.a((String)stringBuilder2.toString(), (Throwable)illegalArgumentException);
                }
            } else {
                this.b = com.applovin.exoplayer2.l.ai.c(URLDecoder.decode((String)string2, (String)Charsets.US_ASCII.name()));
            }
            if (l2.g <= (long)this.b.length) {
                int n2;
                this.c = n2 = (int)l2.g;
                this.d = this.b.length - n2;
                if (l2.h != -1L) {
                    this.d = (int)Math.min((long)this.d, (long)l2.h);
                }
                this.c(l2);
                if (l2.h != -1L) {
                    return l2.h;
                }
                return this.d;
            }
            this.b = null;
            throw new j(2008);
        }
        StringBuilder stringBuilder3 = new StringBuilder();
        stringBuilder3.append("Unexpected URI format: ");
        stringBuilder3.append((Object)uri);
        throw ai.a((String)stringBuilder3.toString(), null);
    }

    public Uri a() {
        l l2 = this.a;
        if (l2 != null) {
            return l2.a;
        }
        return null;
    }

    public void c() {
        if (this.b != null) {
            this.b = null;
            this.d();
        }
        this.a = null;
    }
}

