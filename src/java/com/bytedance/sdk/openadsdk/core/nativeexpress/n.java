/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.view.View
 *  android.view.ViewGroup
 *  com.bytedance.sdk.component.adexpress.b.a
 *  com.bytedance.sdk.component.adexpress.b.c
 *  com.bytedance.sdk.component.adexpress.b.g
 *  com.bytedance.sdk.component.adexpress.b.i
 *  com.bytedance.sdk.component.adexpress.b.m
 *  com.bytedance.sdk.component.adexpress.b.n
 *  com.bytedance.sdk.component.adexpress.theme.ThemeStatusBroadcastReceiver
 *  com.bytedance.sdk.openadsdk.utils.aa
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.util.concurrent.atomic.AtomicBoolean
 */
package com.bytedance.sdk.openadsdk.core.nativeexpress;

import android.view.View;
import android.view.ViewGroup;
import com.bytedance.sdk.component.adexpress.b.a;
import com.bytedance.sdk.component.adexpress.b.c;
import com.bytedance.sdk.component.adexpress.b.g;
import com.bytedance.sdk.component.adexpress.b.i;
import com.bytedance.sdk.component.adexpress.b.m;
import com.bytedance.sdk.component.adexpress.theme.ThemeStatusBroadcastReceiver;
import com.bytedance.sdk.openadsdk.core.nativeexpress.BackupView;
import com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView;
import com.bytedance.sdk.openadsdk.utils.aa;
import java.util.concurrent.atomic.AtomicBoolean;

public class n
extends a<BackupView> {
    AtomicBoolean a = new AtomicBoolean(false);
    private BackupView b;
    private final View c;
    private c d;
    private g e;
    private final m f;

    public n(View view, ThemeStatusBroadcastReceiver themeStatusBroadcastReceiver, m m2) {
        this.c = view;
        this.f = m2;
    }

    private void b() {
        BackupView backupView;
        if (this.a.get()) {
            return;
        }
        c c2 = this.d;
        boolean bl = false;
        if (c2 != null) {
            boolean bl2 = c2.a((ViewGroup)((NativeExpressView)this.c), 0);
            bl = false;
            if (bl2) {
                bl = true;
            }
        }
        if (!bl) {
            this.e.a(107);
            return;
        }
        this.f.e().e();
        this.b = backupView = (BackupView)this.c.findViewWithTag((Object)"tt_express_backup_fl_tag_26");
        if (backupView != null) {
            com.bytedance.sdk.component.adexpress.b.n n2 = new com.bytedance.sdk.component.adexpress.b.n();
            BackupView backupView2 = this.b;
            float f2 = backupView2 == null ? 0.0f : backupView2.getRealWidth();
            BackupView backupView3 = this.b;
            float f3 = backupView3 == null ? 0.0f : backupView3.getRealHeight();
            n2.a(true);
            n2.a((double)f2);
            n2.b((double)f3);
            this.e.a((View)this.b, n2);
            return;
        }
        this.e.a(107);
    }

    public BackupView a() {
        return this.b;
    }

    public void a(c c2) {
        this.d = c2;
    }

    public void a(g g2) {
        this.e = g2;
        aa.a((Runnable)new Runnable(){

            public void run() {
                n.this.b();
            }
        });
    }

    public /* synthetic */ View e() {
        return this.a();
    }

}

