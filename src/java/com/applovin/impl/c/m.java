/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.net.Uri
 *  android.webkit.URLUtil
 *  com.applovin.impl.c.n
 *  com.applovin.impl.sdk.network.j
 *  com.applovin.impl.sdk.network.j$a
 *  com.applovin.impl.sdk.o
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
package com.applovin.impl.c;

import android.net.Uri;
import android.webkit.URLUtil;
import com.applovin.impl.c.a;
import com.applovin.impl.c.d;
import com.applovin.impl.c.e;
import com.applovin.impl.c.f;
import com.applovin.impl.c.i;
import com.applovin.impl.c.k;
import com.applovin.impl.c.n;
import com.applovin.impl.sdk.network.j;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.s;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.sdk.utils.aa;
import com.applovin.impl.sdk.y;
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

public class m {
    private static final DateFormat a = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSZ", Locale.US);
    private static final Random b = new Random(System.currentTimeMillis());

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static Uri a(String string2, long l2, Uri uri, f f2, o o2) {
        if (URLUtil.isValidUrl((String)string2)) {
            String string3;
            block6 : {
                try {
                    String string4 = Integer.toString((int)f2.a());
                    string3 = string2.replace((CharSequence)"[ERRORCODE]", (CharSequence)string4).replace((CharSequence)"[REASON]", (CharSequence)string4);
                    if (l2 < 0L) break block6;
                }
                catch (Throwable throwable) {
                    o2.F();
                    if (y.a()) {
                        y y2 = o2.F();
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("Unable to replace macros in URL string ");
                        stringBuilder.append(string2);
                        y2.b("VastUtils", stringBuilder.toString(), throwable);
                    }
                    o2.ag().a("VastUtils", throwable);
                    return null;
                }
                string3 = string3.replace((CharSequence)"[CONTENTPLAYHEAD]", (CharSequence)m.a(l2));
            }
            if (uri == null) return Uri.parse((String)string3.replace((CharSequence)"[CACHEBUSTING]", (CharSequence)m.a()).replace((CharSequence)"[TIMESTAMP]", (CharSequence)m.b()));
            string3 = string3.replace((CharSequence)"[ASSETURI]", (CharSequence)uri.toString());
            return Uri.parse((String)string3.replace((CharSequence)"[CACHEBUSTING]", (CharSequence)m.a()).replace((CharSequence)"[TIMESTAMP]", (CharSequence)m.b()));
        }
        o2.F();
        if (!y.a()) return null;
        o2.F().e("VastUtils", "Unable to replace macros in invalid URL string.");
        return null;
    }

    public static f a(a a2) {
        if (!m.b(a2) && !m.c(a2)) {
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
            aa aa2;
            List<aa> list = e2.b();
            int n2 = e2.b().size();
            if (n2 > 0 && (aa2 = ((aa)list.get(n2 - 1)).c("VASTAdTagURI")) != null) {
                return aa2.c();
            }
            return null;
        }
        throw new IllegalArgumentException("Unable to get resolution uri string for fetching the next wrapper or inline response in the chain");
    }

    public static String a(aa aa2, String string2, String string3) {
        String string4;
        aa aa3 = aa2.b(string2);
        if (aa3 != null && StringUtils.isValidString(string4 = aa3.c())) {
            return string4;
        }
        return string3;
    }

    private static Set<k> a(e e2, o o2) {
        if (e2 != null) {
            List<aa> list = e2.b();
            Set<k> set = new Set<k>(list.size());
            for (aa aa2 : list) {
                aa aa3 = aa2.c("Wrapper");
                if (aa3 == null) {
                    aa3 = aa2.c("InLine");
                }
                if (aa3 != null) {
                    set = m.a(set, aa3.a("Error"), e2, o2);
                    continue;
                }
                set = m.a(set, aa2.a("Error"), e2, o2);
            }
            o2.F();
            if (y.a()) {
                y y2 = o2.F();
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Retrieved ");
                stringBuilder.append(set.size());
                stringBuilder.append(" top level error trackers: ");
                stringBuilder.append(set);
                y2.b("VastUtils", stringBuilder.toString());
            }
            return set;
        }
        return null;
    }

    private static Set<k> a(Set<k> set, List<aa> list, e e2, o o2) {
        if (list != null) {
            Iterator iterator = list.iterator();
            while (iterator.hasNext()) {
                k k2 = k.a((aa)iterator.next(), e2, o2);
                if (k2 == null) continue;
                set.add((Object)k2);
            }
        }
        return set;
    }

    public static void a(e e2, AppLovinAdLoadListener appLovinAdLoadListener, f f2, int n2, o o2) {
        if (o2 != null) {
            if (appLovinAdLoadListener != null) {
                appLovinAdLoadListener.failedToReceiveAd(n2);
            }
            m.a(m.a(e2, o2), f2, o2);
            return;
        }
        throw new IllegalArgumentException("Unable to handle failure. No sdk specified.");
    }

    public static void a(aa aa2, Map<String, Set<k>> map, e e2, o o2) {
        IllegalArgumentException illegalArgumentException;
        if (o2 != null) {
            List<aa> list;
            if (aa2 == null) {
                o2.F();
                if (y.a()) {
                    o2.F().e("VastUtils", "Unable to render event trackers; null node provided");
                }
                return;
            }
            if (map == null) {
                o2.F();
                if (y.a()) {
                    o2.F().e("VastUtils", "Unable to render event trackers; null event trackers provided");
                }
                return;
            }
            aa aa3 = aa2.b("TrackingEvents");
            if (aa3 != null && (list = aa3.a("Tracking")) != null) {
                for (aa aa4 : list) {
                    String string2 = (String)aa4.b().get((Object)"event");
                    if (StringUtils.isValidString(string2)) {
                        k k2 = k.a(aa4, e2, o2);
                        if (k2 == null) continue;
                        Set set = (Set)map.get((Object)string2);
                        if (set != null) {
                            set.add((Object)k2);
                            continue;
                        }
                        HashSet hashSet = new HashSet();
                        hashSet.add((Object)k2);
                        map.put((Object)string2, (Object)hashSet);
                        continue;
                    }
                    o2.F();
                    if (!y.a()) continue;
                    y y2 = o2.F();
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Could not find event for tracking node = ");
                    stringBuilder.append((Object)aa4);
                    y2.e("VastUtils", stringBuilder.toString());
                }
            }
            return;
        }
        illegalArgumentException = new IllegalArgumentException("Unable to render event trackers. No sdk specified.");
        throw illegalArgumentException;
    }

    public static void a(List<aa> list, Set<k> set, e e2, o o2) {
        IllegalArgumentException illegalArgumentException;
        if (o2 != null) {
            if (list == null) {
                o2.F();
                if (y.a()) {
                    o2.F().e("VastUtils", "Unable to render trackers; null nodes provided");
                }
                return;
            }
            if (set == null) {
                o2.F();
                if (y.a()) {
                    o2.F().e("VastUtils", "Unable to render trackers; null trackers provided");
                }
                return;
            }
            Iterator iterator = list.iterator();
            while (iterator.hasNext()) {
                k k2 = k.a((aa)iterator.next(), e2, o2);
                if (k2 == null) continue;
                set.add((Object)k2);
            }
            return;
        }
        illegalArgumentException = new IllegalArgumentException("Unable to render trackers. No sdk specified.");
        throw illegalArgumentException;
    }

    public static void a(Set<k> set, long l2, Uri uri, f f2, o o2) {
        IllegalArgumentException illegalArgumentException;
        if (o2 != null) {
            if (set != null && !set.isEmpty()) {
                Iterator iterator = set.iterator();
                while (iterator.hasNext()) {
                    Uri uri2 = m.a(((k)iterator.next()).b(), l2, uri, f2, o2);
                    if (uri2 == null) continue;
                    o2.ai().a(j.p().c(uri2.toString()).a(false).a(), false);
                }
            }
            return;
        }
        illegalArgumentException = new IllegalArgumentException("Unable to fire trackers. No sdk specified.");
        throw illegalArgumentException;
    }

    public static void a(Set<k> set, f f2, o o2) {
        m.a(set, -1L, null, f2, o2);
    }

    public static void a(Set<k> set, o o2) {
        m.a(set, -1L, null, f.a, o2);
    }

    public static boolean a(aa aa2) {
        if (aa2 != null) {
            return aa2.c("Wrapper") != null;
        }
        throw new IllegalArgumentException("Unable to check if a given XmlNode contains a wrapper response");
    }

    private static String b() {
        DateFormat dateFormat = a;
        dateFormat.setTimeZone(TimeZone.getDefault());
        return dateFormat.format(new Date());
    }

    public static boolean b(a a2) {
        if (a2 == null) {
            return false;
        }
        n n2 = a2.aT();
        boolean bl = false;
        if (n2 != null) {
            List list = n2.a();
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

    public static boolean b(aa aa2) {
        if (aa2 != null) {
            return aa2.c("InLine") != null;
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
                d d2 = a2.aV();
                bl = false;
                if (d2 == null) break block4;
                i i2 = d2.b();
                bl = false;
                if (i2 == null) break block4;
                if (i2.b() != null) break block5;
                boolean bl2 = StringUtils.isValidString(i2.c());
                bl = false;
                if (!bl2) break block4;
            }
            bl = true;
        }
        return bl;
    }
}

