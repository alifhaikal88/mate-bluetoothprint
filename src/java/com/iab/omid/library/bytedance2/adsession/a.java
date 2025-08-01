/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.view.View
 *  android.webkit.WebView
 *  com.iab.omid.library.bytedance2.adsession.AdSession
 *  com.iab.omid.library.bytedance2.adsession.AdSessionConfiguration
 *  com.iab.omid.library.bytedance2.adsession.AdSessionContext
 *  com.iab.omid.library.bytedance2.adsession.ErrorType
 *  com.iab.omid.library.bytedance2.adsession.PossibleObstructionListener
 *  com.iab.omid.library.bytedance2.internal.a
 *  com.iab.omid.library.bytedance2.internal.c
 *  com.iab.omid.library.bytedance2.internal.e
 *  com.iab.omid.library.bytedance2.internal.h
 *  com.iab.omid.library.bytedance2.publisher.AdSessionStatePublisher
 *  com.iab.omid.library.bytedance2.publisher.b
 *  com.iab.omid.library.bytedance2.utils.g
 *  com.iab.omid.library.bytedance2.weakreference.a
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
package com.iab.omid.library.bytedance2.adsession;

import android.view.View;
import android.webkit.WebView;
import com.iab.omid.library.bytedance2.adsession.AdSession;
import com.iab.omid.library.bytedance2.adsession.AdSessionConfiguration;
import com.iab.omid.library.bytedance2.adsession.AdSessionContext;
import com.iab.omid.library.bytedance2.adsession.AdSessionContextType;
import com.iab.omid.library.bytedance2.adsession.ErrorType;
import com.iab.omid.library.bytedance2.adsession.FriendlyObstructionPurpose;
import com.iab.omid.library.bytedance2.adsession.PossibleObstructionListener;
import com.iab.omid.library.bytedance2.internal.c;
import com.iab.omid.library.bytedance2.internal.e;
import com.iab.omid.library.bytedance2.internal.h;
import com.iab.omid.library.bytedance2.publisher.AdSessionStatePublisher;
import com.iab.omid.library.bytedance2.publisher.b;
import com.iab.omid.library.bytedance2.utils.g;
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
    private com.iab.omid.library.bytedance2.weakreference.a d;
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
        com.iab.omid.library.bytedance2.publisher.a a2 = adSessionContext.getAdSessionContextType() != AdSessionContextType.HTML && adSessionContext.getAdSessionContextType() != AdSessionContextType.JAVASCRIPT ? new b(adSessionContext.getInjectedResourcesMap(), adSessionContext.getOmidJsScriptContent()) : new com.iab.omid.library.bytedance2.publisher.a(adSessionContext.getWebView());
        this.e = a2;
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

    private void a(String string2) {
        if (string2 != null) {
            if (string2.length() <= 50) {
                if (l.matcher((CharSequence)string2).matches()) {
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
        this.d = new com.iab.omid.library.bytedance2.weakreference.a(view);
    }

    public void a(List<com.iab.omid.library.bytedance2.weakreference.a> list) {
        if (this.e()) {
            ArrayList arrayList = new ArrayList();
            Iterator iterator = list.iterator();
            while (iterator.hasNext()) {
                View view = (View)((com.iab.omid.library.bytedance2.weakreference.a)iterator.next()).get();
                if (view == null) continue;
                arrayList.add((Object)view);
            }
            this.k.onPossibleObstructionsDetected(this.h, (List)arrayList);
        }
    }

    void a(JSONObject jSONObject) {
        this.b();
        this.getAdSessionStatePublisher().a(jSONObject);
        this.j = true;
    }

    public void addFriendlyObstruction(View view, FriendlyObstructionPurpose friendlyObstructionPurpose, String string2) {
        if (this.g) {
            return;
        }
        a.a(view);
        this.a(string2);
        if (this.b(view) == null) {
            this.c.add((Object)new e(view, friendlyObstructionPurpose, string2));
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

    public void error(ErrorType errorType, String string2) {
        if (!this.g) {
            g.a((Object)errorType, (String)"Error type is null");
            g.a((String)string2, (String)"Message is null");
            this.getAdSessionStatePublisher().a(errorType, string2);
            return;
        }
        throw new IllegalStateException("AdSession is finished");
    }

    public boolean f() {
        return this.f && !this.g;
    }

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

    public String getAdSessionId() {
        return this.h;
    }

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

    public void registerAdView(View view) {
        if (this.g) {
            return;
        }
        g.a((Object)view, (String)"AdView is null");
        if (this.c() == view) {
            return;
        }
        this.d(view);
        this.getAdSessionStatePublisher().a();
        this.c(view);
    }

    public void removeAllFriendlyObstructions() {
        if (this.g) {
            return;
        }
        this.c.clear();
    }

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

    public void setPossibleObstructionListener(PossibleObstructionListener possibleObstructionListener) {
        this.k = possibleObstructionListener;
    }

    public void start() {
        if (this.f) {
            return;
        }
        this.f = true;
        c.c().c(this);
        float f2 = h.c().b();
        this.e.a(f2);
        this.e.a(com.iab.omid.library.bytedance2.internal.a.a().b());
        this.e.a(this, this.a);
    }
}

