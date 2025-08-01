/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.content.Intent
 *  android.os.Bundle
 *  android.util.SparseArray
 *  android.view.Display
 *  android.view.WindowManager
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 *  java.lang.ref.WeakReference
 *  org.json.JSONObject
 */
package com.bytedance.sdk.openadsdk.component.reward.a;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.util.SparseArray;
import android.view.Display;
import android.view.WindowManager;
import com.bytedance.sdk.openadsdk.component.reward.a.a;
import com.bytedance.sdk.openadsdk.component.reward.a.l;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.core.model.r;
import com.bytedance.sdk.openadsdk.core.s;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

public class b {
    private static final SparseArray<WeakReference<q>> a = new SparseArray();

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static q a(Intent intent, Bundle bundle, com.bytedance.sdk.openadsdk.core.video.c.b b2) {
        q q2;
        if (com.bytedance.sdk.openadsdk.multipro.b.c()) {
            q2 = null;
            if (intent != null) {
                try {
                    String string = intent.getStringExtra("multi_process_ad_info");
                    q2 = null;
                    if (string != null) {
                        r r2 = new r(com.bytedance.sdk.openadsdk.core.model.a.b(new JSONObject(string)));
                        q2 = r2;
                    }
                }
                catch (Exception exception) {
                    com.bytedance.sdk.component.utils.l.c("TTAD.RFDM", "", exception);
                    q2 = null;
                }
            }
        } else {
            q q3 = s.a().b();
            com.bytedance.sdk.openadsdk.core.model.a a2 = s.a().g();
            if (q3 == null && a2 != null) {
                q3 = new r(a2);
            }
            q2 = q3;
            if (b2 != null) {
                b2.a(bundle);
            }
            s.a().f();
        }
        if (bundle != null) {
            try {
                WeakReference weakReference = (WeakReference)a.get(bundle.getInt("meta_tmp"));
                if (weakReference != null) {
                    q q4;
                    q2 = q4 = (q)weakReference.get();
                }
            }
            catch (Throwable throwable) {
                com.bytedance.sdk.component.utils.l.c("TTAD.RFDM", "", throwable);
            }
        }
        if (q2 != null) {
            q2.a(q2.p(), 7);
        }
        return q2;
    }

    public static void a(Intent intent, Activity activity, boolean bl, com.bytedance.sdk.openadsdk.core.model.a a2, String string) {
        int n2;
        block6 : {
            if (activity == null) {
                intent.addFlags(268435456);
            } else {
                try {
                    n2 = activity.getWindowManager().getDefaultDisplay().getRotation();
                    break block6;
                }
                catch (Exception exception) {
                    com.bytedance.sdk.component.utils.l.c("TTAD.RFDM", "", exception);
                }
            }
            n2 = 0;
        }
        intent.putExtra("orientation_angle", n2);
        intent.putExtra("video_is_cached", bl);
        if (com.bytedance.sdk.openadsdk.multipro.b.c()) {
            JSONObject jSONObject = a2.k();
            if (jSONObject == null) {
                com.bytedance.sdk.component.utils.l.d("toJsonObj return null");
                return;
            }
            intent.putExtra("multi_process_ad_info", jSONObject.toString());
            intent.putExtra("multi_process_meta_md5", string);
            return;
        }
        s.a().f();
        s.a().a(a2);
    }

    private static void a(Intent intent, a a2) {
        if (intent == null) {
            return;
        }
        a2.G.c(intent.getBooleanExtra("video_is_cached", false));
        a2.c = intent.getStringExtra("multi_process_meta_md5");
        int n2 = intent.getIntExtra("orientation_angle", 0);
        boolean bl = false;
        if (n2 == 3) {
            bl = true;
        }
        a2.n = bl;
    }

    public static void a(Bundle bundle, a a2) {
        if (bundle == null) {
            return;
        }
        a2.c = bundle.getString("multi_process_meta_md5");
        a2.G.c(bundle.getBoolean("video_is_cached", false));
        a2.d = bundle.getBoolean("is_mute");
        if (bundle.getLong("video_current") > 0L) {
            a2.G.b(bundle.getLong("video_current", 0L));
        }
        a2.a(bundle.getBoolean("has_show_skip_btn"));
    }

    public static void a(a a2, Intent intent, Bundle bundle) {
        b.a(intent, a2);
        b.a(bundle, a2);
    }

    public static void a(a a2, Bundle bundle) {
        if (bundle == null) {
            return;
        }
        try {
            q q2 = a2.a;
            a.append(q2.hashCode(), (Object)new WeakReference((Object)q2));
            bundle.putInt("meta_tmp", q2.hashCode());
            bundle.putString("multi_process_meta_md5", a2.c);
            bundle.putBoolean("video_is_cached", a2.G.x());
            bundle.putLong("video_current", a2.G.g());
            bundle.putBoolean("is_mute", a2.d);
            bundle.putBoolean("has_show_skip_btn", a2.p);
            return;
        }
        catch (Throwable throwable) {
            com.bytedance.sdk.component.utils.l.c("TTAD.RFDM", "onSaveInstanceState: ", throwable);
            return;
        }
    }
}

