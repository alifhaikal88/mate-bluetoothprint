/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.view.View
 *  com.iab.omid.library.mmadbridge.adsession.AdSessionConfiguration
 *  com.iab.omid.library.mmadbridge.adsession.AdSessionContext
 *  com.iab.omid.library.mmadbridge.adsession.ErrorType
 *  com.iab.omid.library.mmadbridge.adsession.FriendlyObstructionPurpose
 *  com.iab.omid.library.mmadbridge.adsession.PossibleObstructionListener
 *  com.iab.omid.library.mmadbridge.adsession.a
 *  com.iab.omid.library.mmadbridge.publisher.AdSessionStatePublisher
 *  com.iab.omid.library.mmadbridge.utils.g
 *  java.lang.Object
 *  java.lang.String
 */
package com.iab.omid.library.mmadbridge.adsession;

import android.view.View;
import com.iab.omid.library.mmadbridge.adsession.AdSessionConfiguration;
import com.iab.omid.library.mmadbridge.adsession.AdSessionContext;
import com.iab.omid.library.mmadbridge.adsession.ErrorType;
import com.iab.omid.library.mmadbridge.adsession.FriendlyObstructionPurpose;
import com.iab.omid.library.mmadbridge.adsession.PossibleObstructionListener;
import com.iab.omid.library.mmadbridge.adsession.a;
import com.iab.omid.library.mmadbridge.publisher.AdSessionStatePublisher;
import com.iab.omid.library.mmadbridge.utils.g;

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

