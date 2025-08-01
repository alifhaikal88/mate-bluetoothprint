/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.bykv.vk.openvk.preload.geckox.buffer.a
 *  com.bykv.vk.openvk.preload.geckox.h.b
 *  java.io.File
 *  java.io.IOException
 *  java.lang.Class
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.RuntimeException
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 */
package com.bykv.vk.openvk.preload.geckox.buffer.a;

import com.bykv.vk.openvk.preload.geckox.buffer.a.b;
import com.bykv.vk.openvk.preload.geckox.buffer.a.c;
import java.io.File;
import java.io.IOException;

public final class a {
    public static com.bykv.vk.openvk.preload.geckox.buffer.a a(File file, long l2) throws IOException {
        com.bykv.vk.openvk.preload.geckox.buffer.a a2 = a.b(file, l2);
        Object[] arrobject = new Object[1];
        StringBuilder stringBuilder = new StringBuilder("buffer type:");
        stringBuilder.append((Object)a2.getClass());
        arrobject[0] = stringBuilder.toString();
        com.bykv.vk.openvk.preload.geckox.h.b.a((String)"gecko-debug-tag", (Object[])arrobject);
        return a2;
    }

    private static com.bykv.vk.openvk.preload.geckox.buffer.a b(File file, long l2) throws IOException {
        if (l2 <= 0L) {
            try {
                b b2 = new b(file);
                return b2;
            }
            catch (Exception exception) {
                StringBuilder stringBuilder = new StringBuilder("create FileBuffer failed! file:");
                stringBuilder.append(file.getAbsolutePath());
                stringBuilder.append(" caused by:");
                stringBuilder.append(exception.getMessage());
                throw new IOException(stringBuilder.toString(), (Throwable)exception);
            }
        }
        try {
            c c2 = new c(l2, file);
            return c2;
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder("create random access file failed! file:");
            stringBuilder.append(file.getAbsolutePath());
            stringBuilder.append(" caused by:");
            stringBuilder.append(exception.getMessage());
            throw new RuntimeException(stringBuilder.toString(), (Throwable)exception);
        }
    }
}

