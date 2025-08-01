/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.api.client.auth.oauth2.AuthorizationCodeRequestUrl
 *  com.google.api.client.auth.oauth2.AuthorizationRequestUrl
 *  com.google.api.client.googleapis.auth.oauth2.GoogleClientSecrets
 *  com.google.api.client.googleapis.auth.oauth2.GoogleClientSecrets$Details
 *  com.google.api.client.http.GenericUrl
 *  com.google.api.client.util.Preconditions
 *  java.lang.CloneNotSupportedException
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Collection
 *  java.util.Iterator
 */
package com.google.api.client.googleapis.auth.oauth2;

import com.google.api.client.auth.oauth2.AuthorizationCodeRequestUrl;
import com.google.api.client.auth.oauth2.AuthorizationRequestUrl;
import com.google.api.client.googleapis.auth.oauth2.GoogleClientSecrets;
import com.google.api.client.http.GenericUrl;
import com.google.api.client.util.GenericData;
import com.google.api.client.util.Key;
import com.google.api.client.util.Preconditions;
import java.util.Collection;
import java.util.Iterator;

public class GoogleAuthorizationCodeRequestUrl
extends AuthorizationCodeRequestUrl {
    @Key(value="access_type")
    private String accessType;
    @Key(value="approval_prompt")
    private String approvalPrompt;

    public GoogleAuthorizationCodeRequestUrl(GoogleClientSecrets googleClientSecrets, String string, Collection<String> collection) {
        this(googleClientSecrets.getDetails().getClientId(), string, collection);
    }

    public GoogleAuthorizationCodeRequestUrl(String string, String string2, String string3, Collection<String> collection) {
        super(string, string2);
        this.setRedirectUri(string3);
        this.setScopes((Collection)collection);
    }

    public GoogleAuthorizationCodeRequestUrl(String string, String string2, Collection<String> collection) {
        this("https://accounts.google.com/o/oauth2/auth", string, string2, collection);
    }

    public GoogleAuthorizationCodeRequestUrl clone() {
        return (GoogleAuthorizationCodeRequestUrl)super.clone();
    }

    public final String getAccessType() {
        return this.accessType;
    }

    public final String getApprovalPrompt() {
        return this.approvalPrompt;
    }

    public GoogleAuthorizationCodeRequestUrl set(String string, Object object) {
        return (GoogleAuthorizationCodeRequestUrl)super.set(string, object);
    }

    public GoogleAuthorizationCodeRequestUrl setAccessType(String string) {
        this.accessType = string;
        return this;
    }

    public GoogleAuthorizationCodeRequestUrl setApprovalPrompt(String string) {
        this.approvalPrompt = string;
        return this;
    }

    public GoogleAuthorizationCodeRequestUrl setClientId(String string) {
        return (GoogleAuthorizationCodeRequestUrl)super.setClientId(string);
    }

    public GoogleAuthorizationCodeRequestUrl setRedirectUri(String string) {
        Preconditions.checkNotNull((Object)string);
        return (GoogleAuthorizationCodeRequestUrl)super.setRedirectUri(string);
    }

    public GoogleAuthorizationCodeRequestUrl setResponseTypes(Collection<String> collection) {
        return (GoogleAuthorizationCodeRequestUrl)super.setResponseTypes(collection);
    }

    public GoogleAuthorizationCodeRequestUrl setScopes(Collection<String> collection) {
        Preconditions.checkArgument((boolean)collection.iterator().hasNext());
        return (GoogleAuthorizationCodeRequestUrl)super.setScopes(collection);
    }

    public GoogleAuthorizationCodeRequestUrl setState(String string) {
        return (GoogleAuthorizationCodeRequestUrl)super.setState(string);
    }
}

