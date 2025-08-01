/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Parcel
 *  android.os.Parcelable
 *  android.os.Parcelable$Creator
 *  java.lang.Class
 *  java.lang.Comparable
 *  java.lang.Enum
 *  java.lang.NoSuchFieldError
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 */
package com.wdullaer.materialdatetimepicker.time;

import android.os.Parcel;
import android.os.Parcelable;

public class Timepoint
implements Parcelable,
Comparable<Timepoint> {
    public static final Parcelable.Creator<Timepoint> CREATOR = new Parcelable.Creator<Timepoint>(){

        public Timepoint createFromParcel(Parcel parcel) {
            return new Timepoint(parcel);
        }

        public Timepoint[] newArray(int n) {
            return new Timepoint[n];
        }
    };
    private int hour;
    private int minute;
    private int second;

    public Timepoint(int n) {
        this(n, 0);
    }

    public Timepoint(int n, int n2) {
        this(n, n2, 0);
    }

    public Timepoint(int n, int n2, int n3) {
        this.hour = n % 24;
        this.minute = n2 % 60;
        this.second = n3 % 60;
    }

    public Timepoint(Parcel parcel) {
        this.hour = parcel.readInt();
        this.minute = parcel.readInt();
        this.second = parcel.readInt();
    }

    public Timepoint(Timepoint timepoint) {
        this(timepoint.hour, timepoint.minute, timepoint.second);
    }

    public void add(TYPE tYPE, int n) {
        int n2;
        block5 : {
            block4 : {
                block3 : {
                    if (tYPE == TYPE.MINUTE) {
                        n *= 60;
                    }
                    if (tYPE == TYPE.HOUR) {
                        n *= 3600;
                    }
                    n2 = n + this.toSeconds();
                    int n3 = 2.$SwitchMap$com$wdullaer$materialdatetimepicker$time$Timepoint$TYPE[tYPE.ordinal()];
                    if (n3 == 1) break block3;
                    if (n3 == 2) break block4;
                    if (n3 != 3) {
                        return;
                    }
                    break block5;
                }
                this.second = n2 % 3600 % 60;
            }
            this.minute = n2 % 3600 / 60;
        }
        this.hour = n2 / 3600 % 24;
    }

    public int compareTo(Timepoint timepoint) {
        return this.hashCode() - timepoint.hashCode();
    }

    public int describeContents() {
        return 0;
    }

    /*
     * Enabled aggressive block sorting
     */
    public boolean equals(Timepoint timepoint, TYPE tYPE) {
        block4 : {
            block3 : {
                block2 : {
                    if (timepoint == null) {
                        return false;
                    }
                    int n = 2.$SwitchMap$com$wdullaer$materialdatetimepicker$time$Timepoint$TYPE[tYPE.ordinal()];
                    if (n == 1) break block2;
                    if (n == 2) break block3;
                    if (n != 3) {
                        return true;
                    }
                    break block4;
                }
                if (timepoint.getSecond() != this.getSecond()) return false;
            }
            boolean bl = true;
            if (!bl) return false;
            if (timepoint.getMinute() != this.getMinute()) return false;
        }
        boolean bl = true;
        if (!bl) return false;
        if (timepoint.getHour() != this.getHour()) return false;
        return true;
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object != null) {
            if (this.getClass() != object.getClass()) {
                return false;
            }
            Timepoint timepoint = (Timepoint)object;
            return this.hashCode() == timepoint.hashCode();
        }
        return false;
    }

    public int get(TYPE tYPE) {
        int n = 2.$SwitchMap$com$wdullaer$materialdatetimepicker$time$Timepoint$TYPE[tYPE.ordinal()];
        if (n != 1) {
            if (n != 2) {
                return this.getHour();
            }
            return this.getMinute();
        }
        return this.getSecond();
    }

    public int getHour() {
        return this.hour;
    }

    public int getMinute() {
        return this.minute;
    }

    public int getSecond() {
        return this.second;
    }

    public int hashCode() {
        return this.toSeconds();
    }

    public boolean isAM() {
        return this.hour < 12;
    }

    public boolean isPM() {
        return true ^ this.isAM();
    }

    public void setAM() {
        int n = this.hour;
        if (n >= 12) {
            this.hour = n % 12;
        }
    }

    public void setPM() {
        int n = this.hour;
        if (n < 12) {
            this.hour = (n + 12) % 24;
        }
    }

    public int toSeconds() {
        return 3600 * this.hour + 60 * this.minute + this.second;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("");
        stringBuilder.append(this.hour);
        stringBuilder.append("h ");
        stringBuilder.append(this.minute);
        stringBuilder.append("m ");
        stringBuilder.append(this.second);
        stringBuilder.append("s");
        return stringBuilder.toString();
    }

    public void writeToParcel(Parcel parcel, int n) {
        parcel.writeInt(this.hour);
        parcel.writeInt(this.minute);
        parcel.writeInt(this.second);
    }

    public static final class TYPE
    extends Enum<TYPE> {
        private static final /* synthetic */ TYPE[] $VALUES;
        public static final /* enum */ TYPE HOUR = new TYPE();
        public static final /* enum */ TYPE MINUTE = new TYPE();
        public static final /* enum */ TYPE SECOND = new TYPE();

        static {
            TYPE[] arrtYPE = new TYPE[]{HOUR, MINUTE, SECOND};
            $VALUES = arrtYPE;
        }

        public static TYPE valueOf(String string2) {
            return (TYPE)Enum.valueOf(TYPE.class, (String)string2);
        }

        public static TYPE[] values() {
            return (TYPE[])$VALUES.clone();
        }
    }

}

