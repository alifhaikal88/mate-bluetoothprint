/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.webkit.WebView
 *  com.applovin.impl.sdk.a.f
 *  com.applovin.impl.sdk.ad.a
 *  com.applovin.impl.sdk.o
 *  com.iab.omid.library.applovin.adsession.AdSessionConfiguration
 *  com.iab.omid.library.applovin.adsession.AdSessionContext
 *  com.iab.omid.library.applovin.adsession.CreativeType
 *  com.iab.omid.library.applovin.adsession.ImpressionType
 *  com.iab.omid.library.applovin.adsession.Owner
 *  com.iab.omid.library.applovin.adsession.Partner
 *  java.lang.String
 *  java.lang.Throwable
 *  java.util.List
 */
package com.applovin.impl.sdk.a;

import android.webkit.WebView;
import com.applovin.impl.sdk.AppLovinAdBase;
import com.applovin.impl.sdk.a.b;
import com.applovin.impl.sdk.a.f;
import com.applovin.impl.sdk.ad.a;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.y;
import com.iab.omid.library.applovin.adsession.AdSessionConfiguration;
import com.iab.omid.library.applovin.adsession.AdSessionContext;
import com.iab.omid.library.applovin.adsession.CreativeType;
import com.iab.omid.library.applovin.adsession.ImpressionType;
import com.iab.omid.library.applovin.adsession.Owner;
import com.iab.omid.library.applovin.adsession.Partner;
import java.util.List;

public class c
extends b {
    public c(a a2) {
        super((AppLovinAdBase)a2);
    }

    @Override
    protected AdSessionConfiguration a() {
        try {
            AdSessionConfiguration adSessionConfiguration = AdSessionConfiguration.createAdSessionConfiguration((CreativeType)CreativeType.HTML_DISPLAY, (ImpressionType)ImpressionType.LOADED, (Owner)Owner.NATIVE, (Owner)Owner.NONE, (boolean)false);
            return adSessionConfiguration;
        }
        catch (Throwable throwable) {
            if (y.a()) {
                this.c.b(this.d, "Failed to create ad session configuration", throwable);
            }
            return null;
        }
    }

    @Override
    protected AdSessionContext a(WebView webView) {
        try {
            if (this.a.getOpenMeasurementVerificationScriptResources().size() > 0) {
                return AdSessionContext.createNativeAdSessionContext((Partner)this.b.ad().d(), (String)this.b.ad().e(), (List)this.a.getOpenMeasurementVerificationScriptResources(), (String)this.a.getOpenMeasurementContentUrl(), (String)this.a.getOpenMeasurementCustomReferenceData());
            }
            AdSessionContext adSessionContext = AdSessionContext.createHtmlAdSessionContext((Partner)this.b.ad().d(), (WebView)webView, (String)this.a.getOpenMeasurementContentUrl(), (String)this.a.getOpenMeasurementCustomReferenceData());
            return adSessionContext;
        }
        catch (Throwable throwable) {
            if (y.a()) {
                this.c.b(this.d, "Failed to create ad session context", throwable);
            }
            return null;
        }
    }
}

