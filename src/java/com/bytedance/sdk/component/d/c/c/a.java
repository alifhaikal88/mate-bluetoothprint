/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.graphics.BitmapFactory
 *  android.graphics.BitmapFactory$Options
 *  java.lang.Object
 */
package com.bytedance.sdk.component.d.c.c;

import android.graphics.BitmapFactory;

public class a {
    public static boolean a(byte[] arrby) {
        if (arrby == null) {
            return false;
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeByteArray((byte[])arrby, (int)0, (int)arrby.length, (BitmapFactory.Options)options);
        int n2 = options.outWidth;
        boolean bl = false;
        if (n2 > 0) {
            bl = true;
        }
        return bl;
    }

    public static boolean b(byte[] arrby) {
        return arrby != null && arrby.length >= 3 && arrby[0] == 71 && arrby[1] == 73 && arrby[2] == 70;
    }
}

