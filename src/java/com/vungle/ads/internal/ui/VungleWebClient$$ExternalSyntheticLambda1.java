/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Handler
 *  android.webkit.WebView
 *  com.vungle.ads.internal.ui.VungleWebClient
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  kotlinx.serialization.json.JsonObject
 */
package com.vungle.ads.internal.ui;

import android.os.Handler;
import android.webkit.WebView;
import com.vungle.ads.internal.ui.VungleWebClient;
import com.vungle.ads.internal.ui.view.WebViewAPI;
import kotlinx.serialization.json.JsonObject;

public final class VungleWebClient$$ExternalSyntheticLambda1
implements Runnable {
    public final /* synthetic */ WebViewAPI.MraidDelegate f$0;
    public final /* synthetic */ String f$1;
    public final /* synthetic */ JsonObject f$2;
    public final /* synthetic */ Handler f$3;
    public final /* synthetic */ VungleWebClient f$4;
    public final /* synthetic */ WebView f$5;

    public /* synthetic */ VungleWebClient$$ExternalSyntheticLambda1(WebViewAPI.MraidDelegate mraidDelegate, String string, JsonObject jsonObject, Handler handler, VungleWebClient vungleWebClient, WebView webView) {
        this.f$0 = mraidDelegate;
        this.f$1 = string;
        this.f$2 = jsonObject;
        this.f$3 = handler;
        this.f$4 = vungleWebClient;
        this.f$5 = webView;
    }

    public final void run() {
        VungleWebClient.$r8$lambda$V_ZhSr7cxJ6nBY3kV0z6_MQ5yl8((WebViewAPI.MraidDelegate)this.f$0, (String)this.f$1, (JsonObject)this.f$2, (Handler)this.f$3, (VungleWebClient)this.f$4, (WebView)this.f$5);
    }
}

