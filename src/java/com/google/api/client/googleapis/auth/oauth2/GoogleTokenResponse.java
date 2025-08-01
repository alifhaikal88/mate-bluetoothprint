/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.api.client.auth.oauth2.TokenResponse
 *  com.google.api.client.json.JsonFactory
 *  com.google.api.client.util.Preconditions
 *  java.io.IOException
 *  java.lang.CloneNotSupportedException
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.String
 */
package com.google.api.client.googleapis.auth.oauth2;

import com.google.api.client.auth.oauth2.TokenResponse;
import com.google.api.client.googleapis.auth.oauth2.GoogleIdToken;
import com.google.api.client.json.GenericJson;
import com.google.api.client.json.JsonFactory;
import com.google.api.client.util.GenericData;
import com.google.api.client.util.Key;
import com.google.api.client.util.Preconditions;
import java.io.IOException;

public class GoogleTokenResponse
extends TokenResponse {
    @Key(value="id_token")
    private String idToken;

    public GoogleTokenResponse clone() {
        return (GoogleTokenResponse)super.clone();
    }

    public final String getIdToken() {
        return this.idToken;
    }

    public GoogleIdToken parseIdToken() throws IOException {
        return GoogleIdToken.parse(this.getFactory(), this.getIdToken());
    }

    public GoogleTokenResponse set(String string, Object object) {
        return (GoogleTokenResponse)super.set(string, object);
    }

    public GoogleTokenResponse setAccessToken(String string) {
        return (GoogleTokenResponse)super.setAccessToken(string);
    }

    public GoogleTokenResponse setExpiresInSeconds(Long l2) {
        return (GoogleTokenResponse)super.setExpiresInSeconds(l2);
    }

    public GoogleTokenResponse setIdToken(String string) {
        this.idToken = (String)Preconditions.checkNotNull((Object)string);
        return this;
    }

    public GoogleTokenResponse setRefreshToken(String string) {
        return (GoogleTokenResponse)super.setRefreshToken(string);
    }

    public GoogleTokenResponse setScope(String string) {
        return (GoogleTokenResponse)super.setScope(string);
    }

    public GoogleTokenResponse setTokenType(String string) {
        return (GoogleTokenResponse)super.setTokenType(string);
    }
}

