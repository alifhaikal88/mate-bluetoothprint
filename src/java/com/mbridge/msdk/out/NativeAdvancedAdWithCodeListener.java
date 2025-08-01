/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 */
package com.mbridge.msdk.out;

import com.mbridge.msdk.f.a;
import com.mbridge.msdk.out.MBridgeIds;
import com.mbridge.msdk.out.NativeAdvancedAdListener;

public abstract class NativeAdvancedAdWithCodeListener
implements NativeAdvancedAdListener {
    @Override
    public void onLoadFailed(MBridgeIds mBridgeIds, String string2) {
        this.onLoadFailedWithCode(mBridgeIds, a.a(6000, string2), string2);
    }

    public abstract void onLoadFailedWithCode(MBridgeIds var1, int var2, String var3);
}

