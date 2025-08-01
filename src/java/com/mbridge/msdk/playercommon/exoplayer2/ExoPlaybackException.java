/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.playercommon.exoplayer2.util.Assertions
 *  java.io.IOException
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.RuntimeException
 *  java.lang.String
 *  java.lang.Throwable
 *  java.lang.annotation.Annotation
 */
package com.mbridge.msdk.playercommon.exoplayer2;

import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;
import java.io.IOException;
import java.lang.annotation.Annotation;

public final class ExoPlaybackException
extends Exception {
    public static final int TYPE_RENDERER = 1;
    public static final int TYPE_SOURCE = 0;
    public static final int TYPE_UNEXPECTED = 2;
    public final int rendererIndex;
    public final int type;

    private ExoPlaybackException(int n2, String string2, Throwable throwable, int n3) {
        super(string2, throwable);
        this.type = n2;
        this.rendererIndex = n3;
    }

    public static ExoPlaybackException createForRenderer(Exception exception, int n2) {
        return new ExoPlaybackException(1, null, exception, n2);
    }

    public static ExoPlaybackException createForSource(IOException iOException) {
        return new ExoPlaybackException(0, null, (Throwable)iOException, -1);
    }

    static ExoPlaybackException createForUnexpected(RuntimeException runtimeException) {
        return new ExoPlaybackException(2, null, (Throwable)runtimeException, -1);
    }

    public final Exception getRendererException() {
        int n2 = this.type;
        int n3 = 1;
        if (n2 != n3) {
            n3 = 0;
        }
        Assertions.checkState((boolean)n3);
        return (Exception)this.getCause();
    }

    public final IOException getSourceException() {
        boolean bl = this.type == 0;
        Assertions.checkState((boolean)bl);
        return (IOException)this.getCause();
    }

    public final RuntimeException getUnexpectedException() {
        boolean bl = this.type == 2;
        Assertions.checkState((boolean)bl);
        return (RuntimeException)this.getCause();
    }

    public static @interface Type {
    }

}

