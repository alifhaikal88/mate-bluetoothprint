/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.api.client.googleapis.services.json.AbstractGoogleJsonClientRequest
 *  java.io.IOException
 *  java.lang.String
 */
package com.google.api.services.drive;

import com.google.api.client.googleapis.services.json.AbstractGoogleJsonClientRequest;
import com.google.api.client.googleapis.services.json.CommonGoogleJsonClientRequestInitializer;
import com.google.api.services.drive.DriveRequest;
import java.io.IOException;

public class DriveRequestInitializer
extends CommonGoogleJsonClientRequestInitializer {
    public DriveRequestInitializer() {
    }

    public DriveRequestInitializer(String string) {
        super(string);
    }

    public DriveRequestInitializer(String string, String string2) {
        super(string, string2);
    }

    protected void initializeDriveRequest(DriveRequest<?> driveRequest) throws IOException {
    }

    @Override
    public final void initializeJsonRequest(AbstractGoogleJsonClientRequest<?> abstractGoogleJsonClientRequest) throws IOException {
        super.initializeJsonRequest(abstractGoogleJsonClientRequest);
        this.initializeDriveRequest((DriveRequest)abstractGoogleJsonClientRequest);
    }
}

