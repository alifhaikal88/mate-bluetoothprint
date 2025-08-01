/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.net.Uri
 *  android.webkit.URLUtil
 *  com.applovin.impl.a.a
 *  com.applovin.impl.sdk.utils.r
 *  com.applovin.impl.sdk.w
 *  com.applovin.sdk.AppLovinAdLoadListener
 *  java.lang.CharSequence
 *  java.lang.IllegalArgumentException
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.lang.Throwable
 *  java.text.DateFormat
 *  java.text.SimpleDateFormat
 *  java.util.Date
 *  java.util.HashSet
 *  java.util.Iterator
 *  java.util.List
 *  java.util.Locale
 *  java.util.Map
 *  java.util.Random
 *  java.util.Set
 *  java.util.TimeZone
 *  java.util.concurrent.TimeUnit
 */
package com.applovin.impl.a;

import android.net.Uri;
import android.webkit.URLUtil;
import com.applovin.impl.a.a;
import com.applovin.impl.a.d;
import com.applovin.impl.a.e;
import com.applovin.impl.a.f;
import com.applovin.impl.a.h;
import com.applovin.impl.a.j;
import com.applovin.impl.a.m;
import com.applovin.impl.a.n;
import com.applovin.impl.sdk.network.h;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.sdk.utils.r;
import com.applovin.impl.sdk.w;
import com.applovin.sdk.AppLovinAdLoadListener;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;

public class l {
    private static final DateFormat a = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSZ", Locale.US);
    private static final Random b = new Random(System.currentTimeMillis());

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static Uri a(String string, long l2, Uri uri, f f2, com.applovin.impl.sdk.n n2) {
        if (URLUtil.isValidUrl((String)string)) {
            String string2;
            block5 : {
                try {
                    String string3 = Integer.toString((int)f2.a());
                    string2 = string.replace((CharSequence)"[ERRORCODE]", (CharSequence)string3).replace((CharSequence)"[REASON]", (CharSequence)string3);
                    if (l2 < 0L) break block5;
                }
                catch (Throwable throwable) {
                    if (!w.a()) return null;
                    w w2 = n2.A();
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Unable to replace macros in URL string ");
                    stringBuilder.append(string);
                    w2.b("VastUtils", stringBuilder.toString(), throwable);
                    return null;
                }
                string2 = string2.replace((CharSequence)"[CONTENTPLAYHEAD]", (CharSequence)l.a(l2));
            }
            if (uri == null) return Uri.parse((String)string2.replace((CharSequence)"[CACHEBUSTING]", (CharSequence)l.a()).replace((CharSequence)"[TIMESTAMP]", (CharSequence)l.b()));
            string2 = string2.replace((CharSequence)"[ASSETURI]", (CharSequence)uri.toString());
            return Uri.parse((String)string2.replace((CharSequence)"[CACHEBUSTING]", (CharSequence)l.a()).replace((CharSequence)"[TIMESTAMP]", (CharSequence)l.b()));
        }
        if (!w.a()) return null;
        n2.A().e("VastUtils", "Unable to replace macros in invalid URL string.");
        return null;
    }

    public static f a(a a2) {
        if (!l.b(a2) && !l.c(a2)) {
            return f.f;
        }
        return null;
    }

    private static String a() {
        return Integer.toString((int)(10000000 + b.nextInt(89999999)));
    }

    private static String a(long l2) {
        if (l2 > 0L) {
            long l3 = TimeUnit.SECONDS.toHours(l2);
            long l4 = TimeUnit.SECONDS.toMinutes(l2) % TimeUnit.MINUTES.toSeconds(1L);
            long l5 = l2 % TimeUnit.MINUTES.toSeconds(1L);
            Locale locale = Locale.US;
            Object[] arrobject = new Object[]{l3, l4, l5};
            return String.format((Locale)locale, (String)"%02d:%02d:%02d.000", (Object[])arrobject);
        }
        return "00:00:00.000";
    }

    public static String a(e e2) {
        if (e2 != null) {
            r r2;
            List<r> list = e2.b();
            int n2 = e2.b().size();
            if (n2 > 0 && (r2 = ((r)list.get(n2 - 1)).c("VASTAdTagURI")) != null) {
                return r2.c();
            }
            return null;
        }
        throw new IllegalArgumentException("Unable to get resolution uri string for fetching the next wrapper or inline response in the chain");
    }

    public static String a(r r2, String string, String string2) {
        String string3;
        r r3 = r2.b(string);
        if (r3 != null && StringUtils.isValidString(string3 = r3.c())) {
            return string3;
        }
        return string2;
    }

    private static Set<j> a(e e2, com.applovin.impl.sdk.n n2) {
        if (e2 != null) {
            List<r> list = e2.b();
            Set<j> set = new Set<j>(list.size());
            for (r r2 : list) {
                r r3 = r2.c("Wrapper");
                if (r3 == null) {
                    r3 = r2.c("InLine");
                }
                List list2 = r3 != null ? r3.a("Error") : r2.a("Error");
                set = l.a(set, (List<r>)list2, e2, n2);
            }
            if (w.a()) {
                w w2 = n2.A();
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Retrieved ");
                stringBuilder.append(set.size());
                stringBuilder.append(" top level error trackers: ");
                stringBuilder.append(set);
                w2.b("VastUtils", stringBuilder.toString());
            }
            return set;
        }
        return null;
    }

    private static Set<j> a(Set<j> set, List<r> list, e e2, com.applovin.impl.sdk.n n2) {
        if (list != null) {
            Iterator iterator = list.iterator();
            while (iterator.hasNext()) {
                j j2 = j.a((r)iterator.next(), e2, n2);
                if (j2 == null) continue;
                set.add((Object)j2);
            }
        }
        return set;
    }

    public static void a(e e2, AppLovinAdLoadListener appLovinAdLoadListener, f f2, int n2, com.applovin.impl.sdk.n n3) {
        if (n3 != null) {
            if (appLovinAdLoadListener != null) {
                appLovinAdLoadListener.failedToReceiveAd(n2);
            }
            l.a(l.a(e2, n3), f2, n3);
            return;
        }
        throw new IllegalArgumentException("Unable to handle failure. No sdk specified.");
    }

    public static void a(r r2, Map<String, Set<j>> map, e e2, com.applovin.impl.sdk.n n2) {
        IllegalArgumentException illegalArgumentException;
        if (n2 != null) {
            List list;
            if (r2 == null) {
                if (w.a()) {
                    n2.A().e("VastUtils", "Unable to render event trackers; null node provided");
                }
                return;
            }
            if (map == null) {
                if (w.a()) {
                    n2.A().e("VastUtils", "Unable to render event trackers; null event trackers provided");
                }
                return;
            }
            r r3 = r2.b("TrackingEvents");
            if (r3 != null && (list = r3.a("Tracking")) != null) {
                for (r r4 : list) {
                    String string = (String)r4.b().get((Object)"event");
                    if (StringUtils.isValidString(string)) {
                        j j2 = j.a(r4, e2, n2);
                        if (j2 == null) continue;
                        Set set = (Set)map.get((Object)string);
                        if (set != null) {
                            set.add((Object)j2);
                            continue;
                        }
                        HashSet hashSet = new HashSet();
                        hashSet.add((Object)j2);
                        map.put((Object)string, (Object)hashSet);
                        continue;
                    }
                    if (!w.a()) continue;
                    w w2 = n2.A();
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Could not find event for tracking node = ");
                    stringBuilder.append((Object)r4);
                    w2.e("VastUtils", stringBuilder.toString());
                }
            }
            return;
        }
        illegalArgumentException = new IllegalArgumentException("Unable to render event trackers. No sdk specified.");
        throw illegalArgumentException;
    }

    public static void a(List<r> list, Set<j> set, e e2, com.applovin.impl.sdk.n n2) {
        IllegalArgumentException illegalArgumentException;
        if (n2 != null) {
            if (list == null) {
                if (w.a()) {
                    n2.A().e("VastUtils", "Unable to render trackers; null nodes provided");
                }
                return;
            }
            if (set == null) {
                if (w.a()) {
                    n2.A().e("VastUtils", "Unable to render trackers; null trackers provided");
                }
                return;
            }
            Iterator iterator = list.iterator();
            while (iterator.hasNext()) {
                j j2 = j.a((r)iterator.next(), e2, n2);
                if (j2 == null) continue;
                set.add((Object)j2);
            }
            return;
        }
        illegalArgumentException = new IllegalArgumentException("Unable to render trackers. No sdk specified.");
        throw illegalArgumentException;
    }

    public static void a(Set<j> set, long l2, Uri uri, f f2, com.applovin.impl.sdk.n n2) {
        IllegalArgumentException illegalArgumentException;
        if (n2 != null) {
            if (set != null && !set.isEmpty()) {
                Iterator iterator = set.iterator();
                while (iterator.hasNext()) {
                    Uri uri2 = l.a(((j)iterator.next()).b(), l2, uri, f2, n2);
                    if (uri2 == null) continue;
                    n2.U().a(com.applovin.impl.sdk.network.h.o().c(uri2.toString()).a(false).a(), false);
                }
            }
            return;
        }
        illegalArgumentException = new IllegalArgumentException("Unable to fire trackers. No sdk specified.");
        throw illegalArgumentException;
    }

    public static void a(Set<j> set, f f2, com.applovin.impl.sdk.n n2) {
        l.a(set, -1L, null, f2, n2);
    }

    public static void a(Set<j> set, com.applovin.impl.sdk.n n2) {
        l.a(set, -1L, null, f.a, n2);
    }

    public static boolean a(r r2) {
        if (r2 != null) {
            return r2.c("Wrapper") != null;
        }
        throw new IllegalArgumentException("Unable to check if a given XmlNode contains a wrapper response");
    }

    private static String b() {
        a.setTimeZone(TimeZone.getDefault());
        return a.format(new Date());
    }

    public static boolean b(a a2) {
        if (a2 == null) {
            return false;
        }
        m m2 = a2.m();
        boolean bl = false;
        if (m2 != null) {
            List<n> list = m2.a();
            bl = false;
            if (list != null) {
                boolean bl2 = list.isEmpty();
                bl = false;
                if (!bl2) {
                    bl = true;
                }
            }
        }
        return bl;
    }

    public static boolean b(r r2) {
        if (r2 != null) {
            return r2.c("InLine") != null;
        }
        throw new IllegalArgumentException("Unable to check if a given XmlNode contains an inline response");
    }

    public static boolean c(a a2) {
        boolean bl;
        block4 : {
            block5 : {
                if (a2 == null) {
                    return false;
                }
                d d2 = a2.aL();
                bl = false;
                if (d2 == null) break block4;
                h h2 = d2.b();
                bl = false;
                if (h2 == null) break block4;
                if (h2.b() != null) break block5;
                boolean bl2 = StringUtils.isValidString(h2.c());
                bl = false;
                if (!bl2) break block4;
            }
            bl = true;
        }
        return bl;
    }
}

