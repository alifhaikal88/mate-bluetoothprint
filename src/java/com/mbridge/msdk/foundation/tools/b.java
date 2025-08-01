/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.ComponentName
 *  android.content.Context
 *  android.content.Intent
 *  android.content.ServiceConnection
 *  android.content.pm.PackageInfo
 *  android.content.pm.PackageManager
 *  android.os.IBinder
 *  android.os.IInterface
 *  android.os.Looper
 *  android.os.Parcel
 *  android.os.RemoteException
 *  com.mbridge.msdk.foundation.tools.aa
 *  java.io.IOException
 *  java.lang.Exception
 *  java.lang.IllegalStateException
 *  java.lang.InterruptedException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 *  java.util.concurrent.LinkedBlockingQueue
 */
package com.mbridge.msdk.foundation.tools;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Parcel;
import android.os.RemoteException;
import com.mbridge.msdk.foundation.tools.aa;
import java.io.IOException;
import java.util.concurrent.LinkedBlockingQueue;

public final class b {
    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    public final a a(Context context) throws Exception {
        Throwable throwable2222;
        if (Looper.myLooper() == Looper.getMainLooper()) throw new IllegalStateException("Cannot be called from the main thread");
        context.getPackageManager().getPackageInfo("com.android.vending", 0);
        b b2 = new b();
        Intent intent = new Intent("com.google.android.gms.ads.identifier.service.START");
        intent.setPackage("com.google.android.gms");
        if (!context.bindService(intent, (ServiceConnection)b2, 1)) throw new IOException("Google Play connection failed");
        c c2 = new c(b2.a());
        a a2 = new a(c2.a(), c2.a(true));
        context.unbindService((ServiceConnection)b2);
        return a2;
        {
            catch (Throwable throwable2222) {
            }
            catch (Exception exception) {}
            {
                throw exception;
            }
        }
        context.unbindService((ServiceConnection)b2);
        throw throwable2222;
    }

    public final class a {
        private final String b;
        private final boolean c;

        a(String string2, boolean bl) {
            this.b = string2;
            this.c = bl;
        }

        public final String a() {
            return this.b;
        }

        public final boolean b() {
            return this.c;
        }
    }

    private final class b
    implements ServiceConnection {
        boolean a = false;
        private final LinkedBlockingQueue<IBinder> c = new LinkedBlockingQueue(1);

        private b() {
        }

        public final IBinder a() throws InterruptedException {
            if (!this.a) {
                this.a = true;
                return (IBinder)this.c.take();
            }
            throw new IllegalStateException();
        }

        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            try {
                this.c.put((Object)iBinder);
                return;
            }
            catch (InterruptedException interruptedException) {
                aa.d((String)"AdvertisingIdClient", (String)interruptedException.getMessage());
                return;
            }
        }

        public final void onServiceDisconnected(ComponentName componentName) {
        }
    }

    private final class c
    implements IInterface {
        private IBinder b;

        public c(IBinder iBinder) {
            this.b = iBinder;
        }

        public final String a() throws RemoteException {
            String string2;
            Parcel parcel = Parcel.obtain();
            Parcel parcel2 = Parcel.obtain();
            try {
                parcel.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                this.b.transact(1, parcel, parcel2, 0);
                parcel2.readException();
                string2 = parcel2.readString();
            }
            catch (Throwable throwable) {
                try {
                    aa.d((String)"AdvertisingIdClient", (String)throwable.getMessage());
                    return null;
                }
                finally {
                    parcel2.recycle();
                    parcel.recycle();
                }
            }
            parcel2.recycle();
            parcel.recycle();
            return string2;
        }

        /*
         * Enabled aggressive block sorting
         * Enabled unnecessary exception pruning
         * Enabled aggressive exception aggregation
         */
        public final boolean a(boolean bl) throws RemoteException {
            Parcel parcel = Parcel.obtain();
            Parcel parcel2 = Parcel.obtain();
            boolean bl2 = false;
            try {
                parcel.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                int n2 = bl ? 1 : 0;
                parcel.writeInt(n2);
                this.b.transact(2, parcel, parcel2, 0);
                parcel2.readException();
                int n3 = parcel2.readInt();
                bl2 = false;
                if (n3 == 0) return bl2;
                return true;
            }
            catch (Throwable throwable) {
                try {
                    aa.d((String)"AdvertisingIdClient", (String)throwable.getMessage());
                    return bl2;
                }
                finally {
                    parcel2.recycle();
                    parcel.recycle();
                }
            }
        }

        public final IBinder asBinder() {
            return this.b;
        }
    }

}

