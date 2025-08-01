/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.view.View
 *  com.iab.omid.library.vungle.adsession.AdSessionConfiguration
 *  com.iab.omid.library.vungle.adsession.AdSessionContext
 *  com.iab.omid.library.vungle.adsession.FriendlyObstructionPurpose
 *  com.iab.omid.library.vungle.adsession.PossibleObstructionListener
 *  com.iab.omid.library.vungle.adsession.a
 *  com.iab.omid.library.vungle.publisher.AdSessionStatePublisher
 *  com.iab.omid.library.vungle.utils.g
 *  java.lang.Object
 *  java.lang.String
 */
package com.iab.omid.library.vungle.adsession;

import android.view.View;
import com.iab.omid.library.vungle.adsession.AdSessionConfiguration;
import com.iab.omid.library.vungle.adsession.AdSessionContext;
import com.iab.omid.library.vungle.adsession.ErrorType;
import com.iab.omid.library.vungle.adsession.FriendlyObstructionPurpose;
import com.iab.omid.library.vungle.adsession.PossibleObstructionListener;
import com.iab.omid.library.vungle.adsession.a;
import com.iab.omid.library.vungle.publisher.AdSessionStatePublisher;
import com.iab.omid.library.vungle.utils.g;

public abstract class AdSession {
    public static AdSession createAdSession(AdSessionConfiguration adSessionConfiguration, AdSessionContext adSessionContext) {
        g.a();
        g.a((Object)adSessionConfiguration, (String)"AdSessionConfiguration is null");
        g.a((Object)adSessionContext, (String)"AdSessionContext is null");
        return new a(adSessionConfiguration, adSessionContext);
    }

    public abstract void addFriendlyObstruction(View var1, FriendlyObstructionPurpose var2, String var3);

    public abstract void error(ErrorType var1, String var2);

    public abstract void finish();

    public abstract String getAdSessionId();

    public abstract AdSessionStatePublisher getAdSessionStatePublisher();

    public abstract void registerAdView(View var1);

    public abstract void removeAllFriendlyObstructions();

    public abstract void removeFriendlyObstruction(View var1);

    public abstract void setPossibleObstructionListener(PossibleObstructionListener var1);

    public abstract void start();
}

