/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.api.client.http.HttpResponse
 *  com.google.api.client.json.JsonFactory
 *  com.google.api.client.util.Preconditions
 *  java.io.IOException
 *  java.lang.Class
 *  java.lang.CloneNotSupportedException
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.String
 */
package com.google.api.client.auth.openidconnect;

import com.google.api.client.auth.oauth2.TokenRequest;
import com.google.api.client.auth.oauth2.TokenResponse;
import com.google.api.client.auth.openidconnect.IdToken;
import com.google.api.client.http.HttpResponse;
import com.google.api.client.json.GenericJson;
import com.google.api.client.json.JsonFactory;
import com.google.api.client.util.GenericData;
import com.google.api.client.util.Key;
import com.google.api.client.util.Preconditions;
import java.io.IOException;

public class IdTokenResponse
extends TokenResponse {
    @Key(value="id_token")
    private String idToken;

    public static IdTokenResponse execute(TokenRequest tokenRequest) throws IOException {
        return (IdTokenResponse)((Object)tokenRequest.executeUnparsed().parseAs(IdTokenResponse.class));
    }

    @Override
    public IdTokenResponse clone() {
        return (IdTokenResponse)super.clone();
    }

    public final String getIdToken() {
        return this.idToken;
    }

    public IdToken parseIdToken() throws IOException {
        return IdToken.parse(this.getFactory(), this.idToken);
    }

    @Override
    public IdTokenResponse set(String string, Object object) {
        return (IdTokenResponse)super.set(string, object);
    }

    @Override
    public IdTokenResponse setAccessToken(String string) {
        super.setAccessToken(string);
        return this;
    }

    @Override
    public IdTokenResponse setExpiresInSeconds(Long l2) {
        super.setExpiresInSeconds(l2);
        return this;
    }

    public IdTokenResponse setIdToken(String string) {
        this.idToken = (String)Preconditions.checkNotNull((Object)string);
        return this;
    }

    @Override
    public IdTokenResponse setRefreshToken(String string) {
        super.setRefreshToken(string);
        return this;
    }

    @Override
    public IdTokenResponse setScope(String string) {
        super.setScope(string);
        return this;
    }

    @Override
    public IdTokenResponse setTokenType(String string) {
        super.setTokenType(string);
        return this;
    }
}

