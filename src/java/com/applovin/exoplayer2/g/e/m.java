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

public final class m
extends h {
    public static final Parcelable.Creator<m> CREATOR = new Parcelable.Creator<m>(){

        public m a(Parcel parcel) {
            return new m(parcel);
        }

        public m[] a(int n2) {
            return new m[n2];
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

    m(Parcel parcel) {
        super(ai.a(parcel.readString()));
        this.a = parcel.readString();
        this.b = ai.a(parcel.readString());
    }

    public m(String string, String string2, String string3) {
        super(string);
        this.a = string2;
        this.b = string3;
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object != null) {
            if (this.getClass() != object.getClass()) {
                return false;
            }
            m m2 = (m)object;
            return this.f.equals((Object)m2.f) && ai.a((Object)this.a, (Object)m2.a) && ai.a((Object)this.b, (Object)m2.b);
        }
        return false;
    }

    public int hashCode() {
        int n2 = 31 * (527 + this.f.hashCode());
        String string = this.a;
        int n3 = string != null ? string.hashCode() : 0;
        int n4 = 31 * (n2 + n3);
        String string2 = this.b;
        int n5 = 0;
        if (string2 != null) {
            n5 = string2.hashCode();
        }
        return n4 + n5;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.f);
        stringBuilder.append(": url=");
        stringBuilder.append(this.b);
        return stringBuilder.toString();
    }

    public void writeToParcel(Parcel parcel, int n2) {
        parcel.writeString(this.f);
        parcel.writeString(this.a);
        parcel.writeString(this.b);
    }

}

