/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.iab.omid.library.inmobi.adsession.Owner
 *  java.lang.Object
 *  org.json.JSONObject
 */
package com.iab.omid.library.inmobi.adsession;

import com.iab.omid.library.inmobi.adsession.CreativeType;
import com.iab.omid.library.inmobi.adsession.ImpressionType;
import com.iab.omid.library.inmobi.adsession.Owner;
import com.iab.omid.library.inmobi.d.b;
import com.iab.omid.library.inmobi.d.e;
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
        e.a((Object)creativeType, "CreativeType is null");
        e.a((Object)impressionType, "ImpressionType is null");
        e.a((Object)owner, "Impression owner is null");
        e.a(owner, creativeType, impressionType);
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
        b.a(jSONObject, "impressionOwner", (Object)this.impressionOwner);
        b.a(jSONObject, "mediaEventsOwner", (Object)this.mediaEventsOwner);
        b.a(jSONObject, "creativeType", (Object)this.creativeType);
        b.a(jSONObject, "impressionType", (Object)this.impressionType);
        b.a(jSONObject, "isolateVerificationScripts", this.isolateVerificationScripts);
        return jSONObject;
    }
}

