/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.view.View
 *  com.iab.omid.library.adcolony.adsession.AdSessionConfiguration
 *  com.iab.omid.library.adcolony.adsession.ErrorType
 *  com.iab.omid.library.adcolony.adsession.a
 *  com.iab.omid.library.adcolony.d.e
 *  com.iab.omid.library.adcolony.publisher.AdSessionStatePublisher
 *  java.lang.Object
 *  java.lang.String
 */
package com.iab.omid.library.adcolony.adsession;

import android.view.View;
import com.iab.omid.library.adcolony.adsession.AdSessionConfiguration;
import com.iab.omid.library.adcolony.adsession.AdSessionContext;
import com.iab.omid.library.adcolony.adsession.ErrorType;
import com.iab.omid.library.adcolony.adsession.FriendlyObstructionPurpose;
import com.iab.omid.library.adcolony.adsession.PossibleObstructionListener;
import com.iab.omid.library.adcolony.adsession.a;
import com.iab.omid.library.adcolony.d.e;
import com.iab.omid.library.adcolony.publisher.AdSessionStatePublisher;

public abstract class AdSession {
    public static AdSession createAdSession(AdSessionConfiguration adSessionConfiguration, AdSessionContext adSessionContext) {
        e.a();
        e.a((Object)adSessionConfiguration, (String)"AdSessionConfiguration is null");
        e.a((Object)adSessionContext, (String)"AdSessionContext is null");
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

