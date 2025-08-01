/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Map
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 */
package com.ironsource.sdk.a;

import com.ironsource.sdk.a.b;
import com.ironsource.sdk.a.f;
import com.ironsource.sdk.a.h;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J$\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH\u0016\u00a8\u0006\u000b"}, d2={"Lcom/ironsource/sdk/Events/ISNEventTrackerWrapper;", "Lcom/ironsource/sdk/Events/ISNEventTrackerInterface;", "()V", "logEvent", "", "event", "Lcom/ironsource/sdk/Events/SDK5Events$Event;", "params", "", "", "", "sdk5_release"}, k=1, mv={1, 7, 1}, xi=48)
public final class c
implements b {
    @Override
    public final void a(h.a a2, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"event");
        Intrinsics.checkNotNullParameter(map, (String)"params");
        f.a(a2, map);
    }
}

