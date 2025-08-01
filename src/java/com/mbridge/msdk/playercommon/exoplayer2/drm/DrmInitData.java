/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Parcel
 *  android.os.Parcelable
 *  android.os.Parcelable$Creator
 *  com.mbridge.msdk.playercommon.exoplayer2.C
 *  com.mbridge.msdk.playercommon.exoplayer2.util.Assertions
 *  com.mbridge.msdk.playercommon.exoplayer2.util.Util
 *  java.lang.Class
 *  java.lang.Object
 *  java.lang.String
 *  java.util.ArrayList
 *  java.util.Arrays
 *  java.util.Comparator
 *  java.util.List
 *  java.util.UUID
 */
package com.mbridge.msdk.playercommon.exoplayer2.drm;

import android.os.Parcel;
import android.os.Parcelable;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;

public final class DrmInitData
implements Parcelable,
Comparator<SchemeData> {
    public static final Parcelable.Creator<DrmInitData> CREATOR = new Parcelable.Creator<DrmInitData>(){

        public final DrmInitData createFromParcel(Parcel parcel) {
            return new DrmInitData(parcel);
        }

        public final DrmInitData[] newArray(int n) {
            return new DrmInitData[n];
        }
    };
    private int hashCode;
    public final int schemeDataCount;
    private final SchemeData[] schemeDatas;
    public final String schemeType;

    DrmInitData(Parcel parcel) {
        this.schemeType = parcel.readString();
        SchemeData[] arrschemeData = (SchemeData[])parcel.createTypedArray(SchemeData.CREATOR);
        this.schemeDatas = arrschemeData;
        this.schemeDataCount = arrschemeData.length;
    }

    public DrmInitData(String string2, List<SchemeData> list) {
        this(string2, false, (SchemeData[])list.toArray((Object[])new SchemeData[list.size()]));
    }

    private /* varargs */ DrmInitData(String string2, boolean bl, SchemeData ... arrschemeData) {
        this.schemeType = string2;
        if (bl) {
            arrschemeData = (SchemeData[])arrschemeData.clone();
        }
        Arrays.sort((Object[])arrschemeData, (Comparator)this);
        this.schemeDatas = arrschemeData;
        this.schemeDataCount = arrschemeData.length;
    }

    public /* varargs */ DrmInitData(String string2, SchemeData ... arrschemeData) {
        this(string2, true, arrschemeData);
    }

    public DrmInitData(List<SchemeData> list) {
        this(null, false, (SchemeData[])list.toArray((Object[])new SchemeData[list.size()]));
    }

    public /* varargs */ DrmInitData(SchemeData ... arrschemeData) {
        this((String)null, arrschemeData);
    }

    private static boolean containsSchemeDataWithUuid(ArrayList<SchemeData> arrayList, int n, UUID uUID) {
        for (int i = 0; i < n; ++i) {
            if (!((SchemeData)arrayList.get(i)).uuid.equals((Object)uUID)) continue;
            return true;
        }
        return false;
    }

    public static DrmInitData createSessionCreationData(DrmInitData drmInitData, DrmInitData drmInitData2) {
        String string2;
        ArrayList arrayList = new ArrayList();
        int n = 0;
        if (drmInitData != null) {
            string2 = drmInitData.schemeType;
            for (SchemeData schemeData : drmInitData.schemeDatas) {
                if (!schemeData.hasData()) continue;
                arrayList.add((Object)schemeData);
            }
        } else {
            string2 = null;
        }
        if (drmInitData2 != null) {
            if (string2 == null) {
                string2 = drmInitData2.schemeType;
            }
            int n2 = arrayList.size();
            SchemeData[] arrschemeData = drmInitData2.schemeDatas;
            int n3 = arrschemeData.length;
            while (n < n3) {
                SchemeData schemeData = arrschemeData[n];
                if (schemeData.hasData() && !DrmInitData.containsSchemeDataWithUuid((ArrayList<SchemeData>)arrayList, n2, schemeData.uuid)) {
                    arrayList.add((Object)schemeData);
                }
                ++n;
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new DrmInitData(string2, (List<SchemeData>)arrayList);
    }

    public final int compare(SchemeData schemeData, SchemeData schemeData2) {
        if (C.UUID_NIL.equals((Object)schemeData.uuid)) {
            return !C.UUID_NIL.equals((Object)schemeData2.uuid);
        }
        return schemeData.uuid.compareTo(schemeData2.uuid);
    }

    public final DrmInitData copyWithSchemeType(String string2) {
        if (Util.areEqual((Object)this.schemeType, (Object)string2)) {
            return this;
        }
        return new DrmInitData(string2, false, this.schemeDatas);
    }

    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object != null) {
            if (this.getClass() != object.getClass()) {
                return false;
            }
            DrmInitData drmInitData = (DrmInitData)object;
            return Util.areEqual((Object)this.schemeType, (Object)drmInitData.schemeType) && Arrays.equals((Object[])this.schemeDatas, (Object[])drmInitData.schemeDatas);
        }
        return false;
    }

    public final SchemeData get(int n) {
        return this.schemeDatas[n];
    }

    public final SchemeData get(UUID uUID) {
        for (SchemeData schemeData : this.schemeDatas) {
            if (!schemeData.matches(uUID)) continue;
            return schemeData;
        }
        return null;
    }

    public final int hashCode() {
        if (this.hashCode == 0) {
            String string2 = this.schemeType;
            int n = string2 == null ? 0 : string2.hashCode();
            this.hashCode = n * 31 + Arrays.hashCode((Object[])this.schemeDatas);
        }
        return this.hashCode;
    }

    public final void writeToParcel(Parcel parcel, int n) {
        parcel.writeString(this.schemeType);
        parcel.writeTypedArray((Parcelable[])this.schemeDatas, 0);
    }

    public static final class SchemeData
    implements Parcelable {
        public static final Parcelable.Creator<SchemeData> CREATOR = new Parcelable.Creator<SchemeData>(){

            public final SchemeData createFromParcel(Parcel parcel) {
                return new SchemeData(parcel);
            }

            public final SchemeData[] newArray(int n) {
                return new SchemeData[n];
            }
        };
        public final byte[] data;
        private int hashCode;
        public final String licenseServerUrl;
        public final String mimeType;
        public final boolean requiresSecureDecryption;
        private final UUID uuid;

        SchemeData(Parcel parcel) {
            this.uuid = new UUID(parcel.readLong(), parcel.readLong());
            this.licenseServerUrl = parcel.readString();
            this.mimeType = parcel.readString();
            this.data = parcel.createByteArray();
            boolean bl = parcel.readByte() != 0;
            this.requiresSecureDecryption = bl;
        }

        public SchemeData(UUID uUID, String string2, String string3, byte[] arrby, boolean bl) {
            this.uuid = (UUID)Assertions.checkNotNull((Object)uUID);
            this.licenseServerUrl = string2;
            this.mimeType = (String)Assertions.checkNotNull((Object)string3);
            this.data = arrby;
            this.requiresSecureDecryption = bl;
        }

        public SchemeData(UUID uUID, String string2, byte[] arrby) {
            this(uUID, string2, arrby, false);
        }

        public SchemeData(UUID uUID, String string2, byte[] arrby, boolean bl) {
            this(uUID, null, string2, arrby, bl);
        }

        public final boolean canReplace(SchemeData schemeData) {
            return this.hasData() && !schemeData.hasData() && this.matches(schemeData.uuid);
        }

        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object object) {
            if (!(object instanceof SchemeData)) {
                return false;
            }
            if (object == this) {
                return true;
            }
            SchemeData schemeData = (SchemeData)object;
            boolean bl = Util.areEqual((Object)this.licenseServerUrl, (Object)schemeData.licenseServerUrl);
            boolean bl2 = false;
            if (bl) {
                boolean bl3 = Util.areEqual((Object)this.mimeType, (Object)schemeData.mimeType);
                bl2 = false;
                if (bl3) {
                    boolean bl4 = Util.areEqual((Object)this.uuid, (Object)schemeData.uuid);
                    bl2 = false;
                    if (bl4) {
                        boolean bl5 = Arrays.equals((byte[])this.data, (byte[])schemeData.data);
                        bl2 = false;
                        if (bl5) {
                            bl2 = true;
                        }
                    }
                }
            }
            return bl2;
        }

        public final boolean hasData() {
            return this.data != null;
        }

        public final int hashCode() {
            if (this.hashCode == 0) {
                int n = 31 * this.uuid.hashCode();
                String string2 = this.licenseServerUrl;
                int n2 = string2 == null ? 0 : string2.hashCode();
                this.hashCode = 31 * (31 * (n + n2) + this.mimeType.hashCode()) + Arrays.hashCode((byte[])this.data);
            }
            return this.hashCode;
        }

        public final boolean matches(UUID uUID) {
            return C.UUID_NIL.equals((Object)this.uuid) || uUID.equals((Object)this.uuid);
            {
            }
        }

        public final void writeToParcel(Parcel parcel, int n) {
            parcel.writeLong(this.uuid.getMostSignificantBits());
            parcel.writeLong(this.uuid.getLeastSignificantBits());
            parcel.writeString(this.licenseServerUrl);
            parcel.writeString(this.mimeType);
            parcel.writeByteArray(this.data);
            parcel.writeByte((byte)(this.requiresSecureDecryption ? 1 : 0));
        }

    }

}

