/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Parcel
 *  android.os.Parcelable
 *  android.os.Parcelable$Creator
 *  java.lang.Class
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

public final class b
extends h {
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
    public final byte[] a;

    b(Parcel parcel) {
        super(ai.a(parcel.readString()));
        this.a = ai.a(parcel.createByteArray());
    }

    public b(String string, byte[] arrby) {
        super(string);
        this.a = arrby;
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
            return this.f.equals((Object)b2.f) && Arrays.equals((byte[])this.a, (byte[])b2.a);
        }
        return false;
    }

    public int hashCode() {
        return 31 * (527 + this.f.hashCode()) + Arrays.hashCode((byte[])this.a);
    }

    public void writeToParcel(Parcel parcel, int n2) {
        parcel.writeString(this.f);
        parcel.writeByteArray(this.a);
    }

}

