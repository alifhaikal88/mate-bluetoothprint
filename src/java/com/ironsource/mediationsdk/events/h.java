/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.ironsource.mediationsdk.events.b
 *  java.lang.String
 *  java.util.ArrayList
 *  kotlin.Metadata
 */
package com.ironsource.mediationsdk.events;

import com.ironsource.environment.c.a;
import com.ironsource.mediationsdk.events.b;
import java.util.ArrayList;
import kotlin.Metadata;

@Metadata(d1={"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0014J\u0012\u0010\u0007\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0014J\b\u0010\n\u001a\u00020\u000bH\u0014J\u0012\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\tH\u0014J\u0018\u0010\u000f\u001a\u00020\u000b2\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0011H\u0014J\u0012\u0010\u0012\u001a\u00020\u000b2\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0014J\u0012\u0010\u0013\u001a\u00020\r2\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0014J\u0012\u0010\u0014\u001a\u00020\r2\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0014J\u0012\u0010\u0015\u001a\u00020\r2\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0014J\u0012\u0010\u0016\u001a\u00020\r2\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0014\u00a8\u0006\u0017"}, d2={"Lcom/ironsource/mediationsdk/events/PixelEventsManager;", "Lcom/ironsource/mediationsdk/events/BaseEventsManager;", "()V", "getCurrentPlacement", "", "eventId", "", "getSessionDepth", "event", "Lcom/ironsource/eventsmodule/EventData;", "initConnectivitySensitiveEventsSet", "", "isTriggerEvent", "", "currentEvent", "saveCombinedEventListInCaseOfError", "combinedEventList", "Ljava/util/ArrayList;", "setCurrentPlacement", "shouldAddConnectionType", "shouldAddSessionDepth", "shouldExtractCurrentPlacement", "shouldIncludeCurrentPlacement", "mediationsdk_release"}, k=1, mv={1, 7, 1}, xi=48)
public final class h
extends b {
    public static final h x;

    static {
        h h2;
        x = h2 = new h();
        h2.s = "outcome";
        h2.r = 0;
        h2.t = "PXL";
        h2.a();
    }

    private h() {
    }

    protected final void a(ArrayList<a> arrayList) {
    }

    protected final void c() {
    }

    protected final boolean c(a a2) {
        return false;
    }

    protected final String d(int n2) {
        return "";
    }

    protected final boolean d(a a2) {
        return true;
    }

    protected final int e(a a2) {
        return 1;
    }

    protected final boolean f(a a2) {
        return false;
    }

    protected final boolean g(a a2) {
        return false;
    }
}

