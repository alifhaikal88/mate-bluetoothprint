/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.iab.omid.library.adcolony.adsession.ImpressionType
 *  com.iab.omid.library.adcolony.d.b
 *  java.lang.Object
 *  java.lang.String
 *  org.json.JSONObject
 */
package com.iab.omid.library.adcolony.adsession;

import com.iab.omid.library.adcolony.adsession.CreativeType;
import com.iab.omid.library.adcolony.adsession.ImpressionType;
import com.iab.omid.library.adcolony.adsession.Owner;
import com.iab.omid.library.adcolony.d.b;
import com.iab.omid.library.adcolony.d.e;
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
        b.a((JSONObject)jSONObject, (String)"impressionOwner", (Object)((Object)this.impressionOwner));
        b.a((JSONObject)jSONObject, (String)"mediaEventsOwner", (Object)((Object)this.mediaEventsOwner));
        b.a((JSONObject)jSONObject, (String)"creativeType", (Object)((Object)this.creativeType));
        b.a((JSONObject)jSONObject, (String)"impressionType", (Object)this.impressionType);
        b.a((JSONObject)jSONObject, (String)"isolateVerificationScripts", (Object)this.isolateVerificationScripts);
        return jSONObject;
    }
}

