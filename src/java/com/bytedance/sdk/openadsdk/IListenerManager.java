/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Binder
 *  android.os.IBinder
 *  android.os.IInterface
 *  android.os.Parcel
 *  android.os.RemoteException
 *  com.bytedance.sdk.openadsdk.ICommonDialogListener
 *  com.bytedance.sdk.openadsdk.ICommonDialogListener$Stub
 *  com.bytedance.sdk.openadsdk.IDislikeClosedListener
 *  com.bytedance.sdk.openadsdk.IDislikeClosedListener$Stub
 *  com.bytedance.sdk.openadsdk.IFullScreenVideoAdInteractionListener
 *  com.bytedance.sdk.openadsdk.IFullScreenVideoAdInteractionListener$Stub
 *  com.bytedance.sdk.openadsdk.IRewardAdInteractionListener
 *  com.bytedance.sdk.openadsdk.IRewardAdInteractionListener$Stub
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 */
package com.bytedance.sdk.openadsdk;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.bytedance.sdk.openadsdk.IAppOpenAdInteractionListener;
import com.bytedance.sdk.openadsdk.ICommonDialogListener;
import com.bytedance.sdk.openadsdk.ICommonPermissionListener;
import com.bytedance.sdk.openadsdk.IDislikeClosedListener;
import com.bytedance.sdk.openadsdk.IFullScreenVideoAdInteractionListener;
import com.bytedance.sdk.openadsdk.IRewardAdInteractionListener;

public interface IListenerManager
extends IInterface {
    public void broadcastDialogListener(String var1, int var2) throws RemoteException;

    public void broadcastPermissionListener(String var1, String var2) throws RemoteException;

    public void executeAppOpenAdCallback(String var1, String var2) throws RemoteException;

    public void executeDisLikeClosedCallback(String var1, String var2) throws RemoteException;

    public void executeFullVideoCallback(String var1, String var2) throws RemoteException;

    public void executeRewardVideoCallback(String var1, String var2, boolean var3, int var4, String var5, int var6, String var7) throws RemoteException;

    public void registerAppOpenAdListener(String var1, IAppOpenAdInteractionListener var2) throws RemoteException;

    public void registerDialogListener(String var1, ICommonDialogListener var2) throws RemoteException;

    public void registerDisLikeClosedListener(String var1, IDislikeClosedListener var2) throws RemoteException;

    public void registerFullVideoListener(String var1, IFullScreenVideoAdInteractionListener var2) throws RemoteException;

    public void registerPermissionListener(String var1, ICommonPermissionListener var2) throws RemoteException;

    public void registerRewardVideoListener(String var1, IRewardAdInteractionListener var2) throws RemoteException;

    public void unregisterDisLikeClosedListener(String var1) throws RemoteException;

    public static class Default
    implements IListenerManager {
        public IBinder asBinder() {
            return null;
        }

        @Override
        public void broadcastDialogListener(String string, int n2) throws RemoteException {
        }

        @Override
        public void broadcastPermissionListener(String string, String string2) throws RemoteException {
        }

        @Override
        public void executeAppOpenAdCallback(String string, String string2) throws RemoteException {
        }

        @Override
        public void executeDisLikeClosedCallback(String string, String string2) throws RemoteException {
        }

        @Override
        public void executeFullVideoCallback(String string, String string2) throws RemoteException {
        }

        @Override
        public void executeRewardVideoCallback(String string, String string2, boolean bl, int n2, String string3, int n3, String string4) throws RemoteException {
        }

        @Override
        public void registerAppOpenAdListener(String string, IAppOpenAdInteractionListener iAppOpenAdInteractionListener) throws RemoteException {
        }

        @Override
        public void registerDialogListener(String string, ICommonDialogListener iCommonDialogListener) throws RemoteException {
        }

        @Override
        public void registerDisLikeClosedListener(String string, IDislikeClosedListener iDislikeClosedListener) throws RemoteException {
        }

        @Override
        public void registerFullVideoListener(String string, IFullScreenVideoAdInteractionListener iFullScreenVideoAdInteractionListener) throws RemoteException {
        }

        @Override
        public void registerPermissionListener(String string, ICommonPermissionListener iCommonPermissionListener) throws RemoteException {
        }

        @Override
        public void registerRewardVideoListener(String string, IRewardAdInteractionListener iRewardAdInteractionListener) throws RemoteException {
        }

        @Override
        public void unregisterDisLikeClosedListener(String string) throws RemoteException {
        }
    }

    public static abstract class Stub
    extends Binder
    implements IListenerManager {
        public Stub() {
            this.attachInterface((IInterface)this, "com.bytedance.sdk.openadsdk.IListenerManager");
        }

        public static IListenerManager asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterface = iBinder.queryLocalInterface("com.bytedance.sdk.openadsdk.IListenerManager");
            if (iInterface != null && iInterface instanceof IListenerManager) {
                return (IListenerManager)iInterface;
            }
            return new a(iBinder);
        }

        public static IListenerManager getDefaultImpl() {
            return a.a;
        }

        public static boolean setDefaultImpl(IListenerManager iListenerManager) {
            if (a.a == null && iListenerManager != null) {
                a.a = iListenerManager;
                return true;
            }
            return false;
        }

        public IBinder asBinder() {
            return this;
        }

        public boolean onTransact(int n2, Parcel parcel, Parcel parcel2, int n3) throws RemoteException {
            if (n2 != 1598968902) {
                switch (n2) {
                    default: {
                        return super.onTransact(n2, parcel, parcel2, n3);
                    }
                    case 13: {
                        parcel.enforceInterface("com.bytedance.sdk.openadsdk.IListenerManager");
                        this.executeAppOpenAdCallback(parcel.readString(), parcel.readString());
                        parcel2.writeNoException();
                        return true;
                    }
                    case 12: {
                        parcel.enforceInterface("com.bytedance.sdk.openadsdk.IListenerManager");
                        this.registerAppOpenAdListener(parcel.readString(), IAppOpenAdInteractionListener.Stub.asInterface(parcel.readStrongBinder()));
                        parcel2.writeNoException();
                        return true;
                    }
                    case 11: {
                        parcel.enforceInterface("com.bytedance.sdk.openadsdk.IListenerManager");
                        this.executeDisLikeClosedCallback(parcel.readString(), parcel.readString());
                        parcel2.writeNoException();
                        return true;
                    }
                    case 10: {
                        parcel.enforceInterface("com.bytedance.sdk.openadsdk.IListenerManager");
                        this.unregisterDisLikeClosedListener(parcel.readString());
                        parcel2.writeNoException();
                        return true;
                    }
                    case 9: {
                        parcel.enforceInterface("com.bytedance.sdk.openadsdk.IListenerManager");
                        this.registerDisLikeClosedListener(parcel.readString(), IDislikeClosedListener.Stub.asInterface((IBinder)parcel.readStrongBinder()));
                        parcel2.writeNoException();
                        return true;
                    }
                    case 8: {
                        parcel.enforceInterface("com.bytedance.sdk.openadsdk.IListenerManager");
                        this.broadcastPermissionListener(parcel.readString(), parcel.readString());
                        parcel2.writeNoException();
                        return true;
                    }
                    case 7: {
                        parcel.enforceInterface("com.bytedance.sdk.openadsdk.IListenerManager");
                        this.registerPermissionListener(parcel.readString(), ICommonPermissionListener.Stub.asInterface(parcel.readStrongBinder()));
                        parcel2.writeNoException();
                        return true;
                    }
                    case 6: {
                        parcel.enforceInterface("com.bytedance.sdk.openadsdk.IListenerManager");
                        this.broadcastDialogListener(parcel.readString(), parcel.readInt());
                        parcel2.writeNoException();
                        return true;
                    }
                    case 5: {
                        parcel.enforceInterface("com.bytedance.sdk.openadsdk.IListenerManager");
                        this.registerDialogListener(parcel.readString(), ICommonDialogListener.Stub.asInterface((IBinder)parcel.readStrongBinder()));
                        parcel2.writeNoException();
                        return true;
                    }
                    case 4: {
                        parcel.enforceInterface("com.bytedance.sdk.openadsdk.IListenerManager");
                        this.executeFullVideoCallback(parcel.readString(), parcel.readString());
                        parcel2.writeNoException();
                        return true;
                    }
                    case 3: {
                        parcel.enforceInterface("com.bytedance.sdk.openadsdk.IListenerManager");
                        this.registerFullVideoListener(parcel.readString(), IFullScreenVideoAdInteractionListener.Stub.asInterface((IBinder)parcel.readStrongBinder()));
                        parcel2.writeNoException();
                        return true;
                    }
                    case 2: {
                        parcel.enforceInterface("com.bytedance.sdk.openadsdk.IListenerManager");
                        String string = parcel.readString();
                        String string2 = parcel.readString();
                        boolean bl = parcel.readInt() != 0;
                        this.executeRewardVideoCallback(string, string2, bl, parcel.readInt(), parcel.readString(), parcel.readInt(), parcel.readString());
                        parcel2.writeNoException();
                        return true;
                    }
                    case 1: 
                }
                parcel.enforceInterface("com.bytedance.sdk.openadsdk.IListenerManager");
                this.registerRewardVideoListener(parcel.readString(), IRewardAdInteractionListener.Stub.asInterface((IBinder)parcel.readStrongBinder()));
                parcel2.writeNoException();
                return true;
            }
            parcel2.writeString("com.bytedance.sdk.openadsdk.IListenerManager");
            return true;
        }

        private static class a
        implements IListenerManager {
            public static IListenerManager a;
            private IBinder b;

            a(IBinder iBinder) {
                this.b = iBinder;
            }

            public IBinder asBinder() {
                return this.b;
            }

            @Override
            public void broadcastDialogListener(String string, int n2) throws RemoteException {
                Parcel parcel = Parcel.obtain();
                Parcel parcel2 = Parcel.obtain();
                try {
                    parcel.writeInterfaceToken("com.bytedance.sdk.openadsdk.IListenerManager");
                    parcel.writeString(string);
                    parcel.writeInt(n2);
                    if (!this.b.transact(6, parcel, parcel2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().broadcastDialogListener(string, n2);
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
            public void broadcastPermissionListener(String string, String string2) throws RemoteException {
                Parcel parcel = Parcel.obtain();
                Parcel parcel2 = Parcel.obtain();
                try {
                    parcel.writeInterfaceToken("com.bytedance.sdk.openadsdk.IListenerManager");
                    parcel.writeString(string);
                    parcel.writeString(string2);
                    if (!this.b.transact(8, parcel, parcel2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().broadcastPermissionListener(string, string2);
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
            public void executeAppOpenAdCallback(String string, String string2) throws RemoteException {
                Parcel parcel = Parcel.obtain();
                Parcel parcel2 = Parcel.obtain();
                try {
                    parcel.writeInterfaceToken("com.bytedance.sdk.openadsdk.IListenerManager");
                    parcel.writeString(string);
                    parcel.writeString(string2);
                    if (!this.b.transact(13, parcel, parcel2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().executeAppOpenAdCallback(string, string2);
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
            public void executeDisLikeClosedCallback(String string, String string2) throws RemoteException {
                Parcel parcel = Parcel.obtain();
                Parcel parcel2 = Parcel.obtain();
                try {
                    parcel.writeInterfaceToken("com.bytedance.sdk.openadsdk.IListenerManager");
                    parcel.writeString(string);
                    parcel.writeString(string2);
                    if (!this.b.transact(11, parcel, parcel2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().executeDisLikeClosedCallback(string, string2);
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
            public void executeFullVideoCallback(String string, String string2) throws RemoteException {
                Parcel parcel = Parcel.obtain();
                Parcel parcel2 = Parcel.obtain();
                try {
                    parcel.writeInterfaceToken("com.bytedance.sdk.openadsdk.IListenerManager");
                    parcel.writeString(string);
                    parcel.writeString(string2);
                    if (!this.b.transact(4, parcel, parcel2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().executeFullVideoCallback(string, string2);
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
             * Loose catch block
             * Enabled aggressive block sorting
             * Enabled unnecessary exception pruning
             * Enabled aggressive exception aggregation
             * Lifted jumps to return sites
             */
            @Override
            public void executeRewardVideoCallback(String string, String string2, boolean bl, int n2, String string3, int n3, String string4) throws RemoteException {
                Parcel parcel2;
                void var10_13;
                Parcel parcel;
                block6 : {
                    block5 : {
                        parcel2 = Parcel.obtain();
                        parcel = Parcel.obtain();
                        parcel2.writeInterfaceToken("com.bytedance.sdk.openadsdk.IListenerManager");
                        parcel2.writeString(string);
                        parcel2.writeString(string2);
                        int n4 = bl ? 1 : 0;
                        parcel2.writeInt(n4);
                        parcel2.writeInt(n2);
                        parcel2.writeString(string3);
                        parcel2.writeInt(n3);
                        parcel2.writeString(string4);
                        try {
                            if (this.b.transact(2, parcel2, parcel, 0) || Stub.getDefaultImpl() == null) break block5;
                            Stub.getDefaultImpl().executeRewardVideoCallback(string, string2, bl, n2, string3, n3, string4);
                        }
                        catch (Throwable throwable) {}
                        parcel.recycle();
                        parcel2.recycle();
                        return;
                    }
                    parcel.readException();
                    parcel.recycle();
                    parcel2.recycle();
                    return;
                    break block6;
                    catch (Throwable throwable) {
                        // empty catch block
                    }
                }
                parcel.recycle();
                parcel2.recycle();
                throw var10_13;
            }

            /*
             * Enabled aggressive block sorting
             * Enabled unnecessary exception pruning
             * Enabled aggressive exception aggregation
             */
            @Override
            public void registerAppOpenAdListener(String string, IAppOpenAdInteractionListener iAppOpenAdInteractionListener) throws RemoteException {
                Parcel parcel;
                Parcel parcel2;
                block4 : {
                    parcel2 = Parcel.obtain();
                    parcel = Parcel.obtain();
                    parcel2.writeInterfaceToken("com.bytedance.sdk.openadsdk.IListenerManager");
                    parcel2.writeString(string);
                    IBinder iBinder = iAppOpenAdInteractionListener != null ? iAppOpenAdInteractionListener.asBinder() : null;
                    parcel2.writeStrongBinder(iBinder);
                    if (this.b.transact(12, parcel2, parcel, 0) || Stub.getDefaultImpl() == null) break block4;
                    Stub.getDefaultImpl().registerAppOpenAdListener(string, iAppOpenAdInteractionListener);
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

            /*
             * Enabled aggressive block sorting
             * Enabled unnecessary exception pruning
             * Enabled aggressive exception aggregation
             */
            @Override
            public void registerDialogListener(String string, ICommonDialogListener iCommonDialogListener) throws RemoteException {
                Parcel parcel;
                Parcel parcel2;
                block4 : {
                    parcel2 = Parcel.obtain();
                    parcel = Parcel.obtain();
                    parcel2.writeInterfaceToken("com.bytedance.sdk.openadsdk.IListenerManager");
                    parcel2.writeString(string);
                    IBinder iBinder = iCommonDialogListener != null ? iCommonDialogListener.asBinder() : null;
                    parcel2.writeStrongBinder(iBinder);
                    if (this.b.transact(5, parcel2, parcel, 0) || Stub.getDefaultImpl() == null) break block4;
                    Stub.getDefaultImpl().registerDialogListener(string, iCommonDialogListener);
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

            /*
             * Enabled aggressive block sorting
             * Enabled unnecessary exception pruning
             * Enabled aggressive exception aggregation
             */
            @Override
            public void registerDisLikeClosedListener(String string, IDislikeClosedListener iDislikeClosedListener) throws RemoteException {
                Parcel parcel;
                Parcel parcel2;
                block4 : {
                    parcel2 = Parcel.obtain();
                    parcel = Parcel.obtain();
                    parcel2.writeInterfaceToken("com.bytedance.sdk.openadsdk.IListenerManager");
                    parcel2.writeString(string);
                    IBinder iBinder = iDislikeClosedListener != null ? iDislikeClosedListener.asBinder() : null;
                    parcel2.writeStrongBinder(iBinder);
                    if (this.b.transact(9, parcel2, parcel, 0) || Stub.getDefaultImpl() == null) break block4;
                    Stub.getDefaultImpl().registerDisLikeClosedListener(string, iDislikeClosedListener);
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

            /*
             * Enabled aggressive block sorting
             * Enabled unnecessary exception pruning
             * Enabled aggressive exception aggregation
             */
            @Override
            public void registerFullVideoListener(String string, IFullScreenVideoAdInteractionListener iFullScreenVideoAdInteractionListener) throws RemoteException {
                Parcel parcel;
                Parcel parcel2;
                block4 : {
                    parcel2 = Parcel.obtain();
                    parcel = Parcel.obtain();
                    parcel2.writeInterfaceToken("com.bytedance.sdk.openadsdk.IListenerManager");
                    parcel2.writeString(string);
                    IBinder iBinder = iFullScreenVideoAdInteractionListener != null ? iFullScreenVideoAdInteractionListener.asBinder() : null;
                    parcel2.writeStrongBinder(iBinder);
                    if (this.b.transact(3, parcel2, parcel, 0) || Stub.getDefaultImpl() == null) break block4;
                    Stub.getDefaultImpl().registerFullVideoListener(string, iFullScreenVideoAdInteractionListener);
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

            /*
             * Enabled aggressive block sorting
             * Enabled unnecessary exception pruning
             * Enabled aggressive exception aggregation
             */
            @Override
            public void registerPermissionListener(String string, ICommonPermissionListener iCommonPermissionListener) throws RemoteException {
                Parcel parcel;
                Parcel parcel2;
                block4 : {
                    parcel2 = Parcel.obtain();
                    parcel = Parcel.obtain();
                    parcel2.writeInterfaceToken("com.bytedance.sdk.openadsdk.IListenerManager");
                    parcel2.writeString(string);
                    IBinder iBinder = iCommonPermissionListener != null ? iCommonPermissionListener.asBinder() : null;
                    parcel2.writeStrongBinder(iBinder);
                    if (this.b.transact(7, parcel2, parcel, 0) || Stub.getDefaultImpl() == null) break block4;
                    Stub.getDefaultImpl().registerPermissionListener(string, iCommonPermissionListener);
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

            /*
             * Enabled aggressive block sorting
             * Enabled unnecessary exception pruning
             * Enabled aggressive exception aggregation
             */
            @Override
            public void registerRewardVideoListener(String string, IRewardAdInteractionListener iRewardAdInteractionListener) throws RemoteException {
                Parcel parcel;
                Parcel parcel2;
                block4 : {
                    parcel2 = Parcel.obtain();
                    parcel = Parcel.obtain();
                    parcel2.writeInterfaceToken("com.bytedance.sdk.openadsdk.IListenerManager");
                    parcel2.writeString(string);
                    IBinder iBinder = iRewardAdInteractionListener != null ? iRewardAdInteractionListener.asBinder() : null;
                    parcel2.writeStrongBinder(iBinder);
                    if (this.b.transact(1, parcel2, parcel, 0) || Stub.getDefaultImpl() == null) break block4;
                    Stub.getDefaultImpl().registerRewardVideoListener(string, iRewardAdInteractionListener);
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

            @Override
            public void unregisterDisLikeClosedListener(String string) throws RemoteException {
                Parcel parcel = Parcel.obtain();
                Parcel parcel2 = Parcel.obtain();
                try {
                    parcel.writeInterfaceToken("com.bytedance.sdk.openadsdk.IListenerManager");
                    parcel.writeString(string);
                    if (!this.b.transact(10, parcel, parcel2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().unregisterDisLikeClosedListener(string);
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

