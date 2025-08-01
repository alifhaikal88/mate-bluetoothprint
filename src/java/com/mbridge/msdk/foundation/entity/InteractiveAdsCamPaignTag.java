/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.io.Serializable
 *  java.lang.Object
 *  java.lang.String
 */
package com.mbridge.msdk.foundation.entity;

import com.mbridge.msdk.system.NoProGuard;
import java.io.Serializable;

public class InteractiveAdsCamPaignTag
implements NoProGuard,
Serializable {
    private long campaignCreateTime;
    private String id;
    private int isClick;
    private int resourceType;

    public InteractiveAdsCamPaignTag() {
    }

    public InteractiveAdsCamPaignTag(String string, int n2, long l2, int n3) {
        this.id = string;
        this.resourceType = n2;
        this.campaignCreateTime = l2;
        this.isClick = n3;
    }

    public long getCampaignCreateTime() {
        return this.campaignCreateTime;
    }

    public String getId() {
        return this.id;
    }

    public int getIsClick() {
        return this.isClick;
    }

    public int getResourceType() {
        return this.resourceType;
    }

    public void setCampaignCreateTime(long l2) {
        this.campaignCreateTime = l2;
    }

    public void setId(String string) {
        this.id = string;
    }

    public void setIsClick(int n2) {
        this.isClick = n2;
    }

    public void setResourceType(int n2) {
        this.resourceType = n2;
    }
}

