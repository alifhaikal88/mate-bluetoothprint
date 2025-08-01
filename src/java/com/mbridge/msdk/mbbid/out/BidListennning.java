/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.mbbid.out.BidResponsed
 *  java.lang.Object
 *  java.lang.String
 */
package com.mbridge.msdk.mbbid.out;

import com.mbridge.msdk.mbbid.out.BidResponsed;

public interface BidListennning {
    public void onFailed(String var1);

    public void onSuccessed(BidResponsed var1);
}

