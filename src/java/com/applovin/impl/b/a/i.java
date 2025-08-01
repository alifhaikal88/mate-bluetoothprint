/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.app.AlertDialog
 *  android.app.AlertDialog$Builder
 *  android.app.Dialog
 *  android.content.Context
 *  android.content.DialogInterface
 *  android.content.DialogInterface$OnClickListener
 *  android.content.DialogInterface$OnShowListener
 *  android.content.res.Resources
 *  android.net.Uri
 *  android.os.Bundle
 *  android.text.Spannable
 *  android.text.SpannableString
 *  android.text.method.LinkMovementMethod
 *  android.text.method.MovementMethod
 *  android.text.style.ClickableSpan
 *  android.view.View
 *  android.widget.TextView
 *  com.applovin.impl.b.a.d
 *  com.applovin.impl.b.a.d$a
 *  com.applovin.impl.b.a.e
 *  com.applovin.impl.b.a.g
 *  com.applovin.impl.b.a.h
 *  com.applovin.impl.b.c.e
 *  com.applovin.impl.b.c.e$a
 *  com.applovin.impl.sdk.c.b
 *  com.applovin.impl.sdk.c.d
 *  com.applovin.impl.sdk.o
 *  com.applovin.impl.sdk.utils.a
 *  com.applovin.impl.sdk.utils.b
 *  com.applovin.impl.sdk.utils.w
 *  com.applovin.sdk.AppLovinCFError
 *  com.applovin.sdk.AppLovinSdkUtils
 *  com.applovin.sdk.R
 *  com.applovin.sdk.R$string
 *  java.lang.CharSequence
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.Arrays
 *  java.util.HashMap
 *  java.util.Iterator
 *  java.util.List
 *  java.util.Map
 *  java.util.concurrent.TimeUnit
 *  java.util.regex.Pattern
 */
package com.applovin.impl.b.a;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.method.LinkMovementMethod;
import android.text.method.MovementMethod;
import android.text.style.ClickableSpan;
import android.view.View;
import android.widget.TextView;
import com.applovin.impl.b.a;
import com.applovin.impl.b.a.b;
import com.applovin.impl.b.a.c;
import com.applovin.impl.b.a.d;
import com.applovin.impl.b.a.e;
import com.applovin.impl.b.a.f;
import com.applovin.impl.b.a.g;
import com.applovin.impl.b.a.h;
import com.applovin.impl.b.c.e;
import com.applovin.impl.sdk.AppLovinCFErrorImpl;
import com.applovin.impl.sdk.EventServiceImpl;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.sdk.utils.w;
import com.applovin.impl.sdk.y;
import com.applovin.sdk.AppLovinCFError;
import com.applovin.sdk.AppLovinCFService;
import com.applovin.sdk.AppLovinSdkUtils;
import com.applovin.sdk.AppLovinWebViewActivity;
import com.applovin.sdk.R;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

public class i {
    private final o a;
    private final int b;
    private List<d> c;
    private boolean d;
    private AppLovinCFService.OnCFCompletionCallback e;
    private d f;
    private Dialog g;
    private final com.applovin.impl.sdk.utils.a h = new com.applovin.impl.sdk.utils.a(){

        public void onActivityResumed(Activity activity) {
            Bundle bundle;
            super.onActivityResumed(activity);
            if (activity instanceof AppLovinWebViewActivity) {
                return;
            }
            if (i.this.f == null) {
                return;
            }
            if (i.this.g != null) {
                bundle = i.this.g instanceof com.applovin.impl.b.c.e ? ((com.applovin.impl.b.c.e)i.this.g).a() : null;
                i.this.g.dismiss();
                i.this.g = null;
            } else {
                bundle = null;
            }
            d d2 = i.this.f;
            i.this.f = null;
            i.this.a(d2, bundle, activity);
        }
    };

    public i(o o2) {
        this.a = o2;
        this.b = (Integer)o2.a(com.applovin.impl.sdk.c.b.gX);
    }

    private d a(String string2) {
        List<d> list = this.c;
        if (list == null) {
            return null;
        }
        for (d d2 : list) {
            if (!string2.equalsIgnoreCase(d2.a())) continue;
            return d2;
        }
        return null;
    }

    private void a(d d2, Activity activity) {
        this.a(d2, null, activity);
    }

    private void a(final d d2, final Bundle bundle, final Activity activity) {
        AppLovinSdkUtils.runOnUiThread((Runnable)new Runnable(){

            public void run() {
                i.this.a.F();
                if (y.a()) {
                    y y2 = i.this.a.F();
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Transitioning to state: ");
                    stringBuilder.append((Object)d2);
                    y2.b("AppLovinSdk", stringBuilder.toString());
                }
                if (d2.b() == d.a.a) {
                    if (com.applovin.impl.sdk.utils.b.a((Activity)activity)) {
                        AppLovinSdkUtils.runOnUiThreadDelayed((Runnable)new Runnable(){

                            public void run() {
                                i.this.a(d2, i.this.a.at());
                            }
                        }, (long)TimeUnit.SECONDS.toMillis(1L));
                        return;
                    }
                    e e2 = (e)d2;
                    i.this.f = (d)e2;
                    AlertDialog.Builder builder = new AlertDialog.Builder((Context)activity);
                    builder.setCancelable(false);
                    for (final f f2 : e2.g()) {
                        DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener(){

                            public void onClick(DialogInterface dialogInterface, int n2) {
                                i.this.f = null;
                                i.this.g = null;
                                d d2 = i.this.a(f2.c());
                                if (d2 == null) {
                                    i.this.a.F();
                                    if (y.a()) {
                                        i.this.a.F().e("AppLovinSdk", "Consent flow failed to get destination state for TOS/PP alert. Finishing flow...");
                                    }
                                    i.this.b();
                                    return;
                                }
                                if ("12".equals((Object)d2.a())) {
                                    i.this.a.a(com.applovin.impl.sdk.c.d.r, (Object)false);
                                }
                                i.this.a(d2, activity);
                                if (d2.b() != d.a.a) {
                                    dialogInterface.dismiss();
                                }
                            }
                        };
                        if (f2.b() == f.a.b) {
                            builder.setPositiveButton((CharSequence)f2.a(), onClickListener);
                            continue;
                        }
                        if (f2.b() == f.a.c) {
                            builder.setNegativeButton((CharSequence)f2.a(), onClickListener);
                            continue;
                        }
                        builder.setNeutralButton((CharSequence)f2.a(), onClickListener);
                    }
                    String string2 = e2.e();
                    boolean bl = StringUtils.isValidString(string2);
                    SpannableString spannableString = null;
                    if (bl) {
                        spannableString = new SpannableString((CharSequence)string2);
                        String string3 = o.a((int)R.string.applovin_terms_of_service_text);
                        String string4 = o.a((int)R.string.applovin_privacy_policy_text);
                        if (StringUtils.containsAtLeastOneSubstring(string2, (List<String>)Arrays.asList((Object[])new String[]{string3, string4}))) {
                            final Uri uri = i.this.a.aa().e();
                            if (uri != null) {
                                ClickableSpan clickableSpan = new ClickableSpan(){

                                    public void onClick(View view) {
                                        w.a((Uri)uri, (Activity)activity, (o)i.this.a);
                                    }
                                };
                                StringUtils.addLinks((Spannable)spannableString, Pattern.compile((String)string3), clickableSpan, true);
                            }
                            ClickableSpan clickableSpan = new ClickableSpan(i.this.a.aa().d()){
                                final /* synthetic */ Uri a;
                                {
                                    this.a = uri;
                                }

                                public void onClick(View view) {
                                    w.a((Uri)this.a, (Activity)activity, (o)i.this.a);
                                }
                            };
                            StringUtils.addLinks((Spannable)spannableString, Pattern.compile((String)string4), clickableSpan, true);
                        }
                    }
                    final AlertDialog alertDialog = builder.setTitle(spannableString).setMessage((CharSequence)e2.f()).create();
                    alertDialog.setOnShowListener(new DialogInterface.OnShowListener(){

                        public void onShow(DialogInterface dialogInterface) {
                            int n2 = alertDialog.getContext().getResources().getIdentifier("android:id/alertTitle", null, null);
                            TextView textView = (TextView)alertDialog.findViewById(n2);
                            textView.setLinkTextColor(textView.getCurrentTextColor());
                            textView.setMovementMethod(LinkMovementMethod.getInstance());
                            textView.setMaxLines(i.this.b);
                        }
                    });
                    i.this.g = (Dialog)alertDialog;
                    alertDialog.show();
                    return;
                }
                if (d2.b() == d.a.b) {
                    if (com.applovin.impl.sdk.utils.b.a((Activity)activity)) {
                        AppLovinSdkUtils.runOnUiThreadDelayed((Runnable)new Runnable(){

                            public void run() {
                                i.this.a(d2, i.this.a.at());
                            }
                        }, (long)TimeUnit.SECONDS.toMillis(1L));
                        return;
                    }
                    h h2 = (h)d2;
                    com.applovin.impl.b.c.e e3 = new com.applovin.impl.b.c.e(activity, bundle, h2, i.this.a, new e.a(){

                        public void a(boolean bl, boolean bl2) {
                            i.this.a.a(com.applovin.impl.sdk.c.d.t, (Object)bl);
                            i.this.a.a(com.applovin.impl.sdk.c.d.u, (Object)bl2);
                            o o2 = i.this.a;
                            com.applovin.impl.sdk.c.d d2 = com.applovin.impl.sdk.c.d.v;
                            boolean bl3 = true;
                            o2.a(d2, (Object)bl3);
                            d d3 = i.this.a(d2.d());
                            if (d3 == null) {
                                i.this.a.F();
                                if (y.a()) {
                                    i.this.a.F().e("AppLovinSdk", "Consent flow failed to get destination state for GDPR alert. Finishing flow...");
                                }
                                i.this.b();
                                return;
                            }
                            if ("13".equals((Object)d3.a())) {
                                i.this.a.a(com.applovin.impl.sdk.c.d.r, (Object)false);
                                g g2 = (g)d3;
                                HashMap hashMap = new HashMap(3);
                                hashMap.put((Object)"paa", (Object)String.valueOf((boolean)bl));
                                hashMap.put((Object)"apa", (Object)String.valueOf((boolean)bl2));
                                hashMap.put((Object)"ppa", (Object)String.valueOf((boolean)bl3));
                                g2.a((Map)hashMap);
                            }
                            i i2 = i.this;
                            if (!bl || !bl2) {
                                bl3 = false;
                            }
                            i2.a(bl3);
                            i.this.b(false);
                            i.this.f = null;
                            i.this.g = null;
                            i.this.a(d3, activity);
                        }
                    });
                    i.this.f = d2;
                    i.this.g = (Dialog)e3;
                    e3.show();
                    return;
                }
                if (d2.b() == d.a.c) {
                    g g2 = (g)d2;
                    String string5 = g2.e();
                    Map map = g2.f();
                    if (map == null) {
                        map = new HashMap(1);
                    }
                    map.put((Object)"flow_type", (Object)i.this.a.aa().c().a());
                    i.this.a.x().trackEvent(string5, (Map<String, String>)map);
                    i.this.b((d)g2, activity);
                    return;
                }
                if (d2.b() == d.a.d) {
                    w.a((Uri)i.this.a.aa().e(), (Activity)activity, (o)i.this.a);
                    return;
                }
                if (d2.b() == d.a.e) {
                    w.a((Uri)i.this.a.aa().d(), (Activity)activity, (o)i.this.a);
                    return;
                }
                if (d2.b() == d.a.f) {
                    i.this.a(true);
                    i.this.b(d2, activity);
                    return;
                }
                if (d2.b() == d.a.g) {
                    i.this.b();
                    return;
                }
                i.this.a.F();
                if (y.a()) {
                    i.this.a.F().e("AppLovinSdk", "No destination consent flow state found!");
                }
            }

        });
    }

    private void b(d d2, Activity activity) {
        this.a(this.a(d2.d()), activity);
    }

    private d c() {
        for (d d2 : this.c) {
            if (!d2.c()) continue;
            return d2;
        }
        return null;
    }

    private boolean d() {
        Iterator iterator = this.c.iterator();
        while (iterator.hasNext()) {
            d.a a2 = ((d)iterator.next()).b();
            if (a2 != d.a.a && a2 != d.a.b) continue;
            return true;
        }
        return false;
    }

    public void a(List<d> list, boolean bl, Activity activity, AppLovinCFService.OnCFCompletionCallback onCFCompletionCallback) {
        if (this.c != null) {
            this.a.F();
            if (y.a()) {
                y y2 = this.a.F();
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unable to start states: ");
                stringBuilder.append(list);
                y2.b("AppLovinSdk", stringBuilder.toString());
            }
            this.a.F();
            if (y.a()) {
                y y3 = this.a.F();
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Consent flow already in progress for states: ");
                stringBuilder.append(this.c);
                y3.b("AppLovinSdk", stringBuilder.toString());
            }
            onCFCompletionCallback.onFlowCompleted(new AppLovinCFErrorImpl(-200, "Consent flow is already in progress."));
            return;
        }
        this.c = list;
        this.d = bl;
        this.e = onCFCompletionCallback;
        this.a.x().trackEvent("cf_start");
        o.a((Context)activity).a(this.h);
        if (!bl && this.d()) {
            this.a.a(com.applovin.impl.sdk.c.d.r, (Object)true);
        }
        this.a(this.c(), activity);
    }

    public void a(boolean bl) {
        if (this.a.aa().c() == c.a.a) {
            return;
        }
        a.b(bl, o.au());
    }

    public boolean a() {
        return this.c != null;
    }

    public void b() {
        this.a.F();
        if (y.a()) {
            this.a.F().b("AppLovinSdk", "Reinitializing SDK and ending consent flow");
        }
        this.c = null;
        this.a.E().b(this.h);
        AppLovinCFService.OnCFCompletionCallback onCFCompletionCallback = this.e;
        if (onCFCompletionCallback != null) {
            onCFCompletionCallback.onFlowCompleted(null);
            this.e = null;
        }
    }

    public void b(boolean bl) {
        if (this.a.aa().c() == c.a.a) {
            return;
        }
        a.a(bl, o.au());
    }

}

