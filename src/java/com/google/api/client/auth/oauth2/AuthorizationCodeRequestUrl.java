/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.CloneNotSupportedException
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Collection
 *  java.util.Collections
 */
package com.google.api.client.auth.oauth2;

import com.google.api.client.auth.oauth2.AuthorizationRequestUrl;
import com.google.api.client.http.GenericUrl;
import com.google.api.client.util.GenericData;
import java.util.Collection;
import java.util.Collections;

public class AuthorizationCodeRequestUrl
extends AuthorizationRequestUrl {
    public AuthorizationCodeRequestUrl(String string, String string2) {
        super(string, string2, (Collection<String>)Collections.singleton((Object)"code"));
    }

    @Override
    public AuthorizationCodeRequestUrl clone() {
        return (AuthorizationCodeRequestUrl)super.clone();
    }

    @Override
    public AuthorizationCodeRequestUrl set(String string, Object object) {
        return (AuthorizationCodeRequestUrl)super.set(string, object);
    }

    @Override
    public AuthorizationCodeRequestUrl setClientId(String string) {
        return (AuthorizationCodeRequestUrl)super.setClientId(string);
    }

    @Override
    public AuthorizationCodeRequestUrl setRedirectUri(String string) {
        return (AuthorizationCodeRequestUrl)super.setRedirectUri(string);
    }

    @Override
    public AuthorizationCodeRequestUrl setResponseTypes(Collection<String> collection) {
        return (AuthorizationCodeRequestUrl)super.setResponseTypes(collection);
    }

    @Override
    public AuthorizationCodeRequestUrl setScopes(Collection<String> collection) {
        return (AuthorizationCodeRequestUrl)super.setScopes(collection);
    }

    @Override
    public AuthorizationCodeRequestUrl setState(String string) {
        return (AuthorizationCodeRequestUrl)super.setState(string);
    }
}

