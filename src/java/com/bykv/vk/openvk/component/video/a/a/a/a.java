/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.text.TextUtils
 *  com.bykv.vk.openvk.component.video.a.a.b.b
 *  com.bykv.vk.openvk.component.video.a.a.b.c
 *  java.io.File
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.util.ArrayList
 *  java.util.Arrays
 *  java.util.Collection
 *  java.util.Collections
 *  java.util.Comparator
 *  java.util.HashSet
 *  java.util.Iterator
 *  java.util.List
 *  java.util.Set
 *  java.util.concurrent.ConcurrentHashMap
 */
package com.bykv.vk.openvk.component.video.a.a.a;

import android.os.Build;
import android.text.TextUtils;
import com.bykv.vk.openvk.component.video.a.a.b.c;
import com.bykv.vk.openvk.component.video.a.e.b;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

public class a
implements com.bykv.vk.openvk.component.video.api.a.b {
    private String a = "video_reward_full";
    private String b = "video_brand";
    private String c = "video_splash";
    private String d = "video_default";
    private String e = null;
    private String f = null;
    private String g = null;
    private String h = null;
    private String i = null;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static void a(File[] arrfile, int n2, Set<String> set) {
        List list;
        if (n2 < 0) {
            return;
        }
        if (arrfile == null) return;
        try {
            if (arrfile.length <= n2) return;
            list = Arrays.asList((Object[])arrfile);
            Collections.sort((List)list, (Comparator)new Comparator<File>(){

                public int a(File file, File file2) {
                    long l2 = file2.lastModified() - file.lastModified();
                    if (l2 == 0L) {
                        return 0;
                    }
                    if (l2 < 0L) {
                        return -1;
                    }
                    return 1;
                }

                public /* synthetic */ int compare(Object object, Object object2) {
                    return this.a((File)object, (File)object2);
                }
            });
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
            return;
        }
        while (n2 < list.size()) {
            File file = (File)list.get(n2);
            if (set != null && !set.contains((Object)file.getAbsolutePath())) {
                ((File)list.get(n2)).delete();
            }
            ++n2;
        }
    }

    private List<com.bykv.vk.openvk.component.video.api.a.a> f() {
        ArrayList arrayList = new ArrayList();
        arrayList.add((Object)new com.bykv.vk.openvk.component.video.api.a.a(new File(this.a()).listFiles(), com.bykv.vk.openvk.component.video.a.a.c()));
        arrayList.add((Object)new com.bykv.vk.openvk.component.video.api.a.a(new File(this.b()).listFiles(), com.bykv.vk.openvk.component.video.a.a.b()));
        arrayList.add((Object)new com.bykv.vk.openvk.component.video.api.a.a(new File(this.e()).listFiles(), com.bykv.vk.openvk.component.video.a.a.d()));
        arrayList.add((Object)new com.bykv.vk.openvk.component.video.api.a.a(new File(this.c()).listFiles(), com.bykv.vk.openvk.component.video.a.a.e()));
        return arrayList;
    }

    private Set<String> g() {
        HashSet hashSet = new HashSet();
        for (com.bykv.vk.openvk.component.video.a.a.a a2 : com.bykv.vk.openvk.component.video.a.a.a.a.values()) {
            if (a2 == null || a2.a() == null) continue;
            com.bykv.vk.openvk.component.video.api.c.c c2 = a2.a();
            hashSet.add((Object)b.b(c2.b(), c2.n()).getAbsolutePath());
            hashSet.add((Object)b.c(c2.b(), c2.n()).getAbsolutePath());
        }
        for (com.bykv.vk.openvk.component.video.a.a.b.b b2 : c.a.values()) {
            if (b2 == null || b2.a() == null) continue;
            com.bykv.vk.openvk.component.video.api.c.c c3 = b2.a();
            hashSet.add((Object)b.b(c3.b(), c3.n()).getAbsolutePath());
            hashSet.add((Object)b.c(c3.b(), c3.n()).getAbsolutePath());
        }
        return hashSet;
    }

    @Override
    public String a() {
        if (this.f == null) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(this.e);
            stringBuilder.append(File.separator);
            stringBuilder.append(this.a);
            this.f = stringBuilder.toString();
            File file = new File(this.f);
            if (!file.exists()) {
                file.mkdirs();
            }
        }
        return this.f;
    }

    @Override
    public void a(String string2) {
        this.e = string2;
    }

    @Override
    public boolean a(com.bykv.vk.openvk.component.video.api.c.c c2) {
        if (!TextUtils.isEmpty((CharSequence)c2.b()) && !TextUtils.isEmpty((CharSequence)c2.n())) {
            return new File(c2.b(), c2.n()).exists();
        }
        return false;
    }

    @Override
    public long b(com.bykv.vk.openvk.component.video.api.c.c c2) {
        if (!TextUtils.isEmpty((CharSequence)c2.b()) && !TextUtils.isEmpty((CharSequence)c2.n())) {
            return b.a(c2.b(), c2.n());
        }
        return 0L;
    }

    @Override
    public String b() {
        if (this.h == null) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(this.e);
            stringBuilder.append(File.separator);
            stringBuilder.append(this.c);
            this.h = stringBuilder.toString();
            File file = new File(this.h);
            if (!file.exists()) {
                file.mkdirs();
            }
        }
        return this.h;
    }

    @Override
    public String c() {
        if (this.i == null) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(this.e);
            stringBuilder.append(File.separator);
            stringBuilder.append(this.d);
            this.i = stringBuilder.toString();
            File file = new File(this.i);
            if (!file.exists()) {
                file.mkdirs();
            }
        }
        return this.i;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void d() {
        a a2 = this;
        synchronized (a2) {
            com.bykv.vk.openvk.component.video.api.f.c.b("Exec clear video cache ");
            com.bykv.vk.openvk.component.video.api.f.c.b(this.e);
            List<com.bykv.vk.openvk.component.video.api.a.a> list = this.f();
            if (Build.VERSION.SDK_INT < 23) return;
            Set<String> set = null;
            Iterator iterator = list.iterator();
            while (iterator.hasNext()) {
                int n2;
                com.bykv.vk.openvk.component.video.api.a.a a3 = (com.bykv.vk.openvk.component.video.api.a.a)iterator.next();
                File[] arrfile = a3.a();
                if (arrfile == null || arrfile.length < a3.b()) continue;
                if (set == null) {
                    set = this.g();
                }
                if ((n2 = -2 + a3.b()) < 0) {
                    n2 = 0;
                }
                a.a(a3.a(), n2, set);
            }
            return;
        }
    }

    public String e() {
        if (this.g == null) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(this.e);
            stringBuilder.append(File.separator);
            stringBuilder.append(this.b);
            this.g = stringBuilder.toString();
            File file = new File(this.g);
            if (!file.exists()) {
                file.mkdirs();
            }
        }
        return this.g;
    }

}

