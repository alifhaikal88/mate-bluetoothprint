/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.io.File
 *  java.lang.Object
 *  java.lang.String
 *  java.util.List
 */
package com.bykv.vk.openvk.preload.geckox.a.a;

import com.bykv.vk.openvk.preload.geckox.a.a.a;
import com.bykv.vk.openvk.preload.geckox.a.a.d;
import com.bykv.vk.openvk.preload.geckox.a.a.e;
import com.bykv.vk.openvk.preload.geckox.a.a.f;
import java.io.File;
import java.util.List;

public abstract class b {
    public static final b a = new d();
    public static final b b = new f();
    public static final b c = new e();
    protected a d;
    protected File e;
    protected List<String> f;

    public abstract void a();

    public void a(a a2, File file, List<String> list) {
        this.d = a2;
        this.e = file;
        this.f = list;
    }
}

