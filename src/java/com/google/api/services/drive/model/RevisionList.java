/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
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
import com.google.api.services.drive.model.Revision;
import java.util.List;

public final class RevisionList
extends GenericJson {
    @Key
    private String kind;
    @Key
    private String nextPageToken;
    @Key
    private List<Revision> revisions;

    static {
        Data.nullOf(Revision.class);
    }

    @Override
    public RevisionList clone() {
        return (RevisionList)super.clone();
    }

    public String getKind() {
        return this.kind;
    }

    public String getNextPageToken() {
        return this.nextPageToken;
    }

    public List<Revision> getRevisions() {
        return this.revisions;
    }

    @Override
    public RevisionList set(String string, Object object) {
        return (RevisionList)super.set(string, object);
    }

    public RevisionList setKind(String string) {
        this.kind = string;
        return this;
    }

    public RevisionList setNextPageToken(String string) {
        this.nextPageToken = string;
        return this;
    }

    public RevisionList setRevisions(List<Revision> list) {
        this.revisions = list;
        return this;
    }
}

