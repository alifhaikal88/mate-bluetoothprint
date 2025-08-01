/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.view.View
 *  android.webkit.WebView
 *  com.iab.omid.library.mmadbridge.adsession.AdSessionConfiguration
 *  com.iab.omid.library.mmadbridge.adsession.AdSessionContextType
 *  com.iab.omid.library.mmadbridge.adsession.ErrorType
 *  com.iab.omid.library.mmadbridge.adsession.VerificationScriptResource
 *  com.iab.omid.library.mmadbridge.internal.a
 *  com.iab.omid.library.mmadbridge.internal.c
 *  com.iab.omid.library.mmadbridge.internal.e
 *  com.iab.omid.library.mmadbridge.internal.h
 *  com.iab.omid.library.mmadbridge.publisher.a
 *  com.iab.omid.library.mmadbridge.publisher.b
 *  com.iab.omid.library.mmadbridge.weakreference.a
 *  java.lang.CharSequence
 *  java.lang.IllegalArgumentException
 *  java.lang.IllegalStateException
 *  java.lang.Object
 *  java.lang.String
 *  java.util.ArrayList
 *  java.util.Collection
 *  java.util.Date
 *  java.util.Iterator
 *  java.util.List
 *  java.util.Map
 *  java.util.UUID
 *  java.util.regex.Matcher
 *  java.util.regex.Pattern
 *  org.json.JSONObject
 */
package com.iab.omid.library.mmadbridge.adsession;

import android.view.View;
import android.webkit.WebView;
import com.iab.omid.library.mmadbridge.adsession.AdSession;
import com.iab.omid.library.mmadbridge.adsession.AdSessionConfiguration;
import com.iab.omid.library.mmadbridge.adsession.AdSessionContext;
import com.iab.omid.library.mmadbridge.adsession.AdSessionContextType;
import com.iab.omid.library.mmadbridge.adsession.ErrorType;
import com.iab.omid.library.mmadbridge.adsession.FriendlyObstructionPurpose;
import com.iab.omid.library.mmadbridge.adsession.PossibleObstructionListener;
import com.iab.omid.library.mmadbridge.adsession.VerificationScriptResource;
import com.iab.omid.library.mmadbridge.internal.c;
import com.iab.omid.library.mmadbridge.internal.e;
import com.iab.omid.library.mmadbridge.internal.h;
import com.iab.omid.library.mmadbridge.publisher.AdSessionStatePublisher;
import com.iab.omid.library.mmadbridge.publisher.b;
import com.iab.omid.library.mmadbridge.utils.g;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONObject;

public class a
extends AdSession {
    private static final Pattern l = Pattern.compile((String)"^[a-zA-Z0-9 ]+$");
    private final AdSessionContext a;
    private final AdSessionConfiguration b;
    private final List<e> c = new ArrayList();
    private com.iab.omid.library.mmadbridge.weakreference.a d;
    private AdSessionStatePublisher e;
    private boolean f = false;
    private boolean g = false;
    private final String h;
    private boolean i;
    private boolean j;
    private PossibleObstructionListener k;

    a(AdSessionConfiguration adSessionConfiguration, AdSessionContext adSessionContext) {
        this.b = adSessionConfiguration;
        this.a = adSessionContext;
        this.h = UUID.randomUUID().toString();
        this.d(null);
        Object object = adSessionContext.getAdSessionContextType() != AdSessionContextType.HTML && adSessionContext.getAdSessionContextType() != AdSessionContextType.JAVASCRIPT ? new b(adSessionContext.getInjectedResourcesMap(), adSessionContext.getOmidJsScriptContent()) : new com.iab.omid.library.mmadbridge.publisher.a(adSessionContext.getWebView());
        this.e = object;
        this.e.i();
        c.c().a(this);
        this.e.a(adSessionConfiguration);
    }

    private void a() {
        if (!this.i) {
            return;
        }
        throw new IllegalStateException("Impression event can only be sent once");
    }

    private static void a(View view) {
        if (view != null) {
            return;
        }
        throw new IllegalArgumentException("FriendlyObstruction is null");
    }

    private void a(String string) {
        if (string != null) {
            if (string.length() <= 50) {
                if (l.matcher((CharSequence)string).matches()) {
                    return;
                }
                throw new IllegalArgumentException("FriendlyObstruction has detailed reason that contains characters not in [a-z][A-Z][0-9] or space");
            }
            throw new IllegalArgumentException("FriendlyObstruction has detailed reason over 50 characters in length");
        }
    }

    private e b(View view) {
        for (e e2 : this.c) {
            if (e2.c().get() != view) continue;
            return e2;
        }
        return null;
    }

    private void b() {
        if (!this.j) {
            return;
        }
        throw new IllegalStateException("Loaded event can only be sent once");
    }

    private void c(View view) {
        Collection collection = c.c().b();
        if (collection != null && !collection.isEmpty()) {
            for (a a2 : collection) {
                if (a2 == this || a2.c() != view) continue;
                a2.d.clear();
            }
        }
    }

    private void d(View view) {
        this.d = new com.iab.omid.library.mmadbridge.weakreference.a(view);
    }

    public void a(List<com.iab.omid.library.mmadbridge.weakreference.a> list) {
        if (this.e()) {
            ArrayList arrayList = new ArrayList();
            Iterator iterator = list.iterator();
            while (iterator.hasNext()) {
                View view = (View)((com.iab.omid.library.mmadbridge.weakreference.a)iterator.next()).get();
                if (view == null) continue;
                arrayList.add((Object)view);
            }
            this.k.onPossibleObstructionsDetected(this.h, (List<View>)arrayList);
        }
    }

    void a(JSONObject jSONObject) {
        this.b();
        this.getAdSessionStatePublisher().a(jSONObject);
        this.j = true;
    }

    @Override
    public void addFriendlyObstruction(View view, FriendlyObstructionPurpose friendlyObstructionPurpose, String string) {
        if (this.g) {
            return;
        }
        a.a(view);
        this.a(string);
        if (this.b(view) == null) {
            this.c.add((Object)new e(view, friendlyObstructionPurpose, string));
        }
    }

    public View c() {
        return (View)this.d.get();
    }

    public List<e> d() {
        return this.c;
    }

    public boolean e() {
        return this.k != null;
    }

    @Override
    public void error(ErrorType errorType, String string) {
        if (!this.g) {
            g.a((Object)errorType, "Error type is null");
            g.a(string, "Message is null");
            this.getAdSessionStatePublisher().a(errorType, string);
            return;
        }
        throw new IllegalStateException("AdSession is finished");
    }

    public boolean f() {
        return this.f && !this.g;
    }

    @Override
    public void finish() {
        if (this.g) {
            return;
        }
        this.d.clear();
        this.removeAllFriendlyObstructions();
        this.g = true;
        this.getAdSessionStatePublisher().f();
        c.c().b(this);
        this.getAdSessionStatePublisher().b();
        this.e = null;
        this.k = null;
    }

    public boolean g() {
        return this.g;
    }

    @Override
    public String getAdSessionId() {
        return this.h;
    }

    @Override
    public AdSessionStatePublisher getAdSessionStatePublisher() {
        return this.e;
    }

    public boolean h() {
        return this.b.isNativeImpressionOwner();
    }

    public boolean i() {
        return this.b.isNativeMediaEventsOwner();
    }

    public boolean j() {
        return this.f;
    }

    void k() {
        this.a();
        this.getAdSessionStatePublisher().g();
        this.i = true;
    }

    void l() {
        this.b();
        this.getAdSessionStatePublisher().h();
        this.j = true;
    }

    @Override
    public void registerAdView(View view) {
        if (this.g) {
            return;
        }
        g.a((Object)view, "AdView is null");
        if (this.c() == view) {
            return;
        }
        this.d(view);
        this.getAdSessionStatePublisher().a();
        this.c(view);
    }

    @Override
    public void removeAllFriendlyObstructions() {
        if (this.g) {
            return;
        }
        this.c.clear();
    }

    @Override
    public void removeFriendlyObstruction(View view) {
        if (this.g) {
            return;
        }
        a.a(view);
        e e2 = this.b(view);
        if (e2 != null) {
            this.c.remove((Object)e2);
        }
    }

    @Override
    public void setPossibleObstructionListener(PossibleObstructionListener possibleObstructionListener) {
        this.k = possibleObstructionListener;
    }

    @Override
    public void start() {
        if (this.f) {
            return;
        }
        this.f = true;
        c.c().c(this);
        float f2 = h.c().b();
        this.e.a(f2);
        this.e.a(com.iab.omid.library.mmadbridge.internal.a.a().b());
        this.e.a(this, this.a);
    }
}

