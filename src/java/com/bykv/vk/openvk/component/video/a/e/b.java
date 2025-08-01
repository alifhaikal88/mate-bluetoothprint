/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.io.File
 *  java.io.IOException
 *  java.io.RandomAccessFile
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 */
package com.bykv.vk.openvk.component.video.a.e;

import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;

public class b {
    public static long a(String string, String string2) {
        File file = b.c(string, string2);
        if (file.exists()) {
            return file.length();
        }
        File file2 = b.b(string, string2);
        if (file2.exists()) {
            return file2.length();
        }
        return 0L;
    }

    public static void a(RandomAccessFile randomAccessFile, byte[] arrby, int n2, int n3, String string) throws IOException {
        long l2 = n2;
        try {
            randomAccessFile.seek(l2);
            randomAccessFile.write(arrby, 0, n3);
            return;
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
            return;
        }
    }

    public static File b(String string, String string2) {
        File file = new File(string);
        if (file.isFile()) {
            file.delete();
        }
        if (!file.exists()) {
            file.mkdirs();
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(".temp");
        return new File(file, stringBuilder.toString());
    }

    public static File c(String string, String string2) {
        File file = new File(string);
        if (file.isFile()) {
            file.delete();
        }
        if (!file.exists()) {
            file.mkdirs();
        }
        return new File(file, string2);
    }
}

