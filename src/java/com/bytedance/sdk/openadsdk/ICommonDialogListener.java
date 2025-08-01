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

public interface ICommonDialogListener
extends IInterface {
    public void onDialogBtnNo() throws RemoteException;

    public void onDialogBtnYes() throws RemoteException;

    public void onDialogCancel() throws RemoteException;

    public static class Default
    implements ICommonDialogListener {
        public IBinder asBinder() {
            return null;
        }

        @Override
        public void onDialogBtnNo() throws RemoteException {
        }

        @Override
        public void onDialogBtnYes() throws RemoteException {
        }

        @Override
        public void onDialogCancel() throws RemoteException {
        }
    }

    public static abstract class Stub
    extends Binder
    implements ICommonDialogListener {
        public Stub() {
            this.attachInterface((IInterface)this, "com.bytedance.sdk.openadsdk.ICommonDialogListener");
        }

        public static ICommonDialogListener asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterface = iBinder.queryLocalInterface("com.bytedance.sdk.openadsdk.ICommonDialogListener");
            if (iInterface != null && iInterface instanceof ICommonDialogListener) {
                return (ICommonDialogListener)iInterface;
            }
            return new a(iBinder);
        }

        public static ICommonDialogListener getDefaultImpl() {
            return a.a;
        }

        public static boolean setDefaultImpl(ICommonDialogListener iCommonDialogListener) {
            if (a.a == null && iCommonDialogListener != null) {
                a.a = iCommonDialogListener;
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
                    if (n2 != 3) {
                        if (n2 != 1598968902) {
                            return super.onTransact(n2, parcel, parcel2, n3);
                        }
                        parcel2.writeString("com.bytedance.sdk.openadsdk.ICommonDialogListener");
                        return true;
                    }
                    parcel.enforceInterface("com.bytedance.sdk.openadsdk.ICommonDialogListener");
                    this.onDialogCancel();
                    parcel2.writeNoException();
                    return true;
                }
                parcel.enforceInterface("com.bytedance.sdk.openadsdk.ICommonDialogListener");
                this.onDialogBtnNo();
                parcel2.writeNoException();
                return true;
            }
            parcel.enforceInterface("com.bytedance.sdk.openadsdk.ICommonDialogListener");
            this.onDialogBtnYes();
            parcel2.writeNoException();
            return true;
        }

        private static class a
        implements ICommonDialogListener {
            public static ICommonDialogListener a;
            private IBinder b;

            a(IBinder iBinder) {
                this.b = iBinder;
            }

            public IBinder asBinder() {
                return this.b;
            }

            @Override
            public void onDialogBtnNo() throws RemoteException {
                Parcel parcel = Parcel.obtain();
                Parcel parcel2 = Parcel.obtain();
                try {
                    parcel.writeInterfaceToken("com.bytedance.sdk.openadsdk.ICommonDialogListener");
                    if (!this.b.transact(2, parcel, parcel2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().onDialogBtnNo();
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
            public void onDialogBtnYes() throws RemoteException {
                Parcel parcel = Parcel.obtain();
                Parcel parcel2 = Parcel.obtain();
                try {
                    parcel.writeInterfaceToken("com.bytedance.sdk.openadsdk.ICommonDialogListener");
                    if (!this.b.transact(1, parcel, parcel2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().onDialogBtnYes();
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
            public void onDialogCancel() throws RemoteException {
                Parcel parcel = Parcel.obtain();
                Parcel parcel2 = Parcel.obtain();
                try {
                    parcel.writeInterfaceToken("com.bytedance.sdk.openadsdk.ICommonDialogListener");
                    if (!this.b.transact(3, parcel, parcel2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().onDialogCancel();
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

