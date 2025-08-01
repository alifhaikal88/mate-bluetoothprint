/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.net.Uri
 *  android.util.Pair
 *  com.bykv.vk.openvk.preload.geckox.h.b
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 *  java.util.List
 */
package com.bykv.vk.openvk.preload.geckox.d;

import android.net.Uri;
import android.util.Pair;
import com.bykv.vk.openvk.preload.b.k;
import com.bykv.vk.openvk.preload.geckox.b.a;
import com.bykv.vk.openvk.preload.geckox.h.b;
import com.bykv.vk.openvk.preload.geckox.model.UpdatePackage;
import java.util.List;

public class g
extends k<UpdatePackage, Pair<Uri, UpdatePackage>> {
    private int h = 0;

    @Override
    public final /* synthetic */ Object a() {
        UpdatePackage updatePackage = (UpdatePackage)this.g;
        List<String> list = updatePackage.getFullPackage().getUrlList();
        int n2 = this.h;
        this.h = n2 + 1;
        return new Pair((Object)Uri.parse((String)((String)list.get(n2))), (Object)updatePackage);
    }

    @Override
    public final boolean a(Throwable throwable) {
        b.a((String)"gecko-debug-tag", (String)"full update failed and retry", (Throwable)throwable);
        List<String> list = ((UpdatePackage)this.g).getFullPackage().getUrlList();
        if (this.h >= list.size()) {
            return false;
        }
        return throwable instanceof a || throwable instanceof com.bykv.vk.openvk.preload.geckox.b.b;
        {
        }
    }
}

