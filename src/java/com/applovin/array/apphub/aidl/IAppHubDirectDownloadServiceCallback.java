/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Binder
 *  android.os.IBinder
 *  android.os.IInterface
 *  android.os.Parcel
 *  android.os.RemoteException
 *  java.lang.IllegalStateException
 *  java.lang.Object
 *  java.lang.String
 */
package com.applovin.array.apphub.aidl;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

public interface IAppHubDirectDownloadServiceCallback
extends IInterface {
    public void onAppDetailsDismissed(String var1) throws RemoteException;

    public void onAppDetailsShown(String var1) throws RemoteException;

    public void onDownloadStarted(String var1) throws RemoteException;

    public void onError(String var1, String var2) throws RemoteException;

    public static class Default
    implements IAppHubDirectDownloadServiceCallback {
        public IBinder asBinder() {
            return null;
        }

        @Override
        public void onAppDetailsDismissed(String string) throws RemoteException {
        }

        @Override
        public void onAppDetailsShown(String string) throws RemoteException {
        }

        @Override
        public void onDownloadStarted(String string) throws RemoteException {
        }

        @Override
        public void onError(String string, String string2) throws RemoteException {
        }
    }

    public static abstract class Stub
    extends Binder
    implements IAppHubDirectDownloadServiceCallback {
        private static final String DESCRIPTOR = "com.applovin.array.apphub.aidl.IAppHubDirectDownloadServiceCallback";
        static final int TRANSACTION_onAppDetailsDismissed = 2;
        static final int TRANSACTION_onAppDetailsShown = 1;
        static final int TRANSACTION_onDownloadStarted = 3;
        static final int TRANSACTION_onError = 4;

        public Stub() {
            this.attachInterface((IInterface)this, DESCRIPTOR);
        }

        public static IAppHubDirectDownloadServiceCallback asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterface = iBinder.queryLocalInterface(DESCRIPTOR);
            if (iInterface != null && iInterface instanceof IAppHubDirectDownloadServiceCallback) {
                return (IAppHubDirectDownloadServiceCallback)iInterface;
            }
            return new Proxy(iBinder);
        }

        public static IAppHubDirectDownloadServiceCallback getDefaultImpl() {
            return Proxy.sDefaultImpl;
        }

        public static boolean setDefaultImpl(IAppHubDirectDownloadServiceCallback iAppHubDirectDownloadServiceCallback) {
            if (Proxy.sDefaultImpl == null) {
                if (iAppHubDirectDownloadServiceCallback != null) {
                    Proxy.sDefaultImpl = iAppHubDirectDownloadServiceCallback;
                    return true;
                }
                return false;
            }
            throw new IllegalStateException("setDefaultImpl() called twice");
        }

        public IBinder asBinder() {
            return this;
        }

        public boolean onTransact(int n, Parcel parcel, Parcel parcel2, int n2) throws RemoteException {
            if (n != 1) {
                if (n != 2) {
                    if (n != 3) {
                        if (n != 4) {
                            if (n != 1598968902) {
                                return super.onTransact(n, parcel, parcel2, n2);
                            }
                            parcel2.writeString(DESCRIPTOR);
                            return true;
                        }
                        parcel.enforceInterface(DESCRIPTOR);
                        this.onError(parcel.readString(), parcel.readString());
                        return true;
                    }
                    parcel.enforceInterface(DESCRIPTOR);
                    this.onDownloadStarted(parcel.readString());
                    return true;
                }
                parcel.enforceInterface(DESCRIPTOR);
                this.onAppDetailsDismissed(parcel.readString());
                return true;
            }
            parcel.enforceInterface(DESCRIPTOR);
            this.onAppDetailsShown(parcel.readString());
            return true;
        }

        private static class Proxy
        implements IAppHubDirectDownloadServiceCallback {
            public static IAppHubDirectDownloadServiceCallback sDefaultImpl;
            private IBinder mRemote;

            Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return Stub.DESCRIPTOR;
            }

            @Override
            public void onAppDetailsDismissed(String string) throws RemoteException {
                Parcel parcel = Parcel.obtain();
                try {
                    parcel.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcel.writeString(string);
                    if (!this.mRemote.transact(2, parcel, null, 1) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().onAppDetailsDismissed(string);
                        return;
                    }
                    return;
                }
                finally {
                    parcel.recycle();
                }
            }

            @Override
            public void onAppDetailsShown(String string) throws RemoteException {
                Parcel parcel = Parcel.obtain();
                try {
                    parcel.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcel.writeString(string);
                    if (!this.mRemote.transact(1, parcel, null, 1) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().onAppDetailsShown(string);
                        return;
                    }
                    return;
                }
                finally {
                    parcel.recycle();
                }
            }

            @Override
            public void onDownloadStarted(String string) throws RemoteException {
                Parcel parcel = Parcel.obtain();
                try {
                    parcel.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcel.writeString(string);
                    if (!this.mRemote.transact(3, parcel, null, 1) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().onDownloadStarted(string);
                        return;
                    }
                    return;
                }
                finally {
                    parcel.recycle();
                }
            }

            @Override
            public void onError(String string, String string2) throws RemoteException {
                Parcel parcel = Parcel.obtain();
                try {
                    parcel.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcel.writeString(string);
                    parcel.writeString(string2);
                    if (!this.mRemote.transact(4, parcel, null, 1) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().onError(string, string2);
                        return;
                    }
                    return;
                }
                finally {
                    parcel.recycle();
                }
            }
        }

    }

}

