/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.text.TextUtils
 *  java.io.File
 *  java.lang.CharSequence
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.RuntimeException
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.Collection
 *  java.util.HashMap
 *  java.util.Iterator
 *  java.util.Map
 *  java.util.concurrent.atomic.AtomicBoolean
 */
package com.bykv.vk.openvk.preload.geckox.f;

import android.content.Context;
import android.text.TextUtils;
import com.bykv.vk.openvk.preload.geckox.f.a;
import java.io.File;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

public final class b {
    public final Map<String, a> a = new HashMap();
    public AtomicBoolean b = new AtomicBoolean(false);
    public String c;
    private String d;

    public b(Context context, String string, File file) {
        if (!TextUtils.isEmpty((CharSequence)string)) {
            this.d = string;
            if (file == null) {
                File file2 = context.getFilesDir();
                StringBuilder stringBuilder = new StringBuilder("gecko_offline_res_x");
                stringBuilder.append(File.separator);
                stringBuilder.append(string);
                this.c = new File(file2, stringBuilder.toString()).getAbsolutePath();
                return;
            }
            this.c = new File(file, string).getAbsolutePath();
            return;
        }
        throw new RuntimeException("access key empty");
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final a a(String string) {
        Map<String, a> map;
        int n2 = string.indexOf("/");
        if (n2 == -1) {
            new RuntimeException("channel\uff1a".concat(String.valueOf((Object)string)));
        }
        String string2 = string.substring(0, n2);
        Map<String, a> map2 = map = this.a;
        synchronized (map2) {
            a a2 = (a)this.a.get((Object)string2);
            if (a2 == null) {
                a2 = new a(this.c, string2);
                this.a.put((Object)string2, (Object)a2);
            }
            return a2;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Map<String, Long> a() {
        Map<String, a> map;
        HashMap hashMap = new HashMap();
        Map<String, a> map2 = map = this.a;
        synchronized (map2) {
            Collection collection = this.a.values();
            if (collection == null) {
                return hashMap;
            }
            Iterator iterator = collection.iterator();
            while (iterator.hasNext()) {
                a a2 = (a)iterator.next();
                hashMap.put((Object)a2.b, (Object)a2.d);
            }
            return hashMap;
        }
    }
}

