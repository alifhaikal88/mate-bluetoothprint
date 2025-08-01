/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.io.File
 *  java.io.IOException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.nio.charset.Charset
 */
package com.bytedance.sdk.component.d.c.a.a;

import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;

final class d {
    static final Charset a = Charset.forName((String)"US-ASCII");
    static final Charset b = Charset.forName((String)"UTF-8");

    static void a(File file) throws IOException {
        IOException iOException;
        File[] arrfile = file.listFiles();
        if (arrfile != null) {
            for (File file2 : arrfile) {
                if (file2.isDirectory()) {
                    d.a(file2);
                }
                if (file2.delete()) {
                    continue;
                }
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("failed to delete file: ");
                stringBuilder.append((Object)file2);
                throw new IOException(stringBuilder.toString());
            }
            return;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("not a readable directory: ");
        stringBuilder.append((Object)file);
        iOException = new IOException(stringBuilder.toString());
        throw iOException;
    }
}

