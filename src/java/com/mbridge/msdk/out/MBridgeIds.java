/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  java.io.Serializable
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 */
package com.mbridge.msdk.out;

import android.text.TextUtils;
import com.mbridge.msdk.system.NoProGuard;
import java.io.Serializable;

public class MBridgeIds
implements NoProGuard,
Serializable {
    private String bidToken = "";
    private boolean isCache = false;
    private String localRequestId;
    private String placementId;
    private String unitId;

    public MBridgeIds() {
    }

    public MBridgeIds(String string, String string2) {
        this.placementId = string;
        this.unitId = string2;
    }

    public String getBidToken() {
        if (TextUtils.isEmpty((CharSequence)this.bidToken)) {
            this.bidToken = "";
        }
        return this.bidToken;
    }

    public String getLocalRequestId() {
        return this.localRequestId;
    }

    public String getPlacementId() {
        return this.placementId;
    }

    public String getUnitId() {
        return this.unitId;
    }

    public boolean isCache() {
        return this.isCache;
    }

    public void setBidToken(String string) {
        this.bidToken = string;
    }

    public void setCache(boolean bl) {
        this.isCache = bl;
    }

    public void setLocalRequestId(String string) {
        this.localRequestId = string;
    }

    public void setPlacementId(String string) {
        this.placementId = string;
    }

    public void setUnitId(String string) {
        this.unitId = string;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("MBridgeIds{placementId='");
        stringBuilder.append(this.placementId);
        stringBuilder.append('\'');
        stringBuilder.append(", unitId='");
        stringBuilder.append(this.unitId);
        stringBuilder.append('\'');
        stringBuilder.append(", bidToken='");
        stringBuilder.append(this.bidToken);
        stringBuilder.append('\'');
        stringBuilder.append(", localRequestId='");
        stringBuilder.append(this.localRequestId);
        stringBuilder.append('\'');
        stringBuilder.append('}');
        return stringBuilder.toString();
    }
}

