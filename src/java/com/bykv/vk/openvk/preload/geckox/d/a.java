/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.bykv.vk.openvk.preload.b.a
 *  java.lang.Object
 *  java.lang.RuntimeException
 *  java.lang.String
 */
package com.bykv.vk.openvk.preload.geckox.d;

import com.bykv.vk.openvk.preload.geckox.model.UpdatePackage;

public class a
extends com.bykv.vk.openvk.preload.b.a<UpdatePackage, UpdatePackage> {
    public final /* synthetic */ String a(Object object) {
        int n2 = ((UpdatePackage)object).getPackageType();
        if (n2 != 0) {
            if (n2 == 1) {
                return "branch_single_file";
            }
            throw new RuntimeException("unknow file type: ".concat(String.valueOf((int)n2)));
        }
        return "branch_zip";
    }
}

