/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  com.ironsource.mediationsdk.IronSource
 *  com.ironsource.mediationsdk.IronSource$AD_UNIT
 *  com.ironsource.mediationsdk.logger.IronLog
 *  com.ironsource.mediationsdk.model.f
 *  com.ironsource.mediationsdk.server.a
 *  com.ironsource.mediationsdk.utils.IronSourceUtils
 *  com.ironsource.mediationsdk.utils.b
 *  com.ironsource.mediationsdk.utils.h
 *  com.ironsource.mediationsdk.y
 *  com.ironsource.mediationsdk.z
 *  com.ironsource.sdk.a.g
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.List
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.json.JSONObject
 */
package com.ironsource.mediationsdk.impressionData;

import android.content.Context;
import com.ironsource.environment.ContextProvider;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.model.f;
import com.ironsource.mediationsdk.server.HttpFunctions;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import com.ironsource.mediationsdk.utils.b;
import com.ironsource.mediationsdk.utils.h;
import com.ironsource.mediationsdk.y;
import com.ironsource.mediationsdk.z;
import com.ironsource.sdk.a.g;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

@Metadata(d1={"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u0007\u001a\u00020\bH\u0002J\u0012\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0004H\u0016J*\u0010\f\u001a\u00020\n2\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e2\u0006\u0010\u0010\u001a\u00020\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016J\b\u0010\u0013\u001a\u00020\nH\u0016J\u0016\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0017"}, d2={"Lcom/ironsource/mediationsdk/impressionData/ExternalImpressionDataHandler;", "Lcom/ironsource/mediationsdk/utils/OnMediationInitializationListener;", "()V", "externalArmEventsUrl", "", "isExternalArmEventsEnabled", "", "buildClientParamsForRequest", "Lorg/json/JSONObject;", "onInitFailed", "", "reason", "onInitSuccess", "adUnits", "", "Lcom/ironsource/mediationsdk/IronSource$AD_UNIT;", "revived", "configurations", "Lcom/ironsource/mediationsdk/model/Configurations;", "onStillInProgressAfter15Secs", "setAdRevenueData", "dataSource", "impressionData", "mediationsdk_release"}, k=1, mv={1, 7, 1}, xi=48)
public final class a
implements h {
    private boolean a = true;
    private String b = "https://outcome-arm-ext-med-ext.sonic-us.supersonicads.com/aemData";

    public final void a(String string2) {
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void a(String string2, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter((Object)string2, (String)"dataSource");
        Intrinsics.checkNotNullParameter((Object)jSONObject, (String)"impressionData");
        if (!this.a) {
            IronLog.INTERNAL.verbose("disabled from server");
            return;
        }
        try {
            String string3;
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("deviceOS", (Object)"android");
            Context context = ContextProvider.getInstance().getApplicationContext();
            if (context != null) {
                jSONObject2.put("deviceType", (Object)IronSourceUtils.getDeviceType((Context)context));
                y y2 = IronSourceUtils.getIronSourceAdvId((Context)context);
                if (y2 != null) {
                    jSONObject2.put("advId", (Object)y2.a);
                    jSONObject2.put("advIdType", (Object)y2.b);
                }
            }
            if ((string3 = z.a().g) != null) {
                jSONObject2.put("applicationKey", (Object)string3);
            }
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.putOpt("externalMediationSource", (Object)string2);
            jSONObject3.putOpt("externalMediationData", (Object)jSONObject);
            jSONObject3.putOpt("clientParams", (Object)jSONObject2);
            IronLog ironLog = IronLog.API;
            StringBuilder stringBuilder = new StringBuilder("impressionData: ");
            stringBuilder.append((Object)jSONObject3);
            ironLog.info(stringBuilder.toString());
            HttpFunctions.sendPostRequest(this.b, jSONObject3.toString(), new com.ironsource.mediationsdk.server.a(){

                public final void a(boolean bl) {
                    if (!bl) {
                        IronLog.API.error("failed to send impression data");
                    }
                }
            });
            return;
        }
        catch (Exception exception) {
            IronLog ironLog = IronLog.API;
            StringBuilder stringBuilder = new StringBuilder("exception ");
            stringBuilder.append(exception.getMessage());
            stringBuilder.append(" sending impression data");
            ironLog.error(stringBuilder.toString());
            exception.printStackTrace();
            return;
        }
    }

    public final void a(List<IronSource.AD_UNIT> list, boolean bl, f f2) {
        if (f2 != null) {
            g g2 = f2.b;
            b b2 = g2 != null ? g2.f() : null;
            Intrinsics.checkNotNull((Object)b2);
            this.a = b2.a;
            this.b = f2.b.f().b;
        }
    }

    public final void c() {
    }

}

