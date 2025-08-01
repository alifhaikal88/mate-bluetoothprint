/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.view.View
 *  com.iab.omid.library.ironsrc.adsession.a
 *  com.iab.omid.library.ironsrc.internal.d
 *  java.lang.Object
 *  java.util.Collection
 *  java.util.Iterator
 */
package com.iab.omid.library.ironsrc.internal;

import android.view.View;
import com.iab.omid.library.ironsrc.adsession.a;
import com.iab.omid.library.ironsrc.internal.c;
import com.iab.omid.library.ironsrc.internal.d;
import com.iab.omid.library.ironsrc.publisher.AdSessionStatePublisher;
import java.util.Collection;
import java.util.Iterator;

public class b
extends d {
    private static b d = new b();

    private b() {
    }

    public static b g() {
        return d;
    }

    public void b(boolean bl) {
        Iterator iterator = c.c().b().iterator();
        while (iterator.hasNext()) {
            ((a)iterator.next()).getAdSessionStatePublisher().a(bl);
        }
    }

    public boolean d() {
        Iterator iterator = c.c().a().iterator();
        while (iterator.hasNext()) {
            View view = ((a)iterator.next()).c();
            if (view == null || !view.hasWindowFocus()) continue;
            return true;
        }
        return false;
    }
}

