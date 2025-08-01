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
 */
package com.applovin.exoplayer2.g.e;

import android.os.Parcel;
import android.os.Parcelable;
import com.applovin.exoplayer2.g.e.h;
import com.applovin.exoplayer2.l.ai;

public final class i
extends h {
    public static final Parcelable.Creator<i> CREATOR = new Parcelable.Creator<i>(){

        public i a(Parcel parcel) {
            return new i(parcel);
        }

        public i[] a(int n2) {
            return new i[n2];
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
    public final String c;

    i(Parcel parcel) {
        super("----");
        this.a = ai.a(parcel.readString());
        this.b = ai.a(parcel.readString());
        this.c = ai.a(parcel.readString());
    }

    public i(String string, String string2, String string3) {
        super("----");
        this.a = string;
        this.b = string2;
        this.c = string3;
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object != null) {
            if (this.getClass() != object.getClass()) {
                return false;
            }
            i i2 = (i)object;
            return ai.a((Object)this.b, (Object)i2.b) && ai.a((Object)this.a, (Object)i2.a) && ai.a((Object)this.c, (Object)i2.c);
        }
        return false;
    }

    public int hashCode() {
        String string = this.a;
        int n2 = string != null ? string.hashCode() : 0;
        int n3 = 31 * (527 + n2);
        String string2 = this.b;
        int n4 = string2 != null ? string2.hashCode() : 0;
        int n5 = 31 * (n3 + n4);
        String string3 = this.c;
        int n6 = 0;
        if (string3 != null) {
            n6 = string3.hashCode();
        }
        return n5 + n6;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.f);
        stringBuilder.append(": domain=");
        stringBuilder.append(this.a);
        stringBuilder.append(", description=");
        stringBuilder.append(this.b);
        return stringBuilder.toString();
    }

    public void writeToParcel(Parcel parcel, int n2) {
        parcel.writeString(this.f);
        parcel.writeString(this.a);
        parcel.writeString(this.c);
    }

}

