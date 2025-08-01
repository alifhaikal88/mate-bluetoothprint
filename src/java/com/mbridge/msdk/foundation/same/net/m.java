/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  java.io.ByteArrayInputStream
 *  java.io.ByteArrayOutputStream
 *  java.io.DataInputStream
 *  java.io.IOException
 *  java.io.InputStream
 *  java.io.OutputStream
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Thread
 *  java.lang.Throwable
 *  java.net.Socket
 *  java.nio.ByteBuffer
 *  java.nio.ByteOrder
 *  java.util.Arrays
 *  java.util.List
 *  java.util.concurrent.BlockingQueue
 *  java.util.concurrent.ExecutorService
 *  java.util.concurrent.Executors
 *  java.util.concurrent.LinkedBlockingQueue
 *  java.util.concurrent.RejectedExecutionHandler
 *  java.util.concurrent.ThreadFactory
 *  java.util.concurrent.ThreadPoolExecutor
 *  java.util.concurrent.ThreadPoolExecutor$DiscardPolicy
 *  java.util.concurrent.TimeUnit
 *  java.util.concurrent.atomic.AtomicInteger
 *  java.util.zip.GZIPInputStream
 *  java.util.zip.GZIPOutputStream
 *  org.json.JSONObject
 */
package com.mbridge.msdk.foundation.same.net;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.same.net.e;
import com.mbridge.msdk.foundation.same.net.e.c;
import com.mbridge.msdk.foundation.same.net.f.d;
import com.mbridge.msdk.foundation.same.net.k;
import com.mbridge.msdk.foundation.tools.aa;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import org.json.JSONObject;

public final class m {
    private static volatile AtomicInteger a = new AtomicInteger(1);
    private ExecutorService b;

    private m() {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(5, 10, 5L, TimeUnit.MILLISECONDS, (BlockingQueue)new LinkedBlockingQueue(), new ThreadFactory(){

            public final Thread newThread(Runnable runnable) {
                Thread thread = Executors.defaultThreadFactory().newThread(runnable);
                thread.setName("SocketThreadPool");
                return thread;
            }
        }, (RejectedExecutionHandler)new ThreadPoolExecutor.DiscardPolicy());
        this.b = threadPoolExecutor;
    }

    public static m a() {
        return b.a;
    }

    static /* synthetic */ AtomicInteger b() {
        return a;
    }

    public final String a(byte[] arrby) throws IOException {
        if (arrby != null && arrby.length != 0) {
            int n2;
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(arrby);
            GZIPInputStream gZIPInputStream = new GZIPInputStream((InputStream)byteArrayInputStream);
            byte[] arrby2 = new byte[1024];
            while ((n2 = gZIPInputStream.read(arrby2, 0, 1024)) > 0) {
                byteArrayOutputStream.write(arrby2, 0, n2);
            }
            gZIPInputStream.close();
            byteArrayInputStream.close();
            byteArrayOutputStream.flush();
            byteArrayOutputStream.close();
            return byteArrayOutputStream.toString();
        }
        return null;
    }

    public final void a(String string2, int n2, String string3, boolean bl, e e2) {
        ExecutorService executorService = this.b;
        a a2 = new a(string2, n2, string3, bl, e2);
        executorService.execute((Runnable)a2);
    }

    private final class a
    implements Runnable {
        private String b;
        private ByteBuffer c;
        private OutputStream d;
        private boolean e = false;
        private e f;
        private Socket g;
        private String h;
        private int i;

        a(String string2, int n2, String string3, boolean bl, e e2) {
            this.h = string2;
            this.i = n2;
            this.b = string3;
            this.e = bl;
            this.f = e2;
        }

        private void a(String string2) {
            if (this.f != null) {
                if (TextUtils.isEmpty((CharSequence)string2)) {
                    string2 = "Unknown exception";
                }
                com.mbridge.msdk.foundation.same.net.a.a a2 = new com.mbridge.msdk.foundation.same.net.a.a(13, new c(404, string2.getBytes(), null));
                this.f.onError(a2);
            }
        }

        /*
         * Unable to fully structure code
         * Enabled aggressive block sorting
         * Enabled unnecessary exception pruning
         * Enabled aggressive exception aggregation
         * Lifted jumps to return sites
         */
        public final void run() {
            block38 : {
                this.g = var1_1 = new Socket(this.h, this.i);
                var1_1.setSoTimeout(15000);
                var14_2 = this.h.contains((CharSequence)d.a().h) || this.h.contains((CharSequence)d.a().i);
                var15_3 = new StringBuilder();
                var15_3.append("Socket connect : ");
                var15_3.append(this.h);
                var15_3.append(" : ");
                var15_3.append(this.i);
                var15_3.append(" isAnalytics : ");
                var15_3.append(var14_2);
                aa.d("SocketManager", var15_3.toString());
                this.d = this.g.getOutputStream();
                this.c = var22_4 = ByteBuffer.wrap((byte[])new byte[8]);
                var22_4.order(ByteOrder.BIG_ENDIAN);
                this.c.put((byte)2);
                if (TextUtils.isEmpty((CharSequence)this.b)) {
                    this.c.put((byte)1);
                } else {
                    var25_5 = this.c;
                    var26_6 = this.e != false ? 3 : 2;
                    var25_5.put(var26_6);
                }
                this.c.putShort((short)m.b().getAndIncrement());
                if (TextUtils.isEmpty((CharSequence)this.b)) {
                    this.c.putInt(0);
                    this.d.write(this.c.array());
                    var30_7 = 0;
                } else {
                    if (this.e) {
                        var77_8 = this.b;
                        if (TextUtils.isEmpty((CharSequence)var77_8)) {
                            var29_9 = null;
                        } else {
                            var78_10 = new ByteArrayOutputStream();
                            var79_11 = new GZIPOutputStream((OutputStream)var78_10);
                            var79_11.write(var77_8.getBytes());
                            var79_11.close();
                            var29_9 = var78_10.toByteArray();
                        }
                    } else {
                        var29_9 = this.b.getBytes();
                    }
                    var30_7 = var29_9.length;
                    this.c.putInt(var30_7);
                    this.d.write(this.c.array());
                    this.d.write(var29_9);
                }
                this.d.flush();
                var32_12 = new StringBuilder();
                var32_12.append("Socket Request : header : ");
                var32_12.append(Arrays.toString((byte[])this.c.array()));
                var32_12.append(" length : ");
                var32_12.append(var30_7);
                aa.a("SocketManager", var32_12.toString());
                var37_13 = this.g.getInputStream();
                var38_14 = new byte[8];
                var37_13.read(var38_14, 0, 8);
                this.c = var40_15 = ByteBuffer.wrap((byte[])var38_14);
                var40_15.order(ByteOrder.BIG_ENDIAN);
                var42_16 = this.c.getInt(4);
                var43_17 = var38_14[1] == 3;
                var44_18 = var38_14[1] == 2;
                var45_19 = new StringBuilder();
                var45_19.append("Socket Response : header : ");
                var45_19.append(Arrays.toString((byte[])var38_14));
                var45_19.append(" length : ");
                var45_19.append(var42_16);
                var45_19.append(" isGzip : ");
                var45_19.append(var43_17);
                aa.d("SocketManager", var45_19.toString());
                var52_20 = new byte[var42_16];
                new DataInputStream(this.g.getInputStream()).readFully(var52_20);
                if (!var43_17 && var42_16 > 2 && (var52_20[0] << 8 | 255 & var52_20[1]) == 8075) {
                    var43_17 = true;
                }
                if ((var53_21 = this.f) != null) break block38;
                var74_22 = this.g;
                if (var74_22 == null) return;
                {
                    catch (Throwable var2_41) {
                        try {
                            var7_42 = var2_41.getMessage();
                            var8_43 = new StringBuilder();
                            var8_43.append("Socket exception: ");
                            var8_43.append(var7_42);
                            aa.a("SocketManager", var8_43.toString());
                            this.a(var7_42);
                            var11_44 = this.g;
                            if (var11_44 == null) return;
                        }
                        catch (Throwable var3_47) {
                            var4_48 = this.g;
                            if (var4_48 == null) throw var3_47;
                            try {
                                var4_48.close();
                                this.c = null;
                                var6_49 = this.d;
                                if (var6_49 == null) throw var3_47;
                                var6_49.close();
                                throw var3_47;
                            }
                            catch (Exception var5_50) {
                                aa.d("SocketManager", var5_50.getMessage());
                            }
                            throw var3_47;
                        }
                        try {
                            var11_44.close();
                            this.c = null;
                            var13_45 = this.d;
                            if (var13_45 == null) return;
                            var13_45.close();
                            return;
                        }
                        catch (Exception var12_46) {
                            aa.d("SocketManager", var12_46.getMessage());
                        }
                        return;
                    }
                }
                try {
                    var74_22.close();
                    this.c = null;
                    var76_23 = this.d;
                    if (var76_23 == null) return;
                    var76_23.close();
                    return;
                }
                catch (Exception var75_24) {
                    aa.d("SocketManager", var75_24.getMessage());
                }
                return;
            }
            if (var44_18 && var42_16 == 0) {
                var53_21.onSuccess(k.a(null, new c(204, null, null)));
                var71_25 = this.g;
                if (var71_25 == null) return;
                try {
                    var71_25.close();
                    this.c = null;
                    var73_26 = this.d;
                    if (var73_26 == null) return;
                    var73_26.close();
                    return;
                }
                catch (Exception var72_27) {
                    aa.d("SocketManager", var72_27.getMessage());
                }
                return;
            }
            if (var42_16 < 1) {
                this.a("The response data less than 1");
                var68_28 = this.g;
                if (var68_28 == null) return;
                try {
                    var68_28.close();
                    this.c = null;
                    var70_29 = this.d;
                    if (var70_29 == null) return;
                    var70_29.close();
                    return;
                }
                catch (Exception var69_30) {
                    aa.d("SocketManager", var69_30.getMessage());
                }
                return;
            }
            if (var14_2) {
                if (var52_20[0] == 1) {
                    var53_21.onSuccess(k.a(null, new c(200, null, null)));
                } else {
                    this.a("The server returns fail");
                }
                var65_31 = this.g;
                if (var65_31 == null) return;
                try {
                    var65_31.close();
                    this.c = null;
                    var67_32 = this.d;
                    if (var67_32 == null) return;
                    var67_32.close();
                    return;
                }
                catch (Exception var66_33) {
                    aa.d("SocketManager", var66_33.getMessage());
                }
                return;
            }
            if (!var43_17) ** GOTO lbl171
            try {
                block39 : {
                    var58_34 = m.this.a(var52_20);
                    break block39;
lbl171: // 1 sources:
                    var58_34 = new String(var52_20);
                }
                var59_35 = TextUtils.isEmpty((CharSequence)var58_34) == false ? new JSONObject(var58_34) : null;
                var60_36 = new StringBuilder();
                var60_36.append("Socket Response length : ");
                var60_36.append(var42_16);
                var60_36.append(" ");
                var60_36.append(var58_34.length());
                aa.d("SocketManager", var60_36.toString());
                this.f.onSuccess(k.a(var59_35, new c(200, null, null)));
                ** GOTO lbl189
            }
            catch (Throwable var54_37) {
                var55_38 = var54_37.getMessage();
                aa.d("SocketManager", var54_37.getMessage());
                if (TextUtils.isEmpty((CharSequence)var55_38)) {
                    var55_38 = "The JSON data is illegal";
                }
                this.a(var55_38);
lbl189: // 2 sources:
                var37_13.close();
                var56_39 = this.g;
                if (var56_39 == null) return;
                var56_39.close();
                this.c = null;
                var57_40 = this.d;
                if (var57_40 == null) return;
                var57_40.close();
                return;
            }
        }
    }

    private static final class b {
        private static m a = new m();
    }

}

