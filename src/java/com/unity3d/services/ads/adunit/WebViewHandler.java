/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Bundle
 *  android.view.View
 *  java.lang.Object
 */
package com.unity3d.services.ads.adunit;

import android.os.Bundle;
import android.view.View;
import com.unity3d.services.ads.adunit.IAdUnitActivity;
import com.unity3d.services.ads.adunit.IAdUnitViewHandler;
import com.unity3d.services.core.misc.ViewUtilities;
import com.unity3d.services.core.webview.WebView;
import com.unity3d.services.core.webview.WebViewApp;

public class WebViewHandler
implements IAdUnitViewHandler {
    @Override
    public boolean create(IAdUnitActivity iAdUnitActivity) {
        return true;
    }

    @Override
    public boolean destroy() {
        if (WebViewApp.getCurrentApp() != null && WebViewApp.getCurrentApp().getWebView() != null) {
            ViewUtilities.removeViewFromParent((View)WebViewApp.getCurrentApp().getWebView());
        }
        return true;
    }

    @Override
    public View getView() {
        if (WebViewApp.getCurrentApp() != null) {
            return WebViewApp.getCurrentApp().getWebView();
        }
        return null;
    }

    @Override
    public void onCreate(IAdUnitActivity iAdUnitActivity, Bundle bundle) {
    }

    @Override
    public void onDestroy(IAdUnitActivity iAdUnitActivity) {
        this.destroy();
    }

    @Override
    public void onPause(IAdUnitActivity iAdUnitActivity) {
    }

    @Override
    public void onResume(IAdUnitActivity iAdUnitActivity) {
    }

    @Override
    public void onStart(IAdUnitActivity iAdUnitActivity) {
    }

    @Override
    public void onStop(IAdUnitActivity iAdUnitActivity) {
    }
}

