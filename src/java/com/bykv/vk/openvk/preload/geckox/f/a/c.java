/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.bykv.vk.openvk.preload.geckox.h.b
 *  java.io.File
 *  java.io.FileInputStream
 *  java.io.IOException
 *  java.io.InputStream
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 */
package com.bykv.vk.openvk.preload.geckox.f.a;

import com.bykv.vk.openvk.preload.geckox.f.a.a;
import com.bykv.vk.openvk.preload.geckox.h.b;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;

public final class c
extends a {
    public c(File file) {
        super(file);
    }

    @Override
    protected final InputStream a(File file, String string2) throws IOException {
        StringBuilder stringBuilder = new StringBuilder("res");
        stringBuilder.append(File.separator);
        stringBuilder.append(string2);
        File file2 = new File(file, stringBuilder.toString());
        if (file2.getCanonicalPath().startsWith(file.getCanonicalPath())) {
            Object[] arrobject = new Object[]{"NormalFileLoader, file:", file2.getAbsolutePath()};
            b.a((String)"gecko-debug-tag", (Object[])arrobject);
            return new FileInputStream(file2.getCanonicalFile());
        }
        throw new IOException("file not found");
    }

    @Override
    protected final boolean b(File file, String string2) throws IOException {
        StringBuilder stringBuilder = new StringBuilder("res");
        stringBuilder.append(File.separator);
        stringBuilder.append(string2);
        return new File(file, stringBuilder.toString()).exists();
    }
}

