/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.HashMap
 *  java.util.Map
 */
package com.applovin.impl.sdk;

import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.y;
import java.util.HashMap;
import java.util.Map;

public class z {
    private final y a;
    private final Map<String, a> b = new HashMap(4);
    private final Object c = new Object();

    z(o o2) {
        this.a = o2.F();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public a a(String string2) {
        Object object;
        Object object2 = object = this.c;
        synchronized (object2) {
            return (a)this.b.get((Object)string2);
        }
    }

    public void a(com.applovin.impl.mediation.a.a a2) {
        this.a(a2, null);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a(com.applovin.impl.mediation.a.a a2, com.applovin.impl.mediation.a.a a3) {
        Object object;
        Object object2 = object = this.c;
        synchronized (object2) {
            if (y.a()) {
                y y2 = this.a;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Tracking winning ad: ");
                stringBuilder.append((Object)a2);
                y2.b("MediationWaterfallWinnerTracker", stringBuilder.toString());
            }
            a a4 = new a(a2.a(), a2.ac(), a2.getNetworkName());
            if (a3 != null) {
                a4.d = a3.ac();
                a4.e = a3.getNetworkName();
            }
            this.b.put((Object)a2.getAdUnitId(), (Object)a4);
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void b(com.applovin.impl.mediation.a.a a2) {
        Object object;
        Object object2 = object = this.c;
        synchronized (object2) {
            String string2 = a2.getAdUnitId();
            a a3 = (a)this.b.get((Object)string2);
            if (a3 == null) {
                if (y.a()) {
                    this.a.b("MediationWaterfallWinnerTracker", "No previous winner to clear.");
                }
                return;
            }
            if (a2.a().equals((Object)a3.a())) {
                if (y.a()) {
                    y y2 = this.a;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Clearing previous winning ad: ");
                    stringBuilder.append((Object)a3);
                    y2.b("MediationWaterfallWinnerTracker", stringBuilder.toString());
                }
                this.b.remove((Object)string2);
            } else if (y.a()) {
                y y3 = this.a;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Previous winner not cleared for ad: ");
                stringBuilder.append((Object)a2);
                stringBuilder.append(" , since it could have already been updated with a new ad: ");
                stringBuilder.append((Object)a3);
                y3.b("MediationWaterfallWinnerTracker", stringBuilder.toString());
            }
            return;
        }
    }

    public static class a {
        private final String a;
        private final String b;
        private final String c;
        private String d;
        private String e;

        public a(String string2, String string3, String string4) {
            this.a = string2;
            this.b = string3;
            this.c = string4;
        }

        public String a() {
            return this.a;
        }

        protected boolean a(Object object) {
            return object instanceof a;
        }

        public String b() {
            return this.b;
        }

        public String c() {
            return this.c;
        }

        public String d() {
            return this.d;
        }

        public String e() {
            return this.e;
        }

        public boolean equals(Object object) {
            if (object == this) {
                return true;
            }
            if (!(object instanceof a)) {
                return false;
            }
            a a2 = (a)object;
            if (!a2.a(this)) {
                return false;
            }
            String string2 = this.a();
            String string3 = a2.a();
            if (string2 == null ? string3 != null : !string2.equals((Object)string3)) {
                return false;
            }
            String string4 = this.b();
            String string5 = a2.b();
            if (string4 == null ? string5 != null : !string4.equals((Object)string5)) {
                return false;
            }
            String string6 = this.c();
            String string7 = a2.c();
            if (string6 == null ? string7 != null : !string6.equals((Object)string7)) {
                return false;
            }
            String string8 = this.d();
            String string9 = a2.d();
            if (string8 == null ? string9 != null : !string8.equals((Object)string9)) {
                return false;
            }
            String string10 = this.e();
            String string11 = a2.e();
            return !(string10 == null ? string11 != null : !string10.equals((Object)string11));
        }

        public int hashCode() {
            String string2 = this.a();
            int n2 = 43;
            int n3 = string2 == null ? 43 : string2.hashCode();
            int n4 = n3 + 59;
            String string3 = this.b();
            int n5 = n4 * 59;
            int n6 = string3 == null ? 43 : string3.hashCode();
            int n7 = n5 + n6;
            String string4 = this.c();
            int n8 = n7 * 59;
            int n9 = string4 == null ? 43 : string4.hashCode();
            int n10 = n8 + n9;
            String string5 = this.d();
            int n11 = n10 * 59;
            int n12 = string5 == null ? 43 : string5.hashCode();
            int n13 = n11 + n12;
            String string6 = this.e();
            int n14 = n13 * 59;
            if (string6 != null) {
                n2 = string6.hashCode();
            }
            return n14 + n2;
        }

        public String toString() {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("MediationWaterfallWinnerTracker.WinningAd(bCode=");
            stringBuilder.append(this.a());
            stringBuilder.append(", adapterName=");
            stringBuilder.append(this.b());
            stringBuilder.append(", networkName=");
            stringBuilder.append(this.c());
            stringBuilder.append(", secondWinnerAdapterName=");
            stringBuilder.append(this.d());
            stringBuilder.append(", secondWinnerNetworkName=");
            stringBuilder.append(this.e());
            stringBuilder.append(")");
            return stringBuilder.toString();
        }
    }

}

