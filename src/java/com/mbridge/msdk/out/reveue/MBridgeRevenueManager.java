/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  com.mbridge.msdk.foundation.same.report.m
 *  com.mbridge.msdk.out.reveue.MBridgeRevenueParamsEntity
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.util.HashMap
 *  java.util.Map
 */
package com.mbridge.msdk.out.reveue;

import android.content.Context;
import com.mbridge.msdk.foundation.controller.b;
import com.mbridge.msdk.foundation.same.report.l;
import com.mbridge.msdk.foundation.same.report.m;
import com.mbridge.msdk.out.reveue.MBridgeRevenueParamsEntity;
import java.util.HashMap;
import java.util.Map;

public class MBridgeRevenueManager {
    public static void track(Context context, MBridgeRevenueParamsEntity mBridgeRevenueParamsEntity) {
        if (b.d().g() == null) {
            b.d().b(context);
        }
        try {
            HashMap hashMap = new HashMap();
            hashMap.put((Object)"name", (Object)mBridgeRevenueParamsEntity.getMediationName());
            m.a().b("m_start_ad_rev", "roas", "", "", (Map)hashMap);
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        l.a().a(mBridgeRevenueParamsEntity.getReportData());
    }
}

