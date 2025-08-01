/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Parcel
 *  android.os.Parcelable
 *  android.os.Parcelable$Creator
 *  com.applovin.exoplayer2.ac
 *  com.applovin.exoplayer2.ac$a
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 */
package com.applovin.exoplayer2.g.a;

import android.os.Parcel;
import android.os.Parcelable;
import com.applovin.exoplayer2.ac;
import com.applovin.exoplayer2.g.a;
import com.applovin.exoplayer2.g.a$a$-CC;
import com.applovin.exoplayer2.v;

public final class a
implements a.a {
    public static final Parcelable.Creator<a> CREATOR = new Parcelable.Creator<a>(){

        public a a(Parcel parcel) {
            String string = com.applovin.exoplayer2.l.a.b(parcel.readString());
            return new a(parcel.readInt(), string);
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

    public a(int n2, String string) {
        this.a = n2;
        this.b = string;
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

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Ait(controlCode=");
        stringBuilder.append(this.a);
        stringBuilder.append(",url=");
        stringBuilder.append(this.b);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public void writeToParcel(Parcel parcel, int n2) {
        parcel.writeString(this.b);
        parcel.writeInt(this.a);
    }

}

