/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Deprecated
 *  java.lang.Object
 *  java.nio.charset.Charset
 *  java.nio.charset.StandardCharsets
 */
package com.google.api.client.util;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

@Deprecated
public final class Charsets {
    public static final Charset ISO_8859_1;
    public static final Charset UTF_8;

    static {
        UTF_8 = StandardCharsets.UTF_8;
        ISO_8859_1 = StandardCharsets.ISO_8859_1;
    }

    private Charsets() {
    }
}

