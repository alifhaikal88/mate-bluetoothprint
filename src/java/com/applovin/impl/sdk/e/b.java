/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.net.Uri
 *  android.text.TextUtils
 *  com.applovin.impl.sdk.c.b
 *  com.applovin.impl.sdk.e.a
 *  com.applovin.impl.sdk.e.c
 *  com.applovin.impl.sdk.e.c$a
 *  com.applovin.impl.sdk.o
 *  java.lang.Boolean
 *  java.lang.CharSequence
 *  java.lang.Character
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuffer
 *  java.lang.StringBuilder
 *  java.util.ArrayList
 *  java.util.Arrays
 *  java.util.Collection
 *  java.util.HashSet
 *  java.util.Iterator
 *  java.util.List
 *  java.util.concurrent.ExecutorService
 *  java.util.concurrent.atomic.AtomicBoolean
 */
package com.applovin.impl.sdk.e;

import android.net.Uri;
import android.text.TextUtils;
import com.applovin.impl.sdk.ad.e;
import com.applovin.impl.sdk.e.c;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.sdk.y;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;

public class b
extends com.applovin.impl.sdk.e.a {
    private final String e;
    private final e f;
    private final List<String> g;
    private final com.applovin.impl.sdk.d.e h;
    private final a i;
    private StringBuffer j;
    private final Object k;
    private final ExecutorService l;
    private List<c> m;

    public b(String string, e e2, List<String> list, com.applovin.impl.sdk.d.e e3, ExecutorService executorService, o o2, a a2) {
        super("AsyncTaskCacheHTMLResources", o2);
        this.e = string;
        this.f = e2;
        this.g = list;
        this.h = e3;
        this.l = executorService;
        this.i = a2;
        this.j = new StringBuffer(string);
        this.k = new Object();
    }

    private void a(String string) {
        if (this.d.get()) {
            return;
        }
        a a2 = this.i;
        if (a2 != null) {
            a2.a(string, false);
        }
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Lifted jumps to return sites
     */
    private List<c> c() {
        var1_1 = new ArrayList();
        var2_2 = this.d();
        var3_3 = this.g.iterator();
        block0 : do lbl-1000: // 3 sources:
        {
            if (var3_3.hasNext() == false) return var1_1;
            var4_4 = (String)var3_3.next();
            var5_5 = 0;
            var6_6 = 0;
            do {
                block9 : {
                    block8 : {
                        if (var5_5 >= this.e.length()) ** GOTO lbl-1000
                        if (this.d.get()) {
                            return null;
                        }
                        var5_5 = this.e.indexOf(var4_4, var6_6);
                        if (var5_5 == -1) continue block0;
                        var7_7 = this.e.length();
                        for (var8_8 = var5_5; !var2_2.contains((Object)Character.valueOf((char)this.e.charAt(var8_8))) && var8_8 < var7_7; ++var8_8) {
                        }
                        if (var8_8 <= var5_5 || var8_8 == var7_7) break block0;
                        var10_9 = this.e.substring(var5_5 + var4_4.length(), var8_8);
                        if (!StringUtils.isValidString(var10_9)) break block8;
                        if (!this.f.aR()) ** GOTO lbl-1000
                        var23_16 = this.f.d();
                        var24_17 = new StringBuilder();
                        var24_17.append(var4_4);
                        var24_17.append(var10_9);
                        if (var23_16.equals((Object)var24_17.toString())) {
                            if (y.a()) {
                                var28_18 = this.c;
                                var29_19 = this.b;
                                var30_20 = new StringBuilder();
                                var30_20.append("Postponing caching for \"");
                                var30_20.append(var10_9);
                                var30_20.append("\" video resource");
                                var28_18.b(var29_19, var30_20.toString());
                            }
                        } else lbl-1000: // 2 sources:
                        {
                            var17_13 = new StringBuilder();
                            var17_13.append(var4_4);
                            var17_13.append(var10_9);
                            var20_14 = var17_13.toString();
                            var21_15 = new c(var20_14, this.f, Arrays.asList((Object[])new String[]{var4_4}), true, this.h, this.a, new c.a(){

                                /*
                                 * Enabled aggressive block sorting
                                 * Enabled unnecessary exception pruning
                                 * Enabled aggressive exception aggregation
                                 */
                                public void a(Uri uri) {
                                    if (uri != null) {
                                        Object object;
                                        Object object2 = object = b.this.k;
                                        synchronized (object2) {
                                            int n2 = b.this.j.indexOf(var20_14);
                                            int n3 = n2 + var20_14.length();
                                            b.this.j.replace(n2, n3, uri.toString());
                                        }
                                        b.this.f.b(uri);
                                        b.this.h.b();
                                        return;
                                    }
                                    List<String> list = b.this.f.K();
                                    StringBuilder stringBuilder = new StringBuilder();
                                    stringBuilder.append(var4_4);
                                    stringBuilder.append(var10_9);
                                    if (list.contains((Object)stringBuilder.toString()) && b.this.i != null) {
                                        b.this.i.a(b.this.e, true);
                                    }
                                    b.this.h.c();
                                }
                            });
                            var1_1.add((Object)var21_15);
                        }
                        break block9;
                    }
                    if (y.a()) {
                        var12_10 = this.c;
                        var13_11 = this.b;
                        var14_12 = new StringBuilder();
                        var14_12.append("Skip caching of non-resource ");
                        var14_12.append(var10_9);
                        var12_10.b(var13_11, var14_12.toString());
                    }
                }
                var6_6 = var8_8;
            } while (true);
            break;
        } while (true);
        if (y.a() == false) return null;
        this.c.e(this.b, "Unable to cache resource; ad HTML is invalid.");
        return null;
    }

    private Collection<Character> d() {
        HashSet hashSet = new HashSet();
        char[] arrc = ((String)this.a.a(com.applovin.impl.sdk.c.b.bB)).toCharArray();
        int n2 = arrc.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            hashSet.add((Object)Character.valueOf((char)arrc[i2]));
        }
        hashSet.add((Object)Character.valueOf((char)'\"'));
        return hashSet;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public Boolean b() throws Exception {
        boolean bl = this.d.get();
        Boolean bl2 = false;
        if (bl) {
            return bl2;
        }
        if (TextUtils.isEmpty((CharSequence)this.e)) {
            this.a(this.e);
            return bl2;
        }
        if (!((Boolean)this.a.a(com.applovin.impl.sdk.c.b.bC)).booleanValue()) {
            if (y.a()) {
                this.c.b(this.b, "Resource caching is disabled, skipping cache...");
            }
            this.a(this.e);
            return bl2;
        }
        this.m = this.c();
        if (this.d.get()) {
            return bl2;
        }
        List<c> list = this.m;
        if (list != null && !list.isEmpty()) {
            Object object;
            if (y.a()) {
                y y2 = this.c;
                String string = this.b;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Executing ");
                stringBuilder.append(this.m.size());
                stringBuilder.append(" caching operations...");
                y2.b(string, stringBuilder.toString());
            }
            this.l.invokeAll(this.m);
            Object object2 = object = this.k;
            synchronized (object2) {
                this.a(this.j.toString());
                return true;
            }
        }
        this.a(this.e);
        return bl2;
    }

    public /* synthetic */ Object call() throws Exception {
        return this.b();
    }

    public static interface a {
        public void a(String var1, boolean var2);
    }

}

