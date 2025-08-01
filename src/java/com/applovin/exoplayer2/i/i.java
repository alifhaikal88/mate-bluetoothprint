/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.exoplayer2.i.a.a
 *  com.applovin.exoplayer2.i.a.b
 *  com.applovin.exoplayer2.i.c
 *  com.applovin.exoplayer2.i.e.a
 *  com.applovin.exoplayer2.i.f.a
 *  com.applovin.exoplayer2.i.g.c
 *  com.applovin.exoplayer2.i.h.a
 *  com.applovin.exoplayer2.i.i.g
 *  com.applovin.exoplayer2.v
 *  java.lang.IllegalArgumentException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.List
 */
package com.applovin.exoplayer2.i;

import com.applovin.exoplayer2.i.a.b;
import com.applovin.exoplayer2.i.e.a;
import com.applovin.exoplayer2.i.g;
import com.applovin.exoplayer2.i.g.c;
import com.applovin.exoplayer2.v;
import java.util.List;

public interface i {
    public static final i a = new i(){

        @Override
        public boolean a(v v2) {
            String string = v2.l;
            return "text/vtt".equals((Object)string) || "text/x-ssa".equals((Object)string) || "application/ttml+xml".equals((Object)string) || "application/x-mp4-vtt".equals((Object)string) || "application/x-subrip".equals((Object)string) || "application/x-quicktime-tx3g".equals((Object)string) || "application/cea-608".equals((Object)string) || "application/x-mp4-cea-608".equals((Object)string) || "application/cea-708".equals((Object)string) || "application/dvbsubs".equals((Object)string) || "application/pgs".equals((Object)string) || "text/x-exoplayer-cues".equals((Object)string);
            {
            }
        }

        @Override
        public g b(v v2) {
            String string = v2.l;
            if (string != null) {
                string.hashCode();
                int n2 = -1;
                switch (string.hashCode()) {
                    default: {
                        break;
                    }
                    case 1693976202: {
                        if (!string.equals((Object)"application/ttml+xml")) break;
                        n2 = 11;
                        break;
                    }
                    case 1668750253: {
                        if (!string.equals((Object)"application/x-subrip")) break;
                        n2 = 10;
                        break;
                    }
                    case 1566016562: {
                        if (!string.equals((Object)"application/cea-708")) break;
                        n2 = 9;
                        break;
                    }
                    case 1566015601: {
                        if (!string.equals((Object)"application/cea-608")) break;
                        n2 = 8;
                        break;
                    }
                    case 1201784583: {
                        if (!string.equals((Object)"text/x-exoplayer-cues")) break;
                        n2 = 7;
                        break;
                    }
                    case 930165504: {
                        if (!string.equals((Object)"application/x-mp4-cea-608")) break;
                        n2 = 6;
                        break;
                    }
                    case 822864842: {
                        if (!string.equals((Object)"text/x-ssa")) break;
                        n2 = 5;
                        break;
                    }
                    case 691401887: {
                        if (!string.equals((Object)"application/x-quicktime-tx3g")) break;
                        n2 = 4;
                        break;
                    }
                    case -1004728940: {
                        if (!string.equals((Object)"text/vtt")) break;
                        n2 = 3;
                        break;
                    }
                    case -1026075066: {
                        if (!string.equals((Object)"application/x-mp4-vtt")) break;
                        n2 = 2;
                        break;
                    }
                    case -1248334819: {
                        if (!string.equals((Object)"application/pgs")) break;
                        n2 = 1;
                        break;
                    }
                    case -1351681404: {
                        if (!string.equals((Object)"application/dvbsubs")) break;
                        n2 = 0;
                    }
                }
                switch (n2) {
                    default: {
                        break;
                    }
                    case 11: {
                        return new c();
                    }
                    case 10: {
                        return new com.applovin.exoplayer2.i.f.a();
                    }
                    case 9: {
                        return new b(v2.D, v2.n);
                    }
                    case 7: {
                        return new com.applovin.exoplayer2.i.c();
                    }
                    case 6: 
                    case 8: {
                        return new com.applovin.exoplayer2.i.a.a(string, v2.D, 16000L);
                    }
                    case 5: {
                        return new a(v2.n);
                    }
                    case 4: {
                        return new com.applovin.exoplayer2.i.h.a(v2.n);
                    }
                    case 3: {
                        return new com.applovin.exoplayer2.i.i.g();
                    }
                    case 2: {
                        return new com.applovin.exoplayer2.i.i.a();
                    }
                    case 1: {
                        return new com.applovin.exoplayer2.i.c.a();
                    }
                    case 0: {
                        return new com.applovin.exoplayer2.i.b.a((List<byte[]>)v2.n);
                    }
                }
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Attempted to create decoder for unsupported MIME type: ");
            stringBuilder.append(string);
            throw new IllegalArgumentException(stringBuilder.toString());
        }
    };

    public boolean a(v var1);

    public g b(v var1);

}

