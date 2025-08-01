/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.ironsource.mediationsdk.demandOnly.ISDemandOnlyBannerListener
 *  com.ironsource.mediationsdk.demandOnly.l
 *  com.ironsource.mediationsdk.demandOnly.l$a
 *  com.ironsource.mediationsdk.logger.IronSourceError
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 */
package com.ironsource.mediationsdk.demandOnly;

import com.ironsource.mediationsdk.demandOnly.ISDemandOnlyBannerListener;
import com.ironsource.mediationsdk.demandOnly.l;
import com.ironsource.mediationsdk.logger.IronSourceError;

public final class a
extends l.a<ISDemandOnlyBannerListener> {
    public final void a(String string2, IronSourceError ironSourceError) {
        ISDemandOnlyBannerListener iSDemandOnlyBannerListener = (ISDemandOnlyBannerListener)this.a();
        Runnable runnable = new Runnable(this, string2, ironSourceError, iSDemandOnlyBannerListener){
            private /* synthetic */ String a;
            private /* synthetic */ IronSourceError b;
            private /* synthetic */ ISDemandOnlyBannerListener c;
            private /* synthetic */ a d;
            {
                this.d = a2;
                this.a = string2;
                this.b = ironSourceError;
                this.c = iSDemandOnlyBannerListener;
            }

            public final void run() {
                String string2 = this.a;
                StringBuilder stringBuilder = new StringBuilder("onBannerAdLoadFailed() error = ");
                stringBuilder.append(this.b.getErrorMessage());
                a.a((String)string2, (String)stringBuilder.toString());
                ISDemandOnlyBannerListener iSDemandOnlyBannerListener = this.c;
                if (iSDemandOnlyBannerListener != null) {
                    iSDemandOnlyBannerListener.onBannerAdLoadFailed(this.a, this.b);
                }
            }
        };
        boolean bl = iSDemandOnlyBannerListener != null;
        a.a((Runnable)runnable, (boolean)bl);
    }

}

