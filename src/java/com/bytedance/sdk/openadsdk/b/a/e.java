/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.ContentValues
 *  android.database.Cursor
 *  android.net.Uri
 *  com.bytedance.sdk.component.e.a.b.b.b
 *  java.lang.Object
 *  java.lang.String
 */
package com.bytedance.sdk.openadsdk.b.a;

import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import com.bytedance.sdk.component.e.a.b.b.b;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.openadsdk.multipro.a;

public class e
implements a {
    private final b a;

    public e(b b2) {
        this.a = b2;
    }

    @Override
    public int a(Uri uri, ContentValues contentValues, String string, String[] arrstring) {
        b b2 = this.a;
        if (b2 != null) {
            return b2.a(uri, contentValues, string, arrstring);
        }
        return 0;
    }

    @Override
    public int a(Uri uri, String string, String[] arrstring) {
        b b2 = this.a;
        if (b2 != null) {
            return b2.a(uri, string, arrstring);
        }
        return 0;
    }

    @Override
    public Cursor a(Uri uri, String[] arrstring, String string, String[] arrstring2, String string2) {
        b b2 = this.a;
        if (b2 != null) {
            return b2.a(uri, arrstring, string, arrstring2, string2);
        }
        return null;
    }

    @Override
    public Uri a(Uri uri, ContentValues contentValues) {
        b b2 = this.a;
        if (b2 != null) {
            return b2.a(uri, contentValues);
        }
        return null;
    }

    @Override
    public String a() {
        b b2 = this.a;
        if (b2 != null) {
            return b2.c();
        }
        return null;
    }

    @Override
    public String a(Uri uri) {
        l.b("wrapper getType1");
        b b2 = this.a;
        if (b2 != null) {
            return b2.a(uri);
        }
        return null;
    }

    @Override
    public void b() {
        b b2 = this.a;
        if (b2 != null) {
            b2.d();
        }
    }
}

