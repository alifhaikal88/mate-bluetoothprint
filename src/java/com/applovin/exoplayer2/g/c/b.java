/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Parcel
 *  android.os.Parcelable
 *  android.os.Parcelable$Creator
 *  com.applovin.exoplayer2.ac
 *  com.applovin.exoplayer2.ac$a
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 */
package com.applovin.exoplayer2.g.c;

import android.os.Parcel;
import android.os.Parcelable;
import com.applovin.exoplayer2.ac;
import com.applovin.exoplayer2.g.a;
import com.applovin.exoplayer2.g.a$a$-CC;
import com.applovin.exoplayer2.l.ai;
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
    public final String a;
    public final String b;

    b(Parcel parcel) {
        this.a = ai.a(parcel.readString());
        this.b = ai.a(parcel.readString());
    }

    public b(String string, String string2) {
        this.a = string;
        this.b = string2;
    }

    @Override
    public /* synthetic */ v a() {
        return a$a$-CC.$default$a(this);
    }

    @Override
    public void a(ac.a a2) {
        String string = this.a;
        string.hashCode();
        int n2 = string.hashCode();
        int n3 = -1;
        switch (n2) {
            default: {
                break;
            }
            case 1939198791: {
                if (!string.equals((Object)"ARTIST")) break;
                n3 = 4;
                break;
            }
            case 1746739798: {
                if (!string.equals((Object)"ALBUMARTIST")) break;
                n3 = 3;
                break;
            }
            case 428414940: {
                if (!string.equals((Object)"DESCRIPTION")) break;
                n3 = 2;
                break;
            }
            case 79833656: {
                if (!string.equals((Object)"TITLE")) break;
                n3 = 1;
                break;
            }
            case 62359119: {
                if (!string.equals((Object)"ALBUM")) break;
                n3 = 0;
            }
        }
        switch (n3) {
            default: {
                return;
            }
            case 4: {
                a2.b((CharSequence)this.b);
                return;
            }
            case 3: {
                a2.d((CharSequence)this.b);
                return;
            }
            case 2: {
                a2.g((CharSequence)this.b);
                return;
            }
            case 1: {
                a2.a((CharSequence)this.b);
                return;
            }
            case 0: 
        }
        a2.c((CharSequence)this.b);
    }

    @Override
    public /* synthetic */ byte[] b() {
        return a$a$-CC.$default$b(this);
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
            return this.a.equals((Object)b2.a) && this.b.equals((Object)b2.b);
        }
        return false;
    }

    public int hashCode() {
        return 31 * (527 + this.a.hashCode()) + this.b.hashCode();
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("VC: ");
        stringBuilder.append(this.a);
        stringBuilder.append("=");
        stringBuilder.append(this.b);
        return stringBuilder.toString();
    }

    public void writeToParcel(Parcel parcel, int n2) {
        parcel.writeString(this.a);
        parcel.writeString(this.b);
    }

}

