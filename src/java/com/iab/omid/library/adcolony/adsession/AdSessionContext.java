/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.webkit.WebView
 *  com.iab.omid.library.adcolony.adsession.VerificationScriptResource
 *  com.iab.omid.library.adcolony.d.e
 *  java.lang.Object
 *  java.lang.String
 *  java.util.ArrayList
 *  java.util.Collection
 *  java.util.Collections
 *  java.util.HashMap
 *  java.util.List
 *  java.util.Map
 *  java.util.UUID
 */
package com.iab.omid.library.adcolony.adsession;

import android.webkit.WebView;
import com.iab.omid.library.adcolony.adsession.AdSessionContextType;
import com.iab.omid.library.adcolony.adsession.Partner;
import com.iab.omid.library.adcolony.adsession.VerificationScriptResource;
import com.iab.omid.library.adcolony.d.e;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

public final class AdSessionContext {
    private final AdSessionContextType adSessionContextType;
    private final String contentUrl;
    private final String customReferenceData;
    private final Map<String, VerificationScriptResource> injectedResourcesMap;
    private final String omidJsScriptContent;
    private final Partner partner;
    private final List<VerificationScriptResource> verificationScriptResources;
    private final WebView webView;

    private AdSessionContext(Partner partner, WebView webView, String string, List<VerificationScriptResource> list, String string2, String string3, AdSessionContextType adSessionContextType) {
        ArrayList arrayList;
        this.verificationScriptResources = arrayList = new ArrayList();
        this.injectedResourcesMap = new HashMap();
        this.partner = partner;
        this.webView = webView;
        this.omidJsScriptContent = string;
        this.adSessionContextType = adSessionContextType;
        if (list != null) {
            arrayList.addAll(list);
            for (VerificationScriptResource verificationScriptResource : list) {
                String string4 = UUID.randomUUID().toString();
                this.injectedResourcesMap.put((Object)string4, (Object)verificationScriptResource);
            }
        }
        this.contentUrl = string2;
        this.customReferenceData = string3;
    }

    public static AdSessionContext createHtmlAdSessionContext(Partner partner, WebView webView, String string, String string2) {
        e.a((Object)partner, (String)"Partner is null");
        e.a((Object)webView, (String)"WebView is null");
        if (string2 != null) {
            e.a((String)string2, (int)256, (String)"CustomReferenceData is greater than 256 characters");
        }
        AdSessionContext adSessionContext = new AdSessionContext(partner, webView, null, null, string, string2, AdSessionContextType.HTML);
        return adSessionContext;
    }

    public static AdSessionContext createJavascriptAdSessionContext(Partner partner, WebView webView, String string, String string2) {
        e.a((Object)partner, (String)"Partner is null");
        e.a((Object)webView, (String)"WebView is null");
        if (string2 != null) {
            e.a((String)string2, (int)256, (String)"CustomReferenceData is greater than 256 characters");
        }
        AdSessionContext adSessionContext = new AdSessionContext(partner, webView, null, null, string, string2, AdSessionContextType.JAVASCRIPT);
        return adSessionContext;
    }

    public static AdSessionContext createNativeAdSessionContext(Partner partner, String string, List<VerificationScriptResource> list, String string2, String string3) {
        e.a((Object)partner, (String)"Partner is null");
        e.a((Object)string, (String)"OM SDK JS script content is null");
        e.a(list, (String)"VerificationScriptResources is null");
        if (string3 != null) {
            e.a((String)string3, (int)256, (String)"CustomReferenceData is greater than 256 characters");
        }
        AdSessionContext adSessionContext = new AdSessionContext(partner, null, string, list, string2, string3, AdSessionContextType.NATIVE);
        return adSessionContext;
    }

    public AdSessionContextType getAdSessionContextType() {
        return this.adSessionContextType;
    }

    public String getContentUrl() {
        return this.contentUrl;
    }

    public String getCustomReferenceData() {
        return this.customReferenceData;
    }

    public Map<String, VerificationScriptResource> getInjectedResourcesMap() {
        return Collections.unmodifiableMap(this.injectedResourcesMap);
    }

    public String getOmidJsScriptContent() {
        return this.omidJsScriptContent;
    }

    public Partner getPartner() {
        return this.partner;
    }

    public List<VerificationScriptResource> getVerificationScriptResources() {
        return Collections.unmodifiableList(this.verificationScriptResources);
    }

    public WebView getWebView() {
        return this.webView;
    }
}

