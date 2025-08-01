/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.io.Closeable
 *  java.io.InputStream
 *  java.lang.Object
 *  java.lang.String
 */
package com.bytedance.sdk.component.b.a;

import java.io.Closeable;
import java.io.InputStream;

public abstract class o
implements Closeable {
    public abstract long a();

    public abstract String b();

    public abstract InputStream c();

    public abstract void close();

    public abstract byte[] d();
}

