/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Enum
 *  java.lang.Object
 *  java.lang.String
 */
package com.unity3d.services.core.request;

public final class WebRequestError
extends Enum<WebRequestError> {
    private static final /* synthetic */ WebRequestError[] $VALUES;
    public static final /* enum */ WebRequestError MAPPING_HEADERS_FAILED;

    static {
        WebRequestError webRequestError;
        MAPPING_HEADERS_FAILED = webRequestError = new WebRequestError();
        $VALUES = new WebRequestError[]{webRequestError};
    }

    public static WebRequestError valueOf(String string) {
        return (WebRequestError)Enum.valueOf(WebRequestError.class, (String)string);
    }

    public static WebRequestError[] values() {
        return (WebRequestError[])$VALUES.clone();
    }
}

