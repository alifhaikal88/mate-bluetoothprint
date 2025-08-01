/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.ContentResolver
 *  android.location.Location
 *  android.location.LocationManager
 *  android.provider.Settings
 *  android.provider.Settings$Secure
 *  com.applovin.impl.sdk.c.b
 *  com.applovin.impl.sdk.o
 *  com.applovin.sdk.AppLovinSdkSettings
 *  java.lang.Boolean
 *  java.lang.IllegalArgumentException
 *  java.lang.Long
 *  java.lang.NullPointerException
 *  java.lang.Object
 *  java.lang.SecurityException
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.lang.Throwable
 *  java.util.concurrent.TimeUnit
 */
package com.applovin.impl.sdk;

import android.content.ContentResolver;
import android.location.Location;
import android.location.LocationManager;
import android.provider.Settings;
import com.applovin.impl.sdk.c.b;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.h;
import com.applovin.impl.sdk.y;
import com.applovin.sdk.AppLovinSdkSettings;
import java.util.concurrent.TimeUnit;

public class x {
    private final o a;
    private final LocationManager b;
    private double c;
    private double d;
    private long e;

    x(o o2) {
        this.a = o2;
        this.b = (LocationManager)o.au().getSystemService("location");
    }

    private Location a(String string, String string2) {
        block9 : {
            if (!h.a(string2, o.au())) {
                return null;
            }
            try {
                Location location = this.b.getLastKnownLocation(string);
                return location;
            }
            catch (Throwable throwable) {
                this.a.F();
                if (y.a()) {
                    y y2 = this.a.F();
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Failed to retrieve location from ");
                    stringBuilder.append(string);
                    stringBuilder.append(".");
                    y2.b("LocationManager", stringBuilder.toString(), throwable);
                    return null;
                }
            }
            catch (NullPointerException nullPointerException) {
                this.a.F();
                if (y.a()) {
                    y y3 = this.a.F();
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Failed to retrieve location from ");
                    stringBuilder.append(string);
                    stringBuilder.append(": location provider is not available.");
                    y3.b("LocationManager", stringBuilder.toString(), nullPointerException);
                    return null;
                }
            }
            catch (IllegalArgumentException illegalArgumentException) {
                this.a.F();
                if (y.a()) {
                    y y4 = this.a.F();
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Failed to retrieve location from ");
                    stringBuilder.append(string);
                    stringBuilder.append(": device does not support this location provider.");
                    y4.b("LocationManager", stringBuilder.toString(), illegalArgumentException);
                    return null;
                }
            }
            catch (SecurityException securityException) {
                this.a.F();
                if (!y.a()) break block9;
                y y5 = this.a.F();
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Failed to retrieve location from ");
                stringBuilder.append(string);
                stringBuilder.append(": access denied.");
                y5.b("LocationManager", stringBuilder.toString(), securityException);
            }
        }
        return null;
    }

    private boolean f() {
        long l2 = TimeUnit.MINUTES.toMillis(((Long)this.a.a(b.eV)).longValue());
        if (this.e != 0L && System.currentTimeMillis() - this.e < l2) {
            return false;
        }
        Location location = this.a("gps", "android.permission.ACCESS_FINE_LOCATION");
        if (location == null) {
            location = this.a("network", "android.permission.ACCESS_COARSE_LOCATION");
        }
        if (location == null) {
            return false;
        }
        this.c = location.getLatitude();
        this.d = location.getLongitude();
        this.e = System.currentTimeMillis();
        return true;
    }

    public boolean a() {
        return h.a("android.permission.ACCESS_COARSE_LOCATION", o.au());
    }

    public boolean b() {
        if (h.h()) {
            return this.b.isLocationEnabled();
        }
        boolean bl = h.c();
        boolean bl2 = true;
        if (bl) {
            if (Settings.Secure.getInt((ContentResolver)o.au().getContentResolver(), (String)"location_mode", (int)0) != 0) {
                return bl2;
            }
            bl2 = false;
        }
        return bl2;
    }

    public boolean c() {
        if (!this.a.ay().isLocationCollectionEnabled()) {
            return false;
        }
        if (!((Boolean)this.a.a(b.eU)).booleanValue()) {
            return false;
        }
        if (!this.a()) {
            return false;
        }
        if (!this.f()) {
            long l2 = this.e LCMP 0L;
            boolean bl = false;
            if (l2 != false) {
                bl = true;
            }
            return bl;
        }
        return true;
    }

    public double d() {
        return this.c;
    }

    public double e() {
        return this.d;
    }
}

