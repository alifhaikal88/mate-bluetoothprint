/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Parcel
 *  android.os.Parcelable
 *  android.os.Parcelable$Creator
 *  java.lang.Deprecated
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.util.ArrayList
 *  java.util.HashMap
 *  java.util.Iterator
 *  java.util.Map
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.ironsource.sdk.g;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

@Deprecated
public final class b
implements Parcelable {
    public static final Parcelable.Creator<b> CREATOR = new Parcelable.Creator<b>(){

        public final /* synthetic */ Object createFromParcel(Parcel parcel) {
            return new b(parcel, 0);
        }
    };
    public String a;
    public String b;
    public String c;
    public boolean d;
    public int e;
    public ArrayList<String> f;
    public String g;
    public String h;
    public boolean i;
    public boolean j;
    public Map<String, String> k;
    private ArrayList<String> l;
    private ArrayList<String> m;
    private ArrayList<String> n;
    private Map<String, String> o;

    public b() {
        this.a();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private b(Parcel parcel) {
        boolean bl;
        block3 : {
            block2 : {
                this.a();
                try {
                    byte by = parcel.readByte();
                    bl = true;
                    boolean bl2 = by != 0;
                    this.d = bl2;
                    this.e = parcel.readInt();
                    this.a = parcel.readString();
                    this.b = parcel.readString();
                    this.c = parcel.readString();
                    this.g = parcel.readString();
                    this.h = parcel.readString();
                    this.o = b.a(parcel.readString());
                    boolean bl3 = parcel.readByte() != 0;
                    this.j = bl3;
                    if (parcel.readByte() == 0) break block2;
                    break block3;
                }
                catch (Throwable throwable) {
                    this.a();
                    return;
                }
            }
            bl = false;
        }
        this.i = bl;
        this.k = b.a(parcel.readString());
    }

    /* synthetic */ b(Parcel parcel, byte by) {
        this(parcel);
    }

    private static Map<String, String> a(String string2) {
        HashMap hashMap = new HashMap();
        try {
            JSONObject jSONObject = new JSONObject(string2);
            Iterator iterator = jSONObject.keys();
            while (iterator.hasNext()) {
                String string3 = (String)iterator.next();
                hashMap.put((Object)string3, (Object)jSONObject.getString(string3));
            }
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
            return hashMap;
        }
        catch (JSONException jSONException) {
            jSONException.printStackTrace();
        }
        return hashMap;
    }

    private void a() {
        this.d = false;
        this.e = -1;
        this.l = new ArrayList();
        this.m = new ArrayList();
        this.f = new ArrayList();
        this.n = new ArrayList();
        this.i = true;
        this.j = false;
        this.h = "";
        this.g = "";
        this.o = new HashMap();
        this.k = new HashMap();
    }

    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        StringBuilder stringBuilder;
        stringBuilder = new StringBuilder();
        try {
            stringBuilder.append("shouldRestore:");
            stringBuilder.append(this.d);
            stringBuilder.append(", ");
            stringBuilder.append("displayedProduct:");
            stringBuilder.append(this.e);
            stringBuilder.append(", ");
            stringBuilder.append("ISReportInit:");
            stringBuilder.append(this.l);
            stringBuilder.append(", ");
            stringBuilder.append("ISInitSuccess:");
            stringBuilder.append(this.m);
            stringBuilder.append(", ");
            stringBuilder.append("ISAppKey");
            stringBuilder.append(this.g);
            stringBuilder.append(", ");
            stringBuilder.append("ISUserId");
            stringBuilder.append(this.h);
            stringBuilder.append(", ");
            stringBuilder.append("ISExtraParams");
            stringBuilder.append(this.o);
            stringBuilder.append(", ");
            stringBuilder.append("OWReportInit");
            stringBuilder.append(this.i);
            stringBuilder.append(", ");
            stringBuilder.append("OWInitSuccess");
            stringBuilder.append(this.j);
            stringBuilder.append(", ");
            stringBuilder.append("OWExtraParams");
            stringBuilder.append(this.k);
            stringBuilder.append(", ");
        }
        catch (Throwable throwable) {}
        return stringBuilder.toString();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void writeToParcel(Parcel parcel, int n2) {
        boolean bl;
        block3 : {
            block2 : {
                try {
                    boolean bl2 = this.d;
                    bl = true;
                    boolean bl3 = bl2;
                    parcel.writeByte((byte)(bl3 ? 1 : 0));
                    parcel.writeInt(this.e);
                    parcel.writeString(this.a);
                    parcel.writeString(this.b);
                    parcel.writeString(this.c);
                    parcel.writeString(this.g);
                    parcel.writeString(this.h);
                    parcel.writeString(new JSONObject(this.o).toString());
                    boolean bl4 = this.j;
                    parcel.writeByte((byte)(bl4 ? 1 : 0));
                    if (!this.i) break block2;
                    break block3;
                }
                catch (Throwable throwable) {}
                return;
            }
            bl = false;
        }
        parcel.writeByte((byte)(bl ? 1 : 0));
        parcel.writeString(new JSONObject(this.k).toString());
    }

}

