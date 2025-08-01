/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Parcel
 *  android.os.Parcelable
 *  android.os.Parcelable$Creator
 *  com.applovin.exoplayer2.ac
 *  com.applovin.exoplayer2.ac$a
 *  com.applovin.exoplayer2.g.a$a$-CC
 *  com.applovin.exoplayer2.l.ai
 *  com.applovin.exoplayer2.v
 *  java.lang.Class
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.Arrays
 */
package com.applovin.exoplayer2.g.c;

import android.os.Parcel;
import android.os.Parcelable;
import com.applovin.exoplayer2.ac;
import com.applovin.exoplayer2.g.a;
import com.applovin.exoplayer2.l.ai;
import com.applovin.exoplayer2.v;
import java.util.Arrays;

public final class a
implements a.a {
    public static final Parcelable.Creator<a> CREATOR = new Parcelable.Creator<a>(){

        public a a(Parcel parcel) {
            return new a(parcel);
        }

        public a[] a(int n2) {
            return new a[n2];
        }

        public /* synthetic */ Object createFromParcel(Parcel parcel) {
            return this.a(parcel);
        }

        public /* synthetic */ Object[] newArray(int n2) {
            return this.a(n2);
        }
    };
    public final int a;
    public final String b;
    public final String c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final byte[] h;

    public a(int n2, String string, String string2, int n3, int n4, int n5, int n6, byte[] arrby) {
        this.a = n2;
        this.b = string;
        this.c = string2;
        this.d = n3;
        this.e = n4;
        this.f = n5;
        this.g = n6;
        this.h = arrby;
    }

    a(Parcel parcel) {
        this.a = parcel.readInt();
        this.b = (String)ai.a((Object)parcel.readString());
        this.c = (String)ai.a((Object)parcel.readString());
        this.d = parcel.readInt();
        this.e = parcel.readInt();
        this.f = parcel.readInt();
        this.g = parcel.readInt();
        this.h = (byte[])ai.a((Object)parcel.createByteArray());
    }

    @Override
    public /* synthetic */ v a() {
        return a.a.-CC.$default$a((a.a)this);
    }

    @Override
    public void a(ac.a a2) {
        a2.a(this.h, this.a);
    }

    @Override
    public /* synthetic */ byte[] b() {
        return a.a.-CC.$default$b((a.a)this);
    }

    public int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object != null) {
            if (this.getClass() != object.getClass()) {
                return false;
            }
            a a2 = (a)object;
            return this.a == a2.a && this.b.equals((Object)a2.b) && this.c.equals((Object)a2.c) && this.d == a2.d && this.e == a2.e && this.f == a2.f && this.g == a2.g && Arrays.equals((byte[])this.h, (byte[])a2.h);
        }
        return false;
    }

    public int hashCode() {
        return 31 * (31 * (31 * (31 * (31 * (31 * (31 * (527 + this.a) + this.b.hashCode()) + this.c.hashCode()) + this.d) + this.e) + this.f) + this.g) + Arrays.hashCode((byte[])this.h);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Picture: mimeType=");
        stringBuilder.append(this.b);
        stringBuilder.append(", description=");
        stringBuilder.append(this.c);
        return stringBuilder.toString();
    }

    public void writeToParcel(Parcel parcel, int n2) {
        parcel.writeInt(this.a);
        parcel.writeString(this.b);
        parcel.writeString(this.c);
        parcel.writeInt(this.d);
        parcel.writeInt(this.e);
        parcel.writeInt(this.f);
        parcel.writeInt(this.g);
        parcel.writeByteArray(this.h);
    }

}

