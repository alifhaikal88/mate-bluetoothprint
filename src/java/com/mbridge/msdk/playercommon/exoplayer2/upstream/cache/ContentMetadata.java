/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 */
package com.mbridge.msdk.playercommon.exoplayer2.upstream.cache;

public interface ContentMetadata {
    public static final String INTERNAL_METADATA_NAME_PREFIX = "exo_";

    public boolean contains(String var1);

    public long get(String var1, long var2);

    public String get(String var1, String var2);

    public byte[] get(String var1, byte[] var2);
}

