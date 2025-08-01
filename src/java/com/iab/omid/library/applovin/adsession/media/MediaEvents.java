/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.iab.omid.library.applovin.adsession.a
 *  com.iab.omid.library.applovin.adsession.media.InteractionType
 *  com.iab.omid.library.applovin.internal.h
 *  com.iab.omid.library.applovin.utils.c
 *  com.iab.omid.library.applovin.utils.g
 *  java.lang.Float
 *  java.lang.IllegalArgumentException
 *  java.lang.Object
 *  java.lang.String
 *  org.json.JSONObject
 */
package com.iab.omid.library.applovin.adsession.media;

import com.iab.omid.library.applovin.adsession.AdSession;
import com.iab.omid.library.applovin.adsession.a;
import com.iab.omid.library.applovin.adsession.media.InteractionType;
import com.iab.omid.library.applovin.adsession.media.PlayerState;
import com.iab.omid.library.applovin.internal.h;
import com.iab.omid.library.applovin.publisher.AdSessionStatePublisher;
import com.iab.omid.library.applovin.utils.c;
import com.iab.omid.library.applovin.utils.g;
import org.json.JSONObject;

public final class MediaEvents {
    private final a adSession;

    private MediaEvents(a a2) {
        this.adSession = a2;
    }

    private void confirmValidDuration(float f2) {
        if (!(f2 <= 0.0f)) {
            return;
        }
        throw new IllegalArgumentException("Invalid Media duration");
    }

    private void confirmValidVolume(float f2) {
        if (!(f2 < 0.0f) && !(f2 > 1.0f)) {
            return;
        }
        throw new IllegalArgumentException("Invalid Media volume");
    }

    public static MediaEvents createMediaEvents(AdSession adSession) {
        a a2 = (a)adSession;
        g.a((Object)adSession, (String)"AdSession is null");
        g.f((a)a2);
        g.c((a)a2);
        g.b((a)a2);
        g.h((a)a2);
        MediaEvents mediaEvents = new MediaEvents(a2);
        a2.getAdSessionStatePublisher().a(mediaEvents);
        return mediaEvents;
    }

    public void adUserInteraction(InteractionType interactionType) {
        g.a((Object)interactionType, (String)"InteractionType is null");
        g.a((a)this.adSession);
        JSONObject jSONObject = new JSONObject();
        c.a((JSONObject)jSONObject, (String)"interactionType", (Object)interactionType);
        this.adSession.getAdSessionStatePublisher().a("adUserInteraction", jSONObject);
    }

    public void bufferFinish() {
        g.a((a)this.adSession);
        this.adSession.getAdSessionStatePublisher().a("bufferFinish");
    }

    public void bufferStart() {
        g.a((a)this.adSession);
        this.adSession.getAdSessionStatePublisher().a("bufferStart");
    }

    public void complete() {
        g.a((a)this.adSession);
        this.adSession.getAdSessionStatePublisher().a("complete");
    }

    public void firstQuartile() {
        g.a((a)this.adSession);
        this.adSession.getAdSessionStatePublisher().a("firstQuartile");
    }

    public void midpoint() {
        g.a((a)this.adSession);
        this.adSession.getAdSessionStatePublisher().a("midpoint");
    }

    public void pause() {
        g.a((a)this.adSession);
        this.adSession.getAdSessionStatePublisher().a("pause");
    }

    public void playerStateChange(PlayerState playerState) {
        g.a((Object)((Object)playerState), (String)"PlayerState is null");
        g.a((a)this.adSession);
        JSONObject jSONObject = new JSONObject();
        c.a((JSONObject)jSONObject, (String)"state", (Object)((Object)playerState));
        this.adSession.getAdSessionStatePublisher().a("playerStateChange", jSONObject);
    }

    public void resume() {
        g.a((a)this.adSession);
        this.adSession.getAdSessionStatePublisher().a("resume");
    }

    public void skipped() {
        g.a((a)this.adSession);
        this.adSession.getAdSessionStatePublisher().a("skipped");
    }

    public void start(float f2, float f3) {
        this.confirmValidDuration(f2);
        this.confirmValidVolume(f3);
        g.a((a)this.adSession);
        JSONObject jSONObject = new JSONObject();
        c.a((JSONObject)jSONObject, (String)"duration", (Object)Float.valueOf((float)f2));
        c.a((JSONObject)jSONObject, (String)"mediaPlayerVolume", (Object)Float.valueOf((float)f3));
        c.a((JSONObject)jSONObject, (String)"deviceVolume", (Object)Float.valueOf((float)h.c().b()));
        this.adSession.getAdSessionStatePublisher().a("start", jSONObject);
    }

    public void thirdQuartile() {
        g.a((a)this.adSession);
        this.adSession.getAdSessionStatePublisher().a("thirdQuartile");
    }

    public void volumeChange(float f2) {
        this.confirmValidVolume(f2);
        g.a((a)this.adSession);
        JSONObject jSONObject = new JSONObject();
        c.a((JSONObject)jSONObject, (String)"mediaPlayerVolume", (Object)Float.valueOf((float)f2));
        c.a((JSONObject)jSONObject, (String)"deviceVolume", (Object)Float.valueOf((float)h.c().b()));
        this.adSession.getAdSessionStatePublisher().a("volumeChange", jSONObject);
    }
}

