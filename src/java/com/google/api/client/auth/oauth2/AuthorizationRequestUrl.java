/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.api.client.util.Preconditions
 *  java.lang.CloneNotSupportedException
 *  java.lang.Iterable
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Collection
 *  java.util.Iterator
 */
package com.google.api.client.auth.oauth2;

import com.google.api.client.http.GenericUrl;
import com.google.api.client.util.GenericData;
import com.google.api.client.util.Joiner;
import com.google.api.client.util.Key;
import com.google.api.client.util.Preconditions;
import java.util.Collection;
import java.util.Iterator;

public class AuthorizationRequestUrl
extends GenericUrl {
    @Key(value="client_id")
    private String clientId;
    @Key(value="redirect_uri")
    private String redirectUri;
    @Key(value="response_type")
    private String responseTypes;
    @Key(value="scope")
    private String scopes;
    @Key
    private String state;

    public AuthorizationRequestUrl(String string, String string2, Collection<String> collection) {
        super(string);
        boolean bl = this.getFragment() == null;
        Preconditions.checkArgument((boolean)bl);
        this.setClientId(string2);
        this.setResponseTypes(collection);
    }

    @Override
    public AuthorizationRequestUrl clone() {
        return (AuthorizationRequestUrl)super.clone();
    }

    public final String getClientId() {
        return this.clientId;
    }

    public final String getRedirectUri() {
        return this.redirectUri;
    }

    public final String getResponseTypes() {
        return this.responseTypes;
    }

    public final String getScopes() {
        return this.scopes;
    }

    public final String getState() {
        return this.state;
    }

    @Override
    public AuthorizationRequestUrl set(String string, Object object) {
        return (AuthorizationRequestUrl)super.set(string, object);
    }

    public AuthorizationRequestUrl setClientId(String string) {
        this.clientId = (String)Preconditions.checkNotNull((Object)string);
        return this;
    }

    public AuthorizationRequestUrl setRedirectUri(String string) {
        this.redirectUri = string;
        return this;
    }

    public AuthorizationRequestUrl setResponseTypes(Collection<String> collection) {
        this.responseTypes = Joiner.on(' ').join((Iterable<?>)collection);
        return this;
    }

    public AuthorizationRequestUrl setScopes(Collection<String> collection) {
        String string = collection != null && collection.iterator().hasNext() ? Joiner.on(' ').join((Iterable<?>)collection) : null;
        this.scopes = string;
        return this;
    }

    public AuthorizationRequestUrl setState(String string) {
        this.state = string;
        return this;
    }
}

