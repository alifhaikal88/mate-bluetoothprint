/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.iab.omid.library.vungle.adsession.CreativeType
 *  com.iab.omid.library.vungle.adsession.ImpressionType
 *  com.iab.omid.library.vungle.utils.c
 *  com.iab.omid.library.vungle.utils.g
 *  java.lang.Object
 *  java.lang.String
 *  org.json.JSONObject
 */
package com.iab.omid.library.vungle.adsession;

import com.iab.omid.library.vungle.adsession.CreativeType;
import com.iab.omid.library.vungle.adsession.ImpressionType;
import com.iab.omid.library.vungle.adsession.Owner;
import com.iab.omid.library.vungle.utils.c;
import com.iab.omid.library.vungle.utils.g;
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
        g.a((Object)creativeType, (String)"CreativeType is null");
        g.a((Object)impressionType, (String)"ImpressionType is null");
        g.a((Object)((Object)owner), (String)"Impression owner is null");
        g.a((Owner)owner, (CreativeType)creativeType, (ImpressionType)impressionType);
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
        c.a((JSONObject)jSONObject, (String)"impressionOwner", (Object)((Object)this.impressionOwner));
        c.a((JSONObject)jSONObject, (String)"mediaEventsOwner", (Object)((Object)this.mediaEventsOwner));
        c.a((JSONObject)jSONObject, (String)"creativeType", (Object)this.creativeType);
        c.a((JSONObject)jSONObject, (String)"impressionType", (Object)this.impressionType);
        c.a((JSONObject)jSONObject, (String)"isolateVerificationScripts", (Object)this.isolateVerificationScripts);
        return jSONObject;
    }
}

