/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Boolean
 *  java.lang.CloneNotSupportedException
 *  java.lang.Object
 *  java.lang.String
 */
package com.google.api.services.drive.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.GenericData;
import com.google.api.client.util.Key;

public final class User
extends GenericJson {
    @Key
    private String displayName;
    @Key
    private String emailAddress;
    @Key
    private String kind;
    @Key
    private Boolean me;
    @Key
    private String permissionId;
    @Key
    private String photoLink;

    @Override
    public User clone() {
        return (User)super.clone();
    }

    public String getDisplayName() {
        return this.displayName;
    }

    public String getEmailAddress() {
        return this.emailAddress;
    }

    public String getKind() {
        return this.kind;
    }

    public Boolean getMe() {
        return this.me;
    }

    public String getPermissionId() {
        return this.permissionId;
    }

    public String getPhotoLink() {
        return this.photoLink;
    }

    @Override
    public User set(String string, Object object) {
        return (User)super.set(string, object);
    }

    public User setDisplayName(String string) {
        this.displayName = string;
        return this;
    }

    public User setEmailAddress(String string) {
        this.emailAddress = string;
        return this;
    }

    public User setKind(String string) {
        this.kind = string;
        return this;
    }

    public User setMe(Boolean bl) {
        this.me = bl;
        return this;
    }

    public User setPermissionId(String string) {
        this.permissionId = string;
        return this;
    }

    public User setPhotoLink(String string) {
        this.photoLink = string;
        return this;
    }
}

