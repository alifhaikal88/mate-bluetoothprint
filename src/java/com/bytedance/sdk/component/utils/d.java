/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.graphics.Bitmap
 *  android.graphics.Bitmap$CompressFormat
 *  android.graphics.BitmapFactory
 *  android.graphics.Matrix
 *  android.text.TextUtils
 *  android.util.Base64
 *  java.io.ByteArrayOutputStream
 *  java.io.OutputStream
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 */
package com.bytedance.sdk.component.utils;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.text.TextUtils;
import android.util.Base64;
import com.bytedance.sdk.component.utils.l;
import java.io.ByteArrayOutputStream;
import java.io.OutputStream;

public class d {
    public static Bitmap a(Bitmap bitmap, int n2, int n3) {
        if (bitmap == null) {
            return null;
        }
        if (n2 > 0) {
            block6 : {
                int n4;
                int n5;
                block7 : {
                    if (n3 <= 0) {
                        return bitmap;
                    }
                    try {
                        n4 = bitmap.getWidth();
                        n5 = bitmap.getHeight();
                        if (n2 >= n4) break block6;
                        if (n3 < n5) break block7;
                        return bitmap;
                    }
                    catch (Throwable throwable) {
                        l.b(throwable.getMessage());
                        return null;
                    }
                }
                float f2 = (float)n2 / (float)n4;
                float f3 = (float)n3 / (float)n5;
                Matrix matrix = new Matrix();
                matrix.postScale(f2, f3);
                bitmap = Bitmap.createBitmap((Bitmap)bitmap, (int)0, (int)0, (int)n4, (int)n5, (Matrix)matrix, (boolean)true);
            }
            return bitmap;
        }
        return bitmap;
    }

    public static Bitmap a(String string) {
        Bitmap bitmap;
        boolean bl = TextUtils.isEmpty((CharSequence)string);
        bitmap = null;
        if (bl) {
            return null;
        }
        try {
            byte[] arrby = Base64.decode((String)string, (int)0);
            bitmap = BitmapFactory.decodeByteArray((byte[])arrby, (int)0, (int)arrby.length);
        }
        catch (Throwable throwable) {}
        return bitmap;
    }

    public static byte[] a(Bitmap bitmap) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(bitmap.getByteCount());
        bitmap.compress(Bitmap.CompressFormat.PNG, 100, (OutputStream)byteArrayOutputStream);
        return byteArrayOutputStream.toByteArray();
    }
}

