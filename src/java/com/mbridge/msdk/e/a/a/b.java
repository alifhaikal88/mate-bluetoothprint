/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.SystemClock
 *  com.mbridge.msdk.e.a.d
 *  com.mbridge.msdk.e.a.g
 *  com.mbridge.msdk.e.a.h
 *  com.mbridge.msdk.e.a.j
 *  com.mbridge.msdk.e.a.k
 *  com.mbridge.msdk.e.a.l
 *  com.mbridge.msdk.e.a.m
 *  com.mbridge.msdk.e.a.r
 *  com.mbridge.msdk.e.a.s
 *  com.mbridge.msdk.e.a.t
 *  com.mbridge.msdk.e.a.u
 *  java.io.IOException
 *  java.io.InputStream
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.RuntimeException
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.net.MalformedURLException
 *  java.net.SocketTimeoutException
 *  java.util.Collections
 *  java.util.HashMap
 *  java.util.List
 *  java.util.Map
 */
package com.mbridge.msdk.e.a.a;

import android.os.SystemClock;
import com.mbridge.msdk.e.a.a;
import com.mbridge.msdk.e.a.a.a;
import com.mbridge.msdk.e.a.a.c;
import com.mbridge.msdk.e.a.a.e;
import com.mbridge.msdk.e.a.a.f;
import com.mbridge.msdk.e.a.a.h;
import com.mbridge.msdk.e.a.d;
import com.mbridge.msdk.e.a.g;
import com.mbridge.msdk.e.a.j;
import com.mbridge.msdk.e.a.k;
import com.mbridge.msdk.e.a.l;
import com.mbridge.msdk.e.a.m;
import com.mbridge.msdk.e.a.r;
import com.mbridge.msdk.e.a.s;
import com.mbridge.msdk.e.a.t;
import com.mbridge.msdk.e.a.u;
import com.mbridge.msdk.e.a.v;
import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.SocketTimeoutException;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class b
implements com.mbridge.msdk.e.a.h {
    protected final c a;
    private final a b;

    public b(a a2) {
        this(a2, new c(4096));
    }

    private b(a a2, c c2) {
        this.b = a2;
        this.a = c2;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    public final k a(m<?> var1_1) throws u {
        var2_2 = SystemClock.elapsedRealtime();
        do lbl-1000: // 2 sources:
        {
            block29 : {
                block30 : {
                    block27 : {
                        block28 : {
                            Collections.emptyList();
                            try {
                                var25_20 = var1_1.k();
                                if (var25_20 == null) {
                                    var26_21 = Collections.emptyMap();
                                    break block27;
                                }
                                var50_34 = new HashMap();
                                if (var25_20.b != null) {
                                    var50_34.put((Object)"If-None-Match", (Object)var25_20.b);
                                }
                                if (var25_20.d <= 0L) break block28;
                                var50_34.put((Object)"If-Modified-Since", (Object)e.a(var25_20.d));
                            }
                            catch (IOException var5_8) {
                                var6_9 = null;
                                var7_10 = null;
                                break block29;
                            }
                        }
                        var26_21 = var50_34;
                    }
                    var6_9 = this.b.a(var1_1, (Map<String, String>)var26_21);
                    var27_22 = var6_9.a();
                    var28_23 = var6_9.b();
                    if (var27_22 == 304) {
                        var29_35 = SystemClock.elapsedRealtime() - var2_2;
                        var31_36 = var1_1.k();
                        if (var31_36 == null) {
                            return new k(304, null, true, var29_35, var28_23);
                        }
                        var33_38 = e.a(var28_23, var31_36);
                        return new k(304, var31_36.a, true, var29_35, var33_38);
                    }
                    var35_24 = var6_9.d();
                    var36_25 = var35_24 != null ? h.a(var35_24, var6_9.c(), this.a) : new byte[0];
                    var37_26 = var36_25;
                    var39_28 = SystemClock.elapsedRealtime();
                    var41_29 = var39_28 - var2_2;
                    if (var41_29 > 3000L) {
                        try {
                            var48_32 = new Object[5];
                            var48_32[0] = var1_1;
                            var48_32[1] = var41_29;
                            var49_33 /* !! */  = var37_26 != null ? Integer.valueOf((int)var37_26.length) : "null";
                            var48_32[2] = var49_33 /* !! */ ;
                            var48_32[3] = var27_22;
                            var48_32[4] = var1_1.a().b();
                            v.b("HTTP response for request=<%s> [lifetime=%d], [size=%s], [rc=%d], [retryCount=%s]", var48_32);
                        }
                        catch (IOException var5_4) {
                            var7_10 = var37_26;
                            break block29;
                        }
                    }
                    if (var27_22 < 200 || var27_22 > 299) ** GOTO lbl60
                    var43_30 = SystemClock.elapsedRealtime();
                    var45_31 = var43_30 - var2_2;
                    var38_27 = var37_26;
                    try {
                        return new k(var27_22, var37_26, false, var45_31, var28_23);
lbl60: // 1 sources:
                        var38_27 = var37_26;
                        throw new IOException();
                    }
                    catch (IOException var5_5) {
                        break block30;
                    }
                    catch (IOException var5_6) {
                        var38_27 = var37_26;
                    }
                }
                var7_10 = var38_27;
                break block29;
                catch (IOException var5_7) {
                    var7_10 = null;
                }
            }
            if (var5_3 instanceof SocketTimeoutException) {
                var8_11 = new h.a("socket", (u)new t(), null);
            } else {
                if (var5_3 instanceof MalformedURLException) {
                    var17_43 = new StringBuilder();
                    var17_43.append("Bad URL ");
                    var17_43.append(var1_1.h());
                    var20_44 = new RuntimeException(var17_43.toString(), (Throwable)var5_3);
                    throw var20_44;
                }
                if (var6_9 != null) {
                    var21_16 = var6_9.a();
                    var22_17 = new Object[]{var21_16, var1_1.h()};
                    v.c("Unexpected response code %d for %s", var22_17);
                    if (var7_10 != null) {
                        var23_18 = var6_9.b();
                        var24_19 = new k(var21_16, var7_10, false, SystemClock.elapsedRealtime() - var2_2, var23_18);
                        if (var21_16 >= 400) {
                            if (var21_16 <= 499) throw new d(var24_19);
                        }
                        if (var21_16 < 500) throw new s(var24_19);
                        if (var21_16 > 599) throw new s(var24_19);
                        if (var1_1.p() == false) throw new s(var24_19);
                        var8_11 = new h.a("server", (u)new s(var24_19), null);
                    } else {
                        var8_11 = new h.a("network", (u)new j(), null);
                    }
                } else {
                    if (var1_1.q() == false) throw new l((Throwable)var5_3);
                    var8_11 = new h.a("connection", (u)new l(), null);
                }
            }
            var9_12 = var8_11;
            var10_13 = var1_1.a();
            var11_14 = var1_1.r();
            var10_13.a(h.a.a(var9_12));
            break;
        } while (true);
        catch (u var12_41) {
            var13_42 = new Object[]{h.a.b(var9_12), var11_14};
            String.format((String)"%s-timeout-giveup [timeout=%s]", (Object[])var13_42);
            throw var12_41;
        }
        {
            var15_15 = new Object[]{h.a.b(var9_12), var11_14};
            String.format((String)"%s-retry [timeout=%s]", (Object[])var15_15);
            ** while (true)
        }
    }
}

