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
import com.google.api.services.drive.model.TeamDrive;
import java.util.List;

public final class TeamDriveList
extends GenericJson {
    @Key
    private String kind;
    @Key
    private String nextPageToken;
    @Key
    private List<TeamDrive> teamDrives;

    static {
        Data.nullOf(TeamDrive.class);
    }

    @Override
    public TeamDriveList clone() {
        return (TeamDriveList)super.clone();
    }

    public String getKind() {
        return this.kind;
    }

    public String getNextPageToken() {
        return this.nextPageToken;
    }

    public List<TeamDrive> getTeamDrives() {
        return this.teamDrives;
    }

    @Override
    public TeamDriveList set(String string, Object object) {
        return (TeamDriveList)super.set(string, object);
    }

    public TeamDriveList setKind(String string) {
        this.kind = string;
        return this;
    }

    public TeamDriveList setNextPageToken(String string) {
        this.nextPageToken = string;
        return this;
    }

    public TeamDriveList setTeamDrives(List<TeamDrive> list) {
        this.teamDrives = list;
        return this;
    }
}

