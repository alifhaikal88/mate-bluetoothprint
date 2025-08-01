/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.view.View
 *  android.webkit.WebView
 *  com.iab.omid.library.inmobi.publisher.AdSessionStatePublisher
 *  java.lang.CharSequence
 *  java.lang.IllegalArgumentException
 *  java.lang.IllegalStateException
 *  java.lang.Object
 *  java.lang.String
 *  java.util.ArrayList
 *  java.util.Collection
 *  java.util.List
 *  java.util.Map
 *  java.util.UUID
 *  java.util.regex.Matcher
 *  java.util.regex.Pattern
 *  org.json.JSONObject
 */
package com.iab.omid.library.inmobi.adsession;

import android.view.View;
import android.webkit.WebView;
import com.iab.omid.library.inmobi.adsession.AdSession;
import com.iab.omid.library.inmobi.adsession.AdSessionConfiguration;
import com.iab.omid.library.inmobi.adsession.AdSessionContext;
import com.iab.omid.library.inmobi.adsession.AdSessionContextType;
import com.iab.omid.library.inmobi.adsession.ErrorType;
import com.iab.omid.library.inmobi.adsession.FriendlyObstructionPurpose;
import com.iab.omid.library.inmobi.adsession.VerificationScriptResource;
import com.iab.omid.library.inmobi.b.c;
import com.iab.omid.library.inmobi.b.f;
import com.iab.omid.library.inmobi.d.e;
import com.iab.omid.library.inmobi.publisher.AdSessionStatePublisher;
import com.iab.omid.library.inmobi.publisher.b;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONObject;

public class a
extends AdSession {
    private static final Pattern a = Pattern.compile((String)"^[a-zA-Z0-9 ]+$");
    private final AdSessionContext b;
    private final AdSessionConfiguration c;
    private final List<c> d = new ArrayList();
    private com.iab.omid.library.inmobi.e.a e;
    private AdSessionStatePublisher f;
    private boolean g = false;
    private boolean h = false;
    private final String i;
    private boolean j;
    private boolean k;

    a(AdSessionConfiguration adSessionConfiguration, AdSessionContext adSessionContext) {
        this.c = adSessionConfiguration;
        this.b = adSessionContext;
        this.i = UUID.randomUUID().toString();
        this.c(null);
        AdSessionStatePublisher adSessionStatePublisher = adSessionContext.getAdSessionContextType() != AdSessionContextType.HTML && adSessionContext.getAdSessionContextType() != AdSessionContextType.JAVASCRIPT ? new b(adSessionContext.getInjectedResourcesMap(), adSessionContext.getOmidJsScriptContent()) : new com.iab.omid.library.inmobi.publisher.a(adSessionContext.getWebView());
        this.f = adSessionStatePublisher;
        this.f.a();
        com.iab.omid.library.inmobi.b.a.a().a(this);
        this.f.a(adSessionConfiguration);
    }

    private c a(View view) {
        for (c c2 : this.d) {
            if (c2.a().get() != view) continue;
            return c2;
        }
        return null;
    }

    private void a(String string) {
        if (string != null) {
            if (string.length() <= 50 && a.matcher((CharSequence)string).matches()) {
                return;
            }
            throw new IllegalArgumentException("FriendlyObstruction has improperly formatted detailed reason");
        }
    }

    private static void b(View view) {
        if (view != null) {
            return;
        }
        throw new IllegalArgumentException("FriendlyObstruction is null");
    }

    private void c(View view) {
        this.e = new com.iab.omid.library.inmobi.e.a(view);
    }

    private void d(View view) {
        Collection<a> collection = com.iab.omid.library.inmobi.b.a.a().b();
        if (collection != null && !collection.isEmpty()) {
            for (a a2 : collection) {
                if (a2 == this || a2.d() != view) continue;
                a2.e.clear();
            }
        }
    }

    private void j() {
        if (!this.j) {
            return;
        }
        throw new IllegalStateException("Impression event can only be sent once");
    }

    private void k() {
        if (!this.k) {
            return;
        }
        throw new IllegalStateException("Loaded event can only be sent once");
    }

    public List<c> a() {
        return this.d;
    }

    void a(JSONObject jSONObject) {
        this.k();
        this.getAdSessionStatePublisher().a(jSONObject);
        this.k = true;
    }

    @Override
    public void addFriendlyObstruction(View view, FriendlyObstructionPurpose friendlyObstructionPurpose, String string) {
        if (this.h) {
            return;
        }
        a.b(view);
        this.a(string);
        if (this.a(view) == null) {
            this.d.add((Object)new c(view, friendlyObstructionPurpose, string));
        }
    }

    void b() {
        this.j();
        this.getAdSessionStatePublisher().g();
        this.j = true;
    }

    void c() {
        this.k();
        this.getAdSessionStatePublisher().h();
        this.k = true;
    }

    public View d() {
        return (View)this.e.get();
    }

    public boolean e() {
        return this.g && !this.h;
    }

    @Override
    public void error(ErrorType errorType, String string) {
        if (!this.h) {
            e.a((Object)errorType, "Error type is null");
            e.a(string, "Message is null");
            this.getAdSessionStatePublisher().a(errorType, string);
            return;
        }
        throw new IllegalStateException("AdSession is finished");
    }

    public boolean f() {
        return this.g;
    }

    @Override
    public void finish() {
        if (this.h) {
            return;
        }
        this.e.clear();
        this.removeAllFriendlyObstructions();
        this.h = true;
        this.getAdSessionStatePublisher().f();
        com.iab.omid.library.inmobi.b.a.a().c(this);
        this.getAdSessionStatePublisher().b();
        this.f = null;
    }

    public boolean g() {
        return this.h;
    }

    @Override
    public String getAdSessionId() {
        return this.i;
    }

    @Override
    public AdSessionStatePublisher getAdSessionStatePublisher() {
        return this.f;
    }

    public boolean h() {
        return this.c.isNativeImpressionOwner();
    }

    public boolean i() {
        return this.c.isNativeMediaEventsOwner();
    }

    @Override
    public void registerAdView(View view) {
        if (this.h) {
            return;
        }
        e.a((Object)view, "AdView is null");
        if (this.d() == view) {
            return;
        }
        this.c(view);
        this.getAdSessionStatePublisher().i();
        this.d(view);
    }

    @Override
    public void removeAllFriendlyObstructions() {
        if (this.h) {
            return;
        }
        this.d.clear();
    }

    @Override
    public void removeFriendlyObstruction(View view) {
        if (this.h) {
            return;
        }
        a.b(view);
        c c2 = this.a(view);
        if (c2 != null) {
            this.d.remove((Object)c2);
        }
    }

    @Override
    public void start() {
        if (this.g) {
            return;
        }
        this.g = true;
        com.iab.omid.library.inmobi.b.a.a().b(this);
        float f2 = f.a().d();
        this.f.a(f2);
        this.f.a(this, this.b);
    }
}

