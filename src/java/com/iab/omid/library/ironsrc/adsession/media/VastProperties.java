/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.iab.omid.library.ironsrc.adsession.media.Position
 *  com.iab.omid.library.ironsrc.utils.d
 *  com.iab.omid.library.ironsrc.utils.g
 *  java.lang.Exception
 *  java.lang.Float
 *  java.lang.Object
 *  java.lang.String
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.iab.omid.library.ironsrc.adsession.media;

import com.iab.omid.library.ironsrc.adsession.media.Position;
import com.iab.omid.library.ironsrc.utils.d;
import com.iab.omid.library.ironsrc.utils.g;
import org.json.JSONException;
import org.json.JSONObject;

public final class VastProperties {
    private final boolean a;
    private final Float b;
    private final boolean c;
    private final Position d;

    private VastProperties(boolean bl, Float f2, boolean bl2, Position position) {
        this.a = bl;
        this.b = f2;
        this.c = bl2;
        this.d = position;
    }

    public static VastProperties createVastPropertiesForNonSkippableMedia(boolean bl, Position position) {
        g.a((Object)position, (String)"Position is null");
        return new VastProperties(false, null, bl, position);
    }

    public static VastProperties createVastPropertiesForSkippableMedia(float f2, boolean bl, Position position) {
        g.a((Object)position, (String)"Position is null");
        return new VastProperties(true, Float.valueOf((float)f2), bl, position);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("skippable", this.a);
            boolean bl = this.a;
            if (bl) {
                jSONObject.put("skipOffset", (Object)this.b);
            }
            jSONObject.put("autoPlay", this.c);
            jSONObject.put("position", (Object)this.d);
            return jSONObject;
        }
        catch (JSONException jSONException) {
            d.a((String)"VastProperties: JSON error", (Exception)((Object)jSONException));
            return jSONObject;
        }
    }

    public final Position getPosition() {
        return this.d;
    }

    public final Float getSkipOffset() {
        return this.b;
    }

    public final boolean isAutoPlay() {
        return this.c;
    }

    public final boolean isSkippable() {
        return this.a;
    }
}

