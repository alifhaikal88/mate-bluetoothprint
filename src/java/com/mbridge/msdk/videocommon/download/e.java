/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.webkit.URLUtil
 *  com.safedk.android.internal.partials.MintegralNetworkBridge
 *  java.io.ByteArrayOutputStream
 *  java.io.InputStream
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.net.HttpURLConnection
 *  java.net.URL
 *  java.net.URLConnection
 */
package com.mbridge.msdk.videocommon.download;

import android.webkit.URLUtil;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.same.e.a;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.foundation.tools.ak;
import com.mbridge.msdk.videocommon.download.f;
import com.mbridge.msdk.videocommon.download.g;
import com.safedk.android.internal.partials.MintegralNetworkBridge;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;

public final class e {
    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static void a(final String string2, final g.c c2, final boolean bl) {
        try {
            if (!ak.a(string2) && URLUtil.isNetworkUrl((String)string2)) {
                f.a.a.a(new a(){

                    /*
                     * Unable to fully structure code
                     * Enabled aggressive block sorting
                     * Enabled unnecessary exception pruning
                     * Enabled aggressive exception aggregation
                     * Lifted jumps to return sites
                     */
                    @Override
                    public final void a() {
                        block39 : {
                            block40 : {
                                block37 : {
                                    block35 : {
                                        block38 : {
                                            block36 : {
                                                block32 : {
                                                    block34 : {
                                                        block33 : {
                                                            var1_1 = false;
                                                            var24_2 = c2;
                                                            if (var24_2 != null) {
                                                                var24_2.a();
                                                            }
                                                            var25_3 = (HttpURLConnection)new URL(string2).openConnection();
                                                            var25_3.setReadTimeout(30000);
                                                            var25_3.setConnectTimeout(20000);
                                                            var26_4 = MintegralNetworkBridge.httpUrlConnectionGetResponseCode((HttpURLConnection)var25_3);
                                                            var27_5 = new StringBuilder();
                                                            var27_5.append("response code ");
                                                            var27_5.append(var26_4);
                                                            aa.a("DownLoadUtils", var27_5.toString());
                                                            if (var26_4 != 200) break block32;
                                                            var3_6 = MintegralNetworkBridge.urlConnectionGetInputStream((URLConnection)var25_3);
                                                            var30_7 = new byte[6144];
                                                            var5_8 = new ByteArrayOutputStream();
                                                            try {
                                                                while ((var31_9 = var3_6.read(var30_7)) != -1) {
                                                                    var5_8.write(var30_7, 0, var31_9);
                                                                }
                                                                if (var5_8.toByteArray() == null) break block33;
                                                                var4_10 = var5_8.toByteArray();
                                                            }
                                                            catch (Exception var2_13) {
                                                                var4_10 = null;
                                                                var6_11 = null;
                                                                break block35;
                                                            }
                                                            try {
                                                                var6_11 = !bl ? new String(var4_10) : null;
                                                                break block34;
                                                            }
                                                            catch (Exception var2_12) {
                                                                var6_11 = null;
                                                                break block35;
                                                            }
                                                        }
                                                        var4_10 = null;
                                                        var6_11 = null;
                                                    }
                                                    var32_18 = true;
                                                    var11_19 = "";
                                                    break block36;
                                                    catch (Throwable var7_20) {
                                                        var5_8 = null;
                                                        break block37;
                                                    }
                                                    catch (Exception var2_14) {
                                                        var4_10 = null;
                                                        break block38;
                                                    }
                                                }
                                                var33_24 = new StringBuilder();
                                                var33_24.append("responseCode is ");
                                                var33_24.append(var26_4);
                                                var11_19 = var33_24.toString();
                                                var3_6 = null;
                                                var4_10 = null;
                                                var5_8 = null;
                                                var6_11 = null;
                                                var32_18 = false;
                                            }
                                            MintegralNetworkBridge.httpUrlConnectionDisconnect((HttpURLConnection)var25_3);
                                            if (var3_6 == null) ** GOTO lbl66
                                            try {
                                                var3_6.close();
lbl66: // 2 sources:
                                                if (var5_8 != null) {
                                                    var5_8.close();
                                                }
                                                var1_1 = var32_18;
                                                break block39;
                                            }
                                            catch (Exception var23_27) {}
                                            catch (Exception var2_15) {
                                                break block35;
                                            }
                                            catch (Throwable var7_21) {
                                                var8_25 = null;
                                                var5_8 = null;
                                                break block40;
                                            }
                                            catch (Exception var2_16) {
                                                var3_6 = null;
                                                var4_10 = null;
                                            }
                                        }
                                        var5_8 = null;
                                        var6_11 = null;
                                    }
                                    var11_19 = var2_17.getMessage();
                                    var12_26 = new StringBuilder();
                                    var12_26.append("getStringFromUrl failed ");
                                    var12_26.append(var2_17.getLocalizedMessage());
                                    aa.d("DownLoadUtils", var12_26.toString());
                                    if (var3_6 == null) ** GOTO lbl93
                                    var3_6.close();
lbl93: // 2 sources:
                                    var1_1 = false;
                                    if (var5_8 != null) {
                                        var5_8.close();
                                        var1_1 = false;
                                    }
                                    break block39;
                                    catch (Throwable var7_22) {
                                        // empty catch block
                                    }
                                }
                                var8_25 = var3_6;
                            }
                            if (var8_25 == null) ** GOTO lbl106
                            try {
                                var8_25.close();
lbl106: // 2 sources:
                                if (var5_8 == null) throw var7_23;
                                var5_8.close();
                                throw var7_23;
                            }
                            catch (Exception var9_34) {}
                            var23_27.printStackTrace();
                            var11_19 = var23_27.getMessage();
                        }
                        if (!var1_1) ** GOTO lbl118
                        try {
                            if (bl && var4_10 != null && var4_10.length > 0) {
                                c2.a(null, var4_10, string2);
                                return;
                            }
lbl118: // 3 sources:
                            if (var1_1 && ak.b(var6_11) && var6_11.length() > 0 && var6_11.contains((CharSequence)"<mbridgeloadend></mbridgeloadend>")) {
                                var22_28 = c2;
                                if (var22_28 == null) return;
                                var22_28.a(var6_11, var4_10, string2);
                                return;
                            }
                            var15_29 = c2;
                            if (var15_29 == null) return;
                            var16_30 = new StringBuilder();
                            var16_30.append("content write failed:");
                            var16_30.append(var11_19);
                            var15_29.a(var16_30.toString());
                            return;
                        }
                        catch (Throwable var19_31) {}
                        if (MBridgeConstans.DEBUG) {
                            var19_31.printStackTrace();
                        }
                        if ((var20_32 = c2) == null) return;
                        try {
                            var20_32.a(var19_31.getMessage());
                            return;
                        }
                        catch (Exception var21_33) {
                            var21_33.printStackTrace();
                        }
                        return;
                        var9_34.printStackTrace();
                        var9_34.getMessage();
                        throw var7_23;
                    }

                    @Override
                    public final void b() {
                    }
                });
                return;
            }
            if (c2 == null) return;
        }
        catch (Throwable throwable) {
            if (!MBridgeConstans.DEBUG) return;
            throwable.printStackTrace();
            return;
        }
        c2.a("url is error");
    }

}

