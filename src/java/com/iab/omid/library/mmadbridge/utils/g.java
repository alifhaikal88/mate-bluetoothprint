/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  com.iab.omid.library.mmadbridge.adsession.AdEvents
 *  com.iab.omid.library.mmadbridge.adsession.ImpressionType
 *  com.iab.omid.library.mmadbridge.adsession.Owner
 *  com.iab.omid.library.mmadbridge.adsession.a
 *  com.iab.omid.library.mmadbridge.adsession.media.MediaEvents
 *  com.iab.omid.library.mmadbridge.publisher.AdSessionStatePublisher
 *  java.lang.CharSequence
 *  java.lang.IllegalArgumentException
 *  java.lang.IllegalStateException
 *  java.lang.Object
 *  java.lang.String
 */
package com.iab.omid.library.mmadbridge.utils;

import android.text.TextUtils;
import com.iab.omid.library.mmadbridge.Omid;
import com.iab.omid.library.mmadbridge.adsession.AdEvents;
import com.iab.omid.library.mmadbridge.adsession.CreativeType;
import com.iab.omid.library.mmadbridge.adsession.ImpressionType;
import com.iab.omid.library.mmadbridge.adsession.Owner;
import com.iab.omid.library.mmadbridge.adsession.a;
import com.iab.omid.library.mmadbridge.adsession.media.MediaEvents;
import com.iab.omid.library.mmadbridge.publisher.AdSessionStatePublisher;

public class g {
    public static void a() {
        if (Omid.isActive()) {
            return;
        }
        throw new IllegalStateException("Method called before OM SDK activation");
    }

    public static void a(Owner owner, CreativeType creativeType, ImpressionType impressionType) {
        if (owner != Owner.NONE) {
            if (creativeType == CreativeType.DEFINED_BY_JAVASCRIPT && owner == Owner.NATIVE) {
                throw new IllegalArgumentException("ImpressionType/CreativeType can only be defined as DEFINED_BY_JAVASCRIPT if Impression Owner is JavaScript");
            }
            if (impressionType == ImpressionType.DEFINED_BY_JAVASCRIPT) {
                if (owner != Owner.NATIVE) {
                    return;
                }
                throw new IllegalArgumentException("ImpressionType/CreativeType can only be defined as DEFINED_BY_JAVASCRIPT if Impression Owner is JavaScript");
            }
            return;
        }
        throw new IllegalArgumentException("Impression owner is none");
    }

    public static void a(a a2) {
        g.d(a2);
        g.b(a2);
    }

    public static void a(Object object, String string2) {
        if (object != null) {
            return;
        }
        throw new IllegalArgumentException(string2);
    }

    public static void a(String string2, int n2, String string3) {
        if (string2.length() <= n2) {
            return;
        }
        throw new IllegalArgumentException(string3);
    }

    public static void a(String string2, String string3) {
        if (!TextUtils.isEmpty((CharSequence)string2)) {
            return;
        }
        throw new IllegalArgumentException(string3);
    }

    public static void b(a a2) {
        if (!a2.g()) {
            return;
        }
        throw new IllegalStateException("AdSession is finished");
    }

    public static void c(a a2) {
        if (!a2.j()) {
            return;
        }
        throw new IllegalStateException("AdSession is started");
    }

    private static void d(a a2) {
        if (a2.j()) {
            return;
        }
        throw new IllegalStateException("AdSession is not started");
    }

    public static void e(a a2) {
        if (a2.h()) {
            return;
        }
        throw new IllegalStateException("Impression event is not expected from the Native AdSession");
    }

    public static void f(a a2) {
        if (a2.i()) {
            return;
        }
        throw new IllegalStateException("Cannot create MediaEvents for JavaScript AdSession");
    }

    public static void g(a a2) {
        if (a2.getAdSessionStatePublisher().c() == null) {
            return;
        }
        throw new IllegalStateException("AdEvents already exists for AdSession");
    }

    public static void h(a a2) {
        if (a2.getAdSessionStatePublisher().d() == null) {
            return;
        }
        throw new IllegalStateException("MediaEvents already exists for AdSession");
    }
}

