/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Binder
 *  android.os.IBinder
 *  android.os.IInterface
 *  android.os.Parcel
 *  android.os.RemoteException
 *  java.lang.Object
 *  java.lang.String
 */
package com.bytedance.sdk.openadsdk;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

public interface IBinderPool
extends IInterface {
    public IBinder queryBinder(int var1) throws RemoteException;

    public static class Default
    implements IBinderPool {
        public IBinder asBinder() {
            return null;
        }

        @Override
        public IBinder queryBinder(int n2) throws RemoteException {
            return null;
        }
    }

    public static abstract class Stub
    extends Binder
    implements IBinderPool {
        public Stub() {
            this.attachInterface((IInterface)this, "com.bytedance.sdk.openadsdk.IBinderPool");
        }

        public static IBinderPool asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterface = iBinder.queryLocalInterface("com.bytedance.sdk.openadsdk.IBinderPool");
            if (iInterface != null && iInterface instanceof IBinderPool) {
                return (IBinderPool)iInterface;
            }
            return new a(iBinder);
        }

        public static IBinderPool getDefaultImpl() {
            return a.a;
        }

        public static boolean setDefaultImpl(IBinderPool iBinderPool) {
            if (a.a == null && iBinderPool != null) {
                a.a = iBinderPool;
                return true;
            }
            return false;
        }

        public IBinder asBinder() {
            return this;
        }

        public boolean onTransact(int n2, Parcel parcel, Parcel parcel2, int n3) throws RemoteException {
            if (n2 != 1) {
                if (n2 != 1598968902) {
                    return super.onTransact(n2, parcel, parcel2, n3);
                }
                parcel2.writeString("com.bytedance.sdk.openadsdk.IBinderPool");
                return true;
            }
            parcel.enforceInterface("com.bytedance.sdk.openadsdk.IBinderPool");
            IBinder iBinder = this.queryBinder(parcel.readInt());
            parcel2.writeNoException();
            parcel2.writeStrongBinder(iBinder);
            return true;
        }

        private static class a
        implements IBinderPool {
            public static IBinderPool a;
            private IBinder b;

            a(IBinder iBinder) {
                this.b = iBinder;
            }

            public IBinder asBinder() {
                return this.b;
            }

            @Override
            public IBinder queryBinder(int n2) throws RemoteException {
                Parcel parcel = Parcel.obtain();
                Parcel parcel2 = Parcel.obtain();
                try {
                    parcel.writeInterfaceToken("com.bytedance.sdk.openadsdk.IBinderPool");
                    parcel.writeInt(n2);
                    if (!this.b.transact(1, parcel, parcel2, 0) && Stub.getDefaultImpl() != null) {
                        IBinder iBinder = Stub.getDefaultImpl().queryBinder(n2);
                        return iBinder;
                    }
                    parcel2.readException();
                    IBinder iBinder = parcel2.readStrongBinder();
                    return iBinder;
                }
                finally {
                    parcel2.recycle();
                    parcel.recycle();
                }
            }
        }

    }

}

