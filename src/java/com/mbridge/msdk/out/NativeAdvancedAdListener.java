/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 */
package com.mbridge.msdk.out;

import com.mbridge.msdk.out.MBridgeIds;

public interface NativeAdvancedAdListener {
    public void closeFullScreen(MBridgeIds var1);

    public void onClick(MBridgeIds var1);

    public void onClose(MBridgeIds var1);

    public void onLeaveApp(MBridgeIds var1);

    public void onLoadFailed(MBridgeIds var1, String var2);

    public void onLoadSuccessed(MBridgeIds var1);

    public void onLogImpression(MBridgeIds var1);

    public void showFullScreen(MBridgeIds var1);
}

