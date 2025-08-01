/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.ContentValues
 *  android.content.Context
 *  android.database.Cursor
 *  android.database.MatrixCursor
 *  android.net.Uri
 *  java.lang.Boolean
 *  java.lang.Float
 *  java.lang.Integer
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Map
 *  java.util.Set
 */
package com.bytedance.sdk.openadsdk.multipro.d;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import com.bytedance.sdk.openadsdk.core.o;
import com.bytedance.sdk.openadsdk.multipro.a;
import com.bytedance.sdk.openadsdk.multipro.d.b;
import java.util.Map;
import java.util.Set;

public class c
implements a {
    private Context a;

    private Context c() {
        Context context = this.a;
        if (context == null) {
            context = o.a();
        }
        return context;
    }

    @Override
    public int a(Uri uri, ContentValues contentValues, String string, String[] arrstring) {
        if (contentValues == null) {
            return 0;
        }
        this.a(uri, contentValues);
        return 0;
    }

    @Override
    public int a(Uri uri, String string, String[] arrstring) {
        String[] arrstring2 = uri.getPath().split("/");
        if (arrstring2[2].equals((Object)"clean")) {
            b.b(this.c(), uri.getQueryParameter("sp_file_name"));
            return 0;
        }
        String string2 = arrstring2[3];
        if (b.a(this.c(), uri.getQueryParameter("sp_file_name"), string2)) {
            b.b(this.c(), uri.getQueryParameter("sp_file_name"), string2);
        }
        return 0;
    }

    @Override
    public Cursor a(Uri uri, String[] arrstring, String string, String[] arrstring2, String string2) {
        Map<String, ?> map;
        if (uri.getPath().split("/")[2].equals((Object)"get_all") && (map = b.c(this.c(), uri.getQueryParameter("sp_file_name"))) != null) {
            MatrixCursor matrixCursor = new MatrixCursor(new String[]{"cursor_name", "cursor_type", "cursor_value"});
            for (String string3 : map.keySet()) {
                Object[] arrobject = new Object[3];
                arrobject[0] = string3;
                arrobject[2] = map.get((Object)string3);
                if (arrobject[2] instanceof Boolean) {
                    arrobject[1] = "boolean";
                } else if (arrobject[2] instanceof String) {
                    arrobject[1] = "string";
                } else if (arrobject[2] instanceof Integer) {
                    arrobject[1] = "int";
                } else if (arrobject[2] instanceof Long) {
                    arrobject[1] = "long";
                } else if (arrobject[2] instanceof Float) {
                    arrobject[1] = "float";
                }
                matrixCursor.addRow(arrobject);
            }
            return matrixCursor;
        }
        return null;
    }

    @Override
    public Uri a(Uri uri, ContentValues contentValues) {
        if (contentValues == null) {
            return null;
        }
        String[] arrstring = uri.getPath().split("/");
        arrstring[2];
        String string = arrstring[3];
        Object object = contentValues.get("value");
        if (object != null) {
            b.a(this.c(), uri.getQueryParameter("sp_file_name"), string, object);
        }
        return null;
    }

    @Override
    public String a() {
        return "t_sp";
    }

    @Override
    public String a(Uri uri) {
        String[] arrstring = uri.getPath().split("/");
        String string = arrstring[2];
        String string2 = arrstring[3];
        if (string.equals((Object)"contain")) {
            return String.valueOf((boolean)b.a(o.a(), uri.getQueryParameter("sp_file_name"), string2));
        }
        return b.a(this.c(), uri.getQueryParameter("sp_file_name"), string2, string);
    }

    @Override
    public void b() {
    }
}

