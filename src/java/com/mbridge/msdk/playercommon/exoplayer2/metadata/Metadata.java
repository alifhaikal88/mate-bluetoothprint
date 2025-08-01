/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Parcel
 *  android.os.Parcelable
 *  android.os.Parcelable$Creator
 *  java.lang.Class
 *  java.lang.ClassLoader
 *  java.lang.Object
 *  java.util.Arrays
 *  java.util.List
 */
package com.mbridge.msdk.playercommon.exoplayer2.metadata;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.List;

public final class Metadata
implements Parcelable {
    public static final Parcelable.Creator<Metadata> CREATOR = new Parcelable.Creator<Metadata>(){

        public final Metadata createFromParcel(Parcel parcel) {
            return new Metadata(parcel);
        }

        public final Metadata[] newArray(int n2) {
            return new Metadata[0];
        }
    };
    private final Entry[] entries;

    Metadata(Parcel parcel) {
        Entry[] arrentry;
        this.entries = new Entry[parcel.readInt()];
        for (int i2 = 0; i2 < (arrentry = this.entries).length; ++i2) {
            arrentry[i2] = (Entry)parcel.readParcelable(Entry.class.getClassLoader());
        }
    }

    public Metadata(List<? extends Entry> list) {
        if (list != null) {
            Object[] arrobject = new Entry[list.size()];
            this.entries = arrobject;
            list.toArray(arrobject);
            return;
        }
        this.entries = new Entry[0];
    }

    public /* varargs */ Metadata(Entry ... arrentry) {
        if (arrentry == null) {
            arrentry = new Entry[]{};
        }
        this.entries = arrentry;
    }

    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object != null && this.getClass() == object.getClass()) {
            Metadata metadata = (Metadata)object;
            return Arrays.equals((Object[])this.entries, (Object[])metadata.entries);
        }
        return false;
    }

    public final Entry get(int n2) {
        return this.entries[n2];
    }

    public final int hashCode() {
        return Arrays.hashCode((Object[])this.entries);
    }

    public final int length() {
        return this.entries.length;
    }

    public final void writeToParcel(Parcel parcel, int n2) {
        parcel.writeInt(this.entries.length);
        Entry[] arrentry = this.entries;
        int n3 = arrentry.length;
        for (int i2 = 0; i2 < n3; ++i2) {
            parcel.writeParcelable((Parcelable)arrentry[i2], 0);
        }
    }

    public static interface Entry
    extends Parcelable {
    }

}

