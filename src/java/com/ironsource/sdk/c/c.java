/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.webkit.JavascriptInterface
 *  java.lang.Object
 *  java.lang.String
 */
package com.ironsource.sdk.c;

import android.webkit.JavascriptInterface;
import com.ironsource.sdk.c.d;

public final class c {
    private d a;

    c(d d2) {
        this.a = d2;
    }

    @JavascriptInterface
    public final void receiveMessageFromExternal(String string) {
        this.a.handleMessageFromAd(string);
    }
}

