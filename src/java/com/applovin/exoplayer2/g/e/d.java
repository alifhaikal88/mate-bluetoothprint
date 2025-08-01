/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Parcel
 *  android.os.Parcelable
 *  android.os.Parcelable$Creator
 *  com.applovin.exoplayer2.g.e.h
 *  com.applovin.exoplayer2.l.ai
 *  java.lang.Class
 *  java.lang.ClassLoader
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Arrays
 */
package com.applovin.exoplayer2.g.e;

import android.os.Parcel;
import android.os.Parcelable;
import com.applovin.exoplayer2.g.e.h;
import com.applovin.exoplayer2.l.ai;
import java.util.Arrays;

public final class d
extends h {
    public static final Parcelable.Creator<d> CREATOR = new Parcelable.Creator<d>(){

        public d a(Parcel parcel) {
            return new d(parcel);
        }

        public d[] a(int n2) {
            return new d[n2];
        }

        public /* synthetic */ Object createFromParcel(Parcel parcel) {
            return this.a(parcel);
        }

        public /* synthetic */ Object[] newArray(int n2) {
            return this.a(n2);
        }
    };
    public final String a;
    public final boolean b;
    public final boolean c;
    public final String[] d;
    private final h[] e;

    d(Parcel parcel) {
        super("CTOC");
        this.a = (String)ai.a((Object)parcel.readString());
        byte by = parcel.readByte();
        boolean bl = true;
        int n2 = 0;
        boolean bl2 = by != 0;
        this.b = bl2;
        if (parcel.readByte() == 0) {
            bl = false;
        }
        this.c = bl;
        this.d = (String[])ai.a((Object)parcel.createStringArray());
        int n3 = parcel.readInt();
        this.e = new h[n3];
        while (n2 < n3) {
            this.e[n2] = (h)parcel.readParcelable(h.class.getClassLoader());
            ++n2;
        }
    }

    public d(String string, boolean bl, boolean bl2, String[] arrstring, h[] arrh) {
        super("CTOC");
        this.a = string;
        this.b = bl;
        this.c = bl2;
        this.d = arrstring;
        this.e = arrh;
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object != null) {
            if (this.getClass() != object.getClass()) {
                return false;
            }
            d d2 = (d)((Object)object);
            return this.b == d2.b && this.c == d2.c && ai.a((Object)this.a, (Object)d2.a) && Arrays.equals((Object[])this.d, (Object[])d2.d) && Arrays.equals((Object[])this.e, (Object[])d2.e);
        }
        return false;
    }

    public int hashCode() {
        int n2 = 31 * (31 * (527 + this.b) + this.c);
        String string = this.a;
        int n3 = string != null ? string.hashCode() : 0;
        return n2 + n3;
    }

    public void writeToParcel(Parcel parcel, int n2) {
        parcel.writeString(this.a);
        parcel.writeByte((byte)(this.b ? 1 : 0));
        parcel.writeByte((byte)(this.c ? 1 : 0));
        parcel.writeStringArray(this.d);
        parcel.writeInt(this.e.length);
        h[] arrh = this.e;
        int n3 = arrh.length;
        for (int i2 = 0; i2 < n3; ++i2) {
            parcel.writeParcelable((Parcelable)arrh[i2], 0);
        }
    }

}

