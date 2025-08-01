/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.api.client.auth.oauth2.AuthorizationRequestUrl
 *  com.google.api.client.http.GenericUrl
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

public class BrowserClientRequestUrl
extends AuthorizationRequestUrl {
    public BrowserClientRequestUrl(String string, String string2) {
        super(string, string2, (Collection)Collections.singleton((Object)"token"));
    }

    public BrowserClientRequestUrl clone() {
        return (BrowserClientRequestUrl)super.clone();
    }

    public BrowserClientRequestUrl set(String string, Object object) {
        return (BrowserClientRequestUrl)super.set(string, object);
    }

    public BrowserClientRequestUrl setClientId(String string) {
        return (BrowserClientRequestUrl)super.setClientId(string);
    }

    public BrowserClientRequestUrl setRedirectUri(String string) {
        return (BrowserClientRequestUrl)super.setRedirectUri(string);
    }

    public BrowserClientRequestUrl setResponseTypes(Collection<String> collection) {
        return (BrowserClientRequestUrl)super.setResponseTypes(collection);
    }

    public BrowserClientRequestUrl setScopes(Collection<String> collection) {
        return (BrowserClientRequestUrl)super.setScopes(collection);
    }

    public BrowserClientRequestUrl setState(String string) {
        return (BrowserClientRequestUrl)super.setState(string);
    }
}

