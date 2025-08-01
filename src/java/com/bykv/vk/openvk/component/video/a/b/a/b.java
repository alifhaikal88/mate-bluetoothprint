/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  java.io.File
 *  java.lang.String
 *  java.lang.Throwable
 */
package com.bykv.vk.openvk.component.video.a.b.a;

import android.content.Context;
import com.bykv.vk.openvk.component.video.a.b.a.a;
import com.bykv.vk.openvk.component.video.a.b.b.c;
import com.bykv.vk.openvk.component.video.a.b.d;
import com.bykv.vk.openvk.component.video.a.b.e;
import com.bytedance.sdk.component.g.h;
import java.io.File;

public class b
extends a {
    public final File a;

    public void a() {
        com.bykv.vk.openvk.component.video.a.c.a.a(new h("clear"){

            public void run() {
                b.this.b();
            }
        });
    }

    public void b() {
        d.c().d();
        Context context = e.a();
        if (context != null) {
            c.a(context).a(1);
        }
        for (File file : this.a.listFiles()) {
            try {
                file.delete();
            }
            catch (Throwable throwable) {}
        }
    }

    @Override
    public File c(String string2) {
        return this.e(string2);
    }

    @Override
    public File d(String string2) {
        return this.e(string2);
    }

    File e(String string2) {
        return new File(this.a, string2);
    }

}

