/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.foundation.same.net.f.a
 *  java.lang.String
 *  org.json.JSONObject
 */
package com.mbridge.msdk.mbbid.common.b;

import com.mbridge.msdk.foundation.same.net.a.a;
import com.mbridge.msdk.foundation.same.net.e.c;
import com.mbridge.msdk.foundation.same.net.f;
import com.mbridge.msdk.foundation.same.net.k;
import com.mbridge.msdk.mbbid.common.BidResponsedEx;
import org.json.JSONObject;

public abstract class b
extends f<JSONObject> {
    private static final String a = "b";

    public b(String string, String string2) {
        this.unitId = string2;
        this.placementId = string;
    }

    public abstract void a(int var1, String var2);

    public abstract void a(BidResponsedEx var1);

    @Override
    public void onError(a a2) {
        this.a(a2.a, com.mbridge.msdk.foundation.same.net.f.a.a((a)a2));
    }

    @Override
    public void onSuccess(k<JSONObject> k2) {
        super.onSuccess(k2);
        if (k2 != null && k2.c != null) {
            JSONObject jSONObject = (JSONObject)k2.a;
            int n2 = jSONObject.optInt("status");
            if (200 == n2) {
                BidResponsedEx bidResponsedEx = BidResponsedEx.parseBidResponsedEx(jSONObject.optJSONObject("data"), this.unitId);
                if (bidResponsedEx != null) {
                    this.a(bidResponsedEx);
                    return;
                }
                this.a(n2, jSONObject.optString("msg"));
                return;
            }
            this.a(n2, jSONObject.optString("msg"));
        }
    }
}

