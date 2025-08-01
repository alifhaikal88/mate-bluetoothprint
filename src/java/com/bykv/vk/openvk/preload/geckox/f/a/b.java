/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.bykv.vk.openvk.preload.geckox.h.b
 *  java.io.File
 *  java.io.IOException
 *  java.io.InputStream
 *  java.lang.Object
 *  java.lang.String
 */
package com.bykv.vk.openvk.preload.geckox.f.a;

import com.bykv.vk.openvk.preload.geckox.f.a.a;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;

public final class b
extends a {
    public b(File file) {
        super(file);
    }

    @Override
    protected final InputStream a(File file, String string2) throws IOException {
        com.bykv.vk.openvk.preload.geckox.h.b.a((String)"gecko-debug-tag", (Object[])new Object[]{"MyArchiveFileLoader, file:", new File(string2).getCanonicalPath()});
        return null;
    }

    @Override
    protected final boolean b(File file, String string2) throws IOException {
        new File(string2).getCanonicalPath();
        return false;
    }
}

