/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.f.a
 *  com.mbridge.msdk.out.MBSplashLoadListener
 *  com.mbridge.msdk.out.MBridgeIds
 *  java.lang.Object
 *  java.lang.String
 */
package com.mbridge.msdk.out;

import com.mbridge.msdk.f.a;
import com.mbridge.msdk.out.MBSplashLoadListener;
import com.mbridge.msdk.out.MBridgeIds;

public abstract class MBSplashLoadWithCodeListener
implements MBSplashLoadListener {
    public void onLoadFailed(MBridgeIds mBridgeIds, String string2, int n2) {
        this.onLoadFailedWithCode(mBridgeIds, a.a((int)5000, (String)string2), string2, n2);
    }

    public abstract void onLoadFailedWithCode(MBridgeIds var1, int var2, String var3, int var4);
}

