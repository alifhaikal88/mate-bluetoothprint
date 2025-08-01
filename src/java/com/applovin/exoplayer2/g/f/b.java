/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Parcel
 *  android.os.Parcelable
 *  android.os.Parcelable$Creator
 *  com.applovin.exoplayer2.ac
 *  com.applovin.exoplayer2.ac$a
 *  com.applovin.exoplayer2.common.b.d
 *  com.applovin.exoplayer2.g.a$a$-CC
 *  com.applovin.exoplayer2.v
 *  java.lang.Class
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 */
package com.applovin.exoplayer2.g.f;

import android.os.Parcel;
import android.os.Parcelable;
import com.applovin.exoplayer2.ac;
import com.applovin.exoplayer2.common.b.d;
import com.applovin.exoplayer2.g.a;
import com.applovin.exoplayer2.v;

public final class b
implements a.a {
    public static final Parcelable.Creator<b> CREATOR = new Parcelable.Creator<b>(){

        public b a(Parcel parcel) {
            return new b(parcel);
        }

        public b[] a(int n2) {
            return new b[n2];
        }

        public /* synthetic */ Object createFromParcel(Parcel parcel) {
            return this.a(parcel);
        }

        public /* synthetic */ Object[] newArray(int n2) {
            return this.a(n2);
        }
    };
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;

    public b(long l2, long l3, long l4, long l5, long l6) {
        this.a = l2;
        this.b = l3;
        this.c = l4;
        this.d = l5;
        this.e = l6;
    }

    private b(Parcel parcel) {
        this.a = parcel.readLong();
        this.b = parcel.readLong();
        this.c = parcel.readLong();
        this.d = parcel.readLong();
        this.e = parcel.readLong();
    }

    @Override
    public /* synthetic */ v a() {
        return a.a.-CC.$default$a((a.a)this);
    }

    @Override
    public /* synthetic */ void a(ac.a a2) {
        a.a.-CC.$default$a((a.a)this, (ac.a)a2);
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
            b b2 = (b)object;
            return this.a == b2.a && this.b == b2.b && this.c == b2.c && this.d == b2.d && this.e == b2.e;
        }
        return false;
    }

    public int hashCode() {
        return 31 * (31 * (31 * (31 * (527 + d.a((long)this.a)) + d.a((long)this.b)) + d.a((long)this.c)) + d.a((long)this.d)) + d.a((long)this.e);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Motion photo metadata: photoStartPosition=");
        stringBuilder.append(this.a);
        stringBuilder.append(", photoSize=");
        stringBuilder.append(this.b);
        stringBuilder.append(", photoPresentationTimestampUs=");
        stringBuilder.append(this.c);
        stringBuilder.append(", videoStartPosition=");
        stringBuilder.append(this.d);
        stringBuilder.append(", videoSize=");
        stringBuilder.append(this.e);
        return stringBuilder.toString();
    }

    public void writeToParcel(Parcel parcel, int n2) {
        parcel.writeLong(this.a);
        parcel.writeLong(this.b);
        parcel.writeLong(this.c);
        parcel.writeLong(this.d);
        parcel.writeLong(this.e);
    }

}

