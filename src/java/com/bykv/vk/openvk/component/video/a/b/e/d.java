/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  java.io.IOException
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 *  java.util.Map
 *  java.util.Map$Entry
 *  java.util.Set
 */
package com.bykv.vk.openvk.component.video.a.b.e;

import android.text.TextUtils;
import com.bykv.vk.openvk.component.video.a.b.e.a;
import com.bykv.vk.openvk.component.video.a.b.e.b;
import com.bykv.vk.openvk.component.video.a.b.e.e;
import com.bykv.vk.openvk.component.video.a.b.e.f;
import com.bykv.vk.openvk.component.video.api.f.c;
import com.bytedance.sdk.component.b.a.j;
import com.bytedance.sdk.component.b.a.l;
import com.bytedance.sdk.component.b.a.n;
import java.io.IOException;
import java.util.Map;
import java.util.Set;

public class d
implements b {
    private j a = com.bykv.vk.openvk.component.video.api.c.d();

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public a a(e e2) throws IOException {
        l.a a2 = new l.a();
        try {
            if (e2.e != null) {
                for (Map.Entry entry : e2.e.entrySet()) {
                    String string2 = (String)entry.getKey();
                    if (TextUtils.isEmpty((CharSequence)string2)) continue;
                    String string3 = (String)entry.getValue();
                    if (string3 == null) {
                        string3 = "";
                    }
                    a2.b(string2, string3);
                }
            }
            l l2 = a2.a(e2.b).a().b();
            n n2 = this.a.a(l2).a();
            Object[] arrobject = new Object[]{"response code = ", n2.c()};
            c.b("NetworkSoureVolleyImpl", arrobject);
            return new f(n2, e2);
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
            return null;
        }
    }
}

