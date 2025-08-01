/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.net.Uri
 *  android.os.Bundle
 *  android.text.TextUtils
 *  com.applovin.communicator.AppLovinCommunicator
 *  com.applovin.impl.mediation.debugger.b.b.a
 *  com.applovin.impl.mediation.debugger.b.b.b
 *  com.applovin.impl.mediation.debugger.b.c.b
 *  com.applovin.impl.mediation.debugger.b.c.b$a
 *  com.applovin.impl.mediation.debugger.b.c.b$b
 *  com.applovin.impl.mediation.debugger.ui.b.a.a
 *  com.applovin.impl.mediation.debugger.ui.b.a.b
 *  com.applovin.impl.sdk.f
 *  com.applovin.impl.sdk.o
 *  com.applovin.sdk.AppLovinSdk
 *  com.applovin.sdk.AppLovinSdkUtils
 *  com.applovin.sdk.R
 *  com.applovin.sdk.R$color
 *  com.applovin.sdk.R$drawable
 *  java.lang.Boolean
 *  java.lang.CharSequence
 *  java.lang.Enum
 *  java.lang.Integer
 *  java.lang.NoSuchFieldError
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.ArrayList
 *  java.util.Collection
 *  java.util.Collections
 *  java.util.HashSet
 *  java.util.Iterator
 *  java.util.List
 *  java.util.Map
 *  java.util.concurrent.atomic.AtomicBoolean
 */
package com.applovin.impl.mediation.debugger.ui.b;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.applovin.communicator.AppLovinCommunicator;
import com.applovin.communicator.AppLovinCommunicatorMessage;
import com.applovin.communicator.AppLovinCommunicatorSubscriber;
import com.applovin.impl.b.a;
import com.applovin.impl.b.a.c;
import com.applovin.impl.mediation.debugger.a;
import com.applovin.impl.mediation.debugger.b.c.b;
import com.applovin.impl.mediation.debugger.ui.d.c;
import com.applovin.impl.mediation.debugger.ui.d.e;
import com.applovin.impl.sdk.f;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.p;
import com.applovin.impl.sdk.q;
import com.applovin.impl.sdk.r;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.sdk.utils.g;
import com.applovin.impl.sdk.utils.w;
import com.applovin.impl.sdk.y;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkSettings;
import com.applovin.sdk.AppLovinSdkUtils;
import com.applovin.sdk.R;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

public class b
extends com.applovin.impl.mediation.debugger.ui.d.d
implements AppLovinCommunicatorSubscriber,
a.a {
    private o a;
    private List<com.applovin.impl.mediation.debugger.b.a.a> b;
    private List<com.applovin.impl.mediation.debugger.b.a.a> d;
    private List<com.applovin.impl.mediation.debugger.b.b.b> e;
    private String f;
    private String g;
    private String h;
    private Boolean i;
    private final StringBuilder j = new StringBuilder("");
    private final AtomicBoolean k = new AtomicBoolean();
    private boolean l = false;
    private List<com.applovin.impl.mediation.debugger.b.c.b> m = new ArrayList();
    private List<com.applovin.impl.mediation.debugger.b.c.b> n = new ArrayList();
    private List<com.applovin.impl.mediation.debugger.b.c.b> o = new ArrayList();
    private List<com.applovin.impl.mediation.debugger.b.a.c> p = new ArrayList();
    private List<com.applovin.impl.mediation.debugger.b.a.c> q = new ArrayList();
    private List<com.applovin.impl.mediation.debugger.b.c.b> r = new ArrayList();
    private List<com.applovin.impl.mediation.debugger.ui.d.c> s = new ArrayList();
    private List<com.applovin.impl.mediation.debugger.ui.d.c> t = new ArrayList();
    private List<com.applovin.impl.mediation.debugger.ui.d.c> u = new ArrayList();
    private List<com.applovin.impl.mediation.debugger.ui.d.c> v = new ArrayList();
    private List<com.applovin.impl.mediation.debugger.ui.d.c> w = new ArrayList();
    private List<com.applovin.impl.mediation.debugger.ui.d.c> x = new ArrayList();
    private List<com.applovin.impl.mediation.debugger.ui.d.c> y = new ArrayList();

    public b(Context context) {
        super(context);
    }

    private b a(a.b b2) {
        int n2 = 2.a[b2.ordinal()];
        if (n2 != 1 && n2 != 2 && n2 != 3) {
            if (n2 != 4) {
                return b.c;
            }
            return b.b;
        }
        return b.c;
    }

    private com.applovin.impl.mediation.debugger.ui.d.c a(String string2) {
        c.a a2 = com.applovin.impl.mediation.debugger.ui.d.c.p();
        if (!this.a.as().a()) {
            a2.a(this.c);
        }
        StringBuilder stringBuilder = new StringBuilder();
        String string3 = StringUtils.isValidString(string2) ? "" : "Select ";
        stringBuilder.append(string3);
        stringBuilder.append("Live Network");
        c.a a3 = a2.a(stringBuilder.toString());
        if (this.a.as().a()) {
            string2 = "Enable";
        }
        return a3.b(string2).b(-16776961).d("Ad loads are not supported while Test Mode is enabled. Please restart the app and make sure your GAID has not been enabled for test mode and that you are not on an emulator.").a(true).a();
    }

    private com.applovin.impl.mediation.debugger.ui.d.c a(String string2, b b2) {
        int n2;
        int n3;
        if (b2 == b.a) {
            n3 = R.drawable.applovin_ic_check_mark_bordered;
            n2 = g.a(R.color.applovin_sdk_checkmarkColor, this.c);
        } else if (b2 == b.b) {
            n3 = R.drawable.applovin_ic_warning;
            n2 = g.a(R.color.applovin_sdk_warningColor, this.c);
        } else {
            n3 = R.drawable.applovin_ic_x_mark;
            n2 = g.a(R.color.applovin_sdk_xmarkColor, this.c);
        }
        return com.applovin.impl.mediation.debugger.ui.d.c.p().a("app-ads.txt").a(n3).c(n2).c("app-ads.txt").d(string2).a(true).a();
    }

    private com.applovin.impl.mediation.debugger.ui.d.c a(String string2, boolean bl, boolean bl2) {
        c.a a2 = com.applovin.impl.mediation.debugger.ui.d.c.p().a(string2);
        int n2 = bl ? R.drawable.applovin_ic_check_mark_bordered : R.drawable.applovin_ic_x_mark;
        c.a a3 = a2.a(n2);
        int n3 = bl ? R.color.applovin_sdk_checkmarkColor : R.color.applovin_sdk_xmarkColor;
        return a3.c(g.a(n3, this.c)).a(bl2).a();
    }

    private String a(a.b b2, String string2, String string3) {
        int n2;
        if (TextUtils.isEmpty((CharSequence)string2)) {
            string2 = "app-ads.txt URL";
        }
        if ((n2 = 2.a[b2.ordinal()]) != 1) {
            if (n2 != 2) {
                if (n2 != 3) {
                    if (n2 != 4) {
                        return "";
                    }
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Text file at ");
                    stringBuilder.append(string2);
                    stringBuilder.append(" is missing some of the suggested lines.\n\n");
                    stringBuilder.append("For more information, please visit Account -> App-Ads.txt Info at:\nhttps://dash.applovin.com/o/account?r=2#app_ads_txt");
                    return stringBuilder.toString();
                }
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Text file at ");
                stringBuilder.append(string2);
                stringBuilder.append(" is missing the required AppLovin line:\n\n");
                stringBuilder.append(string3);
                stringBuilder.append("\n\n");
                stringBuilder.append("For more information, please visit Account -> App-Ads.txt Info at:\nhttps://dash.applovin.com/o/account?r=2#app_ads_txt");
                return stringBuilder.toString();
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Unable to find app-ads.txt file or parse entries of the file at ");
            stringBuilder.append(string2);
            stringBuilder.append(".\n\n");
            stringBuilder.append("For more information, please visit Account -> App-Ads.txt Info at:\nhttps://dash.applovin.com/o/account?r=2#app_ads_txt");
            return stringBuilder.toString();
        }
        return "Could not retrieve developer website from the Play Store for this package name. Check back once this app has been published on the Play Store.";
    }

    private String a(String string2, boolean bl) {
        if (TextUtils.isEmpty((CharSequence)string2)) {
            return string2;
        }
        if (bl) {
            for (com.applovin.impl.mediation.debugger.b.a.c c2 : this.p) {
                if (!string2.equals((Object)c2.a())) continue;
                return c2.b();
            }
            for (com.applovin.impl.mediation.debugger.b.a.c c3 : this.q) {
                if (!string2.equals((Object)c3.a())) continue;
                return c3.b();
            }
        } else {
            for (com.applovin.impl.mediation.debugger.b.c.b b2 : this.r) {
                if (!string2.equals((Object)b2.h())) continue;
                string2 = b2.i();
                break;
            }
        }
        return string2;
    }

    private List<com.applovin.impl.mediation.debugger.ui.d.c> a(String string2, String string3) {
        ArrayList arrayList = new ArrayList(3);
        c.a a2 = com.applovin.impl.mediation.debugger.ui.d.c.p();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("View Ad Units (");
        stringBuilder.append(this.b.size());
        stringBuilder.append(")");
        arrayList.add((Object)a2.a(stringBuilder.toString()).a(this.c).a(true).a());
        arrayList.add((Object)this.a(string2));
        arrayList.add((Object)this.b(string3));
        if (!this.d.isEmpty()) {
            c.a a3 = com.applovin.impl.mediation.debugger.ui.d.c.p();
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("Selective Init Ad Units (");
            stringBuilder2.append(this.d.size());
            stringBuilder2.append(")");
            arrayList.add((Object)a3.a(stringBuilder2.toString()).a(this.c).a(true).a());
        }
        return arrayList;
    }

    private void a(c.a a2, String string2) {
        a2.c("MAX Ad Review").d(string2).a(R.drawable.applovin_ic_x_mark).c(g.a(R.color.applovin_sdk_xmarkColor, this.c)).a(true);
    }

    private void a(StringBuilder stringBuilder, String string2) {
        String string3 = stringBuilder.toString();
        if (string3.length() + string2.length() >= (Integer)this.a.a(com.applovin.impl.sdk.c.b.as)) {
            y.f("MediationDebuggerListAdapter", string3);
            this.j.append(string3);
            stringBuilder.setLength(1);
        }
        stringBuilder.append(string2);
    }

    private void a(List<com.applovin.impl.mediation.debugger.b.c.b> list) {
        for (com.applovin.impl.mediation.debugger.b.c.b b2 : list) {
            if (b2.g()) continue;
            if (b2.a() != b.a.b && b2.a() != b.a.c) {
                if (b2.a() == b.a.d) {
                    this.n.add((Object)b2);
                    continue;
                }
                if (b2.a() != b.a.a) continue;
                this.o.add((Object)b2);
                continue;
            }
            this.m.add((Object)b2);
        }
    }

    private com.applovin.impl.mediation.debugger.ui.d.c b(String string2) {
        c.a a2 = com.applovin.impl.mediation.debugger.ui.d.c.p();
        if (this.a.as().a()) {
            a2.a(this.c);
        }
        StringBuilder stringBuilder = new StringBuilder();
        String string3 = StringUtils.isValidString(string2) ? "" : "Select ";
        stringBuilder.append(string3);
        stringBuilder.append("Test Mode Network");
        c.a a3 = a2.a(stringBuilder.toString());
        if (!this.a.as().a()) {
            string2 = "Enable";
        }
        return a3.b(string2).b(-16776961).d("Please re-launch the app to enable test mode. This will allow the selection of test mode networks.").a(true).a();
    }

    private com.applovin.impl.mediation.debugger.ui.d.c b(String string2, String string3) {
        c.a a2 = com.applovin.impl.mediation.debugger.ui.d.c.p().a(string2);
        if (StringUtils.isValidString(string3)) {
            a2.b(string3);
        } else {
            a2.a(R.drawable.applovin_ic_x_mark);
            a2.c(g.a(R.color.applovin_sdk_xmarkColor, this.c));
        }
        return a2.a();
    }

    private com.applovin.impl.mediation.debugger.ui.d.c b(boolean bl) {
        c.a a2 = com.applovin.impl.mediation.debugger.ui.d.c.p().a("Java 8");
        int n2 = bl ? R.drawable.applovin_ic_check_mark_bordered : R.drawable.applovin_ic_x_mark;
        c.a a3 = a2.a(n2);
        int n3 = bl ? R.color.applovin_sdk_checkmarkColor : R.color.applovin_sdk_xmarkColor;
        return a3.c(g.a(n3, this.c)).c("Upgrade to Java 8").d("For optimal performance, please enable Java 8 support. This will be required in a future SDK release. See: https://dash.applovin.com/documentation/mediation/android/getting-started/integration").a(bl ^ true).a();
    }

    private void b(List<com.applovin.impl.mediation.debugger.b.a.a> list) {
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        Iterator iterator = list.iterator();
        while (iterator.hasNext()) {
            com.applovin.impl.mediation.debugger.b.a.b b2 = ((com.applovin.impl.mediation.debugger.b.a.a)iterator.next()).e();
            Iterator iterator2 = b2.d().iterator();
            while (iterator2.hasNext()) {
                hashSet.add((Object)((com.applovin.impl.mediation.debugger.b.a.e)iterator2.next()).a());
            }
            Iterator iterator3 = b2.e().iterator();
            while (iterator3.hasNext()) {
                hashSet2.add((Object)((com.applovin.impl.mediation.debugger.b.a.e)iterator3.next()).a());
            }
        }
        this.p = new ArrayList((Collection)hashSet);
        this.q = new ArrayList((Collection)hashSet2);
        Collections.sort(this.p);
        Collections.sort(this.q);
    }

    private void c(List<com.applovin.impl.mediation.debugger.b.c.b> list) {
        for (com.applovin.impl.mediation.debugger.b.c.b b2 : list) {
            if (b2.c() != b.b.e) continue;
            this.r.add((Object)b2);
        }
    }

    private List<com.applovin.impl.mediation.debugger.ui.d.c> d(List<com.applovin.impl.mediation.debugger.b.c.b> list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator iterator = list.iterator();
        while (iterator.hasNext()) {
            arrayList.add((Object)new com.applovin.impl.mediation.debugger.ui.b.a.a((com.applovin.impl.mediation.debugger.b.c.b)iterator.next(), this.c));
        }
        return arrayList;
    }

    private void o() {
        Map<String, String> map;
        StringBuilder stringBuilder = new StringBuilder("\n========== MEDIATION DEBUGGER ==========");
        stringBuilder.append("\n========== APP INFO ==========");
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append("\nDev Build - ");
        stringBuilder2.append(w.a(this.c, this.a));
        stringBuilder.append(stringBuilder2.toString());
        StringBuilder stringBuilder3 = new StringBuilder();
        stringBuilder3.append("\nTest Mode - ");
        String string2 = this.a.as().a() ? "enabled" : "disabled";
        stringBuilder3.append(string2);
        stringBuilder.append(stringBuilder3.toString());
        if (this.a.M() != null) {
            StringBuilder stringBuilder4 = new StringBuilder();
            stringBuilder4.append("\nTarget SDK - ");
            stringBuilder4.append(this.a.L().B().j());
            stringBuilder.append(stringBuilder4.toString());
        } else {
            StringBuilder stringBuilder5 = new StringBuilder();
            stringBuilder5.append("\nTarget SDK - ");
            stringBuilder5.append(this.a.K().h().get((Object)"target_sdk"));
            stringBuilder.append(stringBuilder5.toString());
        }
        stringBuilder.append("\n========== MAX ==========");
        String string3 = AppLovinSdk.VERSION;
        String string4 = (String)this.a.a(com.applovin.impl.sdk.c.b.eo);
        String string5 = f.a();
        StringBuilder stringBuilder6 = new StringBuilder();
        stringBuilder6.append("\nSDK Version - ");
        stringBuilder6.append(string3);
        stringBuilder.append(stringBuilder6.toString());
        StringBuilder stringBuilder7 = new StringBuilder();
        stringBuilder7.append("\nPlugin Version - ");
        boolean bl = StringUtils.isValidString(string4);
        String string6 = "None";
        if (!bl) {
            string4 = string6;
        }
        stringBuilder7.append(string4);
        stringBuilder.append(stringBuilder7.toString());
        StringBuilder stringBuilder8 = new StringBuilder();
        stringBuilder8.append("\nAd Review Version - ");
        if (!StringUtils.isValidString(string5)) {
            string5 = "Disabled";
        }
        stringBuilder8.append(string5);
        stringBuilder.append(stringBuilder8.toString());
        if (this.a.g() && (map = w.a(this.a.ay())) != null) {
            String string7 = (String)map.get((Object)"UnityVersion");
            StringBuilder stringBuilder9 = new StringBuilder();
            stringBuilder9.append("\nUnity Version - ");
            if (StringUtils.isValidString(string7)) {
                string6 = string7;
            }
            stringBuilder9.append(string6);
            stringBuilder.append(stringBuilder9.toString());
        }
        stringBuilder.append("\n========== PRIVACY ==========");
        stringBuilder.append(this.a.ab().b());
        stringBuilder.append(com.applovin.impl.b.a.a(this.c));
        stringBuilder.append(this.a.aa().j());
        stringBuilder.append("\n========== NETWORKS ==========");
        Iterator iterator = this.n.iterator();
        while (iterator.hasNext()) {
            this.a(stringBuilder, ((com.applovin.impl.mediation.debugger.b.c.b)iterator.next()).z());
        }
        Iterator iterator2 = this.m.iterator();
        while (iterator2.hasNext()) {
            this.a(stringBuilder, ((com.applovin.impl.mediation.debugger.b.c.b)iterator2.next()).z());
        }
        stringBuilder.append("\n========== AD UNITS ==========");
        Iterator iterator3 = this.b.iterator();
        while (iterator3.hasNext()) {
            this.a(stringBuilder, ((com.applovin.impl.mediation.debugger.b.a.a)iterator3.next()).g());
        }
        stringBuilder.append("\n========== END ==========");
        y.f("MediationDebuggerListAdapter", stringBuilder.toString());
        this.j.append(stringBuilder.toString());
    }

    /*
     * Exception decompiling
     */
    private List<com.applovin.impl.mediation.debugger.ui.d.c> p() {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl19 : ALOAD_1 : trying to set 1 previously set to 0
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:203)
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:1489)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:308)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:182)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:127)
        // org.benf.cfr.reader.entities.attributes.f.c(AttributeCode.java:96)
        // org.benf.cfr.reader.entities.g.p(Method.java:396)
        // org.benf.cfr.reader.entities.d.e(ClassFile.java:890)
        // org.benf.cfr.reader.entities.d.b(ClassFile.java:792)
        // org.benf.cfr.reader.b.a(Driver.java:128)
        // org.benf.cfr.reader.a.a(CfrDriverImpl.java:63)
        // com.njlabs.showjava.decompilers.JavaExtractionWorker.decompileWithCFR(JavaExtractionWorker.kt:61)
        // com.njlabs.showjava.decompilers.JavaExtractionWorker.doWork(JavaExtractionWorker.kt:130)
        // com.njlabs.showjava.decompilers.BaseDecompiler.withAttempt(BaseDecompiler.kt:108)
        // com.njlabs.showjava.workers.DecompilerWorker$b.run(DecompilerWorker.kt:118)
        // java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1167)
        // java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:641)
        // java.lang.Thread.run(Thread.java:929)
        throw new IllegalStateException("Decompilation failed");
    }

    private List<com.applovin.impl.mediation.debugger.ui.d.c> q() {
        Map<String, String> map;
        ArrayList arrayList = new ArrayList(7);
        arrayList.add((Object)com.applovin.impl.mediation.debugger.ui.d.c.p().a("SDK Version").b(AppLovinSdk.VERSION).a());
        String string2 = (String)this.a.a(com.applovin.impl.sdk.c.b.eo);
        c.a a2 = com.applovin.impl.mediation.debugger.ui.d.c.p().a("Plugin Version");
        boolean bl = StringUtils.isValidString(string2);
        String string3 = "None";
        if (!bl) {
            string2 = string3;
        }
        arrayList.add((Object)a2.b(string2).a());
        c.a a3 = com.applovin.impl.mediation.debugger.ui.d.c.p().a("Ad Review Version");
        String string4 = f.a();
        if (StringUtils.isValidString(string4)) {
            String string5 = f.b();
            if (StringUtils.isValidString(string5)) {
                if (string5.equals((Object)this.a.ax())) {
                    a3.b(string4);
                } else {
                    StringBuilder stringBuilder = new StringBuilder("MAX Ad Review integrated with wrong SDK key. Please check that your ");
                    String string6 = this.a.g() ? "SDK key is downloaded" : "Gradle plugin snippet is integrated";
                    stringBuilder.append(string6);
                    stringBuilder.append(" from the correct account.");
                    this.a(a3, stringBuilder.toString());
                }
            } else {
                a3.b(string4);
            }
        } else {
            this.a(a3, "Integrating MAX Ad review is OPTIONAL. This feature gives developers unprecedented transparency into the creatives the users see in their apps.");
        }
        arrayList.add((Object)a3.a());
        if (this.a.g() && (map = w.a(this.a.ay())) != null) {
            String string7 = (String)map.get((Object)"UnityVersion");
            if (StringUtils.isValidString(string7)) {
                string3 = string7;
            }
            arrayList.add((Object)this.b("Unity Version", string3));
        }
        if (this.a.aa().b()) {
            arrayList.addAll(this.r());
        }
        return arrayList;
    }

    private List<com.applovin.impl.mediation.debugger.ui.d.c> r() {
        ArrayList arrayList = new ArrayList(3);
        boolean bl = this.a.aa().c() == c.a.a;
        String string2 = bl ? "MAX Terms Flow" : "MAX Consent Flow";
        arrayList.add((Object)this.a(string2, this.a.aa().b(), false));
        boolean bl2 = this.a.aa().d() != null;
        arrayList.add((Object)this.a("Privacy Policy URL", bl2, true));
        c.a a2 = com.applovin.impl.mediation.debugger.ui.d.c.p().a("Terms of Service URL");
        if (this.a.aa().e() != null) {
            a2.a(R.drawable.applovin_ic_check_mark_bordered);
            a2.c(g.a(R.color.applovin_sdk_checkmarkColor, this.c));
            a2.a(true);
        } else {
            a2.b("None");
            a2.a(false);
        }
        arrayList.add((Object)a2.a());
        return arrayList;
    }

    private List<com.applovin.impl.mediation.debugger.ui.d.c> s() {
        ArrayList arrayList = new ArrayList(4);
        arrayList.add((Object)this.u());
        arrayList.add((Object)new com.applovin.impl.mediation.debugger.ui.b.a.b(com.applovin.impl.b.a.a(), true, this.c));
        arrayList.add((Object)new com.applovin.impl.mediation.debugger.ui.b.a.b(com.applovin.impl.b.a.b(), false, this.c));
        arrayList.add((Object)new com.applovin.impl.mediation.debugger.ui.b.a.b(com.applovin.impl.b.a.c(), true, this.c));
        return arrayList;
    }

    private List<com.applovin.impl.mediation.debugger.ui.d.c> t() {
        boolean bl = this.a.as().a();
        String string2 = this.a.as().c();
        if (StringUtils.isValidString(string2)) {
            if (bl) {
                return this.a((String)null, this.a(string2, false));
            }
            return this.a(this.a(string2, true), (String)null);
        }
        return this.a((String)null, (String)null);
    }

    private com.applovin.impl.mediation.debugger.ui.d.c u() {
        String string2 = this.a.ab().a();
        c.a a2 = com.applovin.impl.mediation.debugger.ui.d.c.a(c.b.d);
        if (!StringUtils.isValidString(string2)) {
            string2 = "none";
        }
        return a2.b(string2).a("CMP (Consent Management Platform)").a();
    }

    @Override
    protected int a(int n2) {
        if (n2 == d.a.ordinal()) {
            return this.s.size();
        }
        if (n2 == d.b.ordinal()) {
            return this.t.size();
        }
        if (n2 == d.c.ordinal()) {
            return this.u.size();
        }
        if (n2 == d.d.ordinal()) {
            return this.v.size();
        }
        if (n2 == d.e.ordinal()) {
            return this.w.size();
        }
        if (n2 == d.f.ordinal()) {
            return this.x.size();
        }
        return this.y.size();
    }

    @Override
    public void a(a.b b2, String string2) {
        if (b2 == a.b.a) {
            this.a.F();
            if (y.a()) {
                this.a.F().b("MediationDebuggerListAdapter", "Developer URI was not found; app-ads.txt row will not show on the mediation debugger");
            }
            return;
        }
        com.applovin.impl.mediation.debugger.ui.d.c c2 = this.a(this.a(b2, string2, null), this.a(b2));
        this.t.add((Object)c2);
        this.m();
    }

    @Override
    public void a(com.applovin.impl.mediation.debugger.b.b.a a2, String string2) {
        b b2;
        String string3;
        ArrayList arrayList = new ArrayList();
        for (com.applovin.impl.mediation.debugger.b.b.b b3 : this.e) {
            List list = (List)a2.a().get((Object)b3.b());
            if (list != null && list.contains((Object)b3)) continue;
            this.a.F();
            if (y.a()) {
                y y2 = this.a.F();
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(string2);
                stringBuilder.append(" is missing a required entry: ");
                stringBuilder.append(b3.f());
                y2.e("MediationDebuggerListAdapter", stringBuilder.toString());
            }
            arrayList.add((Object)b3);
        }
        if (arrayList.isEmpty()) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("All required entries found at ");
            stringBuilder.append(string2);
            stringBuilder.append(".");
            string3 = stringBuilder.toString();
            b2 = b.a;
        } else {
            com.applovin.impl.mediation.debugger.b.b.b b42;
            block7 : {
                for (com.applovin.impl.mediation.debugger.b.b.b b42 : arrayList) {
                    if (!b42.a()) continue;
                    break block7;
                }
                b42 = null;
            }
            if (b42 != null) {
                string3 = this.a(a.b.c, string2, b42.f());
                b2 = this.a(a.b.c);
            } else {
                string3 = this.a(a.b.d, string2, null);
                b2 = this.a(a.b.d);
            }
        }
        com.applovin.impl.mediation.debugger.ui.d.c c2 = this.a(string3, b2);
        this.t.add((Object)c2);
        this.m();
    }

    public void a(List<com.applovin.impl.mediation.debugger.b.c.b> list, List<com.applovin.impl.mediation.debugger.b.a.a> list2, List<com.applovin.impl.mediation.debugger.b.a.a> list3, List<com.applovin.impl.mediation.debugger.b.b.b> list4, String string2, String string3, String string4, Boolean bl, o o2) {
        this.a = o2;
        this.b = list2;
        this.d = list3;
        this.e = list4;
        this.f = string2;
        this.g = string3;
        this.h = string4;
        this.i = bl;
        if (list != null && this.k.compareAndSet(false, true)) {
            o2.F();
            if (y.a()) {
                o2.F().b("MediationDebuggerListAdapter", "Populating networks...");
            }
            this.a(list);
            this.b(list2);
            this.c(this.n);
            this.s.addAll(this.p());
            this.t.addAll(this.q());
            this.u.addAll(this.s());
            this.v.addAll(this.t());
            this.w = this.d(this.m);
            this.x = this.d(this.n);
            this.y = this.d(this.o);
            ArrayList arrayList = new ArrayList(3);
            arrayList.add((Object)"privacy_setting_updated");
            arrayList.add((Object)"network_sdk_version_updated");
            arrayList.add((Object)"live_network_updated");
            arrayList.add((Object)"test_mode_network_updated");
            AppLovinCommunicator.getInstance((Context)this.c).subscribe((AppLovinCommunicatorSubscriber)this, (List)arrayList);
            this.o();
        }
        AppLovinSdkUtils.runOnUiThread((Runnable)new Runnable(){

            public void run() {
                b.this.notifyDataSetChanged();
            }
        });
    }

    public void a(boolean bl) {
        this.l = bl;
    }

    public boolean a() {
        return this.k.get();
    }

    @Override
    protected com.applovin.impl.mediation.debugger.ui.d.c b(int n2) {
        if (n2 == d.a.ordinal()) {
            return new e("APP INFO");
        }
        if (n2 == d.b.ordinal()) {
            return new e("MAX");
        }
        if (n2 == d.c.ordinal()) {
            return new e("PRIVACY");
        }
        if (n2 == d.d.ordinal()) {
            return new e("ADS");
        }
        if (n2 == d.e.ordinal()) {
            return new e("INCOMPLETE SDK INTEGRATIONS");
        }
        if (n2 == d.f.ordinal()) {
            return new e("COMPLETED SDK INTEGRATIONS");
        }
        return new e("MISSING SDK INTEGRATIONS");
    }

    public boolean b() {
        return this.l;
    }

    public o c() {
        return this.a;
    }

    @Override
    protected List<com.applovin.impl.mediation.debugger.ui.d.c> c(int n2) {
        if (n2 == d.a.ordinal()) {
            return this.s;
        }
        if (n2 == d.b.ordinal()) {
            return this.t;
        }
        if (n2 == d.c.ordinal()) {
            return this.u;
        }
        if (n2 == d.d.ordinal()) {
            return this.v;
        }
        if (n2 == d.e.ordinal()) {
            return this.w;
        }
        if (n2 == d.f.ordinal()) {
            return this.x;
        }
        return this.y;
    }

    public List<com.applovin.impl.mediation.debugger.b.a.a> d() {
        return this.b;
    }

    @Override
    protected int e() {
        return d.h.ordinal();
    }

    public List<com.applovin.impl.mediation.debugger.b.a.a> f() {
        return this.d;
    }

    public String g() {
        return this.f;
    }

    @Override
    public String getCommunicatorId() {
        return "MediationDebuggerListAdapter";
    }

    public String h() {
        return this.g;
    }

    public List<com.applovin.impl.mediation.debugger.b.a.c> i() {
        return this.p;
    }

    public List<com.applovin.impl.mediation.debugger.b.a.c> j() {
        return this.q;
    }

    public List<com.applovin.impl.mediation.debugger.b.c.b> k() {
        return this.r;
    }

    public String l() {
        return this.j.toString();
    }

    @Override
    public void onMessageReceived(AppLovinCommunicatorMessage appLovinCommunicatorMessage) {
        if ("privacy_setting_updated".equals((Object)appLovinCommunicatorMessage.getTopic())) {
            this.u = this.s();
            this.m();
            return;
        }
        if ("network_sdk_version_updated".equals((Object)appLovinCommunicatorMessage.getTopic())) {
            this.w = this.d(this.m);
            this.x = this.d(this.n);
            this.m();
            return;
        }
        if ("live_network_updated".equals((Object)appLovinCommunicatorMessage.getTopic())) {
            this.v = this.a(this.a(appLovinCommunicatorMessage.getMessageData().getString("live_network", null), true), (String)null);
            this.m();
            return;
        }
        if ("test_mode_network_updated".equals((Object)appLovinCommunicatorMessage.getTopic())) {
            this.v = this.a((String)null, this.a(appLovinCommunicatorMessage.getMessageData().getString("test_mode_network", null), false));
            this.m();
        }
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("MediationDebuggerListAdapter{isInitialized=");
        stringBuilder.append(this.k.get());
        stringBuilder.append("}");
        return stringBuilder.toString();
    }

    public static final class a
    extends Enum<a> {
        public static final /* enum */ a a;
        public static final /* enum */ a b;
        public static final /* enum */ a c;
        public static final /* enum */ a d;
        public static final /* enum */ a e;
        private static final /* synthetic */ a[] f;

        static {
            a a2;
            a a3;
            a a4;
            a a5;
            a a6;
            a = a5 = new a();
            b = a4 = new a();
            c = a6 = new a();
            d = a2 = new a();
            e = a3 = new a();
            f = new a[]{a5, a4, a6, a2, a3};
        }

        public static a valueOf(String string2) {
            return (a)Enum.valueOf(a.class, (String)string2);
        }

        public static a[] values() {
            return (a[])f.clone();
        }
    }

    private static final class b
    extends Enum<b> {
        public static final /* enum */ b a;
        public static final /* enum */ b b;
        public static final /* enum */ b c;
        private static final /* synthetic */ b[] d;

        static {
            b b2;
            b b3;
            b b4;
            a = b4 = new b();
            b = b3 = new b();
            c = b2 = new b();
            d = new b[]{b4, b3, b2};
        }

        public static b valueOf(String string2) {
            return (b)Enum.valueOf(b.class, (String)string2);
        }

        public static b[] values() {
            return (b[])d.clone();
        }
    }

    public static final class c
    extends Enum<c> {
        public static final /* enum */ c a;
        public static final /* enum */ c b;
        public static final /* enum */ c c;
        public static final /* enum */ c d;
        public static final /* enum */ c e;
        public static final /* enum */ c f;
        public static final /* enum */ c g;
        private static final /* synthetic */ c[] h;

        static {
            c c2;
            c c3;
            c c4;
            c c5;
            c c6;
            c c7;
            c c8;
            a = c7 = new c();
            b = c5 = new c();
            c = c3 = new c();
            d = c8 = new c();
            e = c4 = new c();
            f = c6 = new c();
            g = c2 = new c();
            h = new c[]{c7, c5, c3, c8, c4, c6, c2};
        }

        public static c valueOf(String string2) {
            return (c)Enum.valueOf(c.class, (String)string2);
        }

        public static c[] values() {
            return (c[])h.clone();
        }
    }

    public static final class d
    extends Enum<d> {
        public static final /* enum */ d a;
        public static final /* enum */ d b;
        public static final /* enum */ d c;
        public static final /* enum */ d d;
        public static final /* enum */ d e;
        public static final /* enum */ d f;
        public static final /* enum */ d g;
        public static final /* enum */ d h;
        private static final /* synthetic */ d[] i;

        static {
            d d2;
            d d3;
            d d4;
            d d5;
            d d6;
            d d7;
            d d8;
            d d9;
            a = d9 = new d();
            b = d6 = new d();
            c = d2 = new d();
            d = d7 = new d();
            e = d5 = new d();
            f = d8 = new d();
            g = d3 = new d();
            h = d4 = new d();
            i = new d[]{d9, d6, d2, d7, d5, d8, d3, d4};
        }

        public static d valueOf(String string2) {
            return (d)Enum.valueOf(d.class, (String)string2);
        }

        public static d[] values() {
            return (d[])i.clone();
        }
    }

}

