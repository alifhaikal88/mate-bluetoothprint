/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.api.client.util.Preconditions
 *  java.lang.CloneNotSupportedException
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.String
 */
package com.google.api.client.auth.oauth2;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.GenericData;
import com.google.api.client.util.Key;
import com.google.api.client.util.Preconditions;

public class TokenResponse
extends GenericJson {
    @Key(value="access_token")
    private String accessToken;
    @Key(value="expires_in")
    private Long expiresInSeconds;
    @Key(value="refresh_token")
    private String refreshToken;
    @Key
    private String scope;
    @Key(value="token_type")
    private String tokenType;

    @Override
    public TokenResponse clone() {
        return (TokenResponse)super.clone();
    }

    public String getAccessToken() {
        return this.accessToken;
    }

    public Long getExpiresInSeconds() {
        return this.expiresInSeconds;
    }

    public String getRefreshToken() {
        return this.refreshToken;
    }

    public String getScope() {
        return this.scope;
    }

    public String getTokenType() {
        return this.tokenType;
    }

    @Override
    public TokenResponse set(String string, Object object) {
        return (TokenResponse)super.set(string, object);
    }

    public TokenResponse setAccessToken(String string) {
        this.accessToken = (String)Preconditions.checkNotNull((Object)string);
        return this;
    }

    public TokenResponse setExpiresInSeconds(Long l2) {
        this.expiresInSeconds = l2;
        return this;
    }

    public TokenResponse setRefreshToken(String string) {
        this.refreshToken = string;
        return this;
    }

    public TokenResponse setScope(String string) {
        this.scope = string;
        return this;
    }

    public TokenResponse setTokenType(String string) {
        this.tokenType = (String)Preconditions.checkNotNull((Object)string);
        return this;
    }
}

