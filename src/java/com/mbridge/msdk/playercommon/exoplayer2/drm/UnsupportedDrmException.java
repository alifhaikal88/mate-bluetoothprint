/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.Throwable
 *  java.lang.annotation.Annotation
 */
package com.mbridge.msdk.playercommon.exoplayer2.drm;

import java.lang.annotation.Annotation;

public final class UnsupportedDrmException
extends Exception {
    public static final int REASON_INSTANTIATION_ERROR = 2;
    public static final int REASON_UNSUPPORTED_SCHEME = 1;
    public final int reason;

    public UnsupportedDrmException(int n2) {
        this.reason = n2;
    }

    public UnsupportedDrmException(int n2, Exception exception) {
        super((Throwable)exception);
        this.reason = n2;
    }

    public static @interface Reason {
    }

}

