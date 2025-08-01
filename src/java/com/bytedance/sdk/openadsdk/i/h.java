/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.media.AudioManager
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 */
package com.bytedance.sdk.openadsdk.i;

import android.content.Context;
import android.media.AudioManager;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;

public class h {
    private final AudioManager a;
    private int b = -1;
    private boolean c = false;

    public h(Context context) {
        this.a = (AudioManager)context.getApplicationContext().getSystemService("audio");
    }

    private void a(int n2, int n3, int n4) {
        try {
            this.a.setStreamVolume(n2, n3, n4);
        }
        catch (Throwable throwable) {}
    }

    public int a() {
        return this.b;
    }

    public void a(int n2) {
        this.b = n2;
    }

    public void a(boolean bl) {
        this.a(bl, false);
    }

    /*
     * Enabled aggressive block sorting
     */
    public void a(boolean bl, boolean bl2) {
        int n2;
        int n3;
        block9 : {
            block8 : {
                block7 : {
                    if (this.a == null) {
                        return;
                    }
                    if (bl) {
                        int n4 = DeviceUtils.f();
                        if (n4 != 0) {
                            this.b = n4;
                        }
                        l.b("VolumeChangeObserver", "mute set volume to 0");
                        this.a(3, 0, 0);
                        this.c = true;
                        return;
                    }
                    n3 = this.b;
                    if (n3 != 0) break block7;
                    n3 = DeviceUtils.h() / 15;
                    break block8;
                }
                n2 = 0;
                if (n3 != -1) break block9;
                if (!bl2) {
                    return;
                }
                n3 = DeviceUtils.h() / 15;
            }
            n2 = 1;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("not mute set volume to ");
        stringBuilder.append(n3);
        stringBuilder.append(" mLastVolume=");
        stringBuilder.append(this.b);
        l.b("VolumeChangeObserver", stringBuilder.toString());
        this.b = -1;
        this.a(3, n3, n2);
        this.c = true;
    }

    public boolean b() {
        if (this.c) {
            this.c = false;
            return true;
        }
        return false;
    }
}

