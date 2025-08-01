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

import com.google.api.client.http.GenericUrl;
import com.google.api.client.util.GenericData;
import com.google.api.client.util.Key;
import com.google.api.client.util.Preconditions;

public class AuthorizationCodeResponseUrl
extends GenericUrl {
    @Key
    private String code;
    @Key
    private String error;
    @Key(value="error_description")
    private String errorDescription;
    @Key(value="error_uri")
    private String errorUri;
    @Key
    private String state;

    public AuthorizationCodeResponseUrl(String string) {
        super(string);
        String string2 = this.code;
        boolean bl = true;
        boolean bl2 = string2 == null;
        boolean bl3 = this.error == null;
        if (bl2 == bl3) {
            bl = false;
        }
        Preconditions.checkArgument((boolean)bl);
    }

    @Override
    public AuthorizationCodeResponseUrl clone() {
        return (AuthorizationCodeResponseUrl)super.clone();
    }

    public final String getCode() {
        return this.code;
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

    public final String getState() {
        return this.state;
    }

    @Override
    public AuthorizationCodeResponseUrl set(String string, Object object) {
        return (AuthorizationCodeResponseUrl)super.set(string, object);
    }

    public AuthorizationCodeResponseUrl setCode(String string) {
        this.code = string;
        return this;
    }

    public AuthorizationCodeResponseUrl setError(String string) {
        this.error = string;
        return this;
    }

    public AuthorizationCodeResponseUrl setErrorDescription(String string) {
        this.errorDescription = string;
        return this;
    }

    public AuthorizationCodeResponseUrl setErrorUri(String string) {
        this.errorUri = string;
        return this;
    }

    public AuthorizationCodeResponseUrl setState(String string) {
        this.state = string;
        return this;
    }
}

