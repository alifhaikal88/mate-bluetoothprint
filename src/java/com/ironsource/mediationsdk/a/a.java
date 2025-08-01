/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.ironsource.mediationsdk.demandOnly.q
 *  com.ironsource.mediationsdk.demandOnly.q$a
 *  com.ironsource.mediationsdk.demandOnly.q$b
 *  java.lang.Object
 *  java.lang.String
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.json.JSONObject
 */
package com.ironsource.mediationsdk.a;

import com.ironsource.mediationsdk.demandOnly.q;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

@Metadata(d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001:\u0001\u0006J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&\u00a8\u0006\u0007"}, d2={"Lcom/ironsource/mediationsdk/auction/AuctionDataInstances;", "", "getPlumbus", "Lcom/ironsource/mediationsdk/demandOnly/Plumbus;", "instanceId", "", "Base", "mediationsdk_release"}, k=1, mv={1, 7, 1}, xi=48)
public interface a {
    public q a(String var1);

    @Metadata(d1={"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u0011\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\t"}, d2={"Lcom/ironsource/mediationsdk/auction/AuctionDataInstances$Base;", "Lcom/ironsource/mediationsdk/auction/AuctionDataInstances;", "instances", "Lorg/json/JSONObject;", "(Lorg/json/JSONObject;)V", "getPlumbus", "Lcom/ironsource/mediationsdk/demandOnly/Plumbus;", "instanceId", "", "mediationsdk_release"}, k=1, mv={1, 7, 1}, xi=48)
    public static final class a
    implements a {
        private final JSONObject a;

        public a() {
            this(null, 1);
        }

        public a(JSONObject jSONObject) {
            this.a = jSONObject;
        }

        private /* synthetic */ a(JSONObject jSONObject, int n2) {
            this(new JSONObject());
        }

        /*
         * Enabled force condition propagation
         * Lifted jumps to return sites
         */
        @Override
        public final q a(String string2) {
            q.b b2;
            Intrinsics.checkNotNullParameter((Object)string2, (String)"instanceId");
            JSONObject jSONObject = this.a;
            JSONObject jSONObject2 = jSONObject != null ? jSONObject.optJSONObject(string2) : null;
            String string3 = null;
            if (jSONObject2 != null) {
                string3 = jSONObject2.optString("plumbus");
            }
            if (string3 != null) {
                b2 = new q.a(string3);
                do {
                    return (q)b2;
                    break;
                } while (true);
            }
            b2 = new q.b();
            return (q)b2;
        }
    }

}

