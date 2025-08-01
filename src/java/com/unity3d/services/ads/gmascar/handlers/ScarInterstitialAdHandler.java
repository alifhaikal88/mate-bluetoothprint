/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.unity3d.scar.adapter.common.GMAEvent
 *  com.unity3d.scar.adapter.common.IScarInterstitialAdListenerWrapper
 *  com.unity3d.services.ads.gmascar.handlers.ScarAdHandlerBase
 *  com.unity3d.services.ads.gmascar.utils.GMAEventSender
 *  java.lang.Object
 *  java.lang.String
 */
package com.unity3d.services.ads.gmascar.handlers;

import com.unity3d.scar.adapter.common.GMAEvent;
import com.unity3d.scar.adapter.common.IScarInterstitialAdListenerWrapper;
import com.unity3d.scar.adapter.common.scarads.ScarAdMetadata;
import com.unity3d.services.ads.gmascar.handlers.ScarAdHandlerBase;
import com.unity3d.services.ads.gmascar.utils.GMAEventSender;
import com.unity3d.services.core.misc.EventSubject;

public class ScarInterstitialAdHandler
extends ScarAdHandlerBase
implements IScarInterstitialAdListenerWrapper {
    public ScarInterstitialAdHandler(ScarAdMetadata scarAdMetadata, EventSubject<GMAEvent> eventSubject, GMAEventSender gMAEventSender) {
        super(scarAdMetadata, eventSubject, gMAEventSender);
    }

    public void onAdClosed() {
        if (!this._eventSubject.eventQueueIsEmpty()) {
            this.onAdSkipped();
        }
        super.onAdClosed();
    }

    public void onAdFailedToShow(int n2, String string) {
        GMAEventSender gMAEventSender = this._gmaEventSender;
        GMAEvent gMAEvent = GMAEvent.INTERSTITIAL_SHOW_ERROR;
        Object[] arrobject = new Object[]{this._scarAdMetadata.getPlacementId(), this._scarAdMetadata.getQueryId(), string, n2};
        gMAEventSender.send(gMAEvent, arrobject);
    }

    public void onAdImpression() {
        this._gmaEventSender.send(GMAEvent.INTERSTITIAL_IMPRESSION_RECORDED, new Object[0]);
    }

    public void onAdLeftApplication() {
        this._gmaEventSender.send(GMAEvent.AD_LEFT_APPLICATION, new Object[0]);
    }

    public void onAdSkipped() {
        this._gmaEventSender.send(GMAEvent.AD_SKIPPED, new Object[0]);
    }
}

