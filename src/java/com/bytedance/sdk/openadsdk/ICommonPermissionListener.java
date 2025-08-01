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

public interface ICommonPermissionListener
extends IInterface {
    public void onDenied(String var1) throws RemoteException;

    public void onGranted() throws RemoteException;

    public static class Default
    implements ICommonPermissionListener {
        public IBinder asBinder() {
            return null;
        }

        @Override
        public void onDenied(String string) throws RemoteException {
        }

        @Override
        public void onGranted() throws RemoteException {
        }
    }

    public static abstract class Stub
    extends Binder
    implements ICommonPermissionListener {
        public Stub() {
            this.attachInterface((IInterface)this, "com.bytedance.sdk.openadsdk.ICommonPermissionListener");
        }

        public static ICommonPermissionListener asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterface = iBinder.queryLocalInterface("com.bytedance.sdk.openadsdk.ICommonPermissionListener");
            if (iInterface != null && iInterface instanceof ICommonPermissionListener) {
                return (ICommonPermissionListener)iInterface;
            }
            return new a(iBinder);
        }

        public static ICommonPermissionListener getDefaultImpl() {
            return a.a;
        }

        public static boolean setDefaultImpl(ICommonPermissionListener iCommonPermissionListener) {
            if (a.a == null && iCommonPermissionListener != null) {
                a.a = iCommonPermissionListener;
                return true;
            }
            return false;
        }

        public IBinder asBinder() {
            return this;
        }

        public boolean onTransact(int n2, Parcel parcel, Parcel parcel2, int n3) throws RemoteException {
            if (n2 != 1) {
                if (n2 != 2) {
                    if (n2 != 1598968902) {
                        return super.onTransact(n2, parcel, parcel2, n3);
                    }
                    parcel2.writeString("com.bytedance.sdk.openadsdk.ICommonPermissionListener");
                    return true;
                }
                parcel.enforceInterface("com.bytedance.sdk.openadsdk.ICommonPermissionListener");
                this.onDenied(parcel.readString());
                parcel2.writeNoException();
                return true;
            }
            parcel.enforceInterface("com.bytedance.sdk.openadsdk.ICommonPermissionListener");
            this.onGranted();
            parcel2.writeNoException();
            return true;
        }

        private static class a
        implements ICommonPermissionListener {
            public static ICommonPermissionListener a;
            private IBinder b;

            a(IBinder iBinder) {
                this.b = iBinder;
            }

            public IBinder asBinder() {
                return this.b;
            }

            @Override
            public void onDenied(String string) throws RemoteException {
                Parcel parcel = Parcel.obtain();
                Parcel parcel2 = Parcel.obtain();
                try {
                    parcel.writeInterfaceToken("com.bytedance.sdk.openadsdk.ICommonPermissionListener");
                    parcel.writeString(string);
                    if (!this.b.transact(2, parcel, parcel2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().onDenied(string);
                        return;
                    }
                    parcel2.readException();
                    return;
                }
                finally {
                    parcel2.recycle();
                    parcel.recycle();
                }
            }

            @Override
            public void onGranted() throws RemoteException {
                Parcel parcel = Parcel.obtain();
                Parcel parcel2 = Parcel.obtain();
                try {
                    parcel.writeInterfaceToken("com.bytedance.sdk.openadsdk.ICommonPermissionListener");
                    if (!this.b.transact(1, parcel, parcel2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().onGranted();
                        return;
                    }
                    parcel2.readException();
                    return;
                }
                finally {
                    parcel2.recycle();
                    parcel.recycle();
                }
            }
        }

    }

}

