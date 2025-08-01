/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.exoplayer2.l.q
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 */
package com.applovin.exoplayer2.e.g;

import com.applovin.exoplayer2.e.x;
import com.applovin.exoplayer2.l.a;
import com.applovin.exoplayer2.l.q;

public final class l {
    public final boolean a;
    public final String b;
    public final x.a c;
    public final int d;
    public final byte[] e;

    public l(boolean bl, String string, int n2, byte[] arrby, int n3, int n4, byte[] arrby2) {
        boolean bl2 = true;
        boolean bl3 = n2 == 0;
        if (arrby2 != null) {
            bl2 = false;
        }
        a.a(bl2 ^ bl3);
        this.a = bl;
        this.b = string;
        this.d = n2;
        this.e = arrby2;
        this.c = new x.a(l.a(string), arrby, n3, n4);
    }

    private static int a(String string) {
        if (string == null) {
            return 1;
        }
        string.hashCode();
        int n2 = -1;
        switch (string.hashCode()) {
            default: {
                break;
            }
            case 3049895: {
                if (!string.equals((Object)"cens")) break;
                n2 = 3;
                break;
            }
            case 3049879: {
                if (!string.equals((Object)"cenc")) break;
                n2 = 2;
                break;
            }
            case 3046671: {
                if (!string.equals((Object)"cbcs")) break;
                n2 = 1;
                break;
            }
            case 3046605: {
                if (!string.equals((Object)"cbc1")) break;
                n2 = 0;
            }
        }
        switch (n2) {
            default: {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unsupported protection scheme type '");
                stringBuilder.append(string);
                stringBuilder.append("'. Assuming AES-CTR crypto mode.");
                q.c((String)"TrackEncryptionBox", (String)stringBuilder.toString());
            }
            case 2: 
            case 3: {
                return 1;
            }
            case 0: 
            case 1: 
        }
        return 2;
    }
}

