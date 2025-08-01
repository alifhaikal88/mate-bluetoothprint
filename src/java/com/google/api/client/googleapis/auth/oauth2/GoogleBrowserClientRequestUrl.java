/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.api.client.auth.oauth2.AuthorizationRequestUrl
 *  com.google.api.client.googleapis.auth.oauth2.GoogleClientSecrets
 *  com.google.api.client.googleapis.auth.oauth2.GoogleClientSecrets$Details
 *  com.google.api.client.util.Preconditions
 *  java.lang.CloneNotSupportedException
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Collection
 *  java.util.Iterator
 */
package com.google.api.client.googleapis.auth.oauth2;

import com.google.api.client.auth.oauth2.AuthorizationRequestUrl;
import com.google.api.client.auth.oauth2.BrowserClientRequestUrl;
import com.google.api.client.googleapis.auth.oauth2.GoogleClientSecrets;
import com.google.api.client.http.GenericUrl;
import com.google.api.client.util.GenericData;
import com.google.api.client.util.Key;
import com.google.api.client.util.Preconditions;
import java.util.Collection;
import java.util.Iterator;

public class GoogleBrowserClientRequestUrl
extends BrowserClientRequestUrl {
    @Key(value="approval_prompt")
    private String approvalPrompt;

    public GoogleBrowserClientRequestUrl(GoogleClientSecrets googleClientSecrets, String string, Collection<String> collection) {
        this(googleClientSecrets.getDetails().getClientId(), string, collection);
    }

    public GoogleBrowserClientRequestUrl(String string, String string2, Collection<String> collection) {
        super("https://accounts.google.com/o/oauth2/auth", string);
        this.setRedirectUri(string2);
        this.setScopes((Collection)collection);
    }

    @Override
    public GoogleBrowserClientRequestUrl clone() {
        return (GoogleBrowserClientRequestUrl)super.clone();
    }

    public final String getApprovalPrompt() {
        return this.approvalPrompt;
    }

    @Override
    public GoogleBrowserClientRequestUrl set(String string, Object object) {
        return (GoogleBrowserClientRequestUrl)super.set(string, object);
    }

    public GoogleBrowserClientRequestUrl setApprovalPrompt(String string) {
        this.approvalPrompt = string;
        return this;
    }

    @Override
    public GoogleBrowserClientRequestUrl setClientId(String string) {
        return (GoogleBrowserClientRequestUrl)super.setClientId(string);
    }

    @Override
    public GoogleBrowserClientRequestUrl setRedirectUri(String string) {
        return (GoogleBrowserClientRequestUrl)super.setRedirectUri(string);
    }

    @Override
    public GoogleBrowserClientRequestUrl setResponseTypes(Collection<String> collection) {
        return (GoogleBrowserClientRequestUrl)super.setResponseTypes((Collection)collection);
    }

    @Override
    public GoogleBrowserClientRequestUrl setScopes(Collection<String> collection) {
        Preconditions.checkArgument((boolean)collection.iterator().hasNext());
        return (GoogleBrowserClientRequestUrl)super.setScopes((Collection)collection);
    }

    @Override
    public GoogleBrowserClientRequestUrl setState(String string) {
        return (GoogleBrowserClientRequestUrl)super.setState(string);
    }
}

