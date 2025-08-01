/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 *  java.net.URL
 *  org.json.JSONObject
 */
package com.iab.omid.library.ironsrc.adsession;

import com.iab.omid.library.ironsrc.utils.c;
import com.iab.omid.library.ironsrc.utils.g;
import java.net.URL;
import org.json.JSONObject;

public final class VerificationScriptResource {
    private final URL resourceUrl;
    private final String vendorKey;
    private final String verificationParameters;

    private VerificationScriptResource(String string, URL uRL, String string2) {
        this.vendorKey = string;
        this.resourceUrl = uRL;
        this.verificationParameters = string2;
    }

    public static VerificationScriptResource createVerificationScriptResourceWithParameters(String string, URL uRL, String string2) {
        g.a(string, "VendorKey is null or empty");
        g.a((Object)uRL, "ResourceURL is null");
        g.a(string2, "VerificationParameters is null or empty");
        return new VerificationScriptResource(string, uRL, string2);
    }

    public static VerificationScriptResource createVerificationScriptResourceWithoutParameters(URL uRL) {
        g.a((Object)uRL, "ResourceURL is null");
        return new VerificationScriptResource(null, uRL, null);
    }

    public final URL getResourceUrl() {
        return this.resourceUrl;
    }

    public final String getVendorKey() {
        return this.vendorKey;
    }

    public final String getVerificationParameters() {
        return this.verificationParameters;
    }

    public final JSONObject toJsonObject() {
        JSONObject jSONObject = new JSONObject();
        c.a(jSONObject, "vendorKey", this.vendorKey);
        c.a(jSONObject, "resourceUrl", this.resourceUrl.toString());
        c.a(jSONObject, "verificationParameters", this.verificationParameters);
        return jSONObject;
    }
}

