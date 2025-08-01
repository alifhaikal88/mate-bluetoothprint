/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.out.Campaign
 *  java.lang.Object
 *  java.lang.String
 */
package com.mbridge.msdk.out;

import com.mbridge.msdk.out.Campaign;

public interface OnMBMediaViewListenerPlus {
    public void onEnterFullscreen();

    public void onExitFullscreen();

    public void onFinishRedirection(Campaign var1, String var2);

    public void onRedirectionFailed(Campaign var1, String var2);

    public void onStartRedirection(Campaign var1, String var2);

    public void onVideoAdClicked(Campaign var1);

    public void onVideoComplete();

    public void onVideoStart();
}

