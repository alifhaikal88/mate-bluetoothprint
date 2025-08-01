/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.api.services.drive.model.Permission
 *  java.lang.CloneNotSupportedException
 *  java.lang.Object
 *  java.lang.String
 *  java.util.List
 */
package com.google.api.services.drive.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Data;
import com.google.api.client.util.GenericData;
import com.google.api.client.util.Key;
import com.google.api.services.drive.model.Permission;
import java.util.List;

public final class PermissionList
extends GenericJson {
    @Key
    private String kind;
    @Key
    private String nextPageToken;
    @Key
    private List<Permission> permissions;

    static {
        Data.nullOf(Permission.class);
    }

    @Override
    public PermissionList clone() {
        return (PermissionList)super.clone();
    }

    public String getKind() {
        return this.kind;
    }

    public String getNextPageToken() {
        return this.nextPageToken;
    }

    public List<Permission> getPermissions() {
        return this.permissions;
    }

    @Override
    public PermissionList set(String string, Object object) {
        return (PermissionList)super.set(string, object);
    }

    public PermissionList setKind(String string) {
        this.kind = string;
        return this;
    }

    public PermissionList setNextPageToken(String string) {
        this.nextPageToken = string;
        return this;
    }

    public PermissionList setPermissions(List<Permission> list) {
        this.permissions = list;
        return this;
    }
}

