/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.String
 */
package com.google.api.client.auth.oauth;

import com.google.api.client.http.GenericUrl;
import com.google.api.client.util.Key;

public class OAuthAuthorizeTemporaryTokenUrl
extends GenericUrl {
    @Key(value="oauth_token")
    public String temporaryToken;

    public OAuthAuthorizeTemporaryTokenUrl(String string) {
        super(string);
    }
}

