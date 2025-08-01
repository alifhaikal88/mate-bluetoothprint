/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Parcel
 *  android.os.Parcelable
 *  android.os.Parcelable$Creator
 *  com.applovin.exoplayer2.ac
 *  com.applovin.exoplayer2.ac$a
 *  java.lang.Class
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.Arrays
 */
package com.applovin.exoplayer2.g.f;

import android.os.Parcel;
import android.os.Parcelable;
import com.applovin.exoplayer2.ac;
import com.applovin.exoplayer2.g.a;
import com.applovin.exoplayer2.g.a$a$-CC;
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
    public final String a;
    public final byte[] b;
    public final int c;
    public final int d;

    private a(Parcel parcel) {
        this.a = ai.a(parcel.readString());
        this.b = ai.a(parcel.createByteArray());
        this.c = parcel.readInt();
        this.d = parcel.readInt();
    }

    public a(String string2, byte[] arrby, int n2, int n3) {
        this.a = string2;
        this.b = arrby;
        this.c = n2;
        this.d = n3;
    }

    @Override
    public /* synthetic */ v a() {
        return a$a$-CC.$default$a(this);
    }

    @Override
    public /* synthetic */ void a(ac.a a2) {
        a$a$-CC.$default$a(this, a2);
    }

    @Override
    public /* synthetic */ byte[] b() {
        return a$a$-CC.$default$b(this);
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
            return this.a.equals((Object)a2.a) && Arrays.equals((byte[])this.b, (byte[])a2.b) && this.c == a2.c && this.d == a2.d;
        }
        return false;
    }

    public int hashCode() {
        return 31 * (31 * (31 * (527 + this.a.hashCode()) + Arrays.hashCode((byte[])this.b)) + this.c) + this.d;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("mdta: key=");
        stringBuilder.append(this.a);
        return stringBuilder.toString();
    }

    public void writeToParcel(Parcel parcel, int n2) {
        parcel.writeString(this.a);
        parcel.writeByteArray(this.b);
        parcel.writeInt(this.c);
        parcel.writeInt(this.d);
    }

}

