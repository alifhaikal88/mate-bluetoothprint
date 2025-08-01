/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.graphics.Bitmap
 *  android.graphics.Bitmap$CompressFormat
 *  android.graphics.Bitmap$Config
 *  android.graphics.BitmapFactory
 *  android.graphics.BitmapFactory$Options
 *  com.mbridge.msdk.MBridgeConstans
 *  com.mbridge.msdk.foundation.tools.y
 *  java.io.ByteArrayInputStream
 *  java.io.ByteArrayOutputStream
 *  java.io.InputStream
 *  java.io.OutputStream
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.OutOfMemoryError
 *  java.lang.String
 *  java.lang.System
 *  java.lang.Throwable
 */
package com.mbridge.msdk.foundation.same.c;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.same.c.b;
import com.mbridge.msdk.foundation.tools.y;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.OutputStream;

public final class a {
    public static Bitmap a(String string2) {
        boolean bl = y.a((String)string2);
        Bitmap bitmap = null;
        if (bl) {
            BitmapFactory.Options options = new BitmapFactory.Options();
            try {
                options.inJustDecodeBounds = true;
                BitmapFactory.decodeFile((String)string2, (BitmapFactory.Options)options);
                options.inJustDecodeBounds = false;
                options.inPurgeable = true;
                options.inInputShareable = true;
                options.inDither = true;
                Bitmap bitmap2 = BitmapFactory.decodeFile((String)string2, (BitmapFactory.Options)options);
                return bitmap2;
            }
            catch (Exception exception) {
                exception.printStackTrace();
                return null;
            }
            catch (OutOfMemoryError outOfMemoryError) {
                outOfMemoryError.printStackTrace();
                System.gc();
                b.b();
                try {
                    options.inPreferredConfig = Bitmap.Config.ARGB_4444;
                    bitmap = BitmapFactory.decodeFile((String)string2, (BitmapFactory.Options)options);
                    options.inPreferredConfig = Bitmap.Config.ARGB_8888;
                    return bitmap;
                }
                catch (OutOfMemoryError outOfMemoryError2) {
                    outOfMemoryError2.printStackTrace();
                }
            }
        }
        return bitmap;
    }

    /*
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    public static InputStream a(Bitmap bitmap) {
        ByteArrayOutputStream byteArrayOutputStream;
        void var2_9;
        block15 : {
            ByteArrayOutputStream byteArrayOutputStream2;
            block14 : {
                byteArrayOutputStream2 = new ByteArrayOutputStream();
                bitmap.compress(Bitmap.CompressFormat.JPEG, 100, (OutputStream)byteArrayOutputStream2);
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(byteArrayOutputStream2.toByteArray());
                try {
                    byteArrayOutputStream2.close();
                    return byteArrayInputStream;
                }
                catch (Exception exception) {
                    if (!MBridgeConstans.DEBUG) return byteArrayInputStream;
                    exception.printStackTrace();
                }
                return byteArrayInputStream;
                catch (Exception exception) {
                    break block14;
                }
                catch (Throwable throwable) {
                    byteArrayOutputStream = null;
                    break block15;
                }
                catch (Exception exception) {
                    byteArrayOutputStream2 = null;
                }
            }
            if (MBridgeConstans.DEBUG) {
                void var5_6;
                var5_6.printStackTrace();
            }
            if (byteArrayOutputStream2 == null) return null;
            try {
                byteArrayOutputStream2.close();
                return null;
            }
            catch (Exception exception) {
                if (!MBridgeConstans.DEBUG) return null;
                exception.printStackTrace();
            }
            return null;
            catch (Throwable throwable) {
                byteArrayOutputStream = byteArrayOutputStream2;
            }
        }
        if (byteArrayOutputStream == null) throw var2_9;
        try {
            byteArrayOutputStream.close();
            throw var2_9;
        }
        catch (Exception exception) {
            if (!MBridgeConstans.DEBUG) throw var2_9;
            exception.printStackTrace();
        }
        throw var2_9;
    }
}

