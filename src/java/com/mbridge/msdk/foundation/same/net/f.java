/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.foundation.entity.h
 *  com.mbridge.msdk.foundation.same.net.f.c
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  org.json.JSONObject
 */
package com.mbridge.msdk.foundation.same.net;

import com.mbridge.msdk.foundation.controller.b;
import com.mbridge.msdk.foundation.entity.h;
import com.mbridge.msdk.foundation.same.net.a.a;
import com.mbridge.msdk.foundation.same.net.e;
import com.mbridge.msdk.foundation.same.net.f.c;
import com.mbridge.msdk.foundation.same.net.k;
import com.mbridge.msdk.foundation.tools.aa;
import org.json.JSONObject;

public class f<T>
implements e<T> {
    public int adType = 0;
    private com.mbridge.msdk.foundation.same.report.a.a mRequestTime = null;
    public String placementId = "";
    private long startTime;
    public String unitId = "";

    public void calcRequestTime(long l2) {
        com.mbridge.msdk.foundation.same.report.a.a a2;
        this.mRequestTime = a2 = new com.mbridge.msdk.foundation.same.report.a.a(new h());
        a2.b(this.unitId);
        this.mRequestTime.a(1);
        com.mbridge.msdk.foundation.same.report.a.a a3 = this.mRequestTime;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(l2 - this.startTime);
        stringBuilder.append("");
        a3.a(stringBuilder.toString());
    }

    @Override
    public void onCancel() {
    }

    @Override
    public void onError(a a2) {
    }

    @Override
    public void onFinish() {
    }

    @Override
    public void onNetworking() {
    }

    @Override
    public void onPreExecute() {
        this.startTime = System.currentTimeMillis();
    }

    @Override
    public void onProgressChange(long l2, long l3) {
    }

    @Override
    public void onRetry() {
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void onSuccess(k<T> k2) {
        try {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(b.d().h());
            stringBuilder.append("_");
            stringBuilder.append(this.placementId);
            stringBuilder.append("_");
            stringBuilder.append(this.unitId);
            stringBuilder.append("_");
            stringBuilder.append(this.adType);
            String string = stringBuilder.toString();
            boolean bl = k2.a instanceof JSONObject;
            if (bl) {
                int n2 = ((JSONObject)k2.a).optInt("status");
                String string2 = ((JSONObject)k2.a).toString();
                c.a().a(string, n2, string2, System.currentTimeMillis());
            }
            if (!(k2.a instanceof String)) return;
            int n3 = new JSONObject((String)k2.a).optInt("status");
            String string3 = (String)k2.a;
            c.a().a(string, n3, string3, System.currentTimeMillis());
            return;
        }
        catch (Exception exception) {
            aa.d("Listener", exception.getMessage());
        }
    }

    public void saveHbState(int n2) {
        com.mbridge.msdk.foundation.same.report.a.a a2 = this.mRequestTime;
        if (a2 != null) {
            a2.c(n2);
        }
    }

    public void saveRequestTime(int n2) {
        com.mbridge.msdk.foundation.same.report.a.a a2 = this.mRequestTime;
        if (a2 != null) {
            a2.b(n2);
            this.mRequestTime.a();
        }
    }

    public void setAdType(int n2) {
        this.adType = n2;
    }

    public void setPlacementId(String string) {
        this.placementId = string;
    }

    public void setUnitId(String string) {
        this.unitId = string;
    }
}

