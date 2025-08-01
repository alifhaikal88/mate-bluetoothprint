/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.vungle.ads.internal.VungleInitializer
 *  java.lang.Object
 *  java.lang.Runnable
 */
package com.vungle.ads.internal;

import com.vungle.ads.InitializationListener;
import com.vungle.ads.VungleError;
import com.vungle.ads.internal.VungleInitializer;

public final class VungleInitializer$$ExternalSyntheticLambda1
implements Runnable {
    public final /* synthetic */ InitializationListener f$0;
    public final /* synthetic */ VungleError f$1;

    public /* synthetic */ VungleInitializer$$ExternalSyntheticLambda1(InitializationListener initializationListener, VungleError vungleError) {
        this.f$0 = initializationListener;
        this.f$1 = vungleError;
    }

    public final void run() {
        VungleInitializer.$r8$lambda$QMkKuNnP_6TxzvZnMlTeWbeDBSY((InitializationListener)this.f$0, (VungleError)this.f$1);
    }
}

