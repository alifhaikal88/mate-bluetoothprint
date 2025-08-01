/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.unity3d.scar.adapter.common.WebViewAdsError
 *  com.unity3d.services.core.webview.bridge.IEventSender
 *  com.unity3d.services.core.webview.bridge.SharedInstances
 *  java.lang.Enum
 *  java.lang.Object
 *  java.lang.String
 */
package com.unity3d.services.ads.gmascar.handlers;

import com.unity3d.scar.adapter.common.IAdsErrorHandler;
import com.unity3d.scar.adapter.common.IUnityAdsError;
import com.unity3d.scar.adapter.common.WebViewAdsError;
import com.unity3d.services.core.webview.WebViewEventCategory;
import com.unity3d.services.core.webview.bridge.IEventSender;
import com.unity3d.services.core.webview.bridge.SharedInstances;

public class WebViewErrorHandler
implements IAdsErrorHandler<WebViewAdsError> {
    private final IEventSender _eventSender;

    public WebViewErrorHandler() {
        this(SharedInstances.INSTANCE.getWebViewEventSender());
    }

    public WebViewErrorHandler(IEventSender iEventSender) {
        this._eventSender = iEventSender;
    }

    @Override
    public void handleError(WebViewAdsError webViewAdsError) {
        WebViewEventCategory webViewEventCategory = WebViewEventCategory.valueOf(webViewAdsError.getDomain());
        this._eventSender.sendEvent((Enum)webViewEventCategory, webViewAdsError.getErrorCategory(), webViewAdsError.getErrorArguments());
    }
}

