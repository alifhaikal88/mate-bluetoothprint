/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.api.client.auth.oauth.AbstractOAuthGetToken
 *  java.lang.String
 */
package com.google.api.client.auth.oauth;

import com.google.api.client.auth.oauth.AbstractOAuthGetToken;
import com.google.api.client.auth.oauth.OAuthParameters;

public class OAuthGetTemporaryToken
extends AbstractOAuthGetToken {
    public String callback;

    public OAuthGetTemporaryToken(String string2) {
        super(string2);
    }

    public OAuthParameters createParameters() {
        OAuthParameters oAuthParameters = super.createParameters();
        oAuthParameters.callback = this.callback;
        return oAuthParameters;
    }
}

