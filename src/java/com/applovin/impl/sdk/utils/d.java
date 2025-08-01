/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.ContentResolver
 *  android.content.Context
 *  android.provider.Settings
 *  android.provider.Settings$Secure
 *  android.provider.Settings$SettingNotFoundException
 *  com.applovin.impl.sdk.utils.w
 *  com.applovin.sdk.AppLovinSdkUtils
 *  com.google.android.gms.ads.identifier.AdvertisingIdClient
 *  com.google.android.gms.ads.identifier.AdvertisingIdClient$Info
 *  java.lang.Enum
 *  java.lang.InterruptedException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.util.Collection
 *  java.util.HashSet
 *  java.util.Iterator
 *  java.util.concurrent.CountDownLatch
 *  java.util.concurrent.TimeUnit
 */
package com.applovin.impl.sdk.utils;

import android.content.ContentResolver;
import android.content.Context;
import android.provider.Settings;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.sdk.utils.w;
import com.applovin.impl.sdk.y;
import com.applovin.sdk.AppLovinSdkUtils;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

public class d {
    private static boolean a = true;
    private static final Object b = new Object();
    private static final Collection<CountDownLatch> c = new HashSet();
    private static boolean d = false;
    private static a e = null;

    public static a a(Context context) {
        return d.b(context);
    }

    public static boolean a() {
        return w.b((String)"com.google.android.gms.ads.identifier.AdvertisingIdClient");
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    private static a b(Context context) {
        CountDownLatch countDownLatch;
        Object object;
        block14 : {
            Object object2;
            w.i();
            Object object3 = object2 = b;
            // MONITORENTER : object3
            if (d) {
                a a2 = e;
                // MONITOREXIT : object3
                return a2;
            }
            Collection<CountDownLatch> collection = c;
            boolean bl = collection.isEmpty();
            countDownLatch = new CountDownLatch(1);
            collection.add((Object)countDownLatch);
            // MONITOREXIT : object3
            if (!bl) break block14;
            a a3 = d.c(context);
            object3 = object2;
            // MONITORENTER : object3
            d = true;
            e = a3;
            HashSet hashSet = new HashSet(collection);
            collection.clear();
            // MONITOREXIT : object3
            Iterator iterator = hashSet.iterator();
            while (iterator.hasNext()) {
                ((CountDownLatch)iterator.next()).countDown();
            }
        }
        try {
            if (!countDownLatch.await(60L, TimeUnit.SECONDS)) {
                y.j("DataCollector", "Could not collect Google Advertising ID - this will negatively impact your eCPMs! Please integrate the Google Play Services SDK into your application. More info can be found online at http://developer.android.com/google/play-services/setup.html. If you're sure you've integrated the SDK and are still seeing this message, you may need to add a ProGuard exception: -keep public class com.google.android.gms.** { public protected *; }: collection timeout");
            }
        }
        catch (InterruptedException interruptedException) {
            y.c("DataCollector", "Could not collect Google Advertising ID - this will negatively impact your eCPMs! Please integrate the Google Play Services SDK into your application. More info can be found online at http://developer.android.com/google/play-services/setup.html. If you're sure you've integrated the SDK and are still seeing this message, you may need to add a ProGuard exception: -keep public class com.google.android.gms.** { public protected *; }", interruptedException);
        }
        Object object4 = object = b;
        // MONITORENTER : object4
        a a4 = e;
        // MONITOREXIT : object4
        return a4;
        {
            catch (Throwable throwable) {}
            {
                // MONITOREXIT : object3
                throw throwable;
            }
        }
    }

    private static a c(Context context) {
        a a2 = d.collectGoogleAdvertisingInfo(context);
        if (a2 == null) {
            a2 = d.collectFireOSAdvertisingInfo(context);
        }
        if (a2 == null) {
            a2 = new a();
        }
        return a2;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static a collectFireOSAdvertisingInfo(Context context) {
        if (a) {
            try {
                ContentResolver contentResolver = context.getContentResolver();
                a a2 = new a();
                a2.a(StringUtils.emptyIfNull(Settings.Secure.getString((ContentResolver)contentResolver, (String)"advertising_id")));
                boolean bl = Settings.Secure.getInt((ContentResolver)contentResolver, (String)"limit_ad_tracking") != 0;
                a2.a(bl);
                a.a a3 = bl ? a.a.b : a.a.c;
                a2.a(a3);
                return a2;
            }
            catch (Throwable throwable) {
                y.c("DataCollector", "Unable to collect Fire OS IDFA", throwable);
            }
            catch (Settings.SettingNotFoundException settingNotFoundException) {
                y.c("DataCollector", "Unable to determine if Fire OS limited ad tracking is turned on", settingNotFoundException);
            }
        }
        a = false;
        return null;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static a collectGoogleAdvertisingInfo(Context context) {
        w.i();
        if (!d.a()) {
            if (AppLovinSdkUtils.isFireOS((Context)context)) return null;
            y.j("DataCollector", "Could not collect Google Advertising ID - this will negatively impact your eCPMs! Please integrate the Google Play Services SDK into your application. More info can be found online at http://developer.android.com/google/play-services/setup.html. If you're sure you've integrated the SDK and are still seeing this message, you may need to add a ProGuard exception: -keep public class com.google.android.gms.** { public protected *; }");
            return null;
        }
        try {
            a a2 = new a();
            AdvertisingIdClient.Info info = AdvertisingIdClient.getAdvertisingIdInfo((Context)context);
            boolean bl = info.isLimitAdTrackingEnabled();
            a2.a(bl);
            a.a a3 = bl ? a.a.b : a.a.c;
            a2.a(a3);
            a2.a(info.getId());
            return a2;
        }
        catch (Throwable throwable) {
            if (AppLovinSdkUtils.isFireOS((Context)context)) return null;
            y.c("DataCollector", "Could not collect Google Advertising ID - this will negatively impact your eCPMs! Please integrate the Google Play Services SDK into your application. More info can be found online at http://developer.android.com/google/play-services/setup.html. If you're sure you've integrated the SDK and are still seeing this message, you may need to add a ProGuard exception: -keep public class com.google.android.gms.** { public protected *; }", throwable);
            return null;
        }
    }

    public static class com.applovin.impl.sdk.utils.d$a {
        private boolean a;
        private String b = "";
        private a c = a.a;

        public void a(a a2) {
            this.c = a2;
        }

        public void a(String string) {
            this.b = string;
        }

        public void a(boolean bl) {
            this.a = bl;
        }

        public boolean a() {
            return this.a;
        }

        protected boolean a(Object object) {
            return object instanceof com.applovin.impl.sdk.utils.d$a;
        }

        public String b() {
            return this.b;
        }

        public a c() {
            return this.c;
        }

        public boolean equals(Object object) {
            if (object == this) {
                return true;
            }
            if (!(object instanceof com.applovin.impl.sdk.utils.d$a)) {
                return false;
            }
            com.applovin.impl.sdk.utils.d$a a2 = (com.applovin.impl.sdk.utils.d$a)object;
            if (!a2.a(this)) {
                return false;
            }
            if (this.a() != a2.a()) {
                return false;
            }
            String string = this.b();
            String string2 = a2.b();
            if (string == null ? string2 != null : !string.equals((Object)string2)) {
                return false;
            }
            a a3 = this.c();
            a a4 = a2.c();
            return !(a3 == null ? a4 != null : !a3.equals((Object)a4));
        }

        public int hashCode() {
            int n2 = this.a() ? 79 : 97;
            int n3 = n2 + 59;
            String string = this.b();
            int n4 = n3 * 59;
            int n5 = 43;
            int n6 = string == null ? 43 : string.hashCode();
            int n7 = n4 + n6;
            a a2 = this.c();
            int n8 = n7 * 59;
            if (a2 != null) {
                n5 = a2.hashCode();
            }
            return n8 + n5;
        }

        public String toString() {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("AdvertisingInfoCollector.AdvertisingIdInformation(adTrackingLimited=");
            stringBuilder.append(this.a());
            stringBuilder.append(", advertisingId=");
            stringBuilder.append(this.b());
            stringBuilder.append(", dntCode=");
            stringBuilder.append((Object)this.c());
            stringBuilder.append(")");
            return stringBuilder.toString();
        }

        public static final class a
        extends Enum<a> {
            public static final /* enum */ a a;
            public static final /* enum */ a b;
            public static final /* enum */ a c;
            private static final /* synthetic */ a[] e;
            private final String d;

            static {
                a a2;
                a a3;
                a a4;
                a = a4 = new a("dnt_not_set");
                b = a2 = new a("dnt_on");
                c = a3 = new a("dnt_off");
                e = new a[]{a4, a2, a3};
            }

            private a(String string2) {
                this.d = string2;
            }

            public static a valueOf(String string) {
                return (a)Enum.valueOf(a.class, (String)string);
            }

            public static a[] values() {
                return (a[])e.clone();
            }

            public String a() {
                return this.d;
            }
        }

    }

}

