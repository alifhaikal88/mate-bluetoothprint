/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.ComponentName
 *  android.content.Context
 *  android.content.Intent
 *  android.content.ServiceConnection
 *  android.os.Binder
 *  android.os.IBinder
 *  android.os.IInterface
 *  android.os.Parcel
 *  android.os.RemoteException
 *  java.lang.Exception
 *  java.lang.IllegalStateException
 *  java.lang.InterruptedException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Thread
 *  java.lang.Throwable
 *  java.util.concurrent.BlockingQueue
 *  java.util.concurrent.LinkedBlockingQueue
 */
package com.unity3d.services.core.device;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.unity3d.services.core.log.DeviceLog;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

public class AdvertisingId {
    private static final String ADVERTISING_ID_SERVICE_NAME = "com.google.android.gms.ads.identifier.internal.IAdvertisingIdService";
    private static AdvertisingId instance;
    private String advertisingIdentifier = null;
    private boolean limitedAdvertisingTracking = false;

    /*
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    private void fetchAdvertisingId(Context context) {
        GoogleAdvertisingServiceConnection googleAdvertisingServiceConnection;
        block9 : {
            boolean bl;
            block7 : {
                googleAdvertisingServiceConnection = new GoogleAdvertisingServiceConnection();
                Intent intent = new Intent("com.google.android.gms.ads.identifier.service.START");
                intent.setPackage("com.google.android.gms");
                try {
                    bl = context.bindService(intent, (ServiceConnection)googleAdvertisingServiceConnection, 1);
                }
                catch (Exception exception) {
                    DeviceLog.exception("Couldn't bind to identifier service intent", exception);
                    bl = false;
                }
                if (bl) {
                    Throwable throwable2222;
                    block8 : {
                        try {
                            GoogleAdvertisingInfo googleAdvertisingInfo = GoogleAdvertisingInfo.GoogleAdvertisingInfoBinder.create(googleAdvertisingServiceConnection.getBinder());
                            this.advertisingIdentifier = googleAdvertisingInfo.getId();
                            this.limitedAdvertisingTracking = googleAdvertisingInfo.getEnabled(true);
                            break block7;
                        }
                        catch (Throwable throwable2222) {
                            break block8;
                        }
                        catch (Exception exception) {
                            DeviceLog.exception("Couldn't get advertising info", exception);
                            if (!bl) return;
                            break block9;
                        }
                    }
                    if (!bl) throw throwable2222;
                    context.unbindService((ServiceConnection)googleAdvertisingServiceConnection);
                    throw throwable2222;
                }
            }
            if (!bl) return;
        }
        context.unbindService((ServiceConnection)googleAdvertisingServiceConnection);
    }

    public static String getAdvertisingTrackingId() {
        return AdvertisingId.getInstance().advertisingIdentifier;
    }

    private static AdvertisingId getInstance() {
        if (instance == null) {
            instance = new AdvertisingId();
        }
        return instance;
    }

    public static boolean getLimitedAdTracking() {
        return AdvertisingId.getInstance().limitedAdvertisingTracking;
    }

    public static void init(Context context) {
        AdvertisingId.getInstance().fetchAdvertisingId(context);
    }

    private static interface GoogleAdvertisingInfo
    extends IInterface {
        public boolean getEnabled(boolean var1) throws RemoteException;

        public String getId() throws RemoteException;

        public static abstract class GoogleAdvertisingInfoBinder
        extends Binder
        implements GoogleAdvertisingInfo {
            public static GoogleAdvertisingInfo create(IBinder iBinder) {
                if (iBinder == null) {
                    return null;
                }
                IInterface iInterface = iBinder.queryLocalInterface(AdvertisingId.ADVERTISING_ID_SERVICE_NAME);
                if (iInterface != null && iInterface instanceof GoogleAdvertisingInfo) {
                    return (GoogleAdvertisingInfo)iInterface;
                }
                return new GoogleAdvertisingInfoImplementation(iBinder);
            }

            public boolean onTransact(int n, Parcel parcel, Parcel parcel2, int n2) throws RemoteException {
                if (n != 1) {
                    if (n != 2) {
                        return super.onTransact(n, parcel, parcel2, n2);
                    }
                    parcel.enforceInterface(AdvertisingId.ADVERTISING_ID_SERVICE_NAME);
                    boolean bl = parcel.readInt() != 0;
                    int n3 = this.getEnabled(bl);
                    parcel2.writeNoException();
                    parcel2.writeInt(n3);
                    return true;
                }
                parcel.enforceInterface(AdvertisingId.ADVERTISING_ID_SERVICE_NAME);
                String string2 = this.getId();
                parcel2.writeNoException();
                parcel2.writeString(string2);
                return true;
            }

            private static class GoogleAdvertisingInfoImplementation
            implements GoogleAdvertisingInfo {
                private final IBinder _binder;

                GoogleAdvertisingInfoImplementation(IBinder iBinder) {
                    this._binder = iBinder;
                }

                public IBinder asBinder() {
                    return this._binder;
                }

                /*
                 * Enabled aggressive block sorting
                 * Enabled unnecessary exception pruning
                 * Enabled aggressive exception aggregation
                 */
                @Override
                public boolean getEnabled(boolean bl) throws RemoteException {
                    Parcel parcel = Parcel.obtain();
                    Parcel parcel2 = Parcel.obtain();
                    try {
                        parcel.writeInterfaceToken(AdvertisingId.ADVERTISING_ID_SERVICE_NAME);
                        boolean bl2 = true;
                        int n = bl ? 1 : 0;
                        parcel.writeInt(n);
                        this._binder.transact(2, parcel, parcel2, 0);
                        parcel2.readException();
                        int n2 = parcel2.readInt();
                        if (n2 != 0) {
                            return bl2;
                        } else {
                            bl2 = false;
                        }
                        return bl2;
                    }
                    finally {
                        parcel2.recycle();
                        parcel.recycle();
                    }
                }

                @Override
                public String getId() throws RemoteException {
                    Parcel parcel = Parcel.obtain();
                    Parcel parcel2 = Parcel.obtain();
                    try {
                        parcel.writeInterfaceToken(AdvertisingId.ADVERTISING_ID_SERVICE_NAME);
                        this._binder.transact(1, parcel, parcel2, 0);
                        parcel2.readException();
                        String string2 = parcel2.readString();
                        return string2;
                    }
                    finally {
                        parcel2.recycle();
                        parcel.recycle();
                    }
                }
            }

        }

    }

    private class GoogleAdvertisingServiceConnection
    implements ServiceConnection {
        private final BlockingQueue<IBinder> _binderQueue = new LinkedBlockingQueue();
        boolean _consumed = false;

        private GoogleAdvertisingServiceConnection() {
        }

        public IBinder getBinder() throws InterruptedException {
            if (!this._consumed) {
                this._consumed = true;
                return (IBinder)this._binderQueue.take();
            }
            throw new IllegalStateException();
        }

        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            try {
                this._binderQueue.put((Object)iBinder);
                return;
            }
            catch (InterruptedException interruptedException) {
                DeviceLog.debug("Couldn't put service to binder que");
                Thread.currentThread().interrupt();
                return;
            }
        }

        public void onServiceDisconnected(ComponentName componentName) {
        }
    }

}

