/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.io.File
 *  java.util.List
 */
package com.bytedance.sdk.openadsdk.core.video.b;

import com.bytedance.sdk.component.utils.f;
import com.bytedance.sdk.openadsdk.a.b;
import java.io.File;
import java.util.List;

public class c
extends b {
    public c(int n2, int n3) {
        super(n2, n3);
    }

    @Override
    protected void a(List<File> list) {
        int n2 = list.size();
        if (!this.a(0L, n2)) {
            for (File file : list) {
                f.c(file);
                if (!this.a(file, 0L, --n2)) continue;
            }
        }
    }
}

