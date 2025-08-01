/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.iab.omid.library.applovin.utils.c
 *  com.iab.omid.library.applovin.utils.g
 *  java.lang.Object
 *  java.lang.String
 *  java.net.URL
 *  org.json.JSONObject
 */
package com.iab.omid.library.applovin.adsession;

import com.iab.omid.library.applovin.utils.c;
import com.iab.omid.library.applovin.utils.g;
import java.net.URL;
import org.json.JSONObject;

public final class VerificationScriptResource {
    private final URL resourceUrl;
    private final String vendorKey;
    private final String verificationParameters;

    private VerificationScriptResource(String string2, URL uRL, String string3) {
        this.vendorKey = string2;
        this.resourceUrl = uRL;
        this.verificationParameters = string3;
    }

    public static VerificationScriptResource createVerificationScriptResourceWithParameters(String string2, URL uRL, String string3) {
        g.a((String)string2, (String)"VendorKey is null or empty");
        g.a((Object)uRL, (String)"ResourceURL is null");
        g.a((String)string3, (String)"VerificationParameters is null or empty");
        return new VerificationScriptResource(string2, uRL, string3);
    }

    public static VerificationScriptResource createVerificationScriptResourceWithoutParameters(URL uRL) {
        g.a((Object)uRL, (String)"ResourceURL is null");
        return new VerificationScriptResource(null, uRL, null);
    }

    public URL getResourceUrl() {
        return this.resourceUrl;
    }

    public String getVendorKey() {
        return this.vendorKey;
    }

    public String getVerificationParameters() {
        return this.verificationParameters;
    }

    public JSONObject toJsonObject() {
        JSONObject jSONObject = new JSONObject();
        c.a((JSONObject)jSONObject, (String)"vendorKey", (Object)this.vendorKey);
        c.a((JSONObject)jSONObject, (String)"resourceUrl", (Object)this.resourceUrl.toString());
        c.a((JSONObject)jSONObject, (String)"verificationParameters", (Object)this.verificationParameters);
        return jSONObject;
    }
}

