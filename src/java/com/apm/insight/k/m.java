/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.io.OutputStream
 *  java.util.zip.GZIPOutputStream
 */
package com.apm.insight.k;

import java.io.OutputStream;
import java.util.zip.GZIPOutputStream;

public class m
extends GZIPOutputStream {
    public m(OutputStream outputStream) {
        super(outputStream);
    }

    public void a() {
        super.close();
    }

    public void b() {
        super.finish();
    }

    public void close() {
    }

    public void finish() {
    }
}

