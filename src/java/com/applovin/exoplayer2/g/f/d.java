/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Parcel
 *  android.os.Parcelable
 *  android.os.Parcelable$Creator
 *  com.applovin.exoplayer2.ac
 *  com.applovin.exoplayer2.ac$a
 *  com.applovin.exoplayer2.common.b.b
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
import com.applovin.exoplayer2.common.b.b;
import com.applovin.exoplayer2.g.a;
import com.applovin.exoplayer2.v;

public final class d
implements a.a {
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
    public final float a;
    public final int b;

    public d(float f2, int n2) {
        this.a = f2;
        this.b = n2;
    }

    private d(Parcel parcel) {
        this.a = parcel.readFloat();
        this.b = parcel.readInt();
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
            d d2 = (d)object;
            return this.a == d2.a && this.b == d2.b;
        }
        return false;
    }

    public int hashCode() {
        return 31 * (527 + b.a((float)this.a)) + this.b;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("smta: captureFrameRate=");
        stringBuilder.append(this.a);
        stringBuilder.append(", svcTemporalLayerCount=");
        stringBuilder.append(this.b);
        return stringBuilder.toString();
    }

    public void writeToParcel(Parcel parcel, int n2) {
        parcel.writeFloat(this.a);
        parcel.writeInt(this.b);
    }

}

