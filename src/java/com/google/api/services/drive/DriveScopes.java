/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Collections
 *  java.util.HashSet
 *  java.util.Set
 */
package com.google.api.services.drive;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

public class DriveScopes {
    public static final String DRIVE = "https://www.googleapis.com/auth/drive";
    public static final String DRIVE_APPDATA = "https://www.googleapis.com/auth/drive.appdata";
    public static final String DRIVE_FILE = "https://www.googleapis.com/auth/drive.file";
    public static final String DRIVE_METADATA = "https://www.googleapis.com/auth/drive.metadata";
    public static final String DRIVE_METADATA_READONLY = "https://www.googleapis.com/auth/drive.metadata.readonly";
    public static final String DRIVE_PHOTOS_READONLY = "https://www.googleapis.com/auth/drive.photos.readonly";
    public static final String DRIVE_READONLY = "https://www.googleapis.com/auth/drive.readonly";
    public static final String DRIVE_SCRIPTS = "https://www.googleapis.com/auth/drive.scripts";

    private DriveScopes() {
    }

    public static Set<String> all() {
        HashSet hashSet = new HashSet();
        hashSet.add((Object)DRIVE);
        hashSet.add((Object)DRIVE_APPDATA);
        hashSet.add((Object)DRIVE_FILE);
        hashSet.add((Object)DRIVE_METADATA);
        hashSet.add((Object)DRIVE_METADATA_READONLY);
        hashSet.add((Object)DRIVE_PHOTOS_READONLY);
        hashSet.add((Object)DRIVE_READONLY);
        hashSet.add((Object)DRIVE_SCRIPTS);
        return Collections.unmodifiableSet((Set)hashSet);
    }
}

