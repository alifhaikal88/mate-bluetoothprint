/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.graphics.Point
 *  android.media.MediaCodecInfo
 *  android.media.MediaCodecInfo$AudioCapabilities
 *  android.media.MediaCodecInfo$CodecCapabilities
 *  android.media.MediaCodecInfo$CodecProfileLevel
 *  android.media.MediaCodecInfo$VideoCapabilities
 *  android.util.Pair
 *  android.util.Range
 *  com.applovin.exoplayer2.c.h
 *  com.applovin.exoplayer2.l.a
 *  com.applovin.exoplayer2.l.ai
 *  com.applovin.exoplayer2.l.q
 *  com.applovin.exoplayer2.l.u
 *  com.applovin.exoplayer2.m.b
 *  com.applovin.exoplayer2.v
 *  java.lang.Comparable
 *  java.lang.Integer
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 */
package com.applovin.exoplayer2.f;

import android.graphics.Point;
import android.media.MediaCodecInfo;
import android.util.Pair;
import android.util.Range;
import com.applovin.exoplayer2.c.h;
import com.applovin.exoplayer2.f.l;
import com.applovin.exoplayer2.l.a;
import com.applovin.exoplayer2.l.ai;
import com.applovin.exoplayer2.l.q;
import com.applovin.exoplayer2.l.u;
import com.applovin.exoplayer2.m.b;
import com.applovin.exoplayer2.v;

public final class i {
    public final String a;
    public final String b;
    public final String c;
    public final MediaCodecInfo.CodecCapabilities d;
    public final boolean e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public final boolean i;
    public final boolean j;
    private final boolean k;

    i(String string2, String string3, String string4, MediaCodecInfo.CodecCapabilities codecCapabilities, boolean bl, boolean bl2, boolean bl3, boolean bl4, boolean bl5, boolean bl6) {
        this.a = (String)a.b((Object)string2);
        this.b = string3;
        this.c = string4;
        this.d = codecCapabilities;
        this.h = bl;
        this.i = bl2;
        this.j = bl3;
        this.e = bl4;
        this.f = bl5;
        this.g = bl6;
        this.k = u.b((String)string3);
    }

    private static int a(String string2, String string3, int n2) {
        if (n2 <= 1) {
            if (ai.a >= 26 && n2 > 0) {
                return n2;
            }
            if (!("audio/mpeg".equals((Object)string3) || "audio/3gpp".equals((Object)string3) || "audio/amr-wb".equals((Object)string3) || "audio/mp4a-latm".equals((Object)string3) || "audio/vorbis".equals((Object)string3) || "audio/opus".equals((Object)string3) || "audio/raw".equals((Object)string3) || "audio/flac".equals((Object)string3) || "audio/g711-alaw".equals((Object)string3) || "audio/g711-mlaw".equals((Object)string3))) {
                if ("audio/gsm".equals((Object)string3)) {
                    return n2;
                }
                int n3 = "audio/ac3".equals((Object)string3) ? 6 : ("audio/eac3".equals((Object)string3) ? 16 : 30);
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("AssumedMaxChannelAdjustment: ");
                stringBuilder.append(string2);
                stringBuilder.append(", [");
                stringBuilder.append(n2);
                stringBuilder.append(" to ");
                stringBuilder.append(n3);
                stringBuilder.append("]");
                q.c((String)"MediaCodecInfo", (String)stringBuilder.toString());
                return n3;
            }
        }
        return n2;
    }

    private static Point a(MediaCodecInfo.VideoCapabilities videoCapabilities, int n2, int n3) {
        int n4 = videoCapabilities.getWidthAlignment();
        int n5 = videoCapabilities.getHeightAlignment();
        return new Point(n4 * ai.a((int)n2, (int)n4), n5 * ai.a((int)n3, (int)n5));
    }

    public static i a(String string2, String string3, String string4, MediaCodecInfo.CodecCapabilities codecCapabilities, boolean bl, boolean bl2, boolean bl3, boolean bl4, boolean bl5) {
        boolean bl6 = !bl4 && codecCapabilities != null && i.a(codecCapabilities) && !i.c(string2);
        boolean bl7 = codecCapabilities != null && i.c(codecCapabilities);
        boolean bl8 = bl5 || codecCapabilities != null && i.e(codecCapabilities);
        i i2 = new i(string2, string3, string4, codecCapabilities, bl, bl2, bl3, bl6, bl7, bl8);
        return i2;
    }

    private void a(String string2) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("NoSupport [");
        stringBuilder.append(string2);
        stringBuilder.append("] [");
        stringBuilder.append(this.a);
        stringBuilder.append(", ");
        stringBuilder.append(this.b);
        stringBuilder.append("] [");
        stringBuilder.append(ai.e);
        stringBuilder.append("]");
        q.a((String)"MediaCodecInfo", (String)stringBuilder.toString());
    }

    private static boolean a(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return ai.a >= 19 && i.b(codecCapabilities);
    }

    private static boolean a(MediaCodecInfo.VideoCapabilities videoCapabilities, int n2, int n3, double d2) {
        Point point = i.a(videoCapabilities, n2, n3);
        int n4 = point.x;
        int n5 = point.y;
        if (d2 != -1.0 && !(d2 < 1.0)) {
            return videoCapabilities.areSizeAndRateSupported(n4, n5, Math.floor((double)d2));
        }
        return videoCapabilities.isSizeSupported(n4, n5);
    }

    private void b(String string2) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("AssumedSupport [");
        stringBuilder.append(string2);
        stringBuilder.append("] [");
        stringBuilder.append(this.a);
        stringBuilder.append(", ");
        stringBuilder.append(this.b);
        stringBuilder.append("] [");
        stringBuilder.append(ai.e);
        stringBuilder.append("]");
        q.a((String)"MediaCodecInfo", (String)stringBuilder.toString());
    }

    private static boolean b(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported("adaptive-playback");
    }

    private static boolean c(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return ai.a >= 21 && i.d(codecCapabilities);
    }

    private static boolean c(String string2) {
        return !(ai.a > 22 || !"ODROID-XU3".equals((Object)ai.d) && !"Nexus 10".equals((Object)ai.d) || !"OMX.Exynos.AVC.Decoder".equals((Object)string2) && !"OMX.Exynos.AVC.Decoder.secure".equals((Object)string2));
    }

    private static boolean d(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported("tunneled-playback");
    }

    private static boolean d(String string2) {
        return ai.d.startsWith("SM-T230") && "OMX.MARVELL.VIDEO.HW.CODA7542DECODER".equals((Object)string2);
    }

    private static boolean e(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return ai.a >= 21 && i.f(codecCapabilities);
    }

    private static boolean e(String string2) {
        return "audio/opus".equals((Object)string2);
    }

    private static boolean f(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported("secure-playback");
    }

    private static final boolean f(String string2) {
        return !"OMX.MTK.VIDEO.DECODER.HEVC".equals((Object)string2) || !"mcv5a".equals((Object)ai.b);
    }

    private static MediaCodecInfo.CodecProfileLevel[] g(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        int n2 = codecCapabilities != null && (videoCapabilities = codecCapabilities.getVideoCapabilities()) != null ? (Integer)videoCapabilities.getBitrateRange().getUpper() : 0;
        int n3 = n2 >= 180000000 ? 1024 : (n2 >= 120000000 ? 512 : (n2 >= 60000000 ? 256 : (n2 >= 30000000 ? 128 : (n2 >= 18000000 ? 64 : (n2 >= 12000000 ? 32 : (n2 >= 7200000 ? 16 : (n2 >= 3600000 ? 8 : (n2 >= 1800000 ? 4 : (n2 >= 800000 ? 2 : 1)))))))));
        MediaCodecInfo.CodecProfileLevel codecProfileLevel = new MediaCodecInfo.CodecProfileLevel();
        codecProfileLevel.profile = 1;
        codecProfileLevel.level = n3;
        return new MediaCodecInfo.CodecProfileLevel[]{codecProfileLevel};
    }

    public Point a(int n2, int n3) {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.d;
        if (codecCapabilities == null) {
            return null;
        }
        MediaCodecInfo.VideoCapabilities videoCapabilities = codecCapabilities.getVideoCapabilities();
        if (videoCapabilities == null) {
            return null;
        }
        return i.a(videoCapabilities, n2, n3);
    }

    /*
     * Enabled aggressive block sorting
     */
    public h a(v v2, v v3) {
        int n2 = !ai.a((Object)v2.l, (Object)v3.l) ? 8 : 0;
        if (this.k) {
            if (v2.t != v3.t) {
                n2 |= 1024;
            }
            if (!(this.e || v2.q == v3.q && v2.r == v3.r)) {
                n2 |= 512;
            }
            if (!ai.a((Object)v2.x, (Object)v3.x)) {
                n2 |= 2048;
            }
            if (i.d(this.a) && !v2.a(v3)) {
                n2 |= 2;
            }
            if (n2 == 0) {
                String string2 = this.a;
                int n3 = v2.a(v3) ? 3 : 2;
                return new h(string2, v2, v3, n3, 0);
            }
        } else {
            if (v2.y != v3.y) {
                n2 |= 4096;
            }
            if (v2.z != v3.z) {
                n2 |= 8192;
            }
            if (v2.A != v3.A) {
                n2 |= 16384;
            }
            if (n2 == 0 && "audio/mp4a-latm".equals((Object)this.b)) {
                Pair<Integer, Integer> pair = l.a(v2);
                Pair<Integer, Integer> pair2 = l.a(v3);
                if (pair != null && pair2 != null) {
                    int n4 = (Integer)pair.first;
                    int n5 = (Integer)pair2.first;
                    if (n4 == 42 && n5 == 42) {
                        return new h(this.a, v2, v3, 3, 0);
                    }
                }
            }
            if (!v2.a(v3)) {
                n2 |= 32;
            }
            if (i.e(this.b)) {
                n2 |= 2;
            }
            if (n2 == 0) return new h(this.a, v2, v3, 1, 0);
        }
        int n6 = n2;
        return new h(this.a, v2, v3, 0, n6);
    }

    public boolean a(int n2) {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.d;
        if (codecCapabilities == null) {
            this.a("sampleRate.caps");
            return false;
        }
        MediaCodecInfo.AudioCapabilities audioCapabilities = codecCapabilities.getAudioCapabilities();
        if (audioCapabilities == null) {
            this.a("sampleRate.aCaps");
            return false;
        }
        if (!audioCapabilities.isSampleRateSupported(n2)) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("sampleRate.support, ");
            stringBuilder.append(n2);
            this.a(stringBuilder.toString());
            return false;
        }
        return true;
    }

    public boolean a(int n2, int n3, double d2) {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.d;
        if (codecCapabilities == null) {
            this.a("sizeAndRate.caps");
            return false;
        }
        MediaCodecInfo.VideoCapabilities videoCapabilities = codecCapabilities.getVideoCapabilities();
        if (videoCapabilities == null) {
            this.a("sizeAndRate.vCaps");
            return false;
        }
        if (!i.a(videoCapabilities, n2, n3, d2)) {
            if (n2 < n3 && i.f(this.a) && i.a(videoCapabilities, n3, n2, d2)) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("sizeAndRate.rotated, ");
                stringBuilder.append(n2);
                stringBuilder.append("x");
                stringBuilder.append(n3);
                stringBuilder.append("x");
                stringBuilder.append(d2);
                this.b(stringBuilder.toString());
            } else {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("sizeAndRate.support, ");
                stringBuilder.append(n2);
                stringBuilder.append("x");
                stringBuilder.append(n3);
                stringBuilder.append("x");
                stringBuilder.append(d2);
                this.a(stringBuilder.toString());
                return false;
            }
        }
        return true;
    }

    public boolean a(v v2) throws l.b {
        boolean bl;
        block12 : {
            block10 : {
                block11 : {
                    if (!this.b(v2)) {
                        return false;
                    }
                    if (this.k) {
                        if (v2.q > 0) {
                            if (v2.r <= 0) {
                                return true;
                            }
                            if (ai.a >= 21) {
                                return this.a(v2.q, v2.r, v2.s);
                            }
                            int n2 = v2.q * v2.r;
                            int n3 = l.b();
                            boolean bl2 = false;
                            if (n2 <= n3) {
                                bl2 = true;
                            }
                            if (!bl2) {
                                StringBuilder stringBuilder = new StringBuilder();
                                stringBuilder.append("legacyFrameSize, ");
                                stringBuilder.append(v2.q);
                                stringBuilder.append("x");
                                stringBuilder.append(v2.r);
                                this.a(stringBuilder.toString());
                            }
                            return bl2;
                        }
                        return true;
                    }
                    if (ai.a < 21) break block10;
                    if (v2.z == -1) break block11;
                    boolean bl3 = this.a(v2.z);
                    bl = false;
                    if (!bl3) break block12;
                }
                if (v2.y == -1) break block10;
                boolean bl4 = this.b(v2.y);
                bl = false;
                if (!bl4) break block12;
            }
            bl = true;
        }
        return bl;
    }

    public MediaCodecInfo.CodecProfileLevel[] a() {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.d;
        if (codecCapabilities != null && codecCapabilities.profileLevels != null) {
            return this.d.profileLevels;
        }
        return new MediaCodecInfo.CodecProfileLevel[0];
    }

    public boolean b() {
        if (ai.a >= 29 && "video/x-vnd.on2.vp9".equals((Object)this.b)) {
            MediaCodecInfo.CodecProfileLevel[] arrcodecProfileLevel = this.a();
            int n2 = arrcodecProfileLevel.length;
            for (int i2 = 0; i2 < n2; ++i2) {
                if (arrcodecProfileLevel[i2].profile != 16384) continue;
                return true;
            }
        }
        return false;
    }

    public boolean b(int n2) {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.d;
        if (codecCapabilities == null) {
            this.a("channelCount.caps");
            return false;
        }
        MediaCodecInfo.AudioCapabilities audioCapabilities = codecCapabilities.getAudioCapabilities();
        if (audioCapabilities == null) {
            this.a("channelCount.aCaps");
            return false;
        }
        if (i.a(this.a, this.b, audioCapabilities.getMaxInputChannelCount()) < n2) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("channelCount.support, ");
            stringBuilder.append(n2);
            this.a(stringBuilder.toString());
            return false;
        }
        return true;
    }

    public boolean b(v v2) {
        if (v2.i != null) {
            if (this.b == null) {
                return true;
            }
            String string2 = u.d((String)v2.i);
            if (string2 == null) {
                return true;
            }
            if (!this.b.equals((Object)string2)) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("codec.mime ");
                stringBuilder.append(v2.i);
                stringBuilder.append(", ");
                stringBuilder.append(string2);
                this.a(stringBuilder.toString());
                return false;
            }
            Pair<Integer, Integer> pair = l.a(v2);
            if (pair == null) {
                return true;
            }
            int n2 = (Integer)pair.first;
            int n3 = (Integer)pair.second;
            if (!this.k && n2 != 42) {
                return true;
            }
            MediaCodecInfo.CodecProfileLevel[] arrcodecProfileLevel = this.a();
            if (ai.a <= 23 && "video/x-vnd.on2.vp9".equals((Object)this.b) && arrcodecProfileLevel.length == 0) {
                arrcodecProfileLevel = i.g(this.d);
            }
            for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : arrcodecProfileLevel) {
                if (codecProfileLevel.profile != n2 || codecProfileLevel.level < n3) continue;
                return true;
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("codec.profileLevel, ");
            stringBuilder.append(v2.i);
            stringBuilder.append(", ");
            stringBuilder.append(string2);
            this.a(stringBuilder.toString());
            return false;
        }
        return true;
    }

    public boolean c(v v2) {
        if (this.k) {
            return this.e;
        }
        Pair<Integer, Integer> pair = l.a(v2);
        return pair != null && (Integer)pair.first == 42;
    }

    public String toString() {
        return this.a;
    }
}

