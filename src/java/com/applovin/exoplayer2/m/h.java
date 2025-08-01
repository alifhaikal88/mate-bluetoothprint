/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.graphics.Point
 *  android.media.MediaCrypto
 *  android.media.MediaFormat
 *  android.os.Bundle
 *  android.os.Handler
 *  android.os.Handler$Callback
 *  android.os.Message
 *  android.os.SystemClock
 *  android.util.Pair
 *  android.view.Surface
 *  com.applovin.exoplayer2.as
 *  com.applovin.exoplayer2.as$-CC
 *  com.applovin.exoplayer2.at
 *  com.applovin.exoplayer2.c.e
 *  com.applovin.exoplayer2.c.g
 *  com.applovin.exoplayer2.c.h
 *  com.applovin.exoplayer2.d.e
 *  com.applovin.exoplayer2.f.g
 *  com.applovin.exoplayer2.f.g$a
 *  com.applovin.exoplayer2.f.g$b
 *  com.applovin.exoplayer2.f.g$c
 *  com.applovin.exoplayer2.l.a
 *  com.applovin.exoplayer2.l.ah
 *  com.applovin.exoplayer2.l.ai
 *  com.applovin.exoplayer2.l.q
 *  com.applovin.exoplayer2.l.t
 *  com.applovin.exoplayer2.l.u
 *  com.applovin.exoplayer2.m.b
 *  com.applovin.exoplayer2.m.d
 *  com.applovin.exoplayer2.m.g
 *  com.applovin.exoplayer2.m.l
 *  com.applovin.exoplayer2.m.m
 *  com.applovin.exoplayer2.m.n
 *  com.applovin.exoplayer2.m.n$a
 *  com.applovin.exoplayer2.m.o
 *  com.applovin.exoplayer2.p
 *  com.applovin.exoplayer2.v
 *  com.applovin.exoplayer2.v$a
 *  com.applovin.exoplayer2.w
 *  java.lang.Class
 *  java.lang.Double
 *  java.lang.Exception
 *  java.lang.IllegalStateException
 *  java.lang.Integer
 *  java.lang.InterruptedException
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.lang.Thread
 *  java.lang.Throwable
 *  java.nio.Buffer
 *  java.nio.ByteBuffer
 *  java.util.Collection
 *  java.util.Collections
 *  java.util.List
 */
package com.applovin.exoplayer2.m;

import android.content.Context;
import android.graphics.Point;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.util.Pair;
import android.view.Surface;
import com.applovin.exoplayer2.as;
import com.applovin.exoplayer2.at;
import com.applovin.exoplayer2.c.e;
import com.applovin.exoplayer2.f.g;
import com.applovin.exoplayer2.f.i;
import com.applovin.exoplayer2.f.j;
import com.applovin.exoplayer2.f.k;
import com.applovin.exoplayer2.f.l;
import com.applovin.exoplayer2.l.ah;
import com.applovin.exoplayer2.l.ai;
import com.applovin.exoplayer2.l.q;
import com.applovin.exoplayer2.l.t;
import com.applovin.exoplayer2.l.u;
import com.applovin.exoplayer2.m.d;
import com.applovin.exoplayer2.m.g;
import com.applovin.exoplayer2.m.l;
import com.applovin.exoplayer2.m.m;
import com.applovin.exoplayer2.m.n;
import com.applovin.exoplayer2.m.o;
import com.applovin.exoplayer2.p;
import com.applovin.exoplayer2.v;
import com.applovin.exoplayer2.w;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

public class h
extends j {
    private static final int[] c = new int[]{1920, 1600, 1440, 1280, 960, 854, 640, 540, 480};
    private static boolean d;
    private static boolean e;
    private int A;
    private long B;
    private long C;
    private long D;
    private int E;
    private int F;
    private int G;
    private int H;
    private float I;
    private o J;
    private boolean K;
    private int L;
    private l M;
    b b;
    private final Context f;
    private final m g;
    private final n.a h;
    private final long i;
    private final int j;
    private final boolean k;
    private a l;
    private boolean m;
    private boolean n;
    private Surface o;
    private d p;
    private boolean q;
    private int r;
    private boolean s;
    private boolean t;
    private boolean u;
    private long v;
    private long w;
    private long x;
    private int y;
    private int z;

    public h(Context context, g.b b2, k k2, long l2, boolean bl, Handler handler, n n2, int n3) {
        Context context2;
        super(2, b2, k2, bl, 30.0f);
        this.i = l2;
        this.j = n3;
        this.f = context2 = context.getApplicationContext();
        this.g = new m(context2);
        this.h = new n.a(handler, n2);
        this.k = h.aa();
        this.w = -9223372036854775807L;
        this.F = -1;
        this.G = -1;
        this.I = -1.0f;
        this.r = 1;
        this.L = 0;
        this.V();
    }

    public h(Context context, k k2, long l2, boolean bl, Handler handler, n n2, int n3) {
        this(context, g.b.a, k2, l2, bl, handler, n2, n3);
    }

    private void R() {
        this.P();
    }

    private void S() {
        long l2 = this.i > 0L ? SystemClock.elapsedRealtime() + this.i : -9223372036854775807L;
        this.w = l2;
    }

    private void T() {
        com.applovin.exoplayer2.f.g g2;
        this.s = false;
        if (ai.a >= 23 && this.K && (g2 = this.G()) != null) {
            this.b = new b(g2);
        }
    }

    private void U() {
        if (this.q) {
            this.h.a((Object)this.o);
        }
    }

    private void V() {
        this.J = null;
    }

    private void W() {
        o o2;
        if (!(this.F == -1 && this.G == -1 || (o2 = this.J) != null && o2.b == this.F && this.J.c == this.G && this.J.d == this.H && this.J.e == this.I)) {
            o o3;
            this.J = o3 = new o(this.F, this.G, this.H, this.I);
            this.h.a(o3);
        }
    }

    private void X() {
        o o2 = this.J;
        if (o2 != null) {
            this.h.a(o2);
        }
    }

    private void Y() {
        if (this.y > 0) {
            long l2 = SystemClock.elapsedRealtime();
            long l3 = l2 - this.x;
            this.h.a(this.y, l3);
            this.y = 0;
            this.x = l2;
        }
    }

    private void Z() {
        int n2 = this.E;
        if (n2 != 0) {
            this.h.a(this.D, n2);
            this.D = 0L;
            this.E = 0;
        }
    }

    protected static int a(i i2, v v2) {
        if (v2.m != -1) {
            int n2 = v2.n.size();
            int n3 = 0;
            for (int i3 = 0; i3 < n2; ++i3) {
                n3 += ((byte[])v2.n.get(i3)).length;
            }
            return n3 + v2.m;
        }
        return h.c(i2, v2);
    }

    private static List<i> a(k k2, v v2, boolean bl, boolean bl2) throws l.b {
        Pair<Integer, Integer> pair;
        String string = v2.l;
        if (string == null) {
            return Collections.emptyList();
        }
        List<i> list = com.applovin.exoplayer2.f.l.a(k2.getDecoderInfos(string, bl, bl2), v2);
        if ("video/dolby-vision".equals((Object)string) && (pair = com.applovin.exoplayer2.f.l.a(v2)) != null) {
            int n2 = (Integer)pair.first;
            if (n2 != 16 && n2 != 256) {
                if (n2 == 512) {
                    list.addAll(k2.getDecoderInfos("video/avc", bl, bl2));
                }
            } else {
                list.addAll(k2.getDecoderInfos("video/hevc", bl, bl2));
            }
        }
        return Collections.unmodifiableList(list);
    }

    private void a(long l2, long l3, v v2) {
        l l4 = this.M;
        if (l4 != null) {
            l4.a(l2, l3, v2, this.H());
        }
    }

    private static void a(MediaFormat mediaFormat, int n2) {
        mediaFormat.setFeatureEnabled("tunneled-playback", true);
        mediaFormat.setInteger("audio-session-id", n2);
    }

    private static void a(com.applovin.exoplayer2.f.g g2, byte[] arrby) {
        Bundle bundle = new Bundle();
        bundle.putByteArray("hdr10-plus-info", arrby);
        g2.a(bundle);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private void a(Object object) throws p {
        Surface surface = object instanceof Surface ? (Surface)object : null;
        if (surface == null) {
            d d2 = this.p;
            if (d2 != null) {
                surface = d2;
            } else {
                i i2 = this.I();
                if (i2 != null && this.b(i2)) {
                    surface = d.a((Context)this.f, (boolean)i2.g);
                    this.p = surface;
                }
            }
        }
        if (this.o != surface) {
            this.o = surface;
            this.g.a(surface);
            this.q = false;
            int n2 = this.d_();
            com.applovin.exoplayer2.f.g g2 = this.G();
            if (g2 != null) {
                if (ai.a >= 23 && surface != null && !this.m) {
                    this.a(g2, surface);
                } else {
                    this.J();
                    this.E();
                }
            }
            if (surface != null && surface != this.p) {
                this.X();
                this.T();
                if (n2 != 2) return;
                this.S();
                return;
            }
            this.V();
            this.T();
            return;
        }
        if (surface == null || surface == this.p) return;
        this.X();
        this.U();
    }

    private static boolean aa() {
        return "NVIDIA".equals((Object)ai.c);
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Lifted jumps to return sites
     */
    private static boolean ab() {
        block170 : {
            block171 : {
                block168 : {
                    block169 : {
                        var0 = ai.a;
                        var1_1 = 6;
                        var2_2 = 2;
                        if (var0 > 28) break block168;
                        var7_3 = ai.b;
                        var7_3.hashCode();
                        switch (var7_3.hashCode()) {
                            case 825323514: {
                                if (!var7_3.equals((Object)"machuca")) break;
                                var9_4 = 6;
                                ** break;
                            }
                            case 3415681: {
                                if (!var7_3.equals((Object)"once")) break;
                                var9_4 = 5;
                                ** break;
                            }
                            case -64886864: {
                                if (!var7_3.equals((Object)"magnolia")) break;
                                var9_4 = 4;
                                ** break;
                            }
                            case -1012436106: {
                                if (!var7_3.equals((Object)"oneday")) break;
                                var9_4 = 3;
                                ** break;
                            }
                            case -1220066608: {
                                if (!var7_3.equals((Object)"dangalUHD")) break;
                                var9_4 = 2;
                                ** break;
                            }
                            case -1220081023: {
                                if (!var7_3.equals((Object)"dangalFHD")) break;
                                var9_4 = 1;
                                ** break;
                            }
                            case -1339091551: {
                                if (var7_3.equals((Object)"dangal")) break block169;
                            }
                        }
                        var9_4 = -1;
                        ** break;
                    }
                    var9_4 = 0;
lbl38: // 8 sources:
                    switch (var9_4) {
                        default: {
                            ** break;
                        }
                        case 0: 
                        case 1: 
                        case 2: 
                        case 3: 
                        case 4: 
                        case 5: 
                        case 6: 
                    }
                    return true;
                }
                if (ai.a <= 27 && "HWEML".equals((Object)ai.b)) {
                    return true;
                }
                if (ai.a > 26) return false;
                var3_5 = ai.b;
                var3_5.hashCode();
                switch (var3_5.hashCode()) {
                    case 2048855701: {
                        if (!var3_5.equals((Object)"HWWAS-H")) break;
                        var1_1 = 139;
                        ** break;
                    }
                    case 2048319463: {
                        if (!var3_5.equals((Object)"HWVNS-H")) break;
                        var1_1 = 138;
                        ** break;
                    }
                    case 2047252157: {
                        if (!var3_5.equals((Object)"ELUGA_Prim")) break;
                        var1_1 = 137;
                        ** break;
                    }
                    case 2047190025: {
                        if (!var3_5.equals((Object)"ELUGA_Note")) break;
                        var1_1 = 136;
                        ** break;
                    }
                    case 2033393791: {
                        if (!var3_5.equals((Object)"ASUS_X00AD_2")) break;
                        var1_1 = 135;
                        ** break;
                    }
                    case 2030379515: {
                        if (!var3_5.equals((Object)"HWCAM-H")) break;
                        var1_1 = 134;
                        ** break;
                    }
                    case 2029784656: {
                        if (!var3_5.equals((Object)"HWBLN-H")) break;
                        var1_1 = 133;
                        ** break;
                    }
                    case 2019281702: {
                        if (!var3_5.equals((Object)"DM-01K")) break;
                        var1_1 = 132;
                        ** break;
                    }
                    case 2006372676: {
                        if (!var3_5.equals((Object)"BRAVIA_ATV3_4K")) break;
                        var1_1 = 131;
                        ** break;
                    }
                    case 1977196784: {
                        if (!var3_5.equals((Object)"Infinix-X572")) break;
                        var1_1 = 130;
                        ** break;
                    }
                    case 1906253259: {
                        if (!var3_5.equals((Object)"PB2-670M")) break;
                        var1_1 = 129;
                        ** break;
                    }
                    case 1865889110: {
                        if (!var3_5.equals((Object)"santoni")) break;
                        var1_1 = 128;
                        ** break;
                    }
                    case 1709443163: {
                        if (!var3_5.equals((Object)"iball8735_9806")) break;
                        var1_1 = 127;
                        ** break;
                    }
                    case 1691544261: {
                        if (!var3_5.equals((Object)"CPH1715")) break;
                        var1_1 = 126;
                        ** break;
                    }
                    case 1691543273: {
                        if (!var3_5.equals((Object)"CPH1609")) break;
                        var1_1 = 125;
                        ** break;
                    }
                    case 1522194893: {
                        if (!var3_5.equals((Object)"woods_f")) break;
                        var1_1 = 124;
                        ** break;
                    }
                    case 1349174697: {
                        if (!var3_5.equals((Object)"htc_e56ml_dtul")) break;
                        var1_1 = 123;
                        ** break;
                    }
                    case 1306947716: {
                        if (!var3_5.equals((Object)"EverStar_S")) break;
                        var1_1 = 122;
                        ** break;
                    }
                    case 1280332038: {
                        if (!var3_5.equals((Object)"hwALE-H")) break;
                        var1_1 = 121;
                        ** break;
                    }
                    case 1176899427: {
                        if (!var3_5.equals((Object)"itel_S41")) break;
                        var1_1 = 120;
                        ** break;
                    }
                    case 1150207623: {
                        if (!var3_5.equals((Object)"LS-5017")) break;
                        var1_1 = 119;
                        ** break;
                    }
                    case 1060579533: {
                        if (!var3_5.equals((Object)"panell_d")) break;
                        var1_1 = 118;
                        ** break;
                    }
                    case 958008161: {
                        if (!var3_5.equals((Object)"j2xlteins")) break;
                        var1_1 = 117;
                        ** break;
                    }
                    case 917340916: {
                        if (!var3_5.equals((Object)"A7000plus")) break;
                        var1_1 = 116;
                        ** break;
                    }
                    case 835649806: {
                        if (!var3_5.equals((Object)"manning")) break;
                        var1_1 = 115;
                        ** break;
                    }
                    case 794040393: {
                        if (!var3_5.equals((Object)"GIONEE_WBL7519")) break;
                        var1_1 = 114;
                        ** break;
                    }
                    case 794038622: {
                        if (!var3_5.equals((Object)"GIONEE_WBL7365")) break;
                        var1_1 = 113;
                        ** break;
                    }
                    case 793982701: {
                        if (!var3_5.equals((Object)"GIONEE_WBL5708")) break;
                        var1_1 = 112;
                        ** break;
                    }
                    case 507412548: {
                        if (!var3_5.equals((Object)"QM16XE_U")) break;
                        var1_1 = 111;
                        ** break;
                    }
                    case 407160593: {
                        if (!var3_5.equals((Object)"Pixi5-10_4G")) break;
                        var1_1 = 110;
                        ** break;
                    }
                    case 316246818: {
                        if (!var3_5.equals((Object)"TB3-850M")) break;
                        var1_1 = 109;
                        ** break;
                    }
                    case 316246811: {
                        if (!var3_5.equals((Object)"TB3-850F")) break;
                        var1_1 = 108;
                        ** break;
                    }
                    case 316215116: {
                        if (!var3_5.equals((Object)"TB3-730X")) break;
                        var1_1 = 107;
                        ** break;
                    }
                    case 316215098: {
                        if (!var3_5.equals((Object)"TB3-730F")) break;
                        var1_1 = 106;
                        ** break;
                    }
                    case 308517133: {
                        if (!var3_5.equals((Object)"A7020a48")) break;
                        var1_1 = 105;
                        ** break;
                    }
                    case 307593612: {
                        if (!var3_5.equals((Object)"A7010a48")) break;
                        var1_1 = 104;
                        ** break;
                    }
                    case 287431619: {
                        if (!var3_5.equals((Object)"griffin")) break;
                        var1_1 = 103;
                        ** break;
                    }
                    case 245388979: {
                        if (!var3_5.equals((Object)"marino_f")) break;
                        var1_1 = 102;
                        ** break;
                    }
                    case 182191441: {
                        if (!var3_5.equals((Object)"CPY83_I00")) break;
                        var1_1 = 101;
                        ** break;
                    }
                    case 165221241: {
                        if (!var3_5.equals((Object)"A2016a40")) break;
                        var1_1 = 100;
                        ** break;
                    }
                    case 102844228: {
                        if (!var3_5.equals((Object)"le_x6")) break;
                        var1_1 = 99;
                        ** break;
                    }
                    case 101370885: {
                        if (!var3_5.equals((Object)"l5460")) break;
                        var1_1 = 98;
                        ** break;
                    }
                    case 98715550: {
                        if (!var3_5.equals((Object)"i9031")) break;
                        var1_1 = 97;
                        ** break;
                    }
                    case 82882791: {
                        if (!var3_5.equals((Object)"X3_HK")) break;
                        var1_1 = 96;
                        ** break;
                    }
                    case 80963634: {
                        if (!var3_5.equals((Object)"V23GB")) break;
                        var1_1 = 95;
                        ** break;
                    }
                    case 76404911: {
                        if (!var3_5.equals((Object)"Q4310")) break;
                        var1_1 = 94;
                        ** break;
                    }
                    case 76404105: {
                        if (!var3_5.equals((Object)"Q4260")) break;
                        var1_1 = 93;
                        ** break;
                    }
                    case 76402249: {
                        if (!var3_5.equals((Object)"PRO7S")) break;
                        var1_1 = 92;
                        ** break;
                    }
                    case 66216390: {
                        if (!var3_5.equals((Object)"F3311")) break;
                        var1_1 = 91;
                        ** break;
                    }
                    case 66215433: {
                        if (!var3_5.equals((Object)"F3215")) break;
                        var1_1 = 90;
                        ** break;
                    }
                    case 66215431: {
                        if (!var3_5.equals((Object)"F3213")) break;
                        var1_1 = 89;
                        ** break;
                    }
                    case 66215429: {
                        if (!var3_5.equals((Object)"F3211")) break;
                        var1_1 = 88;
                        ** break;
                    }
                    case 66214473: {
                        if (!var3_5.equals((Object)"F3116")) break;
                        var1_1 = 87;
                        ** break;
                    }
                    case 66214470: {
                        if (!var3_5.equals((Object)"F3113")) break;
                        var1_1 = 86;
                        ** break;
                    }
                    case 66214468: {
                        if (!var3_5.equals((Object)"F3111")) break;
                        var1_1 = 85;
                        ** break;
                    }
                    case 65355429: {
                        if (!var3_5.equals((Object)"E5643")) break;
                        var1_1 = 84;
                        ** break;
                    }
                    case 61542055: {
                        if (!var3_5.equals((Object)"A1601")) break;
                        var1_1 = 83;
                        ** break;
                    }
                    case 55178625: {
                        if (!var3_5.equals((Object)"Aura_Note_2")) break;
                        var1_1 = 82;
                        ** break;
                    }
                    case 51350594: {
                        if (!var3_5.equals((Object)"602LV")) break;
                        var1_1 = 81;
                        ** break;
                    }
                    case 51349633: {
                        if (!var3_5.equals((Object)"601LV")) break;
                        var1_1 = 80;
                        ** break;
                    }
                    case 41325051: {
                        if (!var3_5.equals((Object)"MEIZU_M5")) break;
                        var1_1 = 79;
                        ** break;
                    }
                    case 3386211: {
                        if (!var3_5.equals((Object)"p212")) break;
                        var1_1 = 78;
                        ** break;
                    }
                    case 3351335: {
                        if (!var3_5.equals((Object)"mido")) break;
                        var1_1 = 77;
                        ** break;
                    }
                    case 3284551: {
                        if (!var3_5.equals((Object)"kate")) break;
                        var1_1 = 76;
                        ** break;
                    }
                    case 3154429: {
                        if (!var3_5.equals((Object)"fugu")) break;
                        var1_1 = 75;
                        ** break;
                    }
                    case 2689555: {
                        if (!var3_5.equals((Object)"XE2X")) break;
                        var1_1 = 74;
                        ** break;
                    }
                    case 2464648: {
                        if (!var3_5.equals((Object)"Q427")) break;
                        var1_1 = 73;
                        ** break;
                    }
                    case 2463773: {
                        if (!var3_5.equals((Object)"Q350")) break;
                        var1_1 = 72;
                        ** break;
                    }
                    case 2436959: {
                        if (!var3_5.equals((Object)"P681")) break;
                        var1_1 = 71;
                        ** break;
                    }
                    case 2133184: {
                        if (!var3_5.equals((Object)"F04J")) break;
                        var1_1 = 70;
                        ** break;
                    }
                    case 2133182: {
                        if (!var3_5.equals((Object)"F04H")) break;
                        var1_1 = 69;
                        ** break;
                    }
                    case 2133151: {
                        if (!var3_5.equals((Object)"F03H")) break;
                        var1_1 = 68;
                        ** break;
                    }
                    case 2133120: {
                        if (!var3_5.equals((Object)"F02H")) break;
                        var1_1 = 67;
                        ** break;
                    }
                    case 2133091: {
                        if (!var3_5.equals((Object)"F01J")) break;
                        var1_1 = 66;
                        ** break;
                    }
                    case 2133089: {
                        if (!var3_5.equals((Object)"F01H")) break;
                        var1_1 = 65;
                        ** break;
                    }
                    case 1514185: {
                        if (!var3_5.equals((Object)"1714")) break;
                        var1_1 = 64;
                        ** break;
                    }
                    case 1514184: {
                        if (!var3_5.equals((Object)"1713")) break;
                        var1_1 = 63;
                        ** break;
                    }
                    case 1513190: {
                        if (!var3_5.equals((Object)"1601")) break;
                        var1_1 = 62;
                        ** break;
                    }
                    case 101481: {
                        if (!var3_5.equals((Object)"flo")) break;
                        var1_1 = 61;
                        ** break;
                    }
                    case 99329: {
                        if (!var3_5.equals((Object)"deb")) break;
                        var1_1 = 60;
                        ** break;
                    }
                    case 98848: {
                        if (!var3_5.equals((Object)"cv3")) break;
                        var1_1 = 59;
                        ** break;
                    }
                    case 98846: {
                        if (!var3_5.equals((Object)"cv1")) break;
                        var1_1 = 58;
                        ** break;
                    }
                    case 88274: {
                        if (!var3_5.equals((Object)"Z80")) break;
                        var1_1 = 57;
                        ** break;
                    }
                    case 80618: {
                        if (!var3_5.equals((Object)"QX1")) break;
                        var1_1 = 56;
                        ** break;
                    }
                    case 79305: {
                        if (!var3_5.equals((Object)"PLE")) break;
                        var1_1 = 55;
                        ** break;
                    }
                    case 78669: {
                        if (!var3_5.equals((Object)"P85")) break;
                        var1_1 = 54;
                        ** break;
                    }
                    case 76779: {
                        if (!var3_5.equals((Object)"MX6")) break;
                        var1_1 = 53;
                        ** break;
                    }
                    case 75739: {
                        if (!var3_5.equals((Object)"M5c")) break;
                        var1_1 = 52;
                        ** break;
                    }
                    case 75537: {
                        if (!var3_5.equals((Object)"M04")) break;
                        var1_1 = 51;
                        ** break;
                    }
                    case 73405: {
                        if (!var3_5.equals((Object)"JGZ")) break;
                        var1_1 = 50;
                        ** break;
                    }
                    case 3483: {
                        if (!var3_5.equals((Object)"mh")) break;
                        var1_1 = 49;
                        ** break;
                    }
                    case 3091: {
                        if (!var3_5.equals((Object)"b5")) break;
                        var1_1 = 48;
                        ** break;
                    }
                    case 2719: {
                        if (!var3_5.equals((Object)"V5")) break;
                        var1_1 = 47;
                        ** break;
                    }
                    case 2715: {
                        if (!var3_5.equals((Object)"V1")) break;
                        var1_1 = 46;
                        ** break;
                    }
                    case 2564: {
                        if (!var3_5.equals((Object)"Q5")) break;
                        var1_1 = 45;
                        ** break;
                    }
                    case 2126: {
                        if (!var3_5.equals((Object)"C1")) break;
                        var1_1 = 44;
                        ** break;
                    }
                    case -56598463: {
                        if (!var3_5.equals((Object)"woods_fn")) break;
                        var1_1 = 43;
                        ** break;
                    }
                    case -173639913: {
                        if (!var3_5.equals((Object)"ELUGA_A3_Pro")) break;
                        var1_1 = 42;
                        ** break;
                    }
                    case -277133239: {
                        if (!var3_5.equals((Object)"Z12_PRO")) break;
                        var1_1 = 41;
                        ** break;
                    }
                    case -282781963: {
                        if (!var3_5.equals((Object)"BLACK-1X")) break;
                        var1_1 = 40;
                        ** break;
                    }
                    case -290434366: {
                        if (!var3_5.equals((Object)"taido_row")) break;
                        var1_1 = 39;
                        ** break;
                    }
                    case -430914369: {
                        if (!var3_5.equals((Object)"Pixi4-7_3G")) break;
                        var1_1 = 38;
                        ** break;
                    }
                    case -521118391: {
                        if (!var3_5.equals((Object)"GIONEE_GBL7360")) break;
                        var1_1 = 37;
                        ** break;
                    }
                    case -575125681: {
                        if (!var3_5.equals((Object)"GiONEE_CBL7513")) break;
                        var1_1 = 36;
                        ** break;
                    }
                    case -782144577: {
                        if (!var3_5.equals((Object)"OnePlus5T")) break;
                        var1_1 = 35;
                        ** break;
                    }
                    case -788334647: {
                        if (!var3_5.equals((Object)"whyred")) break;
                        var1_1 = 34;
                        ** break;
                    }
                    case -794946968: {
                        if (!var3_5.equals((Object)"watson")) break;
                        var1_1 = 33;
                        ** break;
                    }
                    case -797483286: {
                        if (!var3_5.equals((Object)"SVP-DTV15")) break;
                        var1_1 = 32;
                        ** break;
                    }
                    case -821392978: {
                        if (!var3_5.equals((Object)"A7000-a")) break;
                        var1_1 = 31;
                        ** break;
                    }
                    case -842500323: {
                        if (!var3_5.equals((Object)"nicklaus_f")) break;
                        var1_1 = 30;
                        ** break;
                    }
                    case -879245230: {
                        if (!var3_5.equals((Object)"tcl_eu")) break;
                        var1_1 = 29;
                        ** break;
                    }
                    case -958336948: {
                        if (!var3_5.equals((Object)"ELUGA_Ray_X")) break;
                        var1_1 = 28;
                        ** break;
                    }
                    case -965403638: {
                        if (!var3_5.equals((Object)"s905x018")) break;
                        var1_1 = 27;
                        ** break;
                    }
                    case -993250458: {
                        if (!var3_5.equals((Object)"A10-70L")) break;
                        var1_1 = 26;
                        ** break;
                    }
                    case -993250464: {
                        if (!var3_5.equals((Object)"A10-70F")) break;
                        var1_1 = 25;
                        ** break;
                    }
                    case -1052835013: {
                        if (!var3_5.equals((Object)"namath")) break;
                        var1_1 = 24;
                        ** break;
                    }
                    case -1139198265: {
                        if (!var3_5.equals((Object)"Slate_Pro")) break;
                        var1_1 = 23;
                        ** break;
                    }
                    case -1180384755: {
                        if (!var3_5.equals((Object)"iris60")) break;
                        var1_1 = 22;
                        ** break;
                    }
                    case -1217592143: {
                        if (!var3_5.equals((Object)"BRAVIA_ATV2")) break;
                        var1_1 = 21;
                        ** break;
                    }
                    case -1320080169: {
                        if (!var3_5.equals((Object)"GiONEE_GBL7319")) break;
                        var1_1 = 20;
                        ** break;
                    }
                    case -1481772729: {
                        if (!var3_5.equals((Object)"panell_dt")) break;
                        var1_1 = 19;
                        ** break;
                    }
                    case -1481772730: {
                        if (!var3_5.equals((Object)"panell_ds")) break;
                        var1_1 = 18;
                        ** break;
                    }
                    case -1481772737: {
                        if (!var3_5.equals((Object)"panell_dl")) break;
                        var1_1 = 17;
                        ** break;
                    }
                    case -1554255044: {
                        if (!var3_5.equals((Object)"vernee_M5")) break;
                        var1_1 = 16;
                        ** break;
                    }
                    case -1600724499: {
                        if (!var3_5.equals((Object)"pacificrim")) break;
                        var1_1 = 15;
                        ** break;
                    }
                    case -1615810839: {
                        if (!var3_5.equals((Object)"Phantom6")) break;
                        var1_1 = 14;
                        ** break;
                    }
                    case -1680025915: {
                        if (!var3_5.equals((Object)"ComioS1")) break;
                        var1_1 = 13;
                        ** break;
                    }
                    case -1696512866: {
                        if (!var3_5.equals((Object)"XT1663")) break;
                        var1_1 = 12;
                        ** break;
                    }
                    case -1885099851: {
                        if (!var3_5.equals((Object)"RAIJIN")) break;
                        var1_1 = 11;
                        ** break;
                    }
                    case -1931988508: {
                        if (!var3_5.equals((Object)"AquaPowerM")) break;
                        var1_1 = 10;
                        ** break;
                    }
                    case -1936688065: {
                        if (!var3_5.equals((Object)"PGN611")) break;
                        var1_1 = 9;
                        ** break;
                    }
                    case -1936688066: {
                        if (!var3_5.equals((Object)"PGN610")) break;
                        var1_1 = 8;
                        ** break;
                    }
                    case -1936688988: {
                        if (!var3_5.equals((Object)"PGN528")) break;
                        var1_1 = 7;
                        ** break;
                    }
                    case -1978990237: {
                        if (!var3_5.equals((Object)"NX573J")) {
                            break;
                        }
                        break block170;
                    }
                    case -1978993182: {
                        if (!var3_5.equals((Object)"NX541J")) break;
                        var1_1 = 5;
                        ** break;
                    }
                    case -2022874474: {
                        if (!var3_5.equals((Object)"CP8676_I02")) break;
                        var1_1 = 4;
                        ** break;
                    }
                    case -2097309513: {
                        if (!var3_5.equals((Object)"K50a40")) break;
                        var1_1 = 3;
                        ** break;
                    }
                    case -2144781160: {
                        if (!var3_5.equals((Object)"GIONEE_SWW1631")) break;
                        var1_1 = 2;
                        ** break;
                    }
                    case -2144781185: {
                        if (!var3_5.equals((Object)"GIONEE_SWW1627")) break;
                        var1_1 = 1;
                        ** break;
                    }
                    case -2144781245: {
                        if (var3_5.equals((Object)"GIONEE_SWW1609")) break block171;
                    }
                }
                var1_1 = -1;
                ** break;
            }
            var1_1 = 0;
        }
        switch (var1_1) {
            default: {
                var5_6 = ai.d;
                var5_6.hashCode();
                switch (var5_6.hashCode()) {
                    case 2006367: {
                        if (!var5_6.equals((Object)"AFTN")) {
                            break;
                        }
                        ** GOTO lbl631
                    }
                    case 2006354: {
                        if (!var5_6.equals((Object)"AFTA")) break;
                        var2_2 = 1;
                        ** break;
                    }
                    case -594534941: {
                        if (var5_6.equals((Object)"JSN-L21")) ** GOTO lbl630
                    }
                }
                var2_2 = -1;
                ** break;
lbl630: // 1 sources:
                var2_2 = 0;
lbl631: // 4 sources:
                switch (var2_2) {
                    default: {
                        return false;
                    }
                    case 0: 
                    case 1: 
                    case 2: 
                }
            }
            case 0: 
            case 1: 
            case 2: 
            case 3: 
            case 4: 
            case 5: 
            case 6: 
            case 7: 
            case 8: 
            case 9: 
            case 10: 
            case 11: 
            case 12: 
            case 13: 
            case 14: 
            case 15: 
            case 16: 
            case 17: 
            case 18: 
            case 19: 
            case 20: 
            case 21: 
            case 22: 
            case 23: 
            case 24: 
            case 25: 
            case 26: 
            case 27: 
            case 28: 
            case 29: 
            case 30: 
            case 31: 
            case 32: 
            case 33: 
            case 34: 
            case 35: 
            case 36: 
            case 37: 
            case 38: 
            case 39: 
            case 40: 
            case 41: 
            case 42: 
            case 43: 
            case 44: 
            case 45: 
            case 46: 
            case 47: 
            case 48: 
            case 49: 
            case 50: 
            case 51: 
            case 52: 
            case 53: 
            case 54: 
            case 55: 
            case 56: 
            case 57: 
            case 58: 
            case 59: 
            case 60: 
            case 61: 
            case 62: 
            case 63: 
            case 64: 
            case 65: 
            case 66: 
            case 67: 
            case 68: 
            case 69: 
            case 70: 
            case 71: 
            case 72: 
            case 73: 
            case 74: 
            case 75: 
            case 76: 
            case 77: 
            case 78: 
            case 79: 
            case 80: 
            case 81: 
            case 82: 
            case 83: 
            case 84: 
            case 85: 
            case 86: 
            case 87: 
            case 88: 
            case 89: 
            case 90: 
            case 91: 
            case 92: 
            case 93: 
            case 94: 
            case 95: 
            case 96: 
            case 97: 
            case 98: 
            case 99: 
            case 100: 
            case 101: 
            case 102: 
            case 103: 
            case 104: 
            case 105: 
            case 106: 
            case 107: 
            case 108: 
            case 109: 
            case 110: 
            case 111: 
            case 112: 
            case 113: 
            case 114: 
            case 115: 
            case 116: 
            case 117: 
            case 118: 
            case 119: 
            case 120: 
            case 121: 
            case 122: 
            case 123: 
            case 124: 
            case 125: 
            case 126: 
            case 127: 
            case 128: 
            case 129: 
            case 130: 
            case 131: 
            case 132: 
            case 133: 
            case 134: 
            case 135: 
            case 136: 
            case 137: 
            case 138: 
            case 139: 
        }
        return true;
    }

    /*
     * Exception decompiling
     */
    private static Point b(i var0, v var1) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl133.1 : ACONST_NULL : trying to set 0 previously set to 1
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:203)
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:1489)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:308)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:182)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:127)
        // org.benf.cfr.reader.entities.attributes.f.c(AttributeCode.java:96)
        // org.benf.cfr.reader.entities.g.p(Method.java:396)
        // org.benf.cfr.reader.entities.d.e(ClassFile.java:890)
        // org.benf.cfr.reader.entities.d.b(ClassFile.java:792)
        // org.benf.cfr.reader.b.a(Driver.java:128)
        // org.benf.cfr.reader.a.a(CfrDriverImpl.java:63)
        // com.njlabs.showjava.decompilers.JavaExtractionWorker.decompileWithCFR(JavaExtractionWorker.kt:61)
        // com.njlabs.showjava.decompilers.JavaExtractionWorker.doWork(JavaExtractionWorker.kt:130)
        // com.njlabs.showjava.decompilers.BaseDecompiler.withAttempt(BaseDecompiler.kt:108)
        // com.njlabs.showjava.workers.DecompilerWorker$b.run(DecompilerWorker.kt:118)
        // java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1167)
        // java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:641)
        // java.lang.Thread.run(Thread.java:929)
        throw new IllegalStateException("Decompilation failed");
    }

    private boolean b(i i2) {
        return ai.a >= 23 && !this.K && !this.b(i2.a) && (!i2.g || d.a((Context)this.f));
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Lifted jumps to return sites
     */
    private static int c(i var0, v var1_1) {
        block18 : {
            block19 : {
                var2_2 = var1_1.q;
                var3_3 = var1_1.r;
                if (var2_2 == -1) return -1;
                if (var3_3 == -1) {
                    return -1;
                }
                var4_4 = var1_1.l;
                var5_5 = "video/dolby-vision".equals((Object)var4_4);
                var6_6 = 1;
                if (var5_5) {
                    var11_7 = com.applovin.exoplayer2.f.l.a(var1_1);
                    var4_4 = var11_7 != null && ((var12_8 = ((Integer)var11_7.first).intValue()) == 512 || var12_8 == var6_6 || var12_8 == 2) ? "video/avc" : "video/hevc";
                }
                var4_4.hashCode();
                var8_9 = var4_4.hashCode();
                var9_10 = 4;
                switch (var8_9) {
                    case 1599127257: {
                        if (!var4_4.equals((Object)"video/x-vnd.on2.vp9")) break;
                        var6_6 = 5;
                        ** break;
                    }
                    case 1599127256: {
                        if (!var4_4.equals((Object)"video/x-vnd.on2.vp8")) break;
                        var6_6 = 4;
                        ** break;
                    }
                    case 1331836730: {
                        if (!var4_4.equals((Object)"video/avc")) break;
                        var6_6 = 3;
                        ** break;
                    }
                    case 1187890754: {
                        if (!var4_4.equals((Object)"video/mp4v-es")) break;
                        var6_6 = 2;
                        ** break;
                    }
                    case -1662541442: {
                        if (!var4_4.equals((Object)"video/hevc")) {
                            break;
                        }
                        break block18;
                    }
                    case -1664118616: {
                        if (var4_4.equals((Object)"video/3gpp")) break block19;
                    }
                }
                var6_6 = -1;
                ** break;
            }
            var6_6 = 0;
        }
        switch (var6_6) {
            default: {
                return -1;
            }
            case 3: {
                if ("BRAVIA 4K 2015".equals((Object)ai.d) != false) return -1;
                if ("Amazon".equals((Object)ai.c)) {
                    if ("KFSOWI".equals((Object)ai.d) != false) return -1;
                    if ("AFTS".equals((Object)ai.d) && var0.g) {
                        return -1;
                    }
                }
                var10_11 = 16 * (16 * (ai.a((int)var2_2, (int)16) * ai.a((int)var3_3, (int)16)));
                ** break;
            }
            case 1: 
            case 5: {
                var10_11 = var2_2 * var3_3;
                return var10_11 * 3 / (var9_10 * 2);
            }
            case 0: 
            case 2: 
            case 4: 
        }
        var10_11 = var2_2 * var3_3;
lbl59: // 2 sources:
        var9_10 = 2;
        return var10_11 * 3 / (var9_10 * 2);
    }

    private static boolean g(long l2) {
        return l2 < -30000L;
    }

    private static boolean h(long l2) {
        return l2 < -500000L;
    }

    void B() {
        this.u = true;
        if (!this.s) {
            this.s = true;
            this.h.a((Object)this.o);
            this.q = true;
        }
    }

    @Override
    protected void C() {
        super.C();
        this.T();
    }

    @Override
    protected boolean F() {
        return this.K && ai.a < 23;
    }

    @Override
    protected void M() {
        super.M();
        this.A = 0;
    }

    @Override
    protected float a(float f2, v v2, v[] arrv) {
        int n2 = arrv.length;
        float f3 = -1.0f;
        for (int i2 = 0; i2 < n2; ++i2) {
            float f4 = arrv[i2].s;
            if (f4 == -1.0f) continue;
            f3 = Math.max((float)f3, (float)f4);
        }
        if (f3 == -1.0f) {
            return -1.0f;
        }
        return f3 * f2;
    }

    @Override
    protected int a(k k2, v v2) throws l.b {
        if (!u.b((String)v2.l)) {
            return as.-CC.b((int)0);
        }
        boolean bl = v2.o != null;
        List<i> list = h.a(k2, v2, bl, false);
        if (bl && list.isEmpty()) {
            list = h.a(k2, v2, false, false);
        }
        if (list.isEmpty()) {
            return as.-CC.b((int)1);
        }
        if (!h.c(v2)) {
            return as.-CC.b((int)2);
        }
        i i2 = (i)list.get(0);
        boolean bl2 = i2.a(v2);
        int n2 = i2.c(v2) ? 16 : 8;
        int n3 = 0;
        if (bl2) {
            List<i> list2 = h.a(k2, v2, bl, true);
            boolean bl3 = list2.isEmpty();
            n3 = 0;
            if (!bl3) {
                i i3 = (i)list2.get(0);
                boolean bl4 = i3.a(v2);
                n3 = 0;
                if (bl4) {
                    boolean bl5 = i3.c(v2);
                    n3 = 0;
                    if (bl5) {
                        n3 = 32;
                    }
                }
            }
        }
        int n4 = bl2 ? 4 : 3;
        return as.-CC.a((int)n4, (int)n2, (int)n3);
    }

    protected MediaFormat a(v v2, String string, a a2, float f2, boolean bl, int n2) {
        Pair<Integer, Integer> pair;
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", string);
        mediaFormat.setInteger("width", v2.q);
        mediaFormat.setInteger("height", v2.r);
        t.a((MediaFormat)mediaFormat, (List)v2.n);
        t.a((MediaFormat)mediaFormat, (String)"frame-rate", (float)v2.s);
        t.a((MediaFormat)mediaFormat, (String)"rotation-degrees", (int)v2.t);
        t.a((MediaFormat)mediaFormat, (com.applovin.exoplayer2.m.b)v2.x);
        if ("video/dolby-vision".equals((Object)v2.l) && (pair = com.applovin.exoplayer2.f.l.a(v2)) != null) {
            t.a((MediaFormat)mediaFormat, (String)"profile", (int)((Integer)pair.first));
        }
        mediaFormat.setInteger("max-width", a2.a);
        mediaFormat.setInteger("max-height", a2.b);
        t.a((MediaFormat)mediaFormat, (String)"max-input-size", (int)a2.c);
        if (ai.a >= 23) {
            mediaFormat.setInteger("priority", 0);
            if (f2 != -1.0f) {
                mediaFormat.setFloat("operating-rate", f2);
            }
        }
        if (bl) {
            mediaFormat.setInteger("no-post-process", 1);
            mediaFormat.setInteger("auto-frc", 0);
        }
        if (n2 != 0) {
            h.a(mediaFormat, n2);
        }
        return mediaFormat;
    }

    @Override
    protected com.applovin.exoplayer2.c.h a(i i2, v v2, v v3) {
        com.applovin.exoplayer2.c.h h2 = i2.a(v2, v3);
        int n2 = h2.e;
        if (v3.q > this.l.a || v3.r > this.l.b) {
            n2 |= 256;
        }
        if (h.a(i2, v3) > this.l.c) {
            n2 |= 64;
        }
        int n3 = n2;
        String string = i2.a;
        int n4 = n3 != 0 ? 0 : h2.d;
        com.applovin.exoplayer2.c.h h3 = new com.applovin.exoplayer2.c.h(string, v2, v3, n4, n3);
        return h3;
    }

    @Override
    protected com.applovin.exoplayer2.c.h a(w w2) throws p {
        com.applovin.exoplayer2.c.h h2 = super.a(w2);
        this.h.a(w2.b, h2);
        return h2;
    }

    @Override
    protected g.a a(i i2, v v2, MediaCrypto mediaCrypto, float f2) {
        a a2;
        d d2 = this.p;
        if (d2 != null && d2.a != i2.g) {
            this.p.release();
            this.p = null;
        }
        String string = i2.c;
        this.l = a2 = this.a(i2, v2, this.u());
        boolean bl = this.k;
        int n2 = this.K ? this.L : 0;
        MediaFormat mediaFormat = this.a(v2, string, a2, f2, bl, n2);
        if (this.o == null) {
            if (this.b(i2)) {
                if (this.p == null) {
                    this.p = d.a((Context)this.f, (boolean)i2.g);
                }
                this.o = this.p;
            } else {
                throw new IllegalStateException();
            }
        }
        return g.a.a((i)i2, (MediaFormat)mediaFormat, (v)v2, (Surface)this.o, (MediaCrypto)mediaCrypto);
    }

    @Override
    protected com.applovin.exoplayer2.f.h a(Throwable throwable, i i2) {
        return new g(throwable, i2, this.o);
    }

    protected a a(i i2, v v2, v[] arrv) {
        int n2 = v2.q;
        int n3 = v2.r;
        int n4 = h.a(i2, v2);
        if (arrv.length == 1) {
            int n5;
            if (n4 != -1 && (n5 = h.c(i2, v2)) != -1) {
                n4 = Math.min((int)((int)(1.5f * (float)n4)), (int)n5);
            }
            return new a(n2, n3, n4);
        }
        int n6 = arrv.length;
        boolean bl = false;
        for (int i3 = 0; i3 < n6; ++i3) {
            v v3 = arrv[i3];
            if (v2.x != null && v3.x == null) {
                v3 = v3.a().a(v2.x).a();
            }
            if (i2.a((v)v2, (v)v3).d == 0) continue;
            boolean bl2 = v3.q == -1 || v3.r == -1;
            bl |= bl2;
            n2 = Math.max((int)n2, (int)v3.q);
            n3 = Math.max((int)n3, (int)v3.r);
            n4 = Math.max((int)n4, (int)h.a(i2, v3));
        }
        if (bl) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Resolutions unknown. Codec max resolution: ");
            stringBuilder.append(n2);
            stringBuilder.append("x");
            stringBuilder.append(n3);
            q.c((String)"MediaCodecVideoRenderer", (String)stringBuilder.toString());
            Point point = h.b(i2, v2);
            if (point != null) {
                n2 = Math.max((int)n2, (int)point.x);
                n3 = Math.max((int)n3, (int)point.y);
                n4 = Math.max((int)n4, (int)h.c(i2, v2.a().g(n2).h(n3).a()));
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append("Codec max resolution adjusted to: ");
                stringBuilder2.append(n2);
                stringBuilder2.append("x");
                stringBuilder2.append(n3);
                q.c((String)"MediaCodecVideoRenderer", (String)stringBuilder2.toString());
            }
        }
        return new a(n2, n3, n4);
    }

    @Override
    protected List<i> a(k k2, v v2, boolean bl) throws l.b {
        return h.a(k2, v2, bl, this.K);
    }

    @Override
    public void a(float f2, float f3) throws p {
        super.a(f2, f3);
        this.g.a(f2);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public void a(int n2, Object object) throws p {
        if (n2 != 1) {
            if (n2 != 7) {
                if (n2 != 10) {
                    if (n2 != 4) {
                        if (n2 != 5) {
                            super.a(n2, object);
                            return;
                        }
                        this.g.a(((Integer)object).intValue());
                        return;
                    }
                    this.r = (Integer)object;
                    com.applovin.exoplayer2.f.g g2 = this.G();
                    if (g2 == null) return;
                    g2.c(this.r);
                    return;
                }
                int n3 = (Integer)object;
                if (this.L == n3) return;
                this.L = n3;
                if (!this.K) return;
                this.J();
                return;
            }
            this.M = (l)object;
            return;
        }
        this.a(object);
    }

    @Override
    protected void a(long l2, boolean bl) throws p {
        super.a(l2, bl);
        this.T();
        this.g.c();
        this.B = -9223372036854775807L;
        this.v = -9223372036854775807L;
        this.z = 0;
        if (bl) {
            this.S();
            return;
        }
        this.w = -9223372036854775807L;
    }

    @Override
    protected void a(com.applovin.exoplayer2.c.g g2) throws p {
        if (!this.K) {
            this.A = 1 + this.A;
        }
        if (ai.a < 23 && this.K) {
            this.e(g2.d);
        }
    }

    protected void a(com.applovin.exoplayer2.f.g g2, int n2, long l2) {
        ah.a((String)"skipVideoBuffer");
        g2.a(n2, false);
        ah.a();
        e e2 = this.a;
        e2.f = 1 + e2.f;
    }

    protected void a(com.applovin.exoplayer2.f.g g2, int n2, long l2, long l3) {
        this.W();
        ah.a((String)"releaseOutputBuffer");
        g2.a(n2, l3);
        ah.a();
        this.C = 1000L * SystemClock.elapsedRealtime();
        e e2 = this.a;
        e2.e = 1 + e2.e;
        this.z = 0;
        this.B();
    }

    protected void a(com.applovin.exoplayer2.f.g g2, Surface surface) {
        g2.a(surface);
    }

    @Override
    protected void a(v v2, MediaFormat mediaFormat) {
        com.applovin.exoplayer2.f.g g2 = this.G();
        if (g2 != null) {
            g2.c(this.r);
        }
        if (this.K) {
            this.F = v2.q;
            this.G = v2.r;
        } else {
            com.applovin.exoplayer2.l.a.b((Object)mediaFormat);
            boolean bl = mediaFormat.containsKey("crop-right") && mediaFormat.containsKey("crop-left") && mediaFormat.containsKey("crop-bottom") && mediaFormat.containsKey("crop-top");
            int n2 = bl ? 1 + (mediaFormat.getInteger("crop-right") - mediaFormat.getInteger("crop-left")) : mediaFormat.getInteger("width");
            this.F = n2;
            int n3 = bl ? 1 + (mediaFormat.getInteger("crop-bottom") - mediaFormat.getInteger("crop-top")) : mediaFormat.getInteger("height");
            this.G = n3;
        }
        this.I = v2.u;
        if (ai.a >= 21) {
            if (v2.t == 90 || v2.t == 270) {
                int n4 = this.F;
                this.F = this.G;
                this.G = n4;
                this.I = 1.0f / this.I;
            }
        } else {
            this.H = v2.t;
        }
        this.g.b(v2.s);
    }

    @Override
    protected void a(Exception exception) {
        q.c((String)"MediaCodecVideoRenderer", (String)"Video codec error", (Throwable)exception);
        this.h.a(exception);
    }

    @Override
    protected void a(String string) {
        this.h.a(string);
    }

    @Override
    protected void a(String string, long l2, long l3) {
        this.h.a(string, l2, l3);
        this.m = this.b(string);
        this.n = ((i)com.applovin.exoplayer2.l.a.b((Object)this.I())).b();
        if (ai.a >= 23 && this.K) {
            this.b = new b((com.applovin.exoplayer2.f.g)com.applovin.exoplayer2.l.a.b((Object)this.G()));
        }
    }

    @Override
    protected void a(boolean bl, boolean bl2) throws p {
        super.a(bl, bl2);
        boolean bl3 = this.v().b;
        boolean bl4 = !bl3 || this.L != 0;
        com.applovin.exoplayer2.l.a.b((boolean)bl4);
        if (this.K != bl3) {
            this.K = bl3;
            this.J();
        }
        this.h.a(this.a);
        this.g.a();
        this.t = bl2;
        this.u = false;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    protected boolean a(long l2, long l3, com.applovin.exoplayer2.f.g g2, ByteBuffer byteBuffer, int n2, int n3, int n4, long l4, boolean bl, boolean bl2, v v2) throws p {
        long l5;
        boolean bl3;
        com.applovin.exoplayer2.l.a.b((Object)g2);
        if (this.v == -9223372036854775807L) {
            this.v = l2;
        }
        if (l4 != this.B) {
            this.g.a(l4);
            this.B = l4;
        }
        long l6 = this.Q();
        long l7 = l4 - l6;
        if (bl && !bl2) {
            this.a(g2, n2, l7);
            return true;
        }
        double d2 = this.O();
        boolean bl4 = this.d_() == 2;
        long l8 = 1000L * SystemClock.elapsedRealtime();
        double d3 = l4 - l2;
        Double.isNaN((double)d3);
        Double.isNaN((double)d2);
        long l9 = (long)(d3 / d2);
        if (bl4) {
            l9 -= l8 - l3;
        }
        if (this.o == this.p) {
            if (!h.g(l9)) return false;
            this.a(g2, n2, l7);
            this.f(l9);
            return true;
        }
        long l10 = l8 - this.C;
        if (!this.u ? bl4 || this.t : !this.s) {
            l5 = l10;
            bl3 = true;
        } else {
            l5 = l10;
            bl3 = false;
        }
        boolean bl5 = this.w == -9223372036854775807L && l2 >= l6 && (bl3 || bl4 && this.b(l9, l5));
        if (bl5) {
            long l11 = System.nanoTime();
            this.a(l7, l11, v2);
            if (ai.a >= 21) {
                this.a(g2, n2, l7, l11);
            } else {
                this.c(g2, n2, l7);
            }
            this.f(l9);
            do {
                return true;
                break;
            } while (true);
        }
        if (!bl4) return false;
        if (l2 == this.v) {
            return false;
        }
        long l12 = System.nanoTime();
        long l13 = l12 + l9 * 1000L;
        long l14 = this.g.b(l13);
        long l15 = (l14 - l12) / 1000L;
        boolean bl6 = this.w != -9223372036854775807L;
        boolean bl7 = bl6;
        if (this.b(l15, l3, bl2) && this.b(l2, bl7)) {
            return false;
        }
        if (this.a(l15, l3, bl2)) {
            if (bl7) {
                this.a(g2, n2, l7);
            } else {
                this.b(g2, n2, l7);
            }
            this.f(l15);
            return true;
        }
        if (ai.a >= 21) {
            if (l15 >= 50000L) return false;
            this.a(l7, l14, v2);
            this.a(g2, n2, l7, l14);
            this.f(l15);
            return true;
        }
        if (l15 >= 30000L) return false;
        if (l15 > 11000L) {
            long l16 = l15 - 10000L;
            try {
                Thread.sleep((long)(l16 / 1000L));
            }
            catch (InterruptedException interruptedException) {
                Thread.currentThread().interrupt();
                return false;
            }
        }
        this.a(l7, l14, v2);
        this.c(g2, n2, l7);
        this.f(l15);
        return true;
    }

    protected boolean a(long l2, long l3, boolean bl) {
        return h.g(l2) && !bl;
    }

    @Override
    protected boolean a(i i2) {
        return this.o != null || this.b(i2);
        {
        }
    }

    @Override
    protected void b(com.applovin.exoplayer2.c.g g2) throws p {
        if (!this.n) {
            return;
        }
        ByteBuffer byteBuffer = (ByteBuffer)com.applovin.exoplayer2.l.a.b((Object)g2.e);
        if (byteBuffer.remaining() >= 7) {
            byte by = byteBuffer.get();
            short s2 = byteBuffer.getShort();
            short s3 = byteBuffer.getShort();
            byte by2 = byteBuffer.get();
            byte by3 = byteBuffer.get();
            byteBuffer.position(0);
            if (by == -75 && s2 == 60 && s3 == 1 && by2 == 4 && by3 == 0) {
                byte[] arrby = new byte[byteBuffer.remaining()];
                byteBuffer.get(arrby);
                byteBuffer.position(0);
                h.a(this.G(), arrby);
            }
        }
    }

    protected void b(com.applovin.exoplayer2.f.g g2, int n2, long l2) {
        ah.a((String)"dropVideoBuffer");
        g2.a(n2, false);
        ah.a();
        this.e(1);
    }

    protected boolean b(long l2, long l3) {
        return h.g(l2) && l3 > 100000L;
    }

    protected boolean b(long l2, long l3, boolean bl) {
        return h.h(l2) && !bl;
    }

    protected boolean b(long l2, boolean bl) throws p {
        int n2 = this.b(l2);
        if (n2 == 0) {
            return false;
        }
        e e2 = this.a;
        e2.i = 1 + e2.i;
        int n3 = n2 + this.A;
        if (bl) {
            e e3 = this.a;
            e3.f = n3 + e3.f;
        } else {
            this.e(n3);
        }
        this.K();
        return true;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    protected boolean b(String string) {
        if (string.startsWith("OMX.google")) {
            return false;
        }
        Class<h> class_ = h.class;
        synchronized (h.class) {
            if (!d) {
                e = h.ab();
                d = true;
            }
            // ** MonitorExit[var3_2] (shouldn't be in output)
            return e;
        }
    }

    protected void c(com.applovin.exoplayer2.f.g g2, int n2, long l2) {
        this.W();
        ah.a((String)"releaseOutputBuffer");
        g2.a(n2, true);
        ah.a();
        this.C = 1000L * SystemClock.elapsedRealtime();
        e e2 = this.a;
        e2.e = 1 + e2.e;
        this.z = 0;
        this.B();
    }

    @Override
    protected void d(long l2) {
        super.d(l2);
        if (!this.K) {
            this.A = -1 + this.A;
        }
    }

    protected void e(int n2) {
        e e2 = this.a;
        e2.g = n2 + e2.g;
        this.y = n2 + this.y;
        this.z = n2 + this.z;
        this.a.h = Math.max((int)this.z, (int)this.a.h);
        int n3 = this.j;
        if (n3 > 0 && this.y >= n3) {
            this.Y();
        }
    }

    protected void e(long l2) throws p {
        this.c(l2);
        this.W();
        e e2 = this.a;
        e2.e = 1 + e2.e;
        this.B();
        this.d(l2);
    }

    protected void f(long l2) {
        this.a.a(l2);
        this.D = l2 + this.D;
        this.E = 1 + this.E;
    }

    @Override
    protected void p() {
        super.p();
        this.y = 0;
        this.x = SystemClock.elapsedRealtime();
        this.C = 1000L * SystemClock.elapsedRealtime();
        this.D = 0L;
        this.E = 0;
        this.g.b();
    }

    @Override
    protected void q() {
        this.w = -9223372036854775807L;
        this.Y();
        this.Z();
        this.g.d();
        super.q();
    }

    @Override
    protected void r() {
        this.V();
        this.T();
        this.q = false;
        this.g.e();
        this.b = null;
        try {
            super.r();
            return;
        }
        finally {
            this.h.b(this.a);
        }
    }

    @Override
    protected void s() {
        block4 : {
            d d2;
            block5 : {
                try {
                    super.s();
                    d2 = this.p;
                    if (d2 == null) break block4;
                    if (this.o != d2) break block5;
                }
                catch (Throwable throwable) {
                    if (this.p != null) {
                        Surface surface = this.o;
                        d d3 = this.p;
                        if (surface == d3) {
                            this.o = null;
                        }
                        d3.release();
                        this.p = null;
                    }
                    throw throwable;
                }
                this.o = null;
            }
            d2.release();
            this.p = null;
        }
    }

    public String y() {
        return "MediaCodecVideoRenderer";
    }

    @Override
    public boolean z() {
        d d2;
        if (super.z() && (this.s || (d2 = this.p) != null && this.o == d2 || this.G() == null || this.K)) {
            this.w = -9223372036854775807L;
            return true;
        }
        if (this.w == -9223372036854775807L) {
            return false;
        }
        if (SystemClock.elapsedRealtime() < this.w) {
            return true;
        }
        this.w = -9223372036854775807L;
        return false;
    }

    protected static final class a {
        public final int a;
        public final int b;
        public final int c;

        public a(int n2, int n3, int n4) {
            this.a = n2;
            this.b = n3;
            this.c = n4;
        }
    }

    private final class b
    implements Handler.Callback,
    g.c {
        private final Handler b;

        public b(com.applovin.exoplayer2.f.g g2) {
            Handler handler;
            this.b = handler = ai.a((Handler.Callback)this);
            g2.a((g.c)this, handler);
        }

        private void a(long l2) {
            if (this != h.this.b) {
                return;
            }
            if (l2 == Long.MAX_VALUE) {
                h.this.R();
                return;
            }
            try {
                h.this.e(l2);
                return;
            }
            catch (p p2) {
                h.this.a(p2);
                return;
            }
        }

        public void a(com.applovin.exoplayer2.f.g g2, long l2, long l3) {
            if (ai.a < 30) {
                Message message = Message.obtain((Handler)this.b, (int)0, (int)((int)(l2 >> 32)), (int)((int)l2));
                this.b.sendMessageAtFrontOfQueue(message);
                return;
            }
            this.a(l2);
        }

        public boolean handleMessage(Message message) {
            if (message.what != 0) {
                return false;
            }
            this.a(ai.b((int)message.arg1, (int)message.arg2));
            return true;
        }
    }

}

