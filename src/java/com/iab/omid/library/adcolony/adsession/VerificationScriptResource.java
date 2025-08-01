/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 *  java.net.URL
 */
package com.iab.omid.library.adcolony.adsession;

import com.iab.omid.library.adcolony.d.e;
import java.net.URL;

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
        e.a(string, "VendorKey is null or empty");
        e.a((Object)uRL, "ResourceURL is null");
        e.a(string2, "VerificationParameters is null or empty");
        return new VerificationScriptResource(string, uRL, string2);
    }

    public static VerificationScriptResource createVerificationScriptResourceWithoutParameters(URL uRL) {
        e.a((Object)uRL, "ResourceURL is null");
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
}

