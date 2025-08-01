/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Parcel
 *  android.os.Parcelable
 *  android.os.Parcelable$Creator
 *  com.applovin.exoplayer2.h
 *  com.applovin.exoplayer2.l.ai
 *  java.lang.Class
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Arrays
 *  java.util.Comparator
 *  java.util.List
 *  java.util.UUID
 */
package com.applovin.exoplayer2.d;

import android.os.Parcel;
import android.os.Parcelable;
import com.applovin.exoplayer2.h;
import com.applovin.exoplayer2.l.ai;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;

public final class e
implements Parcelable,
Comparator<a> {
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
    public final int b;
    private final a[] c;
    private int d;

    e(Parcel parcel) {
        this.a = parcel.readString();
        a[] arra = (a[])ai.a((Object)((a[])parcel.createTypedArray(a.CREATOR)));
        this.c = arra;
        this.b = arra.length;
    }

    private /* varargs */ e(String string, boolean bl, a ... arra) {
        this.a = string;
        if (bl) {
            arra = (a[])arra.clone();
        }
        this.c = arra;
        this.b = arra.length;
        Arrays.sort((Object[])arra, (Comparator)this);
    }

    public /* varargs */ e(String string, a ... arra) {
        this(string, true, arra);
    }

    public e(List<a> list) {
        this(null, false, (a[])list.toArray((Object[])new a[0]));
    }

    public /* varargs */ e(a ... arra) {
        this((String)null, arra);
    }

    public int a(a a2, a a3) {
        if (h.a.equals((Object)a2.a)) {
            return !h.a.equals((Object)a3.a);
        }
        return a2.a.compareTo(a3.a);
    }

    public a a(int n2) {
        return this.c[n2];
    }

    public e a(String string) {
        if (ai.a((Object)this.a, (Object)string)) {
            return this;
        }
        return new e(string, false, this.c);
    }

    public /* synthetic */ int compare(Object object, Object object2) {
        return this.a((a)object, (a)object2);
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
            e e2 = (e)object;
            return ai.a((Object)this.a, (Object)e2.a) && Arrays.equals((Object[])this.c, (Object[])e2.c);
        }
        return false;
    }

    public int hashCode() {
        if (this.d == 0) {
            String string = this.a;
            int n2 = string == null ? 0 : string.hashCode();
            this.d = n2 * 31 + Arrays.hashCode((Object[])this.c);
        }
        return this.d;
    }

    public void writeToParcel(Parcel parcel, int n2) {
        parcel.writeString(this.a);
        parcel.writeTypedArray((Parcelable[])this.c, 0);
    }

    public static final class a
    implements Parcelable {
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
        public final UUID a;
        public final String b;
        public final String c;
        public final byte[] d;
        private int e;

        a(Parcel parcel) {
            this.a = new UUID(parcel.readLong(), parcel.readLong());
            this.b = parcel.readString();
            this.c = (String)ai.a((Object)parcel.readString());
            this.d = parcel.createByteArray();
        }

        public a(UUID uUID, String string, String string2, byte[] arrby) {
            this.a = com.applovin.exoplayer2.l.a.b(uUID);
            this.b = string;
            this.c = com.applovin.exoplayer2.l.a.b(string2);
            this.d = arrby;
        }

        public a(UUID uUID, String string, byte[] arrby) {
            this(uUID, null, string, arrby);
        }

        public a a(byte[] arrby) {
            return new a(this.a, this.b, this.c, arrby);
        }

        public boolean a(UUID uUID) {
            return h.a.equals((Object)this.a) || uUID.equals((Object)this.a);
            {
            }
        }

        public int describeContents() {
            return 0;
        }

        public boolean equals(Object object) {
            if (!(object instanceof a)) {
                return false;
            }
            if (object == this) {
                return true;
            }
            a a2 = (a)object;
            boolean bl = ai.a((Object)this.b, (Object)a2.b);
            boolean bl2 = false;
            if (bl) {
                boolean bl3 = ai.a((Object)this.c, (Object)a2.c);
                bl2 = false;
                if (bl3) {
                    boolean bl4 = ai.a((Object)this.a, (Object)a2.a);
                    bl2 = false;
                    if (bl4) {
                        boolean bl5 = Arrays.equals((byte[])this.d, (byte[])a2.d);
                        bl2 = false;
                        if (bl5) {
                            bl2 = true;
                        }
                    }
                }
            }
            return bl2;
        }

        public int hashCode() {
            if (this.e == 0) {
                int n2 = 31 * this.a.hashCode();
                String string = this.b;
                int n3 = string == null ? 0 : string.hashCode();
                this.e = 31 * (31 * (n2 + n3) + this.c.hashCode()) + Arrays.hashCode((byte[])this.d);
            }
            return this.e;
        }

        public void writeToParcel(Parcel parcel, int n2) {
            parcel.writeLong(this.a.getMostSignificantBits());
            parcel.writeLong(this.a.getLeastSignificantBits());
            parcel.writeString(this.b);
            parcel.writeString(this.c);
            parcel.writeByteArray(this.d);
        }

    }

}

