/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.exoplayer2.i.i.f
 *  com.applovin.exoplayer2.l.ai
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.util.ArrayList
 *  java.util.Collections
 *  java.util.List
 */
package com.applovin.exoplayer2.i.i;

import com.applovin.exoplayer2.i.a;
import com.applovin.exoplayer2.i.d;
import com.applovin.exoplayer2.i.h;
import com.applovin.exoplayer2.i.i.b;
import com.applovin.exoplayer2.i.i.f;
import com.applovin.exoplayer2.l.ai;
import com.applovin.exoplayer2.l.y;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class a
extends d {
    private final y a = new y();

    public a() {
        super("Mp4WebvttDecoder");
    }

    private static com.applovin.exoplayer2.i.a a(y y2, int n2) throws h {
        String string = null;
        a.a a2 = null;
        while (n2 > 0) {
            if (n2 >= 8) {
                int n3 = y2.q();
                int n4 = y2.q();
                int n5 = n2 - 8;
                int n6 = n3 - 8;
                String string2 = ai.a((byte[])y2.d(), (int)y2.c(), (int)n6);
                y2.e(n6);
                n2 = n5 - n6;
                if (n4 == 1937011815) {
                    a2 = f.a((String)string2);
                    continue;
                }
                if (n4 != 1885436268) continue;
                string = f.a(null, (String)string2.trim(), (List)Collections.emptyList());
                continue;
            }
            throw new h("Incomplete vtt cue box header found.");
        }
        if (string == null) {
            string = "";
        }
        if (a2 != null) {
            return a2.a(string).e();
        }
        return f.a((CharSequence)string);
    }

    @Override
    protected com.applovin.exoplayer2.i.f a(byte[] arrby, int n2, boolean bl) throws h {
        this.a.a(arrby, n2);
        ArrayList arrayList = new ArrayList();
        while (this.a.a() > 0) {
            if (this.a.a() >= 8) {
                int n3 = this.a.q();
                if (this.a.q() == 1987343459) {
                    arrayList.add((Object)a.a(this.a, n3 - 8));
                    continue;
                }
                this.a.e(n3 - 8);
                continue;
            }
            throw new h("Incomplete Mp4Webvtt Top Level box header found.");
        }
        return new b((List<com.applovin.exoplayer2.i.a>)arrayList);
    }
}

