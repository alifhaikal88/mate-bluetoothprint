/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.util.Iterator
 *  java.util.concurrent.ConcurrentMap
 *  java.util.concurrent.CopyOnWriteArrayList
 */
package com.mbridge.msdk.videocommon.download;

import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.videocommon.download.g;
import com.mbridge.msdk.videocommon.download.k;
import java.util.Iterator;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.CopyOnWriteArrayList;

public final class b
implements g.c {
    private static String a = "DownLoadH5SourceListener";
    private ConcurrentMap<String, b> b;
    private k c;
    private CopyOnWriteArrayList<g.d> d;
    private String e;

    public b(ConcurrentMap<String, b> concurrentMap, k k2, g.d d2, String string2) {
        CopyOnWriteArrayList copyOnWriteArrayList;
        this.d = copyOnWriteArrayList = new CopyOnWriteArrayList();
        this.b = concurrentMap;
        this.c = k2;
        copyOnWriteArrayList.add((Object)d2);
        this.e = string2;
    }

    @Override
    public final void a() {
    }

    public final void a(g.d d2) {
        this.d.add((Object)d2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public final void a(String string2) {
        try {
            ConcurrentMap<String, b> concurrentMap = this.b;
            if (concurrentMap == null) {
                for (g.d d2 : this.d) {
                    if (d2 == null) continue;
                    d2.a(this.e, "mResDownloadingMap  is null");
                    this.d.remove((Object)d2);
                }
                return;
            }
            if (concurrentMap.containsKey((Object)this.e)) {
                this.b.remove((Object)this.e);
            }
        }
        catch (Exception exception) {
            if (MBridgeConstans.DEBUG) {
                exception.printStackTrace();
            }
            try {
                string2 = exception.getMessage();
            }
            catch (Throwable throwable) {
                aa.b(a, throwable.getMessage(), throwable);
            }
        }
        Iterator iterator = this.d.iterator();
        while (iterator.hasNext()) {
            g.d d3 = iterator.next();
            if (d3 == null) continue;
            d3.a(this.e, string2);
            this.d.remove((Object)d3);
        }
        return;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public final void a(String string2, byte[] arrby, String string3) {
        String string4;
        block13 : {
            try {
                ConcurrentMap<String, b> concurrentMap = this.b;
                if (concurrentMap == null) {
                    for (g.d d2 : this.d) {
                        if (d2 == null) continue;
                        d2.a(string3, "mResDownloadingMap  is null");
                        this.d.remove((Object)d2);
                    }
                    return;
                }
                if (concurrentMap.containsKey((Object)string3)) {
                    this.b.remove((Object)string3);
                }
                if (arrby != null && arrby.length > 0) {
                    String string5 = this.c.a(string3, arrby);
                    if (TextUtils.isEmpty((CharSequence)string5)) {
                        for (g.d d3 : this.d) {
                            if (d3 == null) continue;
                            d3.a(string3, false);
                            this.d.remove((Object)d3);
                        }
                        return;
                    }
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("data save failed:");
                    stringBuilder.append(string5);
                    string4 = stringBuilder.toString();
                    break block13;
                }
                string4 = "response data is error";
            }
            catch (Exception exception) {
                if (MBridgeConstans.DEBUG) {
                    exception.printStackTrace();
                }
                try {
                    string4 = exception.getMessage();
                }
                catch (Throwable throwable) {
                    aa.b(a, throwable.getMessage(), throwable);
                    string4 = "";
                }
            }
        }
        Iterator iterator = this.d.iterator();
        while (iterator.hasNext()) {
            g.d d4 = iterator.next();
            if (d4 == null) continue;
            d4.a(string3, string4);
        }
        return;
    }
}

