/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.ContentValues
 *  android.database.Cursor
 *  android.net.Uri
 *  java.lang.Class
 *  java.lang.String
 *  java.lang.Throwable
 *  java.util.List
 *  java.util.Map
 */
package com.bytedance.sdk.openadsdk.multipro.aidl.a;

import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import com.bytedance.sdk.component.e.a.g;
import com.bytedance.sdk.openadsdk.core.o;
import com.bytedance.sdk.openadsdk.core.settings.k;
import com.bytedance.sdk.openadsdk.multipro.a.a;
import com.bytedance.sdk.openadsdk.multipro.e;
import java.util.List;
import java.util.Map;

public class f
extends g.a {
    private static volatile f a;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static f b() {
        if (a != null) return a;
        Class<f> class_ = f.class;
        synchronized (f.class) {
            if (a != null) return a;
            a = new f();
            // ** MonitorExit[var1] (shouldn't be in output)
            return a;
        }
    }

    @Override
    public int a(Uri uri, ContentValues contentValues, String string, String[] arrstring) {
        if (!k.a()) {
            return 0;
        }
        return e.a(o.a()).a(uri, contentValues, string, arrstring);
    }

    @Override
    public int a(Uri uri, String string, String[] arrstring) {
        if (!k.a()) {
            return 0;
        }
        return e.a(o.a()).a(uri, string, arrstring);
    }

    @Override
    public String a(Uri uri) {
        if (!k.a()) {
            return null;
        }
        return e.a(o.a()).a(uri);
    }

    @Override
    public String a(Uri uri, ContentValues contentValues) {
        if (!k.a()) {
            return null;
        }
        Uri uri2 = e.a(o.a()).a(uri, contentValues);
        if (uri2 != null) {
            return uri2.toString();
        }
        return null;
    }

    @Override
    public Map a(Uri uri, String[] arrstring, String string, String[] arrstring2, String string2) {
        if (!k.a()) {
            return null;
        }
        try {
            Map<String, List<String>> map = a.a(e.a(o.a()).a(uri, arrstring, string, arrstring2, string2));
            return map;
        }
        catch (Throwable throwable) {
            return null;
        }
    }
}

