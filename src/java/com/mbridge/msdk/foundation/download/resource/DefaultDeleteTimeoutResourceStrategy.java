/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.foundation.download.database.IDatabaseHelper
 *  com.mbridge.msdk.foundation.download.resource.MBResourceManager
 *  com.mbridge.msdk.foundation.download.resource.ResourceConfig
 *  com.mbridge.msdk.foundation.download.resource.ResourceStrategy
 *  java.lang.String
 */
package com.mbridge.msdk.foundation.download.resource;

import com.mbridge.msdk.foundation.download.database.IDatabaseHelper;
import com.mbridge.msdk.foundation.download.resource.MBResourceManager;
import com.mbridge.msdk.foundation.download.resource.ResourceConfig;
import com.mbridge.msdk.foundation.download.resource.ResourceStrategy;

public class DefaultDeleteTimeoutResourceStrategy
extends ResourceStrategy {
    public String getResourceStrategyName() {
        return "DefaultDeleteTimeoutResourceStrategy";
    }

    public void processResource(MBResourceManager mBResourceManager, IDatabaseHelper iDatabaseHelper, ResourceConfig resourceConfig) {
    }
}

