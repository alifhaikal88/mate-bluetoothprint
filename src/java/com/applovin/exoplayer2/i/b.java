/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Bundle
 *  android.os.Parcel
 *  com.applovin.exoplayer2.g
 *  com.applovin.exoplayer2.g$a
 *  java.lang.ClassLoader
 *  java.lang.Object
 *  java.lang.String
 *  java.util.ArrayList
 *  java.util.List
 */
package com.applovin.exoplayer2.i;

import android.os.Bundle;
import android.os.Parcel;
import com.applovin.exoplayer2.common.a.s;
import com.applovin.exoplayer2.g;
import com.applovin.exoplayer2.i.a;
import com.applovin.exoplayer2.l.c;
import java.util.ArrayList;
import java.util.List;

public final class b {
    public s<a> a(byte[] arrby) {
        Parcel parcel = Parcel.obtain();
        parcel.unmarshall(arrby, 0, arrby.length);
        parcel.setDataPosition(0);
        Bundle bundle = parcel.readBundle(Bundle.class.getClassLoader());
        parcel.recycle();
        ArrayList arrayList = com.applovin.exoplayer2.l.a.b(bundle.getParcelableArrayList("c"));
        return c.a(a.s, (List<Bundle>)arrayList);
    }
}

