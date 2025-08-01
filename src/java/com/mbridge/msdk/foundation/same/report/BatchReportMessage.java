/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Parcel
 *  android.os.Parcelable
 *  android.os.Parcelable$Creator
 *  java.lang.Object
 *  java.lang.String
 */
package com.mbridge.msdk.foundation.same.report;

import android.os.Parcel;
import android.os.Parcelable;

public class BatchReportMessage
implements Parcelable {
    public static final Parcelable.Creator<BatchReportMessage> CREATOR = new Parcelable.Creator<BatchReportMessage>(){

        public final /* synthetic */ Object createFromParcel(Parcel parcel) {
            return new BatchReportMessage(parcel);
        }
    };
    private String a;
    private String b;
    private long c;

    protected BatchReportMessage(Parcel parcel) {
        this.a = parcel.readString();
        this.b = parcel.readString();
        this.c = parcel.readLong();
    }

    public BatchReportMessage(String string, String string2, long l2) {
        this.a = string;
        this.b = string2;
        this.c = l2;
    }

    public int describeContents() {
        return 0;
    }

    public String getReportMessage() {
        return this.b;
    }

    public long getTimestamp() {
        return this.c;
    }

    public String getUuid() {
        return this.a;
    }

    public void setReportMessage(String string) {
        this.b = string;
    }

    public void setTimestamp(long l2) {
        this.c = l2;
    }

    public void setUuid(String string) {
        this.a = string;
    }

    public void writeToParcel(Parcel parcel, int n2) {
        parcel.writeString(this.a);
        parcel.writeString(this.b);
        parcel.writeLong(this.c);
    }

}

