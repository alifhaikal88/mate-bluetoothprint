/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.io.File
 *  java.io.IOException
 *  java.io.InputStream
 *  java.lang.Object
 *  java.lang.String
 */
package com.bykv.vk.openvk.preload.geckox.f.a;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;

public abstract class a {
    private File a;

    public a(File file) {
        this.a = file;
    }

    protected abstract InputStream a(File var1, String var2) throws IOException;

    public final InputStream a(String string2) throws IOException {
        return this.a(this.a, string2);
    }

    protected abstract boolean b(File var1, String var2) throws IOException;

    public final boolean b(String string2) throws IOException {
        return this.b(this.a, string2);
    }
}

