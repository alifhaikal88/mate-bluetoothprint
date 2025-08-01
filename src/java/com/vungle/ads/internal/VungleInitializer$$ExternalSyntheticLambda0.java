/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  com.vungle.ads.internal.VungleInitializer
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  kotlin.Lazy
 */
package com.vungle.ads.internal;

import android.content.Context;
import com.vungle.ads.InitializationListener;
import com.vungle.ads.internal.VungleInitializer;
import kotlin.Lazy;

public final class VungleInitializer$$ExternalSyntheticLambda0
implements Runnable {
    public final /* synthetic */ Context f$0;
    public final /* synthetic */ String f$1;
    public final /* synthetic */ VungleInitializer f$2;
    public final /* synthetic */ InitializationListener f$3;
    public final /* synthetic */ Lazy f$4;

    public /* synthetic */ VungleInitializer$$ExternalSyntheticLambda0(Context context, String string, VungleInitializer vungleInitializer, InitializationListener initializationListener, Lazy lazy) {
        this.f$0 = context;
        this.f$1 = string;
        this.f$2 = vungleInitializer;
        this.f$3 = initializationListener;
        this.f$4 = lazy;
    }

    public final void run() {
        VungleInitializer.$r8$lambda$s9b01TaS6LHLtnK61pkg0lyDxks((Context)this.f$0, (String)this.f$1, (VungleInitializer)this.f$2, (InitializationListener)this.f$3, (Lazy)this.f$4);
    }
}

