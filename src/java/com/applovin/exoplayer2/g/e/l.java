/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Parcel
 *  android.os.Parcelable
 *  android.os.Parcelable$Creator
 *  com.applovin.exoplayer2.ac
 *  com.applovin.exoplayer2.ac$a
 *  com.applovin.exoplayer2.g.e.h
 *  com.applovin.exoplayer2.l.ai
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.Integer
 *  java.lang.NumberFormatException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.StringIndexOutOfBoundsException
 *  java.util.ArrayList
 *  java.util.List
 */
package com.applovin.exoplayer2.g.e;

import android.os.Parcel;
import android.os.Parcelable;
import com.applovin.exoplayer2.ac;
import com.applovin.exoplayer2.g.e.h;
import com.applovin.exoplayer2.l.ai;
import java.util.ArrayList;
import java.util.List;

public final class l
extends h {
    public static final Parcelable.Creator<l> CREATOR = new Parcelable.Creator<l>(){

        public l a(Parcel parcel) {
            return new l(parcel);
        }

        public l[] a(int n2) {
            return new l[n2];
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

    l(Parcel parcel) {
        super((String)ai.a((Object)parcel.readString()));
        this.a = parcel.readString();
        this.b = (String)ai.a((Object)parcel.readString());
    }

    public l(String string2, String string3, String string4) {
        super(string2);
        this.a = string3;
        this.b = string4;
    }

    private static List<Integer> a(String string2) {
        ArrayList arrayList;
        block6 : {
            block5 : {
                arrayList = new ArrayList();
                try {
                    if (string2.length() < 10) break block5;
                    arrayList.add((Object)Integer.parseInt((String)string2.substring(0, 4)));
                    arrayList.add((Object)Integer.parseInt((String)string2.substring(5, 7)));
                    arrayList.add((Object)Integer.parseInt((String)string2.substring(8, 10)));
                    return arrayList;
                }
                catch (NumberFormatException numberFormatException) {
                    return new ArrayList();
                }
            }
            if (string2.length() < 7) break block6;
            arrayList.add((Object)Integer.parseInt((String)string2.substring(0, 4)));
            arrayList.add((Object)Integer.parseInt((String)string2.substring(5, 7)));
            return arrayList;
        }
        if (string2.length() >= 4) {
            arrayList.add((Object)Integer.parseInt((String)string2.substring(0, 4)));
        }
        return arrayList;
    }

    /*
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    public void a(ac.a a2) {
        Integer n2;
        int n3;
        String string2 = this.f;
        string2.hashCode();
        int n4 = string2.hashCode();
        int n5 = -1;
        switch (n4) {
            default: {
                break;
            }
            case 2590194: {
                if (!string2.equals((Object)"TYER")) break;
                n5 = 21;
                break;
            }
            case 2583398: {
                if (!string2.equals((Object)"TRCK")) break;
                n5 = 20;
                break;
            }
            case 2581514: {
                if (!string2.equals((Object)"TPE3")) break;
                n5 = 19;
                break;
            }
            case 2581513: {
                if (!string2.equals((Object)"TPE2")) break;
                n5 = 18;
                break;
            }
            case 2581512: {
                if (!string2.equals((Object)"TPE1")) break;
                n5 = 17;
                break;
            }
            case 2575251: {
                if (!string2.equals((Object)"TIT2")) break;
                n5 = 16;
                break;
            }
            case 2571565: {
                if (!string2.equals((Object)"TEXT")) break;
                n5 = 15;
                break;
            }
            case 2570410: {
                if (!string2.equals((Object)"TDRL")) break;
                n5 = 14;
                break;
            }
            case 2570401: {
                if (!string2.equals((Object)"TDRC")) break;
                n5 = 13;
                break;
            }
            case 2569891: {
                if (!string2.equals((Object)"TDAT")) break;
                n5 = 12;
                break;
            }
            case 2569357: {
                if (!string2.equals((Object)"TCOM")) break;
                n5 = 11;
                break;
            }
            case 2567331: {
                if (!string2.equals((Object)"TALB")) break;
                n5 = 10;
                break;
            }
            case 83552: {
                if (!string2.equals((Object)"TYE")) break;
                n5 = 9;
                break;
            }
            case 83536: {
                if (!string2.equals((Object)"TXT")) break;
                n5 = 8;
                break;
            }
            case 83378: {
                if (!string2.equals((Object)"TT2")) break;
                n5 = 7;
                break;
            }
            case 83341: {
                if (!string2.equals((Object)"TRK")) break;
                n5 = 6;
                break;
            }
            case 83255: {
                if (!string2.equals((Object)"TP3")) break;
                n5 = 5;
                break;
            }
            case 83254: {
                if (!string2.equals((Object)"TP2")) break;
                n5 = 4;
                break;
            }
            case 83253: {
                if (!string2.equals((Object)"TP1")) break;
                n5 = 3;
                break;
            }
            case 82897: {
                if (!string2.equals((Object)"TDA")) break;
                n5 = 2;
                break;
            }
            case 82878: {
                if (!string2.equals((Object)"TCM")) break;
                n5 = 1;
                break;
            }
            case 82815: {
                if (!string2.equals((Object)"TAL")) break;
                n5 = 0;
            }
        }
        switch (n5) {
            default: {
                return;
            }
            case 14: {
                List<Integer> list = l.a(this.b);
                int n6 = list.size();
                if (n6 != 1) {
                    if (n6 != 2) {
                        if (n6 != 3) {
                            return;
                        }
                        a2.i((Integer)list.get(2));
                    }
                    a2.h((Integer)list.get(1));
                }
                a2.g((Integer)list.get(0));
                return;
            }
            case 13: {
                List<Integer> list = l.a(this.b);
                int n7 = list.size();
                if (n7 != 1) {
                    if (n7 != 2) {
                        if (n7 != 3) {
                            return;
                        }
                        a2.f((Integer)list.get(2));
                    }
                    a2.e((Integer)list.get(1));
                }
                a2.d((Integer)list.get(0));
                return;
            }
            case 9: 
            case 21: {
                a2.d(Integer.valueOf((int)Integer.parseInt((String)this.b)));
                return;
            }
            case 8: 
            case 15: {
                a2.h((CharSequence)this.b);
                return;
            }
            case 7: 
            case 16: {
                a2.a((CharSequence)this.b);
                return;
            }
            case 6: 
            case 20: {
                String[] arrstring = ai.a((String)this.b, (String)"/");
                n3 = Integer.parseInt((String)arrstring[0]);
                n2 = arrstring.length > 1 ? Integer.valueOf((int)Integer.parseInt((String)arrstring[1])) : null;
            }
            case 5: 
            case 19: {
                a2.j((CharSequence)this.b);
                return;
            }
            case 4: 
            case 18: {
                a2.d((CharSequence)this.b);
                return;
            }
            case 3: 
            case 17: {
                a2.b((CharSequence)this.b);
                return;
            }
            case 2: 
            case 12: {
                int n8 = Integer.parseInt((String)this.b.substring(2, 4));
                int n9 = Integer.parseInt((String)this.b.substring(0, 2));
                a2.e(Integer.valueOf((int)n8)).f(Integer.valueOf((int)n9));
                return;
            }
            case 1: 
            case 11: {
                a2.i((CharSequence)this.b);
                return;
            }
            case 0: 
            case 10: {
                a2.c((CharSequence)this.b);
                return;
            }
        }
        catch (NumberFormatException | StringIndexOutOfBoundsException throwable) {}
        return;
        a2.a(Integer.valueOf((int)n3)).b(n2);
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object != null) {
            if (this.getClass() != object.getClass()) {
                return false;
            }
            l l2 = (l)((Object)object);
            return ai.a((Object)this.f, (Object)l2.f) && ai.a((Object)this.a, (Object)l2.a) && ai.a((Object)this.b, (Object)l2.b);
        }
        return false;
    }

    public int hashCode() {
        int n2 = 31 * (527 + this.f.hashCode());
        String string2 = this.a;
        int n3 = string2 != null ? string2.hashCode() : 0;
        int n4 = 31 * (n2 + n3);
        String string3 = this.b;
        int n5 = 0;
        if (string3 != null) {
            n5 = string3.hashCode();
        }
        return n4 + n5;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.f);
        stringBuilder.append(": description=");
        stringBuilder.append(this.a);
        stringBuilder.append(": value=");
        stringBuilder.append(this.b);
        return stringBuilder.toString();
    }

    public void writeToParcel(Parcel parcel, int n2) {
        parcel.writeString(this.f);
        parcel.writeString(this.a);
        parcel.writeString(this.b);
    }

}

