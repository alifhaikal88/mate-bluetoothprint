/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.api.client.json.GenericJson
 *  com.google.api.client.util.Data
 *  com.google.api.services.drive.model.Change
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
import com.google.api.services.drive.model.Change;
import java.util.List;

public final class ChangeList
extends GenericJson {
    @Key
    private List<Change> changes;
    @Key
    private String kind;
    @Key
    private String newStartPageToken;
    @Key
    private String nextPageToken;

    static {
        Data.nullOf(Change.class);
    }

    public ChangeList clone() {
        return (ChangeList)super.clone();
    }

    public List<Change> getChanges() {
        return this.changes;
    }

    public String getKind() {
        return this.kind;
    }

    public String getNewStartPageToken() {
        return this.newStartPageToken;
    }

    public String getNextPageToken() {
        return this.nextPageToken;
    }

    public ChangeList set(String string, Object object) {
        return (ChangeList)super.set(string, object);
    }

    public ChangeList setChanges(List<Change> list) {
        this.changes = list;
        return this;
    }

    public ChangeList setKind(String string) {
        this.kind = string;
        return this;
    }

    public ChangeList setNewStartPageToken(String string) {
        this.newStartPageToken = string;
        return this;
    }

    public ChangeList setNextPageToken(String string) {
        this.nextPageToken = string;
        return this;
    }
}

