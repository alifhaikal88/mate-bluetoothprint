/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.foundation.download.database.IDatabaseHelper
 *  com.mbridge.msdk.foundation.download.resource.MBResourceManager
 *  com.mbridge.msdk.foundation.download.resource.ResourceConfig
 *  java.lang.Object
 *  java.lang.String
 */
package com.mbridge.msdk.foundation.download.resource;

import com.mbridge.msdk.foundation.download.database.IDatabaseHelper;
import com.mbridge.msdk.foundation.download.resource.MBResourceManager;
import com.mbridge.msdk.foundation.download.resource.ResourceConfig;

interface IResourceStrategy {
    public String getResourceStrategyName();

    public void processResource(MBResourceManager var1, IDatabaseHelper var2, ResourceConfig var3);
}

