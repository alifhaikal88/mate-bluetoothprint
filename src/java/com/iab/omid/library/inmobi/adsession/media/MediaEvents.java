/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.iab.omid.library.inmobi.adsession.AdSession
 *  com.iab.omid.library.inmobi.adsession.a
 *  com.iab.omid.library.inmobi.adsession.media.InteractionType
 *  com.iab.omid.library.inmobi.adsession.media.PlayerState
 *  com.iab.omid.library.inmobi.b.f
 *  com.iab.omid.library.inmobi.d.b
 *  com.iab.omid.library.inmobi.d.e
 *  com.iab.omid.library.inmobi.publisher.AdSessionStatePublisher
 *  java.lang.Float
 *  java.lang.IllegalArgumentException
 *  java.lang.Object
 *  java.lang.String
 *  org.json.JSONObject
 */
package com.iab.omid.library.inmobi.adsession.media;

import com.iab.omid.library.inmobi.adsession.AdSession;
import com.iab.omid.library.inmobi.adsession.a;
import com.iab.omid.library.inmobi.adsession.media.InteractionType;
import com.iab.omid.library.inmobi.adsession.media.PlayerState;
import com.iab.omid.library.inmobi.b.f;
import com.iab.omid.library.inmobi.d.b;
import com.iab.omid.library.inmobi.d.e;
import com.iab.omid.library.inmobi.publisher.AdSessionStatePublisher;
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
        e.a((Object)adSession, (String)"AdSession is null");
        e.g((a)a2);
        e.a((a)a2);
        e.b((a)a2);
        e.e((a)a2);
        MediaEvents mediaEvents = new MediaEvents(a2);
        a2.getAdSessionStatePublisher().a(mediaEvents);
        return mediaEvents;
    }

    public void adUserInteraction(InteractionType interactionType) {
        e.a((Object)interactionType, (String)"InteractionType is null");
        e.c((a)this.adSession);
        JSONObject jSONObject = new JSONObject();
        b.a((JSONObject)jSONObject, (String)"interactionType", (Object)interactionType);
        this.adSession.getAdSessionStatePublisher().a("adUserInteraction", jSONObject);
    }

    public void bufferFinish() {
        e.c((a)this.adSession);
        this.adSession.getAdSessionStatePublisher().a("bufferFinish");
    }

    public void bufferStart() {
        e.c((a)this.adSession);
        this.adSession.getAdSessionStatePublisher().a("bufferStart");
    }

    public void complete() {
        e.c((a)this.adSession);
        this.adSession.getAdSessionStatePublisher().a("complete");
    }

    public void firstQuartile() {
        e.c((a)this.adSession);
        this.adSession.getAdSessionStatePublisher().a("firstQuartile");
    }

    public void midpoint() {
        e.c((a)this.adSession);
        this.adSession.getAdSessionStatePublisher().a("midpoint");
    }

    public void pause() {
        e.c((a)this.adSession);
        this.adSession.getAdSessionStatePublisher().a("pause");
    }

    public void playerStateChange(PlayerState playerState) {
        e.a((Object)playerState, (String)"PlayerState is null");
        e.c((a)this.adSession);
        JSONObject jSONObject = new JSONObject();
        b.a((JSONObject)jSONObject, (String)"state", (Object)playerState);
        this.adSession.getAdSessionStatePublisher().a("playerStateChange", jSONObject);
    }

    public void resume() {
        e.c((a)this.adSession);
        this.adSession.getAdSessionStatePublisher().a("resume");
    }

    public void skipped() {
        e.c((a)this.adSession);
        this.adSession.getAdSessionStatePublisher().a("skipped");
    }

    public void start(float f2, float f3) {
        this.confirmValidDuration(f2);
        this.confirmValidVolume(f3);
        e.c((a)this.adSession);
        JSONObject jSONObject = new JSONObject();
        b.a((JSONObject)jSONObject, (String)"duration", (Object)Float.valueOf((float)f2));
        b.a((JSONObject)jSONObject, (String)"mediaPlayerVolume", (Object)Float.valueOf((float)f3));
        b.a((JSONObject)jSONObject, (String)"deviceVolume", (Object)Float.valueOf((float)f.a().d()));
        this.adSession.getAdSessionStatePublisher().a("start", jSONObject);
    }

    public void thirdQuartile() {
        e.c((a)this.adSession);
        this.adSession.getAdSessionStatePublisher().a("thirdQuartile");
    }

    public void volumeChange(float f2) {
        this.confirmValidVolume(f2);
        e.c((a)this.adSession);
        JSONObject jSONObject = new JSONObject();
        b.a((JSONObject)jSONObject, (String)"mediaPlayerVolume", (Object)Float.valueOf((float)f2));
        b.a((JSONObject)jSONObject, (String)"deviceVolume", (Object)Float.valueOf((float)f.a().d()));
        this.adSession.getAdSessionStatePublisher().a("volumeChange", jSONObject);
    }
}

