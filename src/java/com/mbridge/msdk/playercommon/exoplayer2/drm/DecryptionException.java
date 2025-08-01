/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Exception
 *  java.lang.String
 */
package com.mbridge.msdk.playercommon.exoplayer2.drm;

public class DecryptionException
extends Exception {
    public final int errorCode;

    public DecryptionException(int n2, String string) {
        super(string);
        this.errorCode = n2;
    }
}

