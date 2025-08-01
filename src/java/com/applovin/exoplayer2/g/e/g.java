/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.exoplayer2.g.e.c
 *  com.applovin.exoplayer2.g.e.e
 *  com.applovin.exoplayer2.g.e.f
 *  com.applovin.exoplayer2.g.e.g$
 *  com.applovin.exoplayer2.g.e.g$$ExternalSyntheticLambda0
 *  com.applovin.exoplayer2.g.e.j
 *  com.applovin.exoplayer2.l.q
 *  com.applovin.exoplayer2.l.x
 *  java.io.UnsupportedEncodingException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.lang.Throwable
 *  java.nio.ByteBuffer
 *  java.util.ArrayList
 *  java.util.Arrays
 *  java.util.List
 *  java.util.Locale
 */
package com.applovin.exoplayer2.g.e;

import com.applovin.exoplayer2.common.base.Ascii;
import com.applovin.exoplayer2.g.a;
import com.applovin.exoplayer2.g.d;
import com.applovin.exoplayer2.g.e.c;
import com.applovin.exoplayer2.g.e.e;
import com.applovin.exoplayer2.g.e.f;
import com.applovin.exoplayer2.g.e.g$;
import com.applovin.exoplayer2.g.e.h;
import com.applovin.exoplayer2.g.e.j;
import com.applovin.exoplayer2.g.e.k;
import com.applovin.exoplayer2.g.e.l;
import com.applovin.exoplayer2.g.e.m;
import com.applovin.exoplayer2.l.ai;
import com.applovin.exoplayer2.l.q;
import com.applovin.exoplayer2.l.x;
import com.applovin.exoplayer2.l.y;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class g
extends com.applovin.exoplayer2.g.g {
    public static final a a = $ExternalSyntheticLambda0.INSTANCE;
    private final a b;

    public static /* synthetic */ boolean $r8$lambda$jfdIf_hwo-vRpaL8_1lxplxZjhQ(int n2, int n3, int n4, int n5, int n6) {
        return g.b(n2, n3, n4, n5, n6);
    }

    public g() {
        this(null);
    }

    public g(a a2) {
        this.b = a2;
    }

    private static int a(byte[] arrby, int n2, int n3) {
        int n4 = g.b(arrby, n2);
        if (n3 != 0) {
            if (n3 == 3) {
                return n4;
            }
            while (n4 < -1 + arrby.length) {
                if ((n4 - n2) % 2 == 0 && arrby[n4 + 1] == 0) {
                    return n4;
                }
                n4 = g.b(arrby, n4 + 1);
            }
            return arrby.length;
        }
        return n4;
    }

    private static com.applovin.exoplayer2.g.e.a a(y y2, int n2, int n3) throws UnsupportedEncodingException {
        String string;
        int n4;
        int n5 = y2.h();
        String string2 = g.a(n5);
        int n6 = n2 - 1;
        byte[] arrby = new byte[n6];
        y2.a(arrby, 0, n6);
        if (n3 == 2) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("image/");
            stringBuilder.append(Ascii.toLowerCase(new String(arrby, 0, 3, "ISO-8859-1")));
            string = stringBuilder.toString();
            if ("image/jpg".equals((Object)string)) {
                string = "image/jpeg";
            }
            n4 = 2;
        } else {
            n4 = g.b(arrby, 0);
            String string3 = Ascii.toLowerCase(new String(arrby, 0, n4, "ISO-8859-1"));
            if (string3.indexOf(47) == -1) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("image/");
                stringBuilder.append(string3);
                string = stringBuilder.toString();
            } else {
                string = string3;
            }
        }
        int n7 = 255 & arrby[n4 + 1];
        int n8 = n4 + 2;
        int n9 = g.a(arrby, n8, n5);
        return new com.applovin.exoplayer2.g.e.a(string, new String(arrby, n8, n9 - n8, string2), n7, g.b(arrby, n9 + g.b(n5), n6));
    }

    private static c a(y y2, int n2, int n3, boolean bl, int n4, a a2) throws UnsupportedEncodingException {
        int n5 = y2.c();
        int n6 = g.b(y2.d(), n5);
        String string = new String(y2.d(), n5, n6 - n5, "ISO-8859-1");
        y2.d(n6 + 1);
        int n7 = y2.q();
        int n8 = y2.q();
        long l2 = y2.o();
        long l3 = l2 == 0xFFFFFFFFL ? -1L : l2;
        long l4 = y2.o();
        long l5 = l4 == 0xFFFFFFFFL ? -1L : l4;
        ArrayList arrayList = new ArrayList();
        int n9 = n5 + n2;
        while (y2.c() < n9) {
            h h2 = g.a(n3, y2, bl, n4, a2);
            if (h2 == null) continue;
            arrayList.add((Object)h2);
        }
        h[] arrh = (h[])arrayList.toArray((Object[])new h[0]);
        c c2 = new c(string, n7, n8, l3, l5, arrh);
        return c2;
    }

    private static b a(y y2) {
        int n2;
        block15 : {
            int n3;
            int n4;
            block13 : {
                boolean bl;
                block14 : {
                    block12 : {
                        if (y2.a() < 10) {
                            q.c((String)"Id3Decoder", (String)"Data too short to be an ID3 tag");
                            return null;
                        }
                        int n5 = y2.m();
                        if (n5 != 4801587) {
                            StringBuilder stringBuilder = new StringBuilder();
                            stringBuilder.append("Unexpected first three bytes of ID3 tag header: 0x");
                            Object[] arrobject = new Object[]{n5};
                            stringBuilder.append(String.format((String)"%06X", (Object[])arrobject));
                            q.c((String)"Id3Decoder", (String)stringBuilder.toString());
                            return null;
                        }
                        n2 = y2.h();
                        y2.e(1);
                        n4 = y2.h();
                        n3 = y2.v();
                        if (n2 != 2) break block12;
                        boolean bl2 = (n4 & 64) != 0;
                        if (bl2) {
                            q.c((String)"Id3Decoder", (String)"Skipped ID3 tag with majorVersion=2 and undefined compression scheme");
                            return null;
                        }
                        break block13;
                    }
                    if (n2 != 3) break block14;
                    boolean bl3 = (n4 & 64) != 0;
                    if (bl3) {
                        int n6 = y2.q();
                        y2.e(n6);
                        n3 -= n6 + 4;
                    }
                    break block13;
                }
                if (n2 != 4) break block15;
                boolean bl4 = (n4 & 64) != 0;
                if (bl4) {
                    int n7 = y2.v();
                    y2.e(n7 - 4);
                    n3 -= n7;
                }
                if (bl = (n4 & 16) != 0) {
                    n3 -= 10;
                }
            }
            boolean bl = false;
            if (n2 < 4) {
                int n8 = n4 & 128;
                bl = false;
                if (n8 != 0) {
                    bl = true;
                }
            }
            return new b(n2, bl, n3);
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Skipped ID3 tag with unsupported majorVersion=");
        stringBuilder.append(n2);
        q.c((String)"Id3Decoder", (String)stringBuilder.toString());
        return null;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static h a(int var0, y var1_1, boolean var2_2, int var3_3, a var4_4) {
        block22 : {
            block21 : {
                var5_5 = var1_1.h();
                var6_6 = var1_1.h();
                var7_7 = var1_1.h();
                var8_8 = var0 >= 3 ? var1_1.h() : 0;
                if (var0 == 4) {
                    var9_9 = var1_1.w();
                    if (!var2_2) {
                        var9_9 = var9_9 & 255 | (255 & var9_9 >> 8) << 7 | (255 & var9_9 >> 16) << 14 | (255 & var9_9 >> 24) << 21;
                    }
                } else {
                    var9_9 = var0 == 3 ? var1_1.w() : var1_1.m();
                }
                var10_10 = var9_9;
                var11_11 = var0 >= 3 ? var1_1.i() : 0;
                if (var5_5 == 0 && var6_6 == 0 && var7_7 == 0 && var8_8 == 0 && var10_10 == 0 && var11_11 == 0) {
                    var1_1.d(var1_1.b());
                    return null;
                }
                var12_12 = var10_10 + var1_1.c();
                if (var12_12 > var1_1.b()) {
                    q.c((String)"Id3Decoder", (String)"Frame size exceeds remaining tag data");
                    var1_1.d(var1_1.b());
                    return null;
                }
                if (var4_4 != null) {
                    var13_13 = "Id3Decoder";
                    var14_14 = var12_12;
                    var15_15 = var11_11;
                    if (!var4_4.evaluate(var0, var5_5, var6_6, var7_7, var8_8)) {
                        var1_1.d(var14_14);
                        return null;
                    }
                } else {
                    var13_13 = "Id3Decoder";
                    var14_14 = var12_12;
                    var15_15 = var11_11;
                }
                if (var0 == 3) {
                    var33_16 = var15_15;
                    var18_17 = (var33_16 & 128) != 0;
                    var19_18 = (var33_16 & 64) != 0;
                    var17_19 = (var33_16 & 32) != 0;
                    var21_20 = var18_17;
                    var20_21 = false;
                } else {
                    var16_22 = var15_15;
                    if (var0 == 4) {
                        var29_23 = (var16_22 & 64) != 0;
                        var30_24 = (var16_22 & 8) != 0;
                        var31_25 = (var16_22 & 4) != 0;
                        var20_21 = (var16_22 & 2) != 0;
                        var32_26 = (var16_22 & 1) != 0;
                        var17_19 = var29_23;
                        var18_17 = var32_26;
                        var21_20 = var30_24;
                        var19_18 = var31_25;
                    } else {
                        var17_19 = false;
                        var18_17 = false;
                        var19_18 = false;
                        var20_21 = false;
                        var21_20 = false;
                    }
                }
                if (var21_20 || var19_18) break block22;
                if (var17_19) {
                    --var10_10;
                    var1_1.e(1);
                }
                if (var18_17) {
                    var10_10 -= 4;
                    var1_1.e(4);
                }
                if (var20_21) {
                    var10_10 = g.g(var1_1, var10_10);
                }
                if (var5_5 != 84 || var6_6 != 88 || var7_7 != 88 || var0 != 2 && var8_8 != 88) ** GOTO lbl70
                try {
                    block33 : {
                        block32 : {
                            block31 : {
                                block30 : {
                                    block29 : {
                                        block28 : {
                                            block27 : {
                                                block26 : {
                                                    block25 : {
                                                        block24 : {
                                                            block23 : {
                                                                var23_27 /* !! */  = g.a(var1_1, var10_10);
                                                                break block23;
lbl70: // 1 sources:
                                                                if (var5_5 != 84) break block24;
                                                                var23_27 /* !! */  = g.a(var1_1, var10_10, g.a(var0, var5_5, var6_6, var7_7, var8_8));
                                                            }
lbl73: // 11 sources:
                                                            while (var23_27 /* !! */  == null) {
                                                                var24_28 = new StringBuilder();
                                                                var24_28.append("Failed to decode frame: id=");
                                                                var24_28.append(g.a(var0, var5_5, var6_6, var7_7, var8_8));
                                                                var24_28.append(", frameSize=");
                                                                var24_28.append(var10_10);
                                                                q.c((String)var13_13, (String)var24_28.toString());
                                                                break block21;
                                                            }
                                                            break block21;
                                                        }
                                                        if (var5_5 != 87 || var6_6 != 88 || var7_7 != 88 || var0 != 2 && var8_8 != 88) break block25;
                                                        var23_27 /* !! */  = g.b(var1_1, var10_10);
                                                        ** GOTO lbl73
                                                    }
                                                    if (var5_5 != 87) break block26;
                                                    var23_27 /* !! */  = g.b(var1_1, var10_10, g.a(var0, var5_5, var6_6, var7_7, var8_8));
                                                    ** GOTO lbl73
                                                }
                                                if (var5_5 != 80 || var6_6 != 82 || var7_7 != 73 || var8_8 != 86) break block27;
                                                var23_27 /* !! */  = g.c(var1_1, var10_10);
                                                ** GOTO lbl73
                                            }
                                            if (var5_5 != 71 || var6_6 != 69 || var7_7 != 79 || var8_8 != 66 && var0 != 2) break block28;
                                            var23_27 /* !! */  = g.d(var1_1, var10_10);
                                            ** GOTO lbl73
                                        }
                                        if (!(var0 == 2 ? var5_5 == 80 && var6_6 == 73 && var7_7 == 67 : var5_5 == 65 && var6_6 == 80 && var7_7 == 73 && var8_8 == 67)) break block29;
                                        var23_27 /* !! */  = g.a(var1_1, var10_10, var0);
                                        ** GOTO lbl73
                                    }
                                    if (var5_5 != 67 || var6_6 != 79 || var7_7 != 77 || var8_8 != 77 && var0 != 2) break block30;
                                    var23_27 /* !! */  = g.e(var1_1, var10_10);
                                    ** GOTO lbl73
                                }
                                if (var5_5 != 67 || var6_6 != 72 || var7_7 != 65 || var8_8 != 80) break block31;
                                var23_27 /* !! */  = g.a(var1_1, var10_10, var0, var2_2, var3_3, var4_4);
                                ** GOTO lbl73
                            }
                            if (var5_5 != 67 || var6_6 != 84 || var7_7 != 79 || var8_8 != 67) break block32;
                            var23_27 /* !! */  = g.b(var1_1, var10_10, var0, var2_2, var3_3, var4_4);
                            ** GOTO lbl73
                        }
                        if (var5_5 != 77 || var6_6 != 76 || var7_7 != 76 || var8_8 != 84) break block33;
                        var23_27 /* !! */  = g.f(var1_1, var10_10);
                        ** GOTO lbl73
                    }
                    var23_27 /* !! */  = g.c(var1_1, var10_10, g.a(var0, var5_5, var6_6, var7_7, var8_8));
                    ** GOTO lbl73
                }
                catch (UnsupportedEncodingException v0) {
                    try {
                        q.c((String)var13_13, (String)"Unsupported character encoding");
                    }
                    catch (Throwable var22_29) {}
                    var1_1.d(var14_14);
                    return null;
                }
                var1_1.d(var14_14);
                throw var22_29;
            }
            var1_1.d(var14_14);
            return var23_27 /* !! */ ;
        }
        q.c((String)var13_13, (String)"Skipping unsupported compressed or encrypted frame");
        var1_1.d(var14_14);
        return null;
    }

    private static l a(y y2, int n2) throws UnsupportedEncodingException {
        if (n2 < 1) {
            return null;
        }
        int n3 = y2.h();
        String string = g.a(n3);
        int n4 = n2 - 1;
        byte[] arrby = new byte[n4];
        y2.a(arrby, 0, n4);
        int n5 = g.a(arrby, 0, n3);
        String string2 = new String(arrby, 0, n5, string);
        int n6 = n5 + g.b(n3);
        return new l("TXXX", string2, g.a(arrby, n6, g.a(arrby, n6, n3), string));
    }

    private static l a(y y2, int n2, String string) throws UnsupportedEncodingException {
        if (n2 < 1) {
            return null;
        }
        int n3 = y2.h();
        String string2 = g.a(n3);
        int n4 = n2 - 1;
        byte[] arrby = new byte[n4];
        y2.a(arrby, 0, n4);
        return new l(string, null, new String(arrby, 0, g.a(arrby, 0, n3), string2));
    }

    private static String a(int n2) {
        if (n2 != 1) {
            if (n2 != 2) {
                if (n2 != 3) {
                    return "ISO-8859-1";
                }
                return "UTF-8";
            }
            return "UTF-16BE";
        }
        return "UTF-16";
    }

    private static String a(int n2, int n3, int n4, int n5, int n6) {
        if (n2 == 2) {
            Locale locale = Locale.US;
            Object[] arrobject = new Object[]{n3, n4, n5};
            return String.format((Locale)locale, (String)"%c%c%c", (Object[])arrobject);
        }
        Locale locale = Locale.US;
        Object[] arrobject = new Object[]{n3, n4, n5, n6};
        return String.format((Locale)locale, (String)"%c%c%c%c", (Object[])arrobject);
    }

    private static String a(byte[] arrby, int n2, int n3, String string) throws UnsupportedEncodingException {
        if (n3 > n2 && n3 <= arrby.length) {
            return new String(arrby, n2, n3 - n2, string);
        }
        return "";
    }

    /*
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    private static boolean a(y y2, int n2, int n3, boolean bl) {
        boolean bl2;
        int n4 = y2.c();
        do {
            long l2;
            int n5;
            block15 : {
                block14 : {
                    block16 : {
                        int n6;
                        block13 : {
                            int n7;
                            block12 : {
                                int n8 = y2.a();
                                bl2 = true;
                                if (n8 < n3) break;
                                if (n2 >= 3) {
                                    n7 = y2.q();
                                    l2 = y2.o();
                                    n6 = y2.i();
                                    break block12;
                                }
                                n7 = y2.m();
                                int n9 = y2.m();
                                l2 = n9;
                                n6 = 0;
                            }
                            if (n7 == 0 && l2 == 0L && n6 == 0) {
                                y2.d(n4);
                                return bl2;
                            }
                            if (n2 == 4 && !bl) {
                                if ((0x808080L & l2) != 0L) {
                                    y2.d(n4);
                                    return false;
                                }
                                l2 = l2 & 255L | (255L & l2 >> 8) << 7 | (255L & l2 >> 16) << 14 | (255L & l2 >> 24) << 21;
                            }
                            if (n2 != 4) break block13;
                            n5 = (n6 & 64) != 0 ? 1 : 0;
                            if ((n6 & 1) == 0) break block14;
                            break block15;
                        }
                        if (n2 != 3) break block16;
                        n5 = (n6 & 32) != 0 ? 1 : 0;
                        if ((n6 & 128) == 0) break block14;
                        break block15;
                    }
                    n5 = 0;
                }
                bl2 = false;
            }
            if (bl2) {
                n5 += 4;
            }
            if (l2 < (long)n5) {
                y2.d(n4);
                return false;
            }
            int n10 = y2.a();
            if ((long)n10 < l2) {
                y2.d(n4);
                return false;
            }
            int n11 = (int)l2;
            y2.e(n11);
            continue;
            break;
        } while (true);
        y2.d(n4);
        return bl2;
        catch (Throwable throwable) {
            y2.d(n4);
            throw throwable;
        }
    }

    private static int b(int n2) {
        if (n2 != 0 && n2 != 3) {
            return 2;
        }
        return 1;
    }

    private static int b(byte[] arrby, int n2) {
        while (n2 < arrby.length) {
            if (arrby[n2] == 0) {
                return n2;
            }
            ++n2;
        }
        return arrby.length;
    }

    private static com.applovin.exoplayer2.g.e.d b(y y2, int n2, int n3, boolean bl, int n4, a a2) throws UnsupportedEncodingException {
        int n5 = y2.c();
        int n6 = g.b(y2.d(), n5);
        String string = new String(y2.d(), n5, n6 - n5, "ISO-8859-1");
        y2.d(n6 + 1);
        int n7 = y2.h();
        boolean bl2 = (n7 & 2) != 0;
        boolean bl3 = (n7 & 1) != 0;
        int n8 = y2.h();
        String[] arrstring = new String[n8];
        for (int i2 = 0; i2 < n8; ++i2) {
            int n9 = y2.c();
            int n10 = g.b(y2.d(), n9);
            arrstring[i2] = new String(y2.d(), n9, n10 - n9, "ISO-8859-1");
            y2.d(n10 + 1);
        }
        ArrayList arrayList = new ArrayList();
        int n11 = n5 + n2;
        while (y2.c() < n11) {
            h h2 = g.a(n3, y2, bl, n4, a2);
            if (h2 == null) continue;
            arrayList.add((Object)h2);
        }
        h[] arrh = (h[])arrayList.toArray((Object[])new h[0]);
        com.applovin.exoplayer2.g.e.d d2 = new com.applovin.exoplayer2.g.e.d(string, bl2, bl3, arrstring, arrh);
        return d2;
    }

    private static m b(y y2, int n2) throws UnsupportedEncodingException {
        if (n2 < 1) {
            return null;
        }
        int n3 = y2.h();
        String string = g.a(n3);
        int n4 = n2 - 1;
        byte[] arrby = new byte[n4];
        y2.a(arrby, 0, n4);
        int n5 = g.a(arrby, 0, n3);
        String string2 = new String(arrby, 0, n5, string);
        int n6 = n5 + g.b(n3);
        return new m("WXXX", string2, g.a(arrby, n6, g.b(arrby, n6), "ISO-8859-1"));
    }

    private static m b(y y2, int n2, String string) throws UnsupportedEncodingException {
        byte[] arrby = new byte[n2];
        y2.a(arrby, 0, n2);
        return new m(string, null, new String(arrby, 0, g.b(arrby, 0), "ISO-8859-1"));
    }

    private static /* synthetic */ boolean b(int n2, int n3, int n4, int n5, int n6) {
        return false;
    }

    private static byte[] b(byte[] arrby, int n2, int n3) {
        if (n3 <= n2) {
            return ai.f;
        }
        return Arrays.copyOfRange((byte[])arrby, (int)n2, (int)n3);
    }

    private static com.applovin.exoplayer2.g.e.b c(y y2, int n2, String string) {
        byte[] arrby = new byte[n2];
        y2.a(arrby, 0, n2);
        return new com.applovin.exoplayer2.g.e.b(string, arrby);
    }

    private static k c(y y2, int n2) throws UnsupportedEncodingException {
        byte[] arrby = new byte[n2];
        y2.a(arrby, 0, n2);
        int n3 = g.b(arrby, 0);
        return new k(new String(arrby, 0, n3, "ISO-8859-1"), g.b(arrby, n3 + 1, n2));
    }

    private static f d(y y2, int n2) throws UnsupportedEncodingException {
        int n3 = y2.h();
        String string = g.a(n3);
        int n4 = n2 - 1;
        byte[] arrby = new byte[n4];
        y2.a(arrby, 0, n4);
        int n5 = g.b(arrby, 0);
        String string2 = new String(arrby, 0, n5, "ISO-8859-1");
        int n6 = n5 + 1;
        int n7 = g.a(arrby, n6, n3);
        String string3 = g.a(arrby, n6, n7, string);
        int n8 = n7 + g.b(n3);
        int n9 = g.a(arrby, n8, n3);
        return new f(string2, string3, g.a(arrby, n8, n9, string), g.b(arrby, n9 + g.b(n3), n4));
    }

    private static e e(y y2, int n2) throws UnsupportedEncodingException {
        if (n2 < 4) {
            return null;
        }
        int n3 = y2.h();
        String string = g.a(n3);
        byte[] arrby = new byte[3];
        y2.a(arrby, 0, 3);
        String string2 = new String(arrby, 0, 3);
        int n4 = n2 - 4;
        byte[] arrby2 = new byte[n4];
        y2.a(arrby2, 0, n4);
        int n5 = g.a(arrby2, 0, n3);
        String string3 = new String(arrby2, 0, n5, string);
        int n6 = n5 + g.b(n3);
        return new e(string2, string3, g.a(arrby2, n6, g.a(arrby2, n6, n3), string));
    }

    private static j f(y y2, int n2) {
        int n3 = y2.i();
        int n4 = y2.m();
        int n5 = y2.m();
        int n6 = y2.h();
        int n7 = y2.h();
        x x2 = new x();
        x2.a(y2);
        int n8 = 8 * (n2 - 10) / (n6 + n7);
        int[] arrn = new int[n8];
        int[] arrn2 = new int[n8];
        for (int i2 = 0; i2 < n8; ++i2) {
            int n9 = x2.c(n6);
            int n10 = x2.c(n7);
            arrn[i2] = n9;
            arrn2[i2] = n10;
        }
        j j2 = new j(n3, n4, n5, arrn, arrn2);
        return j2;
    }

    private static int g(y y2, int n2) {
        int n3;
        int n4;
        byte[] arrby = y2.d();
        int n5 = n4 = y2.c();
        while ((n3 = n5 + 1) < n4 + n2) {
            if ((255 & arrby[n5]) == 255 && arrby[n3] == 0) {
                int n6 = n5 - n4;
                System.arraycopy((Object)arrby, (int)(n5 + 2), (Object)arrby, (int)n3, (int)(-2 + (n2 - n6)));
                --n2;
            }
            n5 = n3;
        }
        return n2;
    }

    @Override
    protected com.applovin.exoplayer2.g.a a(d d2, ByteBuffer byteBuffer) {
        return this.a(byteBuffer.array(), byteBuffer.limit());
    }

    public com.applovin.exoplayer2.g.a a(byte[] arrby, int n2) {
        ArrayList arrayList = new ArrayList();
        y y2 = new y(arrby, n2);
        b b2 = g.a(y2);
        if (b2 == null) {
            return null;
        }
        int n3 = y2.c();
        int n4 = b2.a == 2 ? 6 : 10;
        int n5 = b2.c;
        if (b2.b) {
            n5 = g.g(y2, b2.c);
        }
        y2.c(n3 + n5);
        boolean bl = g.a(y2, b2.a, n4, false);
        boolean bl2 = false;
        if (!bl) {
            if (b2.a == 4 && g.a(y2, 4, n4, true)) {
                bl2 = true;
            } else {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Failed to validate ID3 tag with majorVersion=");
                stringBuilder.append(b2.a);
                q.c((String)"Id3Decoder", (String)stringBuilder.toString());
                return null;
            }
        }
        while (y2.a() >= n4) {
            h h2 = g.a(b2.a, y2, bl2, n4, this.b);
            if (h2 == null) continue;
            arrayList.add((Object)h2);
        }
        return new com.applovin.exoplayer2.g.a((List<? extends a.a>)arrayList);
    }

    public static interface a {
        public boolean evaluate(int var1, int var2, int var3, int var4, int var5);
    }

    private static final class b {
        private final int a;
        private final boolean b;
        private final int c;

        public b(int n2, boolean bl, int n3) {
            this.a = n2;
            this.b = bl;
            this.c = n3;
        }
    }

}

