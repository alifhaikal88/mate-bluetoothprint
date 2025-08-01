/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  android.webkit.URLUtil
 *  com.mbridge.msdk.c.c
 *  com.mbridge.msdk.c.d
 *  com.mbridge.msdk.foundation.entity.CampaignEx
 *  com.safedk.android.internal.partials.MintegralNetworkBridge
 *  java.io.BufferedReader
 *  java.io.InputStream
 *  java.io.InputStreamReader
 *  java.io.Reader
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.net.HttpURLConnection
 *  java.net.URL
 *  java.net.URLConnection
 *  java.util.zip.GZIPInputStream
 */
package com.mbridge.msdk.click;

import android.text.TextUtils;
import android.webkit.URLUtil;
import com.mbridge.msdk.c.c;
import com.mbridge.msdk.c.d;
import com.mbridge.msdk.foundation.controller.b;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.w;
import com.safedk.android.internal.partials.MintegralNetworkBridge;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.zip.GZIPInputStream;

public class f {
    private static final String a = "f";
    private c b;
    private String c;
    private boolean d = true;
    private final int e = 3145728;
    private a f;

    public f() {
        c c2;
        this.b = c2 = d.a().b(b.d().h());
        if (c2 == null) {
            this.b = d.a().b();
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    private String a(InputStream var1_1, boolean var2_2) {
        block14 : {
            var3_3 = new StringBuilder();
            var4_4 = null;
            if (!var2_2) ** GOTO lbl6
            var1_1 = new GZIPInputStream(var1_1);
lbl6: // 2 sources:
            var5_5 = new BufferedReader((Reader)new InputStreamReader(var1_1));
            while ((var11_6 = var5_5.readLine()) != null) {
                var3_3.append(var11_6);
            }
            var5_5.close();
            return var3_3.toString();
            catch (Throwable var9_7) {
                var4_4 = var5_5;
                break block14;
            }
            catch (Exception var6_10) {
                var4_4 = var5_5;
                ** GOTO lbl-1000
            }
            catch (Throwable var9_8) {
                break block14;
            }
            catch (Exception var6_11) {
                // empty catch block
            }
lbl-1000: // 2 sources:
            {
                if (this.f == null) {
                    this.f = var7_13 = new a();
                    var7_13.h = var6_12.getMessage();
                }
                var6_12.printStackTrace();
                if (var4_4 == null) return var3_3.toString();
            }
            try {
                var4_4.close();
                return var3_3.toString();
            }
            catch (Exception var8_14) {
                var8_14.printStackTrace();
            }
            return var3_3.toString();
        }
        if (var4_4 == null) throw var9_9;
        try {
            var4_4.close();
            throw var9_9;
        }
        catch (Exception var10_15) {
            var10_15.printStackTrace();
            throw var9_9;
        }
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    public final a a(String var1_1, boolean var2_2, boolean var3_3, CampaignEx var4_4) {
        block15 : {
            var5_5 = URLUtil.isNetworkUrl((String)var1_1);
            var6_6 = null;
            if (!var5_5) {
                return null;
            }
            var7_7 = var1_1.replace((CharSequence)" ", (CharSequence)"%20");
            this.f = new a();
            var11_8 = (HttpURLConnection)new URL(var7_7).openConnection();
            var11_8.setRequestMethod("GET");
            if (!var2_2 && !var3_3 || var4_4 == null) {
                var11_8.setRequestProperty("User-Agent", w.l());
            }
            if (var2_2 && var4_4 != null && var4_4.getcUA() == 1) {
                var11_8.setRequestProperty("User-Agent", w.l());
            }
            if (var3_3 && var4_4 != null && var4_4.getImpUA() == 1) {
                var11_8.setRequestProperty("User-Agent", w.l());
            }
            var11_8.setRequestProperty("Accept-Encoding", "gzip");
            if (this.b.V() && !TextUtils.isEmpty((CharSequence)this.c)) {
                var11_8.setRequestProperty("referer", this.c);
            }
            var11_8.setConnectTimeout(60000);
            var11_8.setReadTimeout(60000);
            var11_8.setInstanceFollowRedirects(false);
            var11_8.connect();
            this.f.a = var11_8.getHeaderField("Location");
            this.f.d = var11_8.getHeaderField("Referer");
            this.f.f = MintegralNetworkBridge.httpUrlConnectionGetResponseCode((HttpURLConnection)var11_8);
            this.f.b = var11_8.getContentType();
            this.f.e = var11_8.getContentLength();
            this.f.c = var11_8.getContentEncoding();
            var12_9 = "gzip".equalsIgnoreCase(this.f.c);
            if (this.f.f != 200 || !this.d || this.f.e <= 0 || this.f.e >= 3145728 || (var13_10 = TextUtils.isEmpty((CharSequence)var7_7))) ** GOTO lbl40
            try {
                var15_11 = this.a(MintegralNetworkBridge.urlConnectionGetInputStream((URLConnection)var11_8), var12_9);
                if (!TextUtils.isEmpty((CharSequence)var15_11) && (var16_12 = var15_11.getBytes()).length > 0 && var16_12.length < 3145728) {
                    this.f.g = var15_11.trim();
                }
                ** GOTO lbl40
            }
            catch (Throwable var14_13) {
                try {
                    var14_13.printStackTrace();
lbl40: // 3 sources:
                    this.c = var7_7;
                    if (var11_8 == null) return this.f;
                }
                catch (Throwable var8_14) {
                    var6_6 = var11_8;
                }
                MintegralNetworkBridge.httpUrlConnectionDisconnect((HttpURLConnection)var11_8);
                return this.f;
            }
            break block15;
            catch (Throwable var8_15) {
                // empty catch block
            }
        }
        try {
            this.f.h = var8_16.getMessage();
            var10_17 = this.f;
            if (var6_6 == null) return var10_17;
        }
        catch (Throwable var9_18) {
            if (var6_6 == null) throw var9_18;
            MintegralNetworkBridge.httpUrlConnectionDisconnect(var6_6);
            throw var9_18;
        }
        MintegralNetworkBridge.httpUrlConnectionDisconnect((HttpURLConnection)var6_6);
        return var10_17;
    }

    public static final class a {
        public String a;
        public String b;
        public String c;
        public String d;
        public int e;
        public int f;
        public String g;
        public String h;

        public final String a() {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("statusCode=");
            stringBuilder.append(this.f);
            stringBuilder.append(", location=");
            stringBuilder.append(this.a);
            stringBuilder.append(", contentType=");
            stringBuilder.append(this.b);
            stringBuilder.append(", contentLength=");
            stringBuilder.append(this.e);
            stringBuilder.append(", contentEncoding=");
            stringBuilder.append(this.c);
            stringBuilder.append(", referer=");
            stringBuilder.append(this.d);
            return stringBuilder.toString();
        }

        public final String toString() {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("http response header\uff1a...\nstatusCode=");
            stringBuilder.append(this.f);
            stringBuilder.append(", location=");
            stringBuilder.append(this.a);
            stringBuilder.append(", contentType=");
            stringBuilder.append(this.b);
            stringBuilder.append(", contentLength=");
            stringBuilder.append(this.e);
            stringBuilder.append(", contentEncoding=");
            stringBuilder.append(this.c);
            stringBuilder.append(", referer=");
            stringBuilder.append(this.d);
            return stringBuilder.toString();
        }
    }

}

