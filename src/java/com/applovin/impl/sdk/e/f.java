/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.net.Uri
 *  android.text.TextUtils
 *  com.applovin.impl.mediation.h
 *  com.applovin.impl.mediation.h$a
 *  com.applovin.impl.sdk.e.a
 *  com.applovin.impl.sdk.e.c
 *  com.applovin.impl.sdk.e.c$a
 *  com.applovin.impl.sdk.e.d
 *  com.applovin.impl.sdk.e.r
 *  com.applovin.impl.sdk.o
 *  com.applovin.sdk.AppLovinSdkUtils
 *  java.io.Closeable
 *  java.io.File
 *  java.io.InputStream
 *  java.lang.Boolean
 *  java.lang.CharSequence
 *  java.lang.Character
 *  java.lang.IllegalArgumentException
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.util.ArrayList
 *  java.util.Arrays
 *  java.util.Collection
 *  java.util.HashSet
 *  java.util.Iterator
 *  java.util.List
 *  java.util.UUID
 *  java.util.concurrent.ExecutorService
 *  java.util.concurrent.Future
 *  java.util.concurrent.atomic.AtomicReference
 */
package com.applovin.impl.sdk.e;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.applovin.impl.mediation.h;
import com.applovin.impl.sdk.AppLovinAdBase;
import com.applovin.impl.sdk.ad.e;
import com.applovin.impl.sdk.e.b;
import com.applovin.impl.sdk.e.c;
import com.applovin.impl.sdk.e.d;
import com.applovin.impl.sdk.e.r;
import com.applovin.impl.sdk.network.b;
import com.applovin.impl.sdk.network.c;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.u;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.sdk.utils.w;
import com.applovin.impl.sdk.y;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdLoadListener;
import com.applovin.sdk.AppLovinSdkUtils;
import java.io.Closeable;
import java.io.File;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicReference;

public abstract class f
extends d
implements h.a {
    protected final e a;
    protected final com.applovin.impl.sdk.d.e b;
    protected ExecutorService c;
    protected ExecutorService d;
    protected List<com.applovin.impl.sdk.e.a> e;
    protected String i;
    private AppLovinAdLoadListener j;
    private final u k;
    private final Collection<Character> l;
    private boolean m;

    f(String string2, e e2, o o2, AppLovinAdLoadListener appLovinAdLoadListener) {
        super(string2, o2);
        if (e2 != null) {
            this.a = e2;
            this.j = appLovinAdLoadListener;
            this.k = o2.S();
            this.l = this.l();
            this.b = new com.applovin.impl.sdk.d.e();
            if (((Boolean)o2.a(com.applovin.impl.sdk.c.b.bH)).booleanValue()) {
                String string3 = StringUtils.isValidString(e2.Q()) ? e2.Q() : UUID.randomUUID().toString();
                this.i = string3;
                r r2 = o2.G();
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("com.applovin.sdk.caching.");
                stringBuilder.append(this.i);
                this.c = r2.a(stringBuilder.toString(), ((Integer)o2.a(com.applovin.impl.sdk.c.b.bI)).intValue());
                r r3 = o2.G();
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append("com.applovin.sdk.caching.html.");
                stringBuilder2.append(this.i);
                this.d = r3.a(stringBuilder2.toString(), ((Integer)o2.a(com.applovin.impl.sdk.c.b.bJ)).intValue());
            }
            return;
        }
        throw new IllegalArgumentException("No ad specified.");
    }

    private Uri a(String string2, String string3) {
        File file;
        String string4 = string3.replace((CharSequence)"/", (CharSequence)"_");
        String string5 = this.a.O();
        if (StringUtils.isValidString(string5)) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string5);
            stringBuilder.append(string4);
            string4 = stringBuilder.toString();
        }
        if ((file = this.k.a(string4, o.au())) == null) {
            return null;
        }
        if (file.exists()) {
            this.b.b(file.length());
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("file://");
            stringBuilder.append(file.getAbsolutePath());
            return Uri.parse((String)stringBuilder.toString());
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(string3);
        String string6 = stringBuilder.toString();
        List list = Arrays.asList((Object[])new String[]{string2});
        if (this.k.a(file, string6, (List<String>)list, this.b)) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("file://");
            stringBuilder2.append(file.getAbsolutePath());
            return Uri.parse((String)stringBuilder2.toString());
        }
        return null;
    }

    private Collection<Character> l() {
        HashSet hashSet = new HashSet();
        char[] arrc = ((String)this.f.a(com.applovin.impl.sdk.c.b.bB)).toCharArray();
        int n2 = arrc.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            hashSet.add((Object)Character.valueOf((char)arrc[i2]));
        }
        hashSet.add((Object)Character.valueOf((char)'\"'));
        return hashSet;
    }

    protected Uri a(Uri uri, String string2) {
        if (uri == null) {
            if (y.a()) {
                y y2 = this.h;
                String string3 = this.g;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("No ");
                stringBuilder.append(string2);
                stringBuilder.append(" image to cache");
                y2.b(string3, stringBuilder.toString());
            }
            return null;
        }
        String string4 = uri.toString();
        if (TextUtils.isEmpty((CharSequence)string4)) {
            if (y.a()) {
                y y3 = this.h;
                String string5 = this.g;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Failed to cache ");
                stringBuilder.append(string2);
                stringBuilder.append(" image");
                y3.b(string5, stringBuilder.toString());
            }
            return null;
        }
        if (y.a()) {
            y y4 = this.h;
            String string6 = this.g;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Caching ");
            stringBuilder.append(string2);
            stringBuilder.append(" image...");
            y4.b(string6, stringBuilder.toString());
        }
        return this.c(string4);
    }

    Uri a(String string2, List<String> list, boolean bl) {
        if (StringUtils.isValidString(string2)) {
            String string3;
            if (y.a()) {
                y y2 = this.h;
                String string4 = this.g;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Caching video ");
                stringBuilder.append(string2);
                stringBuilder.append("...");
                y2.b(string4, stringBuilder.toString());
            }
            if (StringUtils.isValidString(string3 = this.k.a(this.f(), string2, this.a.O(), list, bl, this.b))) {
                File file = this.k.a(string3, this.f());
                if (file != null) {
                    Uri uri = Uri.fromFile((File)file);
                    if (uri != null) {
                        if (y.a()) {
                            y y3 = this.h;
                            String string5 = this.g;
                            StringBuilder stringBuilder = new StringBuilder();
                            stringBuilder.append("Finish caching video for ad #");
                            stringBuilder.append(this.a.getAdIdNumber());
                            stringBuilder.append(". Updating ad with cachedVideoFilename = ");
                            stringBuilder.append(string3);
                            y3.b(string5, stringBuilder.toString());
                        }
                        return uri;
                    }
                    if (y.a()) {
                        y y4 = this.h;
                        String string6 = this.g;
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("Unable to create URI from cached video file = ");
                        stringBuilder.append((Object)file);
                        y4.e(string6, stringBuilder.toString());
                    }
                } else if (y.a()) {
                    y y5 = this.h;
                    String string7 = this.g;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Unable to cache video = ");
                    stringBuilder.append(string2);
                    stringBuilder.append("Video file was missing or null");
                    y5.e(string7, stringBuilder.toString());
                }
            } else {
                if (y.a()) {
                    this.h.e(this.g, "Failed to cache video");
                }
                this.j();
            }
        }
        return null;
    }

    protected b a(String string2, List<String> list, final a a2) {
        b b2 = new b(string2, this.a, list, this.b, this.d, this.f, new b.a(){

            @Override
            public void a(String string2, boolean bl) {
                if (bl) {
                    f.this.j();
                    return;
                }
                a a22 = a2;
                if (a22 != null) {
                    a22.a(string2);
                }
            }
        });
        return b2;
    }

    protected c a(String string2, c.a a2) {
        c c2 = new c(string2, this.a, this.b, this.f, a2);
        return c2;
    }

    protected c a(String string2, List<String> list, boolean bl, final c.a a2) {
        if (TextUtils.isEmpty((CharSequence)string2)) {
            if (y.a()) {
                this.h.b(this.g, "No video to cache, skipping...");
            }
            return null;
        }
        if (y.a()) {
            y y2 = this.h;
            String string3 = this.g;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Caching video ");
            stringBuilder.append(string2);
            stringBuilder.append("...");
            y2.b(string3, stringBuilder.toString());
        }
        c c2 = new c(string2, this.a, list, bl, this.b, this.f, new c.a(){

            public void a(Uri uri) {
                if (uri != null) {
                    if (y.a()) {
                        y y2 = f.this.h;
                        String string2 = f.this.g;
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("Finish caching video for ad #");
                        stringBuilder.append(f.this.a.getAdIdNumber());
                        stringBuilder.append(". Updating ad with cachedVideoURL = ");
                        stringBuilder.append((Object)uri);
                        y2.b(string2, stringBuilder.toString());
                    }
                    a2.a(uri);
                    return;
                }
                if (y.a()) {
                    f.this.h.e(f.this.g, "Failed to cache video");
                }
                f.this.j();
            }
        });
        return c2;
    }

    /*
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    String a(String string2, List<String> list) {
        void var14_9;
        InputStream inputStream;
        block10 : {
            File file;
            block9 : {
                block8 : {
                    if (!StringUtils.isValidString(string2)) return null;
                    Uri uri = Uri.parse((String)string2);
                    if (uri == null) {
                        if (!y.a()) return null;
                        this.h.b(this.g, "Nothing to cache, skipping...");
                        return null;
                    }
                    String string3 = w.a(uri, this.a.O(), this.f);
                    file = this.k.a(string3, this.f());
                    if (file == null || !file.exists()) break block8;
                    return this.k.a(file);
                }
                inputStream = this.k.a(string2, list, true, this.b);
                if (inputStream == null) break block9;
                try {
                    this.k.b(inputStream, file);
                }
                catch (Throwable throwable) {
                    break block10;
                }
            }
            try {
                w.a((Closeable)inputStream, this.f);
                return this.k.a(file);
            }
            catch (Throwable throwable) {
                if (!y.a()) return null;
                y y2 = this.h;
                String string4 = this.g;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Resource at ");
                stringBuilder.append(string2);
                stringBuilder.append(" failed to load.");
                y2.b(string4, stringBuilder.toString(), throwable);
            }
            return null;
            catch (Throwable throwable) {
                inputStream = null;
            }
        }
        w.a((Closeable)inputStream, this.f);
        throw var14_9;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Lifted jumps to return sites
     */
    String a(String var1_1, List<String> var2_2, e var3_3) {
        if (TextUtils.isEmpty((CharSequence)var1_1)) {
            return var1_1;
        }
        if (!((Boolean)this.f.a(com.applovin.impl.sdk.c.b.bC)).booleanValue()) {
            if (y.a() == false) return var1_1;
            this.h.b(this.g, "Resource caching is disabled, skipping cache...");
            return var1_1;
        }
        var4_4 = new StringBuilder(var1_1);
        var5_5 = var3_3.shouldCancelHtmlCachingIfShown();
        var6_6 = var3_3.aR();
        var7_7 = var3_3.K();
        var8_8 = var2_2.iterator();
        block0 : do lbl-1000: // 3 sources:
        {
            if (var8_8.hasNext() == false) return var4_4.toString();
            var9_9 = (String)var8_8.next();
            var10_10 = 0;
            var11_11 = 0;
            do {
                block16 : {
                    block15 : {
                        if (var10_10 >= var4_4.length()) ** GOTO lbl-1000
                        if (this.b()) {
                            return var1_1;
                        }
                        var10_10 = var4_4.indexOf(var9_9, var11_11);
                        if (var10_10 == -1) continue block0;
                        var12_12 = var4_4.length();
                        for (var13_13 = var10_10; !this.l.contains((Object)Character.valueOf((char)var4_4.charAt(var13_13))) && var13_13 < var12_12; ++var13_13) {
                        }
                        if (var13_13 <= var10_10 || var13_13 == var12_12) break block0;
                        var15_14 = var4_4.substring(var10_10 + var9_9.length(), var13_13);
                        if (!StringUtils.isValidString(var15_14)) break block15;
                        if (var5_5 && var3_3.hasShown()) {
                            if (y.a()) {
                                this.h.b(this.g, "Cancelling HTML caching due to ad being shown already");
                            }
                            this.b.a();
                            return var1_1;
                        }
                        if (!var6_6) ** GOTO lbl-1000
                        var27_20 = var3_3.d();
                        var28_21 = new StringBuilder();
                        var28_21.append(var9_9);
                        var28_21.append(var15_14);
                        if (var27_20.equals((Object)var28_21.toString())) {
                            if (y.a()) {
                                var32_22 = this.h;
                                var33_23 = this.g;
                                var34_24 = new StringBuilder();
                                var34_24.append("Postponing caching for \"");
                                var34_24.append(var15_14);
                                var34_24.append("\" video resource");
                                var32_22.b(var33_23, var34_24.toString());
                            }
                        } else if ((var22_18 = this.a(var9_9, var15_14)) != null) {
                            var4_4.replace(var10_10, var13_13, var22_18.toString());
                            var3_3.b(var22_18);
                            this.b.b();
                        } else {
                            var23_19 = new StringBuilder();
                            var23_19.append(var9_9);
                            var23_19.append(var15_14);
                            if (var7_7.contains((Object)var23_19.toString())) {
                                this.j();
                                this.m = true;
                            }
                            this.b.c();
                        }
                        break block16;
                    }
                    if (y.a()) {
                        var17_15 = this.h;
                        var18_16 = this.g;
                        var19_17 = new StringBuilder();
                        var19_17.append("Skip caching of non-resource ");
                        var19_17.append(var15_14);
                        var17_15.b(var18_16, var19_17.toString());
                    }
                }
                var11_11 = var13_13;
            } while (true);
            break;
        } while (true);
        if (y.a() == false) return var1_1;
        this.h.e(this.g, "Unable to cache resource; ad HTML is invalid.");
        return var1_1;
    }

    protected List<Future<Boolean>> a(List<com.applovin.impl.sdk.e.a> list) {
        this.e = list;
        return this.f.G().a(list, this.c);
    }

    protected void a() {
        ExecutorService executorService;
        this.f.ao().b((h.a)this);
        ExecutorService executorService2 = this.c;
        if (executorService2 != null) {
            executorService2.shutdown();
            this.c = null;
        }
        if ((executorService = this.d) != null) {
            executorService.shutdown();
            this.d = null;
        }
    }

    public void a(com.applovin.impl.mediation.a.a a2) {
        if (a2.j().equalsIgnoreCase(this.a.Q())) {
            if (y.a()) {
                this.h.e(this.g, "Updating flag for timeout...");
            }
            this.c();
        }
        this.f.ao().b((h.a)this);
    }

    void a(AppLovinAdBase appLovinAdBase) {
        com.applovin.impl.sdk.d.d.a(this.b, appLovinAdBase, this.f);
    }

    Uri b(String string2) {
        return this.a(string2, this.a.L(), true);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    Uri b(String string2, List<String> list, boolean bl) {
        try {
            String string3 = this.k.a(this.f(), string2, this.a.O(), list, bl, this.b);
            if (!StringUtils.isValidString(string3)) return null;
            File file = this.k.a(string3, this.f());
            if (file == null) {
                if (!y.a()) return null;
                y y2 = this.h;
                String string4 = this.g;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unable to retrieve File from cached image filename = ");
                stringBuilder.append(string3);
                y2.e(string4, stringBuilder.toString());
                return null;
            }
            Uri uri = Uri.fromFile((File)file);
            if (uri != null) {
                return uri;
            }
            if (!y.a()) return null;
            this.h.e(this.g, "Unable to extract Uri from image file");
            return null;
        }
        catch (Throwable throwable) {
            if (!y.a()) return null;
            y y3 = this.h;
            String string5 = this.g;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Failed to cache image at url = ");
            stringBuilder.append(string2);
            y3.b(string5, stringBuilder.toString(), throwable);
        }
        return null;
    }

    protected c b(String string2, c.a a2) {
        return this.a(string2, this.a.L(), true, a2);
    }

    protected boolean b() {
        return this.m;
    }

    protected Uri c(String string2) {
        return this.b(string2, this.a.L(), true);
    }

    protected void c() {
        ExecutorService executorService;
        ExecutorService executorService2;
        this.m = true;
        List<com.applovin.impl.sdk.e.a> list = this.e;
        if (list != null && !list.isEmpty()) {
            Iterator iterator = this.e.iterator();
            while (iterator.hasNext()) {
                ((com.applovin.impl.sdk.e.a)iterator.next()).a(true);
            }
        }
        if ((executorService2 = this.c) != null) {
            executorService2.shutdown();
            this.c = null;
        }
        if ((executorService = this.d) != null) {
            executorService.shutdown();
            this.d = null;
        }
    }

    String d(final String string2) {
        if (TextUtils.isEmpty((CharSequence)string2)) {
            return null;
        }
        com.applovin.impl.sdk.network.c<String> c2 = com.applovin.impl.sdk.network.c.a(this.f).a(string2).b("GET").a("").a((String)false).a();
        final AtomicReference atomicReference = new AtomicReference(null);
        this.f.I().a(c2, new b.a(), new b.d<String>(){

            @Override
            public void a(int n2, String string22, String string3) {
                if (y.a()) {
                    y y2 = f.this.h;
                    String string4 = f.this.g;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Failed to load resource from '");
                    stringBuilder.append(string2);
                    stringBuilder.append("'");
                    y2.e(string4, stringBuilder.toString());
                }
            }

            @Override
            public void a(String string22, int n2) {
                atomicReference.set((Object)string22);
            }
        });
        String string3 = (String)atomicReference.get();
        if (string3 != null) {
            this.b.a((long)string3.length());
        }
        return string3;
    }

    protected List<com.applovin.impl.sdk.e.a> h() {
        if (y.a()) {
            this.h.b(this.g, "Caching mute images...");
        }
        ArrayList arrayList = new ArrayList();
        if (this.a.aJ() != null) {
            arrayList.add((Object)this.a(this.a.aJ().toString(), new c.a(){

                public void a(Uri uri) {
                    f.this.a.e(uri);
                    if (y.a()) {
                        y y2 = f.this.h;
                        String string2 = f.this.g;
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("Ad updated with muteImageUri = ");
                        stringBuilder.append((Object)uri);
                        y2.b(string2, stringBuilder.toString());
                    }
                }
            }));
        }
        if (this.a.aK() != null) {
            arrayList.add((Object)this.a(this.a.aK().toString(), new c.a(){

                public void a(Uri uri) {
                    f.this.a.f(uri);
                    if (y.a()) {
                        y y2 = f.this.h;
                        String string2 = f.this.g;
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("Ad updated with unmuteImageUri = ");
                        stringBuilder.append((Object)uri);
                        y2.b(string2, stringBuilder.toString());
                    }
                }
            }));
        }
        return arrayList;
    }

    void i() {
        Uri uri;
        Uri uri2;
        if (y.a()) {
            this.h.b(this.g, "Caching mute images...");
        }
        if ((uri = this.a(this.a.aJ(), "mute")) != null) {
            this.a.e(uri);
        }
        if ((uri2 = this.a(this.a.aK(), "unmute")) != null) {
            this.a.f(uri2);
        }
        if (y.a()) {
            y y2 = this.h;
            String string2 = this.g;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Ad updated with muteImageFilename = ");
            stringBuilder.append((Object)this.a.aJ());
            stringBuilder.append(", unmuteImageFilename = ");
            stringBuilder.append((Object)this.a.aK());
            y2.b(string2, stringBuilder.toString());
        }
    }

    void j() {
        AppLovinAdLoadListener appLovinAdLoadListener = this.j;
        if (appLovinAdLoadListener != null) {
            appLovinAdLoadListener.failedToReceiveAd(-202);
            this.j = null;
        }
        this.c();
    }

    void k() {
        if (y.a()) {
            y y2 = this.h;
            String string2 = this.g;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Rendered new ad:");
            stringBuilder.append((Object)this.a);
            y2.b(string2, stringBuilder.toString());
        }
        AppLovinSdkUtils.runOnUiThread((Runnable)new Runnable(){

            public void run() {
                if (f.this.j != null) {
                    f.this.j.adReceived(f.this.a);
                    f.this.j = null;
                }
            }
        });
    }

    public void run() {
        if (this.a.P()) {
            if (y.a()) {
                this.h.b(this.g, "Subscribing to timeout events...");
            }
            this.f.ao().a((h.a)this);
        }
    }

    public static interface a {
        public void a(String var1);
    }

}

