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

public final class e
extends h {
    public static final Parcelable.Creator<e> CREATOR = new Parcelable.Creator<e>(){

        public e a(Parcel parcel) {
            return new e(parcel);
        }

        public e[] a(int n2) {
            return new e[n2];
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

    e(Parcel parcel) {
        super("COMM");
        this.a = ai.a(parcel.readString());
        this.b = ai.a(parcel.readString());
        this.c = ai.a(parcel.readString());
    }

    public e(String string2, String string3, String string4) {
        super("COMM");
        this.a = string2;
        this.b = string3;
        this.c = string4;
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object != null) {
            if (this.getClass() != object.getClass()) {
                return false;
            }
            e e2 = (e)object;
            return ai.a((Object)this.b, (Object)e2.b) && ai.a((Object)this.a, (Object)e2.a) && ai.a((Object)this.c, (Object)e2.c);
        }
        return false;
    }

    public int hashCode() {
        String string2 = this.a;
        int n2 = string2 != null ? string2.hashCode() : 0;
        int n3 = 31 * (527 + n2);
        String string3 = this.b;
        int n4 = string3 != null ? string3.hashCode() : 0;
        int n5 = 31 * (n3 + n4);
        String string4 = this.c;
        int n6 = 0;
        if (string4 != null) {
            n6 = string4.hashCode();
        }
        return n5 + n6;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.f);
        stringBuilder.append(": language=");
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

