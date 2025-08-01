/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.foundation.entity.CampaignEx
 *  java.lang.Object
 *  java.lang.String
 */
package com.mbridge.msdk.mbsignalcommon.mraid;

import com.mbridge.msdk.foundation.entity.CampaignEx;

public interface b {
    public void close();

    public void expand(String var1, boolean var2);

    public CampaignEx getMraidCampaign();

    public void open(String var1);

    public void unload();

    public void useCustomClose(boolean var1);
}

