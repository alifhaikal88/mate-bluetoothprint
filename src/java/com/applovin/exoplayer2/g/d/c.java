/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Parcel
 *  android.os.Parcelable
 *  android.os.Parcelable$Creator
 *  com.applovin.exoplayer2.ac
 *  com.applovin.exoplayer2.ac$a
 *  com.applovin.exoplayer2.g.a
 *  com.applovin.exoplayer2.g.a$a
 *  com.applovin.exoplayer2.g.a$a$-CC
 *  com.applovin.exoplayer2.l.a
 *  com.applovin.exoplayer2.v
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Arrays
 */
package com.applovin.exoplayer2.g.d;

import android.os.Parcel;
import android.os.Parcelable;
import com.applovin.exoplayer2.ac;
import com.applovin.exoplayer2.g.a;
import com.applovin.exoplayer2.v;
import java.util.Arrays;

public final class c
implements a.a {
    public static final Parcelable.Creator<c> CREATOR = new Parcelable.Creator<c>(){

        public c a(Parcel parcel) {
            return new c(parcel);
        }

        public c[] a(int n2) {
            return new c[n2];
        }

        public /* synthetic */ Object createFromParcel(Parcel parcel) {
            return this.a(parcel);
        }

        public /* synthetic */ Object[] newArray(int n2) {
            return this.a(n2);
        }
    };
    public final byte[] a;
    public final String b;
    public final String c;

    c(Parcel parcel) {
        this.a = (byte[])com.applovin.exoplayer2.l.a.b((Object)parcel.createByteArray());
        this.b = parcel.readString();
        this.c = parcel.readString();
    }

    public c(byte[] arrby, String string2, String string3) {
        this.a = arrby;
        this.b = string2;
        this.c = string3;
    }

    public /* synthetic */ v a() {
        return a.a.-CC.$default$a((a.a)this);
    }

    public void a(ac.a a2) {
        String string2 = this.b;
        if (string2 != null) {
            a2.a((CharSequence)string2);
        }
    }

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
        if (object != null && this.getClass() == object.getClass()) {
            c c2 = (c)object;
            return Arrays.equals((byte[])this.a, (byte[])c2.a);
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode((byte[])this.a);
    }

    public String toString() {
        Object[] arrobject = new Object[]{this.b, this.c, this.a.length};
        return String.format((String)"ICY: title=\"%s\", url=\"%s\", rawMetadata.length=\"%s\"", (Object[])arrobject);
    }

    public void writeToParcel(Parcel parcel, int n2) {
        parcel.writeByteArray(this.a);
        parcel.writeString(this.b);
        parcel.writeString(this.c);
    }

}

