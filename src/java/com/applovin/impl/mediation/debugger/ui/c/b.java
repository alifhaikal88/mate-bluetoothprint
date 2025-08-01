/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.text.SpannableString
 *  android.text.SpannedString
 *  android.text.TextUtils
 *  android.text.style.AbsoluteSizeSpan
 *  com.applovin.impl.mediation.debugger.b.c.a
 *  com.applovin.impl.mediation.debugger.b.c.b
 *  com.applovin.impl.mediation.debugger.b.c.b$a
 *  com.applovin.impl.mediation.debugger.b.c.b$b
 *  com.applovin.impl.mediation.debugger.b.c.c
 *  com.applovin.impl.sdk.o
 *  com.applovin.impl.sdk.utils.CollectionUtils
 *  com.applovin.impl.sdk.utils.g
 *  com.applovin.mediation.adapter.MaxAdapter
 *  com.applovin.mediation.adapter.MaxAdapter$InitializationStatus
 *  com.applovin.sdk.AppLovinPrivacySettings
 *  com.applovin.sdk.R
 *  com.applovin.sdk.R$color
 *  com.applovin.sdk.R$drawable
 *  java.lang.CharSequence
 *  java.lang.Enum
 *  java.lang.Object
 *  java.lang.String
 *  java.util.ArrayList
 *  java.util.List
 */
package com.applovin.impl.mediation.debugger.ui.c;

import android.content.Context;
import android.text.SpannableString;
import android.text.SpannedString;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import com.applovin.impl.mediation.debugger.b.c.b;
import com.applovin.impl.mediation.debugger.ui.d.c;
import com.applovin.impl.mediation.debugger.ui.d.d;
import com.applovin.impl.mediation.debugger.ui.d.e;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.sdk.utils.g;
import com.applovin.mediation.adapter.MaxAdapter;
import com.applovin.sdk.AppLovinPrivacySettings;
import com.applovin.sdk.R;
import java.util.ArrayList;
import java.util.List;

public class b
extends d {
    private final com.applovin.impl.mediation.debugger.b.c.b a;
    private List<c> b;
    private final List<c> d;
    private final List<c> e;
    private final List<c> f;
    private final List<c> g;
    private SpannedString h;

    b(com.applovin.impl.mediation.debugger.b.c.b b2, Context context) {
        super(context);
        this.a = b2;
        if (b2.a() == b.a.c) {
            SpannableString spannableString = new SpannableString((CharSequence)"Tap for more information");
            spannableString.setSpan((Object)new AbsoluteSizeSpan(12, true), 0, spannableString.length(), 33);
            this.h = new SpannedString((CharSequence)spannableString);
        } else {
            this.h = new SpannedString((CharSequence)"");
        }
        this.b = this.c();
        this.d = this.a((List<com.applovin.impl.mediation.debugger.b.c.c>)b2.r());
        this.e = this.h();
        this.f = this.b((List<com.applovin.impl.mediation.debugger.b.c.a>)b2.s());
        this.g = this.i();
        this.notifyDataSetChanged();
    }

    private int a(boolean bl) {
        if (bl) {
            return R.drawable.applovin_ic_check_mark_bordered;
        }
        return R.drawable.applovin_ic_x_mark;
    }

    private c a(b.b b2) {
        c.a a2 = c.p();
        if (b2 == b.b.e) {
            a2.a(this.c);
        }
        return a2.a("Test Mode").b(b2.a()).b(b2.b()).c("Restart Required").d(b2.c()).a(true).a();
    }

    private c a(String string, String string2, boolean bl, boolean bl2) {
        c.b b2 = bl ? c.b.e : c.b.d;
        c.a a2 = c.a(b2).a(string);
        SpannedString spannedString = bl ? null : this.h;
        c.a a3 = a2.b(spannedString).c("Instructions").d(string2);
        int n2 = bl ? R.drawable.applovin_ic_check_mark_bordered : this.b(bl2);
        c.a a4 = a3.a(n2);
        int n3 = bl ? g.a((int)R.color.applovin_sdk_checkmarkColor, (Context)this.c) : this.d(bl2);
        return a4.c(n3).a(bl ^ true).a();
    }

    private List<c> a(List<com.applovin.impl.mediation.debugger.b.c.c> list) {
        ArrayList arrayList = new ArrayList(list.size());
        if (list.size() > 0) {
            for (com.applovin.impl.mediation.debugger.b.c.c c2 : list) {
                arrayList.add((Object)this.a(c2.a(), c2.b(), c2.c(), true));
            }
        }
        return arrayList;
    }

    private int b(boolean bl) {
        if (bl) {
            return R.drawable.applovin_ic_x_mark;
        }
        return R.drawable.applovin_ic_warning;
    }

    private List<c> b(List<com.applovin.impl.mediation.debugger.b.c.a> list) {
        ArrayList arrayList = new ArrayList(list.size());
        if (list.size() > 0) {
            for (com.applovin.impl.mediation.debugger.b.c.a a2 : list) {
                arrayList.add((Object)this.a(a2.a(), a2.b(), a2.c(), true));
            }
        }
        return arrayList;
    }

    private int c(boolean bl) {
        int n2 = bl ? R.color.applovin_sdk_checkmarkColor : R.color.applovin_sdk_xmarkColor;
        return g.a((int)n2, (Context)this.c);
    }

    private c c(List<String> list) {
        return c.p().a("Region/VPN Required").b(CollectionUtils.implode(list, (String)", ", (int)list.size())).a();
    }

    private List<c> c() {
        ArrayList arrayList = new ArrayList(3);
        CollectionUtils.addObjectIfExists((Object)this.d(), (List)arrayList);
        CollectionUtils.addObjectIfExists((Object)this.f(), (List)arrayList);
        CollectionUtils.addObjectIfExists((Object)this.g(), (List)arrayList);
        return arrayList;
    }

    private int d(boolean bl) {
        int n2 = bl ? R.color.applovin_sdk_xmarkColor : R.color.applovin_sdk_warningColor;
        return g.a((int)n2, (Context)this.c);
    }

    private c d() {
        c.a a2 = c.p().a("SDK").b(this.a.j());
        if (TextUtils.isEmpty((CharSequence)this.a.j())) {
            a2.a(this.a(this.a.d())).c(this.c(this.a.d()));
        }
        return a2.a();
    }

    private String e(int n2) {
        if (MaxAdapter.InitializationStatus.INITIALIZED_SUCCESS.getCode() != n2 && MaxAdapter.InitializationStatus.INITIALIZED_UNKNOWN.getCode() != n2 && MaxAdapter.InitializationStatus.DOES_NOT_APPLY.getCode() != n2) {
            if (MaxAdapter.InitializationStatus.INITIALIZED_FAILURE.getCode() == n2) {
                return "Failure";
            }
            if (MaxAdapter.InitializationStatus.INITIALIZING.getCode() == n2) {
                return "Initializing...";
            }
            return "Not Initialized";
        }
        return "Initialized";
    }

    private c f() {
        c.a a2 = c.p().a("Adapter").b(this.a.k());
        if (TextUtils.isEmpty((CharSequence)this.a.k())) {
            a2.a(this.a(this.a.e())).c(this.c(this.a.e()));
        }
        return a2.a();
    }

    private c g() {
        if (this.a.u()) {
            return null;
        }
        return c.p().a("Initialization Status").b(this.e(this.a.b())).a(false).a();
    }

    private List<c> h() {
        ArrayList arrayList = new ArrayList(1);
        if (this.a.t()) {
            arrayList.add((Object)this.a("Java 8", "For optimal performance, please enable Java 8 support. See: https://dash.applovin.com/documentation/mediation/android/getting-started/integration", o.aw(), true));
        }
        return arrayList;
    }

    private List<c> i() {
        ArrayList arrayList = new ArrayList(3);
        if (StringUtils.isValidString(this.a.w())) {
            arrayList.add((Object)c.a(c.b.d).a(this.a.w()).a());
        }
        if (this.a.c() == b.b.a) {
            return arrayList;
        }
        if (this.a.n() != null) {
            arrayList.add((Object)this.c((List<String>)this.a.n()));
        }
        if (this.a.x()) {
            boolean bl = !AppLovinPrivacySettings.isAgeRestrictedUser((Context)this.c) && AppLovinPrivacySettings.isAgeRestrictedUserSet((Context)this.c);
            arrayList.add((Object)this.a("Not an Age Restricted User", "Test mode requires Age Restricted User (COPPA) to be set to false.", bl, false));
        }
        arrayList.add((Object)this.a(this.a.c()));
        return arrayList;
    }

    @Override
    protected int a(int n2) {
        if (n2 == a.a.ordinal()) {
            return this.b.size();
        }
        if (n2 == a.b.ordinal()) {
            return this.d.size();
        }
        if (n2 == a.c.ordinal()) {
            return this.e.size();
        }
        if (n2 == a.d.ordinal()) {
            return this.f.size();
        }
        return this.g.size();
    }

    public com.applovin.impl.mediation.debugger.b.c.b a() {
        return this.a;
    }

    public boolean a(com.applovin.impl.mediation.debugger.ui.d.a a2) {
        return a2.a() == a.e.ordinal() && a2.b() == this.g.size() - 1;
    }

    @Override
    protected c b(int n2) {
        if (n2 == a.a.ordinal()) {
            return new e("INTEGRATIONS");
        }
        if (n2 == a.b.ordinal()) {
            return new e("PERMISSIONS");
        }
        if (n2 == a.c.ordinal()) {
            return new e("CONFIGURATION");
        }
        if (n2 == a.d.ordinal()) {
            return new e("DEPENDENCIES");
        }
        return new e("TEST ADS");
    }

    public void b() {
        this.b = this.c();
    }

    @Override
    protected List<c> c(int n2) {
        if (n2 == a.a.ordinal()) {
            return this.b;
        }
        if (n2 == a.b.ordinal()) {
            return this.d;
        }
        if (n2 == a.c.ordinal()) {
            return this.e;
        }
        if (n2 == a.d.ordinal()) {
            return this.f;
        }
        return this.g;
    }

    @Override
    protected int e() {
        return a.f.ordinal();
    }

    public String toString() {
        return "MediatedNetworkListAdapter{}";
    }

    public static final class a
    extends Enum<a> {
        public static final /* enum */ a a;
        public static final /* enum */ a b;
        public static final /* enum */ a c;
        public static final /* enum */ a d;
        public static final /* enum */ a e;
        public static final /* enum */ a f;
        private static final /* synthetic */ a[] g;

        static {
            a a2;
            a a3;
            a a4;
            a a5;
            a a6;
            a a7;
            a = a7 = new a();
            b = a5 = new a();
            c = a3 = new a();
            d = a2 = new a();
            e = a4 = new a();
            f = a6 = new a();
            g = new a[]{a7, a5, a3, a2, a4, a6};
        }

        public static a valueOf(String string) {
            return (a)Enum.valueOf(a.class, (String)string);
        }

        public static a[] values() {
            return (a[])g.clone();
        }
    }

}

