/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.ContentValues
 *  android.content.Context
 *  android.database.Cursor
 *  android.net.Uri
 *  android.text.TextUtils
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 */
package com.bytedance.sdk.openadsdk.multipro.a;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.openadsdk.core.e;
import com.bytedance.sdk.openadsdk.core.f;
import com.bytedance.sdk.openadsdk.core.o;
import com.bytedance.sdk.openadsdk.multipro.a;

public class b
implements a {
    private static final Object b = new Object();
    private Context a;

    private boolean b(Uri uri) {
        boolean bl = uri == null || TextUtils.isEmpty((CharSequence)uri.getPath());
        if (bl) {
            l.b("DBMultiProviderImpl", "==check uri is null==");
        }
        return bl;
    }

    private Context c() {
        Context context = this.a;
        if (context == null) {
            context = o.a();
        }
        return context;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public int a(Uri uri, ContentValues contentValues, String string, String[] arrstring) {
        Object object;
        Object object2 = object = b;
        synchronized (object2) {
            if (this.b(uri)) {
                return 0;
            }
            String[] arrstring2 = uri.getPath().split("/");
            if (arrstring2 == null) return 0;
            if (arrstring2.length >= 4) {
                String string2 = arrstring2[2];
                String string3 = arrstring2[3];
                if (!"ttopensdk.db".equals((Object)string2)) return 0;
                return e.a(this.c()).a().a(string3, contentValues, string, arrstring);
            }
            return 0;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public int a(Uri uri, String string, String[] arrstring) {
        Object object;
        Object object2 = object = b;
        synchronized (object2) {
            if (this.b(uri)) {
                return 0;
            }
            String[] arrstring2 = uri.getPath().split("/");
            if (arrstring2 == null) return 0;
            if (arrstring2.length >= 4) {
                String string2 = arrstring2[2];
                String string3 = arrstring2[3];
                if (!"ttopensdk.db".equals((Object)string2)) return 0;
                return e.a(this.c()).a().a(string3, string, arrstring);
            }
            return 0;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public Cursor a(Uri uri, String[] arrstring, String string, String[] arrstring2, String string2) {
        Object object;
        Object object2 = object = b;
        synchronized (object2) {
            if (this.b(uri)) {
                return null;
            }
            String[] arrstring3 = uri.getPath().split("/");
            if (arrstring3 == null) return null;
            if (arrstring3.length >= 4) {
                String string3 = arrstring3[2];
                String string4 = arrstring3[3];
                if (!"ttopensdk.db".equals((Object)string3)) return null;
                return e.a(this.c()).a().a(string4, arrstring, string, arrstring2, null, null, string2);
            }
            return null;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public Uri a(Uri uri, ContentValues contentValues) {
        Object object;
        Object object2 = object = b;
        synchronized (object2) {
            if (this.b(uri)) {
                return null;
            }
            String[] arrstring = uri.getPath().split("/");
            if (arrstring != null && arrstring.length >= 4) {
                String string = arrstring[2];
                String string2 = arrstring[3];
                if ("ttopensdk.db".equals((Object)string)) {
                    e.a(this.c()).a().a(string2, null, contentValues);
                }
                return null;
            }
            return null;
        }
    }

    @Override
    public String a() {
        return "t_db";
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public String a(Uri uri) {
        Object object;
        Object object2 = object = b;
        synchronized (object2) {
            if (this.b(uri)) {
                return null;
            }
            String[] arrstring = uri.getPath().split("/");
            if (arrstring != null && arrstring.length >= 5) {
                String string = arrstring[2];
                arrstring[3];
                String string2 = arrstring[4];
                if ("ttopensdk.db".equals((Object)string)) {
                    if ("execSQL".equals((Object)string2)) {
                        String string3 = uri.getQueryParameter("sql");
                        if (!TextUtils.isEmpty((CharSequence)string3)) {
                            e.a(this.c()).a().a(Uri.decode((String)string3));
                        }
                    } else if ("transactionBegin".equals((Object)string2)) {
                        e.a(this.c()).a().b();
                    } else if ("transactionSetSuccess".equals((Object)string2)) {
                        e.a(this.c()).a().c();
                    } else if ("transactionEnd".equals((Object)string2)) {
                        e.a(this.c()).a().d();
                    }
                }
                return null;
            }
            return null;
        }
    }

    @Override
    public void b() {
    }
}

