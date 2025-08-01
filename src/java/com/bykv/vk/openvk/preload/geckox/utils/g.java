/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.io.Closeable
 *  java.io.InputStream
 *  java.lang.Exception
 *  java.lang.IndexOutOfBoundsException
 *  java.lang.Object
 *  java.lang.RuntimeException
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.security.MessageDigest
 *  java.util.Objects
 */
package com.bykv.vk.openvk.preload.geckox.utils;

import com.bykv.vk.openvk.preload.geckox.utils.CloseableUtils;
import java.io.Closeable;
import java.io.InputStream;
import java.security.MessageDigest;
import java.util.Objects;

public final class g {
    static final char[] a = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    private static String a(byte[] arrby, int n2) {
        IndexOutOfBoundsException indexOutOfBoundsException;
        Objects.requireNonNull((Object)arrby, (String)"bytes is null");
        if (n2 + 0 <= arrby.length) {
            int n3 = n2 * 2;
            char[] arrc = new char[n3];
            int n4 = 0;
            for (int i2 = 0; i2 < n2; ++i2) {
                int n5 = 255 & arrby[i2 + 0];
                int n6 = n4 + 1;
                char[] arrc2 = a;
                arrc[n4] = arrc2[n5 >> 4];
                n4 = n6 + 1;
                arrc[n6] = arrc2[n5 & 15];
            }
            return new String(arrc, 0, n3);
        }
        indexOutOfBoundsException = new IndexOutOfBoundsException();
        throw indexOutOfBoundsException;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    public static void a(InputStream inputStream, String string) throws Exception {
        String string2;
        int n2;
        Throwable throwable2222;
        if (string == null) {
            RuntimeException runtimeException = new RuntimeException("md5 check failed: md5 == null");
            throw runtimeException;
        }
        MessageDigest messageDigest = MessageDigest.getInstance((String)"MD5");
        byte[] arrby = new byte[4096];
        while ((n2 = inputStream.read(arrby, 0, 4096)) != -1) {
            messageDigest.update(arrby, 0, n2);
        }
        CloseableUtils.close((Closeable)inputStream);
        try {
            byte[] arrby2 = messageDigest.digest();
            string2 = g.a(arrby2, arrby2.length);
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder("md5 check failed:");
            stringBuilder.append(exception.getMessage());
            throw new RuntimeException(stringBuilder.toString(), (Throwable)exception);
        }
        if (string.equals((Object)string2)) {
            return;
        }
        StringBuilder stringBuilder = new StringBuilder("md5 check failed file: local md5:");
        stringBuilder.append(string2);
        stringBuilder.append(" expect md5:");
        stringBuilder.append(string);
        throw new RuntimeException(stringBuilder.toString());
        catch (Exception exception) {
            StringBuilder stringBuilder2 = new StringBuilder("md5 check failed:");
            stringBuilder2.append(exception.getMessage());
            throw new RuntimeException(stringBuilder2.toString(), (Throwable)exception);
        }
        {
            catch (Throwable throwable2222) {
            }
            catch (Exception exception) {}
            {
                StringBuilder stringBuilder3 = new StringBuilder("md5 check failed:");
                stringBuilder3.append(exception.getMessage());
                throw new RuntimeException(stringBuilder3.toString(), (Throwable)exception);
            }
        }
        CloseableUtils.close((Closeable)inputStream);
        throw throwable2222;
    }
}

