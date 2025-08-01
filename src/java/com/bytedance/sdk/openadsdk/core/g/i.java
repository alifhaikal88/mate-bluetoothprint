/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.view.View
 */
package com.bytedance.sdk.openadsdk.core.g;

import android.view.View;
import com.bytedance.sdk.openadsdk.core.g.g;
import com.iab.omid.library.bytedance2.adsession.AdEvents;
import com.iab.omid.library.bytedance2.adsession.AdSession;
import com.iab.omid.library.bytedance2.adsession.media.InteractionType;
import com.iab.omid.library.bytedance2.adsession.media.MediaEvents;
import com.iab.omid.library.bytedance2.adsession.media.PlayerState;
import com.iab.omid.library.bytedance2.adsession.media.Position;
import com.iab.omid.library.bytedance2.adsession.media.VastProperties;

public class i
extends g {
    private final MediaEvents e;
    private boolean f;

    public i(AdSession adSession, AdEvents adEvents, View view, MediaEvents mediaEvents) {
        super(adSession, adEvents, view);
        this.e = mediaEvents;
    }

    @Override
    public void a(float f2, boolean bl) {
        if (!this.a()) {
            return;
        }
        MediaEvents mediaEvents = this.e;
        float f3 = bl ? 0.0f : 1.0f;
        mediaEvents.start(f2, f3);
    }

    @Override
    public void a(boolean bl) {
        this.f = bl;
        this.b(12);
    }

    @Override
    public void a(boolean bl, float f2) {
        this.d = bl ? VastProperties.createVastPropertiesForSkippableMedia(f2, true, Position.STANDALONE) : VastProperties.createVastPropertiesForNonSkippableMedia(true, Position.STANDALONE);
        this.a(2);
    }

    @Override
    public void b(int n2) {
        if (!this.a()) {
            return;
        }
        switch (n2) {
            default: {
                return;
            }
            case 13: {
                this.e.adUserInteraction(InteractionType.CLICK);
                return;
            }
            case 12: {
                MediaEvents mediaEvents = this.e;
                float f2 = this.f ? 0.0f : 1.0f;
                mediaEvents.volumeChange(f2);
                return;
            }
            case 11: {
                this.e.playerStateChange(PlayerState.NORMAL);
                return;
            }
            case 10: {
                this.e.playerStateChange(PlayerState.FULLSCREEN);
                return;
            }
            case 9: {
                this.e.complete();
                return;
            }
            case 8: {
                this.e.thirdQuartile();
                return;
            }
            case 7: {
                this.e.midpoint();
                return;
            }
            case 6: {
                this.e.firstQuartile();
                return;
            }
            case 5: {
                this.e.bufferFinish();
                return;
            }
            case 4: {
                this.e.bufferStart();
                return;
            }
            case 2: 
            case 14: {
                this.e.skipped();
                return;
            }
            case 1: {
                this.e.resume();
                return;
            }
            case 0: 
        }
        this.e.pause();
    }
}

