/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.view.MotionEvent
 *  android.webkit.WebView
 *  com.adcolony.sdk.AdColonyInterstitial
 *  com.adcolony.sdk.c0
 *  com.adcolony.sdk.c1
 *  com.adcolony.sdk.d
 *  com.adcolony.sdk.e0
 *  com.adcolony.sdk.e0$a
 *  com.adcolony.sdk.f1
 *  com.adcolony.sdk.h0
 *  com.adcolony.sdk.z0
 *  com.safedk.android.analytics.brandsafety.DetectTouchUtils
 *  com.safedk.android.internal.partials.AdColonyFilesBridge
 *  com.safedk.android.internal.partials.AdColonyNetworkBridge
 *  java.io.Closeable
 *  java.io.FileInputStream
 *  java.io.IOException
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.Exception
 *  java.lang.IllegalArgumentException
 *  java.lang.IndexOutOfBoundsException
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.nio.charset.Charset
 *  java.util.concurrent.ConcurrentHashMap
 *  java.util.regex.Matcher
 *  kotlin.io.CloseableKt
 *  kotlin.text.Charsets
 *  kotlin.text.Regex
 *  kotlin.text.StringsKt
 */
package com.adcolony.sdk;

import android.content.Context;
import android.view.MotionEvent;
import android.webkit.WebView;
import com.adcolony.sdk.AdColonyInterstitial;
import com.adcolony.sdk.b1;
import com.adcolony.sdk.c0;
import com.adcolony.sdk.c1;
import com.adcolony.sdk.d;
import com.adcolony.sdk.e0;
import com.adcolony.sdk.f1;
import com.adcolony.sdk.h0;
import com.adcolony.sdk.j;
import com.adcolony.sdk.z0;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.internal.partials.AdColonyFilesBridge;
import com.safedk.android.internal.partials.AdColonyNetworkBridge;
import java.io.Closeable;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Matcher;
import kotlin.io.CloseableKt;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

public final class e
extends j {
    private String G = "";
    private String H = "";

    public e(Context context, int n2, h0 h02) {
        super(context, n2, h02);
    }

    private final void c(Exception exception) {
        new e0.a().a(exception.getClass().toString()).a(" during metadata injection w/ metadata = ").a(c0.h((f1)((b1)((Object)this)).getInfo(), (String)"metadata")).a(e0.i);
        AdColonyInterstitial adColonyInterstitial = (AdColonyInterstitial)com.adcolony.sdk.a.b().c().f().remove((Object)c0.h((f1)((b1)((Object)this)).getInfo(), (String)"ad_session_id"));
        if (adColonyInterstitial == null) {
            return;
        }
        adColonyInterstitial.p();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final String p() {
        String string2;
        FileInputStream fileInputStream;
        block7 : {
            boolean bl = this.H.length() > 0;
            if (bl) {
                Regex regex = new Regex("script\\s*src\\s*=\\s*\"mraid.js\"");
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("script src=\"file://");
                stringBuilder.append(((b1)((Object)this)).getMraidFilepath());
                stringBuilder.append('\"');
                String string3 = stringBuilder.toString();
                return regex.replaceFirst((CharSequence)this.H, string3);
            }
            fileInputStream = AdColonyFilesBridge.fileInputStreamCtor((String)this.G);
            try {
                int n2;
                StringBuilder stringBuilder = new StringBuilder(fileInputStream.available());
                byte[] arrby = new byte[1024];
                while ((n2 = fileInputStream.read(arrby, 0, 1024)) >= 0) {
                    stringBuilder.append(new String(arrby, 0, n2, Charsets.UTF_8));
                }
                if (StringsKt.contains$default((CharSequence)this.G, (CharSequence)".html", (boolean)false, (int)2, null)) {
                    string2 = stringBuilder.toString();
                    break block7;
                }
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append("<html><script>");
                stringBuilder2.append((Object)stringBuilder);
                stringBuilder2.append("</script></html>");
                string2 = stringBuilder2.toString();
            }
            catch (Throwable throwable) {
                try {
                    throw throwable;
                }
                catch (Throwable throwable2) {
                    CloseableKt.closeFinally((Closeable)fileInputStream, (Throwable)throwable);
                    throw throwable2;
                }
            }
        }
        CloseableKt.closeFinally((Closeable)fileInputStream, null);
        return string2;
    }

    protected /* synthetic */ void b(Exception exception) {
        this.c(exception);
    }

    public void c() {
        if (!((b1)((Object)this)).getDestroyed()) {
            Runnable runnable = new Runnable(){

                public final void run() {
                    c1.e.super.c();
                }
            };
            long l2 = this.n() ? 1000L : 0L;
            z0.a((Runnable)runnable, (long)l2);
        }
    }

    protected /* synthetic */ String d(f1 f12) {
        boolean bl = this.H.length() > 0;
        if (bl) {
            return "";
        }
        return c1.super.d(f12);
    }

    @Override
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        DetectTouchUtils.webViewOnTouch((String)"com.jirbo.adcolony", (WebView)this, (MotionEvent)motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    protected /* synthetic */ void i() {
        h0 h02 = ((b1)((Object)this)).getMessage();
        f1 f12 = h02 == null ? null : h02.a();
        if (f12 == null) {
            f12 = c0.b();
        }
        this.G = this.c(f12);
        this.H = c0.h((f1)f12, (String)"interstitial_html");
        super.i();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    protected /* synthetic */ void j() {
        String string2;
        String string3;
        boolean bl;
        try {
            h0 h02 = ((b1)((Object)this)).getMessage();
            f1 f12 = h02 == null ? null : h02.a();
            if (f12 == null) {
                f12 = c0.b();
            }
            String string4 = c0.h((f1)c0.f((f1)f12, (String)"info"), (String)"metadata");
            String string5 = c0.h((f1)c0.b((String)string4), (String)"iab_filepath");
            String string6 = this.a(this.p(), string5);
            Regex regex = new Regex("var\\s*ADC_DEVICE_INFO\\s*=\\s*null\\s*;");
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("var ADC_DEVICE_INFO = ");
            stringBuilder.append((Object)string4);
            stringBuilder.append(';');
            string2 = regex.replaceFirst((CharSequence)string6, Matcher.quoteReplacement((String)stringBuilder.toString()));
            string3 = ((b1)((Object)this)).getMUrl();
            bl = string3.length() == 0;
        }
        catch (IndexOutOfBoundsException indexOutOfBoundsException) {
            this.c((Exception)indexOutOfBoundsException);
            return;
        }
        catch (IllegalArgumentException illegalArgumentException) {
            this.c((Exception)illegalArgumentException);
            return;
        }
        catch (IOException iOException) {
            this.c((Exception)iOException);
            return;
        }
        if (bl) {
            string3 = ((b1)((Object)this)).getBaseUrl();
        }
        AdColonyNetworkBridge.webviewLoadDataWithBaseURL((WebView)this, (String)string3, (String)string2, (String)"text/html", null, null);
    }

    protected /* synthetic */ void k() {
    }

    @Override
    protected void onMeasure(int n2, int n3) {
        if (!true) {
            this.setMeasuredDimension(0, 0);
            return;
        }
        super.onMeasure(n2, n3);
    }

}

