/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.content.Intent
 *  android.os.Bundle
 *  android.text.TextUtils
 *  android.view.MotionEvent
 *  android.view.Window
 *  android.view.WindowManager
 *  android.view.WindowManager$LayoutParams
 *  com.safedk.android.analytics.brandsafety.BrandSafetyUtils
 *  com.safedk.android.analytics.brandsafety.DetectTouchUtils
 *  com.safedk.android.utils.Logger
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.Collections
 *  java.util.HashMap
 *  java.util.List
 *  java.util.Map
 *  org.json.JSONObject
 */
package com.bytedance.sdk.openadsdk.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.Window;
import android.view.WindowManager;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.activity.TTBaseActivity;
import com.bytedance.sdk.openadsdk.core.bannerexpress.a;
import com.bytedance.sdk.openadsdk.core.h;
import com.bytedance.sdk.openadsdk.core.l;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.core.o;
import com.bytedance.sdk.openadsdk.core.t;
import com.bytedance.sdk.openadsdk.dislike.e;
import com.bytedance.sdk.openadsdk.multipro.b;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.utils.Logger;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

public class TTDelegateActivity
extends TTBaseActivity {
    private static final Map<String, a.a> c = Collections.synchronizedMap((Map)new HashMap());
    private Intent a;
    private t b;

    public static void a(q q2, String string2) {
        TTDelegateActivity.a(q2, string2, null);
    }

    public static void a(q q2, String string2, a.a a2) {
        if (q2 == null) {
            return;
        }
        Intent intent = new Intent(o.a(), TTDelegateActivity.class);
        intent.addFlags(268435456);
        intent.putExtra("type", 6);
        intent.putExtra("ext_info", q2.ac());
        intent.putExtra("filter_words", com.bytedance.sdk.openadsdk.tool.a.a(q2.ae()));
        intent.putExtra("creative_info", q2.ao().toString());
        intent.putExtra("closed_listener_key", string2);
        if (a2 != null) {
            if (b.c()) {
                h.b().a(string2, a2);
            } else {
                c.put((Object)string2, (Object)a2);
            }
        }
        if (o.a() != null) {
            TTDelegateActivity.safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(o.a(), intent);
        }
    }

    private void a(String string2) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("removeDislikeListener....closedListenerKey=");
        stringBuilder.append(string2);
        com.bytedance.sdk.component.utils.l.c("showDislike", stringBuilder.toString());
        Map<String, a.a> map = c;
        if (map != null && !TextUtils.isEmpty((CharSequence)string2)) {
            map.remove((Object)string2);
            if (com.bytedance.sdk.component.utils.l.d()) {
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append("removeDislikeListener....mListenerMap.size:");
                stringBuilder2.append(map.size());
                com.bytedance.sdk.component.utils.l.c("showDislike", stringBuilder2.toString());
            }
        }
    }

    private void a(String string2, String string3, final String string4, String string5) {
        t t2;
        if (string3 != null && string2 != null && this.b == null) {
            com.bytedance.sdk.openadsdk.dislike.b b2 = new com.bytedance.sdk.openadsdk.dislike.b((Context)this, string2, com.bytedance.sdk.openadsdk.tool.a.a(string3), string5);
            this.b = b2;
            b2.a(string4);
            this.b.a(new t.a(){

                @Override
                public void a() {
                    if (!((com.bytedance.sdk.openadsdk.dislike.b)TTDelegateActivity.this.b).b()) {
                        TTDelegateActivity.this.a(string4);
                        TTDelegateActivity.this.finish();
                    }
                    ((com.bytedance.sdk.openadsdk.dislike.b)TTDelegateActivity.this.b).a(false);
                }

                @Override
                public void a(int n2, String string2) {
                    a.a a2;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("closedListenerKey=");
                    stringBuilder.append(string4);
                    stringBuilder.append(",onSelected->position=");
                    stringBuilder.append(n2);
                    stringBuilder.append(",value=");
                    stringBuilder.append(string2);
                    com.bytedance.sdk.component.utils.l.c("showDislike", stringBuilder.toString());
                    if (c != null && c.size() > 0 && !TextUtils.isEmpty((CharSequence)string4) && !b.c()) {
                        a.a a3 = (a.a)c.get((Object)string4);
                        if (a3 != null) {
                            a3.a();
                        }
                    } else if (!TextUtils.isEmpty((CharSequence)string4) && (a2 = h.b().c(string4)) != null) {
                        a2.a();
                        h.b().d(string4);
                    }
                    TTDelegateActivity.this.a(string4);
                    TTDelegateActivity.this.finish();
                }
            });
        }
        if ((t2 = this.b) != null) {
            t2.a();
        }
    }

    private void b() {
        Window window = this.getWindow();
        WindowManager.LayoutParams layoutParams = window.getAttributes();
        layoutParams.alpha = 0.0f;
        window.setAttributes(layoutParams);
    }

    private void c() {
        int n2 = this.a.getIntExtra("type", 0);
        if (n2 != 1) {
            if (n2 != 6) {
                this.finish();
                return;
            }
            String string2 = this.a.getStringExtra("ext_info");
            String string3 = this.a.getStringExtra("filter_words");
            String string4 = this.a.getStringExtra("creative_info");
            this.a(string2, string3, this.a.getStringExtra("closed_listener_key"), string4);
        }
    }

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context context, Intent intent) {
        Logger.d((String)"SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (intent == null) {
            return;
        }
        BrandSafetyUtils.detectAdClick((Intent)intent, (String)"com.bytedance.sdk.openadsdk");
        context.startActivity(intent);
    }

    @Override
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        DetectTouchUtils.activityOnTouch((String)"com.bytedance.sdk.openadsdk", (MotionEvent)motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    protected void onCreate(Bundle bundle) {
        Logger.d((String)"Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/activity/TTDelegateActivity;->onCreate(Landroid/os/Bundle;)V");
        this.getIntent();
        this.safedk_TTDelegateActivity_onCreate_cf9ebbb8aa87e52de17ce6fd6c363de9(bundle);
    }

    protected void onDestroy() {
        super.onDestroy();
    }

    protected void onNewIntent(Intent intent) {
        Logger.d((String)"Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/activity/TTDelegateActivity;->onNewIntent(Landroid/content/Intent;)V");
        this.safedk_TTDelegateActivity_onNewIntent_1c6f6588489cab1f881afa4e991ddb30(intent);
    }

    @Override
    protected void onResume() {
        super.onResume();
        t t2 = this.b;
        if (t2 != null && ((com.bytedance.sdk.openadsdk.dislike.b)t2).a != null && ((com.bytedance.sdk.openadsdk.dislike.b)this.b).a.isShowing()) {
            return;
        }
        if (this.a != null) {
            this.c();
        }
    }

    protected void safedk_TTDelegateActivity_onCreate_cf9ebbb8aa87e52de17ce6fd6c363de9(Bundle bundle) {
        super.onCreate(bundle);
        if (!l.e()) {
            this.finish();
            return;
        }
        this.b();
        this.a = this.getIntent();
        if (o.a() == null) {
            o.a((Context)this);
        }
    }

    protected void safedk_TTDelegateActivity_onNewIntent_1c6f6588489cab1f881afa4e991ddb30(Intent intent) {
        super.onNewIntent(intent);
        if (o.a() == null) {
            o.a((Context)this);
        }
        this.setIntent(intent);
        this.a = intent;
    }

}

