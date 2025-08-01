/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  java.lang.Object
 *  java.lang.String
 *  java.util.ArrayList
 *  java.util.Collection
 *  java.util.List
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.json.JSONObject
 */
package com.ironsource.environment.a;

import android.content.Context;
import com.ironsource.environment.ContextProvider;
import com.ironsource.environment.a.a;
import com.ironsource.environment.c.a;
import com.ironsource.environment.c.c;
import com.ironsource.environment.c.d;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

@Metadata(d1={"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u0004J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH\u0002J\u0006\u0010\u000e\u001a\u00020\fR\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001e\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0006j\b\u0012\u0004\u0012\u00020\u0007`\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000f"}, d2={"Lcom/ironsource/environment/auction/AuctionProvider;", "", "adUnit", "Lcom/ironsource/environment/globaldata/GlobalDataConstants$AdUnit;", "(Lcom/ironsource/environment/globaldata/GlobalDataConstants$AdUnit;)V", "mAuctionKeyList", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "mGlobalDataReader", "Lcom/ironsource/environment/globaldata/GlobalDataReader;", "formatDataMetaData", "Lorg/json/JSONObject;", "tokenData", "getAuctionData", "environment_release"}, k=1, mv={1, 7, 1}, xi=48)
public final class b {
    private final a.a a;
    private final ArrayList<String> b;
    private final c c;

    public b(a.a a2) {
        this.a = a2;
        this.b = new ArrayList((Collection)new a().a);
        this.c = new c();
    }

    public final JSONObject a() {
        JSONObject jSONObject;
        JSONObject jSONObject2;
        a.a a2 = this.a;
        if (a2 != null) {
            c c2 = this.c;
            List list = (List)this.b;
            Object[] arrobject = new String[list.size()];
            jSONObject = c.a(c2.a(ContextProvider.getInstance().getApplicationContext(), a2), (String[])list.toArray(arrobject));
        } else {
            jSONObject = null;
        }
        if (jSONObject == null) {
            jSONObject = this.c.a((List<String>)((List)this.b));
            Intrinsics.checkNotNullExpressionValue((Object)jSONObject, (String)"mGlobalDataReader.getDataByKeys(mAuctionKeyList)");
        }
        if ((jSONObject2 = d.a(jSONObject.optJSONObject("md"))) != null) {
            jSONObject.put("md", (Object)jSONObject2);
        }
        return jSONObject;
    }
}

