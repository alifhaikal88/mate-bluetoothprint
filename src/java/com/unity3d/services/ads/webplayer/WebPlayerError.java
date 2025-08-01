/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Enum
 *  java.lang.Object
 *  java.lang.String
 */
package com.unity3d.services.ads.webplayer;

public final class WebPlayerError
extends Enum<WebPlayerError> {
    private static final /* synthetic */ WebPlayerError[] $VALUES;
    public static final /* enum */ WebPlayerError WEBPLAYER_NULL;

    static {
        WebPlayerError webPlayerError;
        WEBPLAYER_NULL = webPlayerError = new WebPlayerError();
        $VALUES = new WebPlayerError[]{webPlayerError};
    }

    public static WebPlayerError valueOf(String string) {
        return (WebPlayerError)Enum.valueOf(WebPlayerError.class, (String)string);
    }

    public static WebPlayerError[] values() {
        return (WebPlayerError[])$VALUES.clone();
    }
}

