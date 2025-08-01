/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.util.Pair
 *  android.view.View
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Set
 */
package com.bytedance.sdk.openadsdk.core.g;

import android.util.Pair;
import android.view.View;
import com.bytedance.sdk.openadsdk.core.g.e;
import com.iab.omid.library.bytedance2.adsession.AdEvents;
import com.iab.omid.library.bytedance2.adsession.AdSession;
import com.iab.omid.library.bytedance2.adsession.FriendlyObstructionPurpose;
import com.iab.omid.library.bytedance2.adsession.media.Position;
import com.iab.omid.library.bytedance2.adsession.media.VastProperties;
import java.util.Set;

public class g {
    protected boolean a = false;
    protected int b = 0;
    protected String c;
    protected VastProperties d;
    private final AdSession e;
    private final AdEvents f;
    private boolean g = false;

    public g(AdSession adSession, AdEvents adEvents, View view) {
        this.e = adSession;
        this.f = adEvents;
        this.c = adSession.getAdSessionId();
        this.a(view);
    }

    void a(float f2, boolean bl) {
    }

    public void a(int n2) {
        block6 : {
            boolean bl;
            block7 : {
                block12 : {
                    block8 : {
                        block9 : {
                            block14 : {
                                block13 : {
                                    block10 : {
                                        block11 : {
                                            if (this.e == null) break block6;
                                            if (this.f == null) {
                                                return;
                                            }
                                            boolean bl2 = e.c();
                                            bl = false;
                                            if (!bl2) break block7;
                                            if (n2 == 1) break block8;
                                            if (n2 == 2) break block9;
                                            if (n2 == 3) break block10;
                                            if (n2 == 4) break block11;
                                            bl = false;
                                            break block7;
                                        }
                                        int n3 = this.b;
                                        bl = false;
                                        if (n3 == 0) break block7;
                                        bl = false;
                                        if (n3 == 4) break block7;
                                        this.e.finish();
                                        this.a = false;
                                        break block12;
                                    }
                                    if (!this.g) break block13;
                                    bl = false;
                                    break block7;
                                }
                                int n4 = this.b;
                                if (n4 == 1) break block14;
                                bl = false;
                                if (n4 != 2) break block7;
                            }
                            this.f.impressionOccurred();
                            this.g = true;
                            break block12;
                        }
                        int n5 = this.b;
                        bl = false;
                        if (n5 != 0) break block7;
                        this.e.start();
                        if (this.d == null) {
                            this.d = VastProperties.createVastPropertiesForNonSkippableMedia(true, Position.STANDALONE);
                        }
                        this.f.loaded(this.d);
                        this.a = true;
                        this.d = null;
                        break block12;
                    }
                    int n6 = this.b;
                    bl = false;
                    if (n6 != 0) break block7;
                    this.e.start();
                    this.f.loaded();
                    this.a = true;
                }
                bl = true;
            }
            if (bl) {
                this.b = n2;
            }
        }
    }

    void a(View view) {
        if (view == null) {
            return;
        }
        AdSession adSession = this.e;
        if (adSession != null) {
            adSession.registerAdView(view);
        }
    }

    public void a(View view, FriendlyObstructionPurpose friendlyObstructionPurpose) {
        AdSession adSession = this.e;
        if (adSession != null) {
            adSession.addFriendlyObstruction(view, friendlyObstructionPurpose, null);
        }
    }

    public void a(Set<Pair<View, FriendlyObstructionPurpose>> set) {
        for (Pair pair : set) {
            this.a((View)pair.first, (FriendlyObstructionPurpose)((Object)pair.second));
        }
    }

    public void a(boolean bl) {
    }

    public void a(boolean bl, float f2) {
    }

    boolean a() {
        return this.a;
    }

    void b() {
        this.a(1);
    }

    void b(int n2) {
    }

    void c() {
        this.a(4);
    }

    public void d() {
        this.a(3);
    }
}

