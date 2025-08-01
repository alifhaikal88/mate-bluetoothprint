/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.api.client.util.Preconditions
 *  java.lang.CloneNotSupportedException
 *  java.lang.Object
 *  java.lang.String
 */
package com.google.api.client.auth.oauth2;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.GenericData;
import com.google.api.client.util.Key;
import com.google.api.client.util.Preconditions;

public class TokenErrorResponse
extends GenericJson {
    @Key
    private String error;
    @Key(value="error_description")
    private String errorDescription;
    @Key(value="error_uri")
    private String errorUri;

    @Override
    public TokenErrorResponse clone() {
        return (TokenErrorResponse)super.clone();
    }

    public final String getError() {
        return this.error;
    }

    public final String getErrorDescription() {
        return this.errorDescription;
    }

    public final String getErrorUri() {
        return this.errorUri;
    }

    @Override
    public TokenErrorResponse set(String string, Object object) {
        return (TokenErrorResponse)super.set(string, object);
    }

    public TokenErrorResponse setError(String string) {
        this.error = (String)Preconditions.checkNotNull((Object)string);
        return this;
    }

    public TokenErrorResponse setErrorDescription(String string) {
        this.errorDescription = string;
        return this;
    }

    public TokenErrorResponse setErrorUri(String string) {
        this.errorUri = string;
        return this;
    }
}

