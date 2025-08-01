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
 *  java.lang.StringBuilder
 *  java.util.Arrays
 */
package com.applovin.exoplayer2.g.e;

import android.os.Parcel;
import android.os.Parcelable;
import com.applovin.exoplayer2.g.e.h;
import com.applovin.exoplayer2.l.ai;
import java.util.Arrays;

public final class k
extends h {
    public static final Parcelable.Creator<k> CREATOR = new Parcelable.Creator<k>(){

        public k a(Parcel parcel) {
            return new k(parcel);
        }

        public k[] a(int n2) {
            return new k[n2];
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

    k(Parcel parcel) {
        super("PRIV");
        this.a = ai.a(parcel.readString());
        this.b = ai.a(parcel.createByteArray());
    }

    public k(String string, byte[] arrby) {
        super("PRIV");
        this.a = string;
        this.b = arrby;
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object != null) {
            if (this.getClass() != object.getClass()) {
                return false;
            }
            k k2 = (k)object;
            return ai.a((Object)this.a, (Object)k2.a) && Arrays.equals((byte[])this.b, (byte[])k2.b);
        }
        return false;
    }

    public int hashCode() {
        String string = this.a;
        int n2 = string != null ? string.hashCode() : 0;
        return 31 * (527 + n2) + Arrays.hashCode((byte[])this.b);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.f);
        stringBuilder.append(": owner=");
        stringBuilder.append(this.a);
        return stringBuilder.toString();
    }

    public void writeToParcel(Parcel parcel, int n2) {
        parcel.writeString(this.a);
        parcel.writeByteArray(this.b);
    }

}

