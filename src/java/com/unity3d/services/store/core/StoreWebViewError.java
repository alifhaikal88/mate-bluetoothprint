/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.unity3d.scar.adapter.common.WebViewAdsError
 *  java.lang.Enum
 *  java.lang.Object
 *  java.lang.String
 */
package com.unity3d.services.store.core;

import com.unity3d.scar.adapter.common.WebViewAdsError;
import com.unity3d.services.core.webview.WebViewEventCategory;

public class StoreWebViewError
extends WebViewAdsError {
    public /* varargs */ StoreWebViewError(Enum<?> enum_, String string, Object ... arrobject) {
        super(enum_, string, arrobject);
    }

    public String getDomain() {
        return WebViewEventCategory.STORE.name();
    }
}

