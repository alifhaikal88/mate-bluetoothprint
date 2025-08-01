/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Binder
 *  android.os.Bundle
 *  android.os.IBinder
 *  android.os.Parcel
 *  android.os.RemoteException
 *  java.lang.Object
 *  java.lang.RuntimeException
 *  java.lang.Throwable
 */
package com.applovin.exoplayer2;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.applovin.exoplayer2.common.a.s;
import com.applovin.exoplayer2.f$$ExternalSyntheticStaticInterfaceCall0;
import com.applovin.exoplayer2.l.a;
import com.applovin.exoplayer2.l.ai;

public final class f
extends Binder {
    private static final int a;
    private final s<Bundle> b;

    static {
        int n2 = ai.a >= 30 ? f$$ExternalSyntheticStaticInterfaceCall0.m() : 65536;
        a = n2;
    }

    /*
     * Unable to fully structure code
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static s<Bundle> a(IBinder var0) {
        var1_1 = s.i();
        var2_2 = 1;
        var3_3 = 0;
        while (var2_2 != 0) {
            var4_4 = Parcel.obtain();
            var5_5 = Parcel.obtain();
            var4_4.writeInt(var3_3);
            var0.transact(1, var4_4, var5_5, 0);
            ** while ((var9_6 = var5_5.readInt()) == 1)
lbl-1000: // 1 sources:
            {
                var1_1.b(a.b(var5_5.readBundle()));
                ++var3_3;
                continue;
            }
lbl16: // 1 sources:
            var5_5.recycle();
            var4_4.recycle();
            var2_2 = var9_6;
            continue;
            {
                catch (RemoteException var7_7) {
                    try {
                        throw new RuntimeException((Throwable)var7_7);
                    }
                    catch (Throwable var6_8) {
                        var5_5.recycle();
                        var4_4.recycle();
                        throw var6_8;
                    }
                }
            }
        }
        return var1_1.a();
    }

    protected boolean onTransact(int n2, Parcel parcel, Parcel parcel2, int n3) throws RemoteException {
        int n4;
        if (n2 != 1) {
            return super.onTransact(n2, parcel, parcel2, n3);
        }
        if (parcel2 == null) {
            return false;
        }
        int n5 = this.b.size();
        for (n4 = parcel.readInt(); n4 < n5 && parcel2.dataSize() < a; ++n4) {
            parcel2.writeInt(1);
            parcel2.writeBundle((Bundle)this.b.get(n4));
        }
        int n6 = 0;
        if (n4 < n5) {
            n6 = 2;
        }
        parcel2.writeInt(n6);
        return true;
    }
}

