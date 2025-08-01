/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Parcel
 *  android.os.Parcelable
 *  android.os.Parcelable$Creator
 *  com.applovin.exoplayer2.ac
 *  com.applovin.exoplayer2.ac$a
 *  com.applovin.exoplayer2.l.ai
 *  com.applovin.exoplayer2.v
 *  java.lang.Class
 *  java.lang.ClassLoader
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.Arrays
 *  java.util.List
 */
package com.applovin.exoplayer2.g;

import android.os.Parcel;
import android.os.Parcelable;
import com.applovin.exoplayer2.ac;
import com.applovin.exoplayer2.l.ai;
import com.applovin.exoplayer2.v;
import java.util.Arrays;
import java.util.List;

public final class a
implements Parcelable {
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
    private final a[] a;

    a(Parcel parcel) {
        a[] arra;
        this.a = new a[parcel.readInt()];
        for (int i2 = 0; i2 < (arra = this.a).length; ++i2) {
            arra[i2] = (a)parcel.readParcelable(a.class.getClassLoader());
        }
    }

    public a(List<? extends a> list) {
        this.a = (a[])list.toArray((Object[])new a[0]);
    }

    public /* varargs */ a(a ... arra) {
        this.a = arra;
    }

    public int a() {
        return this.a.length;
    }

    public a a(int n2) {
        return this.a[n2];
    }

    public a a(a a2) {
        if (a2 == null) {
            return this;
        }
        return this.a(a2.a);
    }

    public /* varargs */ a a(a ... arra) {
        if (arra.length == 0) {
            return this;
        }
        return new a((a[])ai.a((Object[])this.a, (Object[])arra));
    }

    public int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object != null && this.getClass() == object.getClass()) {
            a a2 = (a)object;
            return Arrays.equals((Object[])this.a, (Object[])a2.a);
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode((Object[])this.a);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("entries=");
        stringBuilder.append(Arrays.toString((Object[])this.a));
        return stringBuilder.toString();
    }

    public void writeToParcel(Parcel parcel, int n2) {
        parcel.writeInt(this.a.length);
        a[] arra = this.a;
        int n3 = arra.length;
        for (int i2 = 0; i2 < n3; ++i2) {
            parcel.writeParcelable((Parcelable)arra[i2], 0);
        }
    }

    public static interface a
    extends Parcelable {
        public v a();

        public void a(ac.a var1);

        public byte[] b();
    }

}

