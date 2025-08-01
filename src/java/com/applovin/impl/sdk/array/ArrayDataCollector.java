/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Bundle
 *  com.applovin.array.apphub.aidl.IAppHubService
 *  com.applovin.impl.sdk.o
 *  java.lang.Boolean
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 */
package com.applovin.impl.sdk.array;

import android.os.Bundle;
import com.applovin.array.apphub.aidl.IAppHubService;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.y;

public class ArrayDataCollector {
    private static final String TAG = "ArrayService";
    private final y logger;
    private final o sdk;

    public ArrayDataCollector(o o2) {
        this.sdk = o2;
        this.logger = o2.F();
    }

    public long collectAppHubVersionCode(IAppHubService iAppHubService) {
        try {
            long l2 = iAppHubService.getAppHubVersionCode();
            return l2;
        }
        catch (Throwable throwable) {
            if (y.a()) {
                this.logger.b(TAG, "Failed to collect version code", throwable);
            }
            return -1L;
        }
    }

    public Boolean collectDirectDownloadEnabled(IAppHubService iAppHubService) {
        try {
            Boolean bl = iAppHubService.getEnabledFeatures().getBoolean("DIRECT_DOWNLOAD");
            return bl;
        }
        catch (Throwable throwable) {
            if (y.a()) {
                this.logger.b(TAG, "Failed to collect enabled features", throwable);
            }
            return null;
        }
    }

    public String collectRandomUserToken(IAppHubService iAppHubService) {
        try {
            String string = iAppHubService.getRandomUserToken();
            return string;
        }
        catch (Throwable throwable) {
            if (y.a()) {
                this.logger.b(TAG, "Failed to collect random user token", throwable);
            }
            return null;
        }
    }
}

