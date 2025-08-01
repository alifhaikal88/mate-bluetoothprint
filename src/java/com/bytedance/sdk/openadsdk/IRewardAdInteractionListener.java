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

public interface IRewardAdInteractionListener
extends IInterface {
    public void onAdClose() throws RemoteException;

    public void onAdShow() throws RemoteException;

    public void onAdVideoBarClick() throws RemoteException;

    public void onDestroy() throws RemoteException;

    public void onRewardVerify(boolean var1, int var2, String var3, int var4, String var5) throws RemoteException;

    public static class Default
    implements IRewardAdInteractionListener {
        public IBinder asBinder() {
            return null;
        }

        @Override
        public void onAdClose() throws RemoteException {
        }

        @Override
        public void onAdShow() throws RemoteException {
        }

        @Override
        public void onAdVideoBarClick() throws RemoteException {
        }

        @Override
        public void onDestroy() throws RemoteException {
        }

        @Override
        public void onRewardVerify(boolean bl, int n2, String string2, int n3, String string3) throws RemoteException {
        }
    }

    public static abstract class Stub
    extends Binder
    implements IRewardAdInteractionListener {
        public Stub() {
            this.attachInterface((IInterface)this, "com.bytedance.sdk.openadsdk.IRewardAdInteractionListener");
        }

        public static IRewardAdInteractionListener asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterface = iBinder.queryLocalInterface("com.bytedance.sdk.openadsdk.IRewardAdInteractionListener");
            if (iInterface != null && iInterface instanceof IRewardAdInteractionListener) {
                return (IRewardAdInteractionListener)iInterface;
            }
            return new a(iBinder);
        }

        public static IRewardAdInteractionListener getDefaultImpl() {
            return a.a;
        }

        public static boolean setDefaultImpl(IRewardAdInteractionListener iRewardAdInteractionListener) {
            if (a.a == null && iRewardAdInteractionListener != null) {
                a.a = iRewardAdInteractionListener;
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
                        if (n2 != 4) {
                            if (n2 != 5) {
                                if (n2 != 1598968902) {
                                    return super.onTransact(n2, parcel, parcel2, n3);
                                }
                                parcel2.writeString("com.bytedance.sdk.openadsdk.IRewardAdInteractionListener");
                                return true;
                            }
                            parcel.enforceInterface("com.bytedance.sdk.openadsdk.IRewardAdInteractionListener");
                            boolean bl = parcel.readInt() != 0;
                            this.onRewardVerify(bl, parcel.readInt(), parcel.readString(), parcel.readInt(), parcel.readString());
                            parcel2.writeNoException();
                            return true;
                        }
                        parcel.enforceInterface("com.bytedance.sdk.openadsdk.IRewardAdInteractionListener");
                        this.onAdClose();
                        parcel2.writeNoException();
                        return true;
                    }
                    parcel.enforceInterface("com.bytedance.sdk.openadsdk.IRewardAdInteractionListener");
                    this.onAdVideoBarClick();
                    parcel2.writeNoException();
                    return true;
                }
                parcel.enforceInterface("com.bytedance.sdk.openadsdk.IRewardAdInteractionListener");
                this.onAdShow();
                parcel2.writeNoException();
                return true;
            }
            parcel.enforceInterface("com.bytedance.sdk.openadsdk.IRewardAdInteractionListener");
            this.onDestroy();
            parcel2.writeNoException();
            return true;
        }

        private static class a
        implements IRewardAdInteractionListener {
            public static IRewardAdInteractionListener a;
            private IBinder b;

            a(IBinder iBinder) {
                this.b = iBinder;
            }

            public IBinder asBinder() {
                return this.b;
            }

            @Override
            public void onAdClose() throws RemoteException {
                Parcel parcel = Parcel.obtain();
                Parcel parcel2 = Parcel.obtain();
                try {
                    parcel.writeInterfaceToken("com.bytedance.sdk.openadsdk.IRewardAdInteractionListener");
                    if (!this.b.transact(4, parcel, parcel2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().onAdClose();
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
            public void onAdShow() throws RemoteException {
                Parcel parcel = Parcel.obtain();
                Parcel parcel2 = Parcel.obtain();
                try {
                    parcel.writeInterfaceToken("com.bytedance.sdk.openadsdk.IRewardAdInteractionListener");
                    if (!this.b.transact(2, parcel, parcel2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().onAdShow();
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
            public void onAdVideoBarClick() throws RemoteException {
                Parcel parcel = Parcel.obtain();
                Parcel parcel2 = Parcel.obtain();
                try {
                    parcel.writeInterfaceToken("com.bytedance.sdk.openadsdk.IRewardAdInteractionListener");
                    if (!this.b.transact(3, parcel, parcel2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().onAdVideoBarClick();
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
            public void onDestroy() throws RemoteException {
                Parcel parcel = Parcel.obtain();
                Parcel parcel2 = Parcel.obtain();
                try {
                    parcel.writeInterfaceToken("com.bytedance.sdk.openadsdk.IRewardAdInteractionListener");
                    if (!this.b.transact(1, parcel, parcel2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().onDestroy();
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

            /*
             * Enabled aggressive block sorting
             * Enabled unnecessary exception pruning
             * Enabled aggressive exception aggregation
             */
            @Override
            public void onRewardVerify(boolean bl, int n2, String string2, int n3, String string3) throws RemoteException {
                Parcel parcel;
                Parcel parcel2;
                block4 : {
                    parcel2 = Parcel.obtain();
                    parcel = Parcel.obtain();
                    parcel2.writeInterfaceToken("com.bytedance.sdk.openadsdk.IRewardAdInteractionListener");
                    int n4 = bl ? 1 : 0;
                    parcel2.writeInt(n4);
                    parcel2.writeInt(n2);
                    parcel2.writeString(string2);
                    parcel2.writeInt(n3);
                    parcel2.writeString(string3);
                    if (this.b.transact(5, parcel2, parcel, 0) || Stub.getDefaultImpl() == null) break block4;
                    Stub.getDefaultImpl().onRewardVerify(bl, n2, string2, n3, string3);
                    parcel.recycle();
                    parcel2.recycle();
                    return;
                }
                try {
                    parcel.readException();
                    return;
                }
                finally {
                    parcel.recycle();
                    parcel2.recycle();
                }
            }
        }

    }

}

