/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.ContentValues
 *  android.content.Context
 *  android.database.Cursor
 *  android.net.Uri
 *  android.text.TextUtils
 *  com.bytedance.sdk.component.e.a.b.b.b
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 *  java.lang.ref.WeakReference
 *  java.util.ArrayList
 *  java.util.Collections
 *  java.util.Iterator
 *  java.util.List
 */
package com.bytedance.sdk.openadsdk.multipro;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.openadsdk.multipro.a.b;
import com.bytedance.sdk.openadsdk.multipro.c.a;
import com.bytedance.sdk.openadsdk.multipro.d.c;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

public class e
implements com.bytedance.sdk.openadsdk.multipro.a {
    private static volatile e a;
    private static WeakReference<Context> b;
    private static final List<com.bytedance.sdk.openadsdk.multipro.a> c;

    static {
        List list;
        c = list = Collections.synchronizedList((List)new ArrayList());
        list.add((Object)new c());
        list.add((Object)new b());
        list.add((Object)new a());
        list.add((Object)new com.bytedance.sdk.openadsdk.b.a.e(new com.bytedance.sdk.component.e.a.b.b.b()));
        Iterator iterator = list.iterator();
        while (iterator.hasNext()) {
            ((com.bytedance.sdk.openadsdk.multipro.a)iterator.next()).b();
        }
    }

    private e() {
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static e a(Context context) {
        if (context != null) {
            b = new WeakReference((Object)context.getApplicationContext());
        }
        if (a != null) return a;
        Class<e> class_ = e.class;
        synchronized (e.class) {
            if (a != null) return a;
            a = new e();
            // ** MonitorExit[var2_1] (shouldn't be in output)
            return a;
        }
    }

    private com.bytedance.sdk.openadsdk.multipro.a b(Uri uri) {
        if (uri == null) {
            return null;
        }
        if (!this.c(uri)) {
            l.b("TTProviderManager", "uri is error1");
            return null;
        }
        String[] arrstring = uri.getPath().split("/");
        if (arrstring.length < 2) {
            l.b("TTProviderManager", "uri is error2");
            return null;
        }
        String string = arrstring[1];
        if (TextUtils.isEmpty((CharSequence)string)) {
            l.b("TTProviderManager", "uri is error3");
            return null;
        }
        for (com.bytedance.sdk.openadsdk.multipro.a a2 : c) {
            if (!string.equals((Object)a2.a())) continue;
            return a2;
        }
        l.b("TTProviderManager", "uri is error4");
        return null;
    }

    private boolean c(Uri uri) {
        return true;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public int a(Uri uri, ContentValues contentValues, String string, String[] arrstring) {
        com.bytedance.sdk.openadsdk.multipro.a a2 = this.b(uri);
        if (a2 == null) return 0;
        try {
            return a2.a(uri, contentValues, string, arrstring);
        }
        catch (Throwable throwable) {
            l.a("TTProviderManager", "==provider update error==", throwable);
        }
        return 0;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public int a(Uri uri, String string, String[] arrstring) {
        com.bytedance.sdk.openadsdk.multipro.a a2 = this.b(uri);
        if (a2 == null) return 0;
        try {
            return a2.a(uri, string, arrstring);
        }
        catch (Throwable throwable) {
            l.a("TTProviderManager", "==provider delete error==", throwable);
        }
        return 0;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public Cursor a(Uri uri, String[] arrstring, String string, String[] arrstring2, String string2) {
        com.bytedance.sdk.openadsdk.multipro.a a2 = this.b(uri);
        if (a2 == null) return null;
        try {
            return a2.a(uri, arrstring, string, arrstring2, string2);
        }
        catch (Throwable throwable) {
            l.a("TTProviderManager", "==provider query error==", throwable);
        }
        return null;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public Uri a(Uri uri, ContentValues contentValues) {
        com.bytedance.sdk.openadsdk.multipro.a a2 = this.b(uri);
        if (a2 == null) return null;
        try {
            return a2.a(uri, contentValues);
        }
        catch (Throwable throwable) {
            l.a("TTProviderManager", "==provider insert error==", throwable);
        }
        return null;
    }

    @Override
    public String a() {
        return "";
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public String a(Uri uri) {
        com.bytedance.sdk.openadsdk.multipro.a a2 = this.b(uri);
        if (a2 == null) return null;
        try {
            return a2.a(uri);
        }
        catch (Throwable throwable) {
            l.a("TTProviderManager", "==provider getType error==", throwable);
        }
        return null;
    }

    @Override
    public void b() {
    }
}

