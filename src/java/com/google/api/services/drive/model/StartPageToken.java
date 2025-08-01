/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.CloneNotSupportedException
 *  java.lang.Object
 *  java.lang.String
 */
package com.google.api.services.drive.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.GenericData;
import com.google.api.client.util.Key;

public final class StartPageToken
extends GenericJson {
    @Key
    private String kind;
    @Key
    private String startPageToken;

    @Override
    public StartPageToken clone() {
        return (StartPageToken)super.clone();
    }

    public String getKind() {
        return this.kind;
    }

    public String getStartPageToken() {
        return this.startPageToken;
    }

    @Override
    public StartPageToken set(String string, Object object) {
        return (StartPageToken)super.set(string, object);
    }

    public StartPageToken setKind(String string) {
        this.kind = string;
        return this;
    }

    public StartPageToken setStartPageToken(String string) {
        this.startPageToken = string;
        return this;
    }
}

