/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.iab.omid.library.applovin.adsession.CreativeType
 *  java.lang.Object
 *  org.json.JSONObject
 */
package com.iab.omid.library.applovin.adsession;

import com.iab.omid.library.applovin.adsession.CreativeType;
import com.iab.omid.library.applovin.adsession.ImpressionType;
import com.iab.omid.library.applovin.adsession.Owner;
import com.iab.omid.library.applovin.utils.c;
import com.iab.omid.library.applovin.utils.g;
import org.json.JSONObject;

public class AdSessionConfiguration {
    private final CreativeType creativeType;
    private final Owner impressionOwner;
    private final ImpressionType impressionType;
    private final boolean isolateVerificationScripts;
    private final Owner mediaEventsOwner;

    private AdSessionConfiguration(CreativeType creativeType, ImpressionType impressionType, Owner owner, Owner owner2, boolean bl) {
        this.creativeType = creativeType;
        this.impressionType = impressionType;
        this.impressionOwner = owner;
        this.mediaEventsOwner = owner2 == null ? Owner.NONE : owner2;
        this.isolateVerificationScripts = bl;
    }

    public static AdSessionConfiguration createAdSessionConfiguration(CreativeType creativeType, ImpressionType impressionType, Owner owner, Owner owner2, boolean bl) {
        g.a((Object)creativeType, "CreativeType is null");
        g.a((Object)impressionType, "ImpressionType is null");
        g.a((Object)owner, "Impression owner is null");
        g.a(owner, creativeType, impressionType);
        AdSessionConfiguration adSessionConfiguration = new AdSessionConfiguration(creativeType, impressionType, owner, owner2, bl);
        return adSessionConfiguration;
    }

    public boolean isNativeImpressionOwner() {
        return Owner.NATIVE == this.impressionOwner;
    }

    public boolean isNativeMediaEventsOwner() {
        return Owner.NATIVE == this.mediaEventsOwner;
    }

    public JSONObject toJsonObject() {
        JSONObject jSONObject = new JSONObject();
        c.a(jSONObject, "impressionOwner", (Object)this.impressionOwner);
        c.a(jSONObject, "mediaEventsOwner", (Object)this.mediaEventsOwner);
        c.a(jSONObject, "creativeType", (Object)this.creativeType);
        c.a(jSONObject, "impressionType", (Object)this.impressionType);
        c.a(jSONObject, "isolateVerificationScripts", this.isolateVerificationScripts);
        return jSONObject;
    }
}

