/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Parcel
 *  android.os.Parcelable
 *  android.os.Parcelable$Creator
 *  com.applovin.exoplayer2.ac
 *  com.applovin.exoplayer2.ac$a
 *  com.applovin.exoplayer2.g.e.h
 *  com.applovin.exoplayer2.l.ai
 *  java.lang.Class
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.Arrays
 */
package com.applovin.exoplayer2.g.e;

import android.os.Parcel;
import android.os.Parcelable;
import com.applovin.exoplayer2.ac;
import com.applovin.exoplayer2.g.e.h;
import com.applovin.exoplayer2.l.ai;
import java.util.Arrays;

public final class a
extends h {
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
    public final String b;
    public final int c;
    public final byte[] d;

    a(Parcel parcel) {
        super("APIC");
        this.a = (String)ai.a((Object)parcel.readString());
        this.b = parcel.readString();
        this.c = parcel.readInt();
        this.d = (byte[])ai.a((Object)parcel.createByteArray());
    }

    public a(String string2, String string3, int n2, byte[] arrby) {
        super("APIC");
        this.a = string2;
        this.b = string3;
        this.c = n2;
        this.d = arrby;
    }

    public void a(ac.a a2) {
        a2.a(this.d, this.c);
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object != null) {
            if (this.getClass() != object.getClass()) {
                return false;
            }
            a a2 = (a)((Object)object);
            return this.c == a2.c && ai.a((Object)this.a, (Object)a2.a) && ai.a((Object)this.b, (Object)a2.b) && Arrays.equals((byte[])this.d, (byte[])a2.d);
        }
        return false;
    }

    public int hashCode() {
        int n2 = 31 * (527 + this.c);
        String string2 = this.a;
        int n3 = string2 != null ? string2.hashCode() : 0;
        int n4 = 31 * (n2 + n3);
        String string3 = this.b;
        int n5 = 0;
        if (string3 != null) {
            n5 = string3.hashCode();
        }
        return 31 * (n4 + n5) + Arrays.hashCode((byte[])this.d);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.f);
        stringBuilder.append(": mimeType=");
        stringBuilder.append(this.a);
        stringBuilder.append(", description=");
        stringBuilder.append(this.b);
        return stringBuilder.toString();
    }

    public void writeToParcel(Parcel parcel, int n2) {
        parcel.writeString(this.a);
        parcel.writeString(this.b);
        parcel.writeInt(this.c);
        parcel.writeByteArray(this.d);
    }

}

