/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.app.AlertDialog
 *  android.app.AlertDialog$Builder
 *  android.content.Context
 *  android.content.DialogInterface
 *  android.content.DialogInterface$OnClickListener
 *  android.content.res.Resources
 *  android.net.Uri
 *  android.os.Bundle
 *  com.applovin.communicator.AppLovinCommunicator
 *  com.applovin.communicator.AppLovinCommunicatorPublisher
 *  com.applovin.communicator.AppLovinCommunicatorSubscriber
 *  com.applovin.impl.b.a.a
 *  com.applovin.impl.b.a.d
 *  com.applovin.impl.b.a.j
 *  com.applovin.impl.sdk.c.b
 *  com.applovin.impl.sdk.c.d
 *  com.applovin.impl.sdk.o
 *  com.applovin.impl.sdk.utils.u
 *  com.applovin.impl.sdk.utils.w
 *  com.applovin.sdk.AppLovinCFError
 *  com.applovin.sdk.AppLovinSdkUtils
 *  java.lang.Boolean
 *  java.lang.CharSequence
 *  java.lang.IllegalStateException
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.ArrayList
 *  java.util.Collection
 *  java.util.Iterator
 *  java.util.List
 *  java.util.Map
 *  org.json.JSONArray
 *  org.json.JSONObject
 */
package com.applovin.impl.b.a;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import com.applovin.communicator.AppLovinCommunicator;
import com.applovin.communicator.AppLovinCommunicatorMessage;
import com.applovin.communicator.AppLovinCommunicatorMessagingService;
import com.applovin.communicator.AppLovinCommunicatorPublisher;
import com.applovin.communicator.AppLovinCommunicatorSubscriber;
import com.applovin.impl.b.a.a;
import com.applovin.impl.b.a.c;
import com.applovin.impl.b.a.d;
import com.applovin.impl.b.a.i;
import com.applovin.impl.b.a.j;
import com.applovin.impl.sdk.AppLovinCFErrorImpl;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.sdk.utils.u;
import com.applovin.impl.sdk.utils.w;
import com.applovin.impl.sdk.y;
import com.applovin.sdk.AppLovinCFError;
import com.applovin.sdk.AppLovinCFService;
import com.applovin.sdk.AppLovinSdkSettings;
import com.applovin.sdk.AppLovinSdkUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

public class b
implements AppLovinCommunicatorPublisher,
AppLovinCommunicatorSubscriber {
    private final o a;
    private final i b;
    private List<d> c;
    private boolean d;

    public b(o o2) {
        this.a = o2;
        this.b = new i(o2);
    }

    public static c a(Context context) {
        String string2 = w.a((int)context.getResources().getIdentifier("applovin_settings", "raw", context.getPackageName()), (Context)context, null);
        JSONObject jSONObject = StringUtils.isValidString(string2) ? JsonUtils.jsonObjectFromJsonString(string2, new JSONObject()) : new JSONObject();
        if (b.c(jSONObject) == c.a.b) {
            return b.b(JsonUtils.getJSONObject(jSONObject, "consent_flow_settings", new JSONObject()));
        }
        return b.a(JsonUtils.getJSONObject(jSONObject, "terms_flow_settings", new JSONObject()));
    }

    public static c a(JSONObject jSONObject) {
        Boolean bl = JsonUtils.getBoolean(jSONObject, "terms_flow_enabled", false);
        String string2 = JsonUtils.getString(jSONObject, "terms_flow_terms_of_service", null);
        Uri uri = StringUtils.isValidString(string2) ? Uri.parse((String)string2) : null;
        String string3 = JsonUtils.getString(jSONObject, "terms_flow_privacy_policy", null);
        boolean bl2 = StringUtils.isValidString(string3);
        Uri uri2 = null;
        if (bl2) {
            uri2 = Uri.parse((String)string3);
        }
        return new c(bl, uri2, uri);
    }

    private List<Uri> a(com.applovin.impl.sdk.c.b<String> b2) {
        List list = this.a.b(b2);
        ArrayList arrayList = new ArrayList(list.size());
        Iterator iterator = list.iterator();
        while (iterator.hasNext()) {
            arrayList.add((Object)Uri.parse((String)((String)iterator.next())));
        }
        return arrayList;
    }

    private static List<Uri> a(JSONObject jSONObject, String string2) {
        JSONArray jSONArray = JsonUtils.getJSONArray(jSONObject, string2, new JSONArray());
        ArrayList arrayList = new ArrayList(jSONArray.length());
        for (int i2 = 0; i2 < jSONArray.length(); ++i2) {
            Object object = JsonUtils.getObjectAtIndex(jSONArray, i2, null);
            if (object instanceof String) {
                arrayList.add((Object)Uri.parse((String)((String)object)));
                continue;
            }
            y.h("AppLovinSdk", "URIs need to be of type string");
        }
        return arrayList;
    }

    private void a(final Activity activity, Runnable runnable) {
        if (this.a().getPrivacyPolicyUri() == null) {
            AppLovinSdkUtils.runOnUiThread((Runnable)new Runnable(){

                public void run() {
                    final Uri uri = b.this.k();
                    new AlertDialog.Builder((Context)activity).setTitle((CharSequence)"Missing Privacy Policy URL").setMessage((CharSequence)"You cannot use the AppLovin SDK's consent flow without defining a Privacy Policy URL").setNeutralButton((CharSequence)"Go To Documentation", new DialogInterface.OnClickListener(){

                        public void onClick(DialogInterface dialogInterface, int n2) {
                            u.a((Uri)uri, (Context)o.au(), (o)b.this.a);
                            StringBuilder stringBuilder = new StringBuilder();
                            stringBuilder.append("You cannot use the AppLovin SDK's consent flow without defining a Privacy Policy URL Please refer to ");
                            stringBuilder.append(uri.toString());
                            throw new IllegalStateException(stringBuilder.toString());
                        }
                    }).setNegativeButton((CharSequence)"DISMISS", new DialogInterface.OnClickListener(){

                        public void onClick(DialogInterface dialogInterface, int n2) {
                            StringBuilder stringBuilder = new StringBuilder();
                            stringBuilder.append("You cannot use the AppLovin SDK's consent flow without defining a Privacy Policy URL Please refer to ");
                            stringBuilder.append(uri.toString());
                            throw new IllegalStateException(stringBuilder.toString());
                        }
                    }).create().show();
                }

            });
            return;
        }
        runnable.run();
    }

    public static c b(JSONObject jSONObject) {
        Boolean bl = JsonUtils.getBoolean(jSONObject, "consent_flow_enabled", false);
        String string2 = JsonUtils.getString(jSONObject, "consent_flow_terms_of_service", null);
        Uri uri = StringUtils.isValidString(string2) ? Uri.parse((String)string2) : null;
        String string3 = JsonUtils.getString(jSONObject, "consent_flow_privacy_policy", null);
        boolean bl2 = StringUtils.isValidString(string3);
        Uri uri2 = null;
        if (bl2) {
            uri2 = Uri.parse((String)string3);
        }
        Uri uri3 = uri2;
        List<Uri> list = b.a(jSONObject, "consent_flow_advertising_partners");
        Boolean bl3 = JsonUtils.getBoolean(jSONObject, "consent_flow_should_include_default_advertising_partners", true);
        List<Uri> list2 = b.a(jSONObject, "consent_flow_analytics_partners");
        Boolean bl4 = JsonUtils.getBoolean(jSONObject, "consent_flow_should_include_default_analytics_partners", true);
        c c2 = new c(bl, c.a.b, uri3, uri, list, bl3, list2, bl4);
        return c2;
    }

    private void b(final Activity activity, Runnable runnable) {
        if (this.f().isEmpty()) {
            AppLovinSdkUtils.runOnUiThread((Runnable)new Runnable(){

                public void run() {
                    final Uri uri = b.this.k();
                    new AlertDialog.Builder((Context)activity).setTitle((CharSequence)"Missing Advertising Partner URLs").setMessage((CharSequence)"You cannot use the AppLovin SDK's consent flow without adding a list of advertising partner URLs").setNeutralButton((CharSequence)"Go To Documentation", new DialogInterface.OnClickListener(){

                        public void onClick(DialogInterface dialogInterface, int n2) {
                            u.a((Uri)uri, (Context)o.au(), (o)b.this.a);
                            StringBuilder stringBuilder = new StringBuilder();
                            stringBuilder.append("You cannot use the AppLovin SDK's consent flow without adding a list of advertising partner URLs Please refer to ");
                            stringBuilder.append(uri.toString());
                            throw new IllegalStateException(stringBuilder.toString());
                        }
                    }).setNegativeButton((CharSequence)"DISMISS", new DialogInterface.OnClickListener(){

                        public void onClick(DialogInterface dialogInterface, int n2) {
                            StringBuilder stringBuilder = new StringBuilder();
                            stringBuilder.append("You cannot use the AppLovin SDK's consent flow without adding a list of advertising partner URLs Please refer to ");
                            stringBuilder.append(uri.toString());
                            throw new IllegalStateException(stringBuilder.toString());
                        }
                    }).create().show();
                }

            });
            return;
        }
        runnable.run();
    }

    private static c.a c(JSONObject jSONObject) {
        if (jSONObject.has("consent_flow_settings")) {
            return c.a.b;
        }
        return c.a.a;
    }

    private void c(final Activity activity, Runnable runnable) {
        if (this.g().isEmpty()) {
            AppLovinSdkUtils.runOnUiThread((Runnable)new Runnable(){

                public void run() {
                    final Uri uri = b.this.k();
                    new AlertDialog.Builder((Context)activity).setTitle((CharSequence)"Missing Analytics Partner URLs").setMessage((CharSequence)"You cannot use the AppLovin SDK's consent flow without adding a list of analytics partner URLs").setNeutralButton((CharSequence)"Go To Documentation", new DialogInterface.OnClickListener(){

                        public void onClick(DialogInterface dialogInterface, int n2) {
                            u.a((Uri)uri, (Context)o.au(), (o)b.this.a);
                            StringBuilder stringBuilder = new StringBuilder();
                            stringBuilder.append("You cannot use the AppLovin SDK's consent flow without adding a list of analytics partner URLs Please refer to ");
                            stringBuilder.append(uri.toString());
                            throw new IllegalStateException(stringBuilder.toString());
                        }
                    }).setNegativeButton((CharSequence)"DISMISS", new DialogInterface.OnClickListener(){

                        public void onClick(DialogInterface dialogInterface, int n2) {
                            StringBuilder stringBuilder = new StringBuilder();
                            stringBuilder.append("You cannot use the AppLovin SDK's consent flow without adding a list of analytics partner URLs Please refer to ");
                            stringBuilder.append(uri.toString());
                            throw new IllegalStateException(stringBuilder.toString());
                        }
                    }).create().show();
                }

            });
            return;
        }
        runnable.run();
    }

    private Uri k() {
        com.applovin.impl.sdk.c.b b2 = this.a.g() ? com.applovin.impl.sdk.c.b.gW : com.applovin.impl.sdk.c.b.gV;
        return Uri.parse((String)((String)this.a.a(b2)));
    }

    public c a() {
        return (c)this.a.ay().getTermsFlowSettings();
    }

    public void a(final Activity activity, final AppLovinCFService.OnCFCompletionCallback onCFCompletionCallback) {
        List<d> list = this.c;
        if (list != null && list.size() > 0 && this.b()) {
            this.a(activity, new Runnable(){

                public void run() {
                    final Runnable runnable = new Runnable(){

                        public void run() {
                            b.this.b.a((List<d>)b.this.c, b.this.d, activity, new AppLovinCFService.OnCFCompletionCallback(){

                                @Override
                                public void onFlowCompleted(AppLovinCFError appLovinCFError) {
                                    if (appLovinCFError == null) {
                                        b.this.c = null;
                                        b.this.d = false;
                                    }
                                    onCFCompletionCallback.onFlowCompleted(appLovinCFError);
                                }
                            });
                        }

                    };
                    if (b.this.c() == c.a.a) {
                        runnable.run();
                        return;
                    }
                    b.this.b(activity, new Runnable(){

                        public void run() {
                            b.this.c(activity, runnable);
                        }
                    });
                }

            });
            return;
        }
        onCFCompletionCallback.onFlowCompleted(new AppLovinCFErrorImpl(-100, "Failed to start consent flow. Please make sure that the consent flow is enabled."));
    }

    public void a(boolean bl) {
        if (!this.a.e() && this.b()) {
            if (this.a().a() == c.a.b) {
                this.a.F();
                if (y.a()) {
                    this.a.F().b("AppLovinSdk", "Generating Unified Consent Flow...");
                }
                this.c = a.a((o)this.a, (boolean)bl);
                this.d = bl;
                this.a.a(com.applovin.impl.sdk.c.d.q, (Object)false);
            } else {
                this.a.F();
                if (y.a()) {
                    this.a.F().b("AppLovinSdk", "Generating Terms Flow...");
                }
                this.c = a.a((o)this.a);
            }
        }
        if (w.f((Context)o.au())) {
            AppLovinCommunicator.getInstance((Context)o.au()).subscribe((AppLovinCommunicatorSubscriber)this, "start_sdk_consent_flow");
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public boolean b() {
        Map<String, String> map = this.a.ay().getExtraParameters();
        boolean bl = map.containsKey((Object)"consent_flow_enabled");
        boolean bl2 = true;
        if (bl) {
            if (!Boolean.parseBoolean((String)((String)map.get((Object)"consent_flow_enabled")))) return false;
            if (this.c() == c.a.a) return bl2;
            if (!this.a.h()) return false;
            return bl2;
        }
        if (!this.a().isEnabled()) return false;
        if (this.c() == c.a.a) return bl2;
        if (!this.a.h()) return false;
        return bl2;
    }

    public c.a c() {
        return this.a().a();
    }

    public Uri d() {
        return this.a().getPrivacyPolicyUri();
    }

    public Uri e() {
        return this.a().getTermsOfServiceUri();
    }

    public List<Uri> f() {
        List<Uri> list = this.a().b();
        if (this.a().c()) {
            list.addAll(this.a((com.applovin.impl.sdk.c.b<String>)com.applovin.impl.sdk.c.b.gY));
        }
        return list;
    }

    public List<Uri> g() {
        List<Uri> list = this.a().d();
        if (this.a().e()) {
            list.addAll(this.a((com.applovin.impl.sdk.c.b<String>)com.applovin.impl.sdk.c.b.gZ));
        }
        return list;
    }

    public String getCommunicatorId() {
        return "consent_flow_manager";
    }

    public boolean h() {
        boolean bl;
        block2 : {
            block3 : {
                o o2 = o.a;
                boolean bl2 = o2.f();
                bl = false;
                if (!bl2) break block2;
                b b2 = o2.aa();
                List<d> list = b2.c;
                if (b2.b.a()) break block3;
                bl = false;
                if (list == null) break block2;
                int n2 = list.size();
                bl = false;
                if (n2 <= 0) break block2;
            }
            bl = true;
        }
        return bl;
    }

    public JSONObject i() {
        c c2 = this.a();
        Uri uri = c2.getPrivacyPolicyUri();
        Uri uri2 = c2.getTermsOfServiceUri();
        JSONObject jSONObject = new JSONObject();
        JsonUtils.putString(jSONObject, "enabled", String.valueOf((boolean)this.b()));
        String string2 = "";
        String string3 = uri != null ? uri.toString() : string2;
        JsonUtils.putString(jSONObject, "privacy_policy_url", string3);
        if (uri2 != null) {
            string2 = uri2.toString();
        }
        JsonUtils.putString(jSONObject, "terms_of_service_url", string2);
        return jSONObject;
    }

    public String j() {
        this.a();
        Object object = this.d();
        Object object2 = this.e();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("\nConsent Flow Enabled - ");
        stringBuilder.append(this.b());
        stringBuilder.append("\nPrivacy Policy - ");
        if (object == null) {
            object = "undefined";
        }
        stringBuilder.append(object);
        stringBuilder.append("\nTerms of Service - ");
        if (object2 == null) {
            object2 = "undefined";
        }
        stringBuilder.append(object2);
        return stringBuilder.toString();
    }

    public void onMessageReceived(AppLovinCommunicatorMessage appLovinCommunicatorMessage) {
        Uri uri = this.e();
        if (appLovinCommunicatorMessage.getMessageData().getBoolean("gdpr_flow")) {
            this.c = j.c((o)this.a);
            this.d = true;
        } else {
            this.c = uri != null && appLovinCommunicatorMessage.getMessageData().getBoolean("include_tos") ? j.b((o)this.a) : j.a((o)this.a);
        }
        if (this.c.size() == 0) {
            w.a((String)"No Consent Flow Available", null, (Context)this.a.at());
            return;
        }
        this.a(this.a.at(), new AppLovinCFService.OnCFCompletionCallback(){

            @Override
            public void onFlowCompleted(AppLovinCFError appLovinCFError) {
                AppLovinCommunicatorMessage appLovinCommunicatorMessage = new AppLovinCommunicatorMessage(new Bundle(), "sdk_consent_flow_finished", b.this);
                b.this.a;
                AppLovinCommunicator.getInstance((Context)o.au()).getMessagingService().publish(appLovinCommunicatorMessage);
            }
        });
    }

}

