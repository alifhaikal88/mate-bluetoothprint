/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.ContentValues
 *  android.net.Uri
 *  android.os.Binder
 *  android.os.IBinder
 *  android.os.IInterface
 *  android.os.Parcel
 *  android.os.Parcelable$Creator
 *  android.os.RemoteException
 *  java.lang.Class
 *  java.lang.ClassLoader
 *  java.lang.Object
 *  java.lang.String
 *  java.util.HashMap
 *  java.util.Map
 */
package com.bytedance.sdk.component.e.a;

import android.content.ContentValues;
import android.net.Uri;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import java.util.HashMap;
import java.util.Map;

public interface g
extends IInterface {
    public int a(Uri var1, ContentValues var2, String var3, String[] var4) throws RemoteException;

    public int a(Uri var1, String var2, String[] var3) throws RemoteException;

    public String a(Uri var1) throws RemoteException;

    public String a(Uri var1, ContentValues var2) throws RemoteException;

    public Map a(Uri var1, String[] var2, String var3, String[] var4, String var5) throws RemoteException;

    public static abstract class com.bytedance.sdk.component.e.a.g$a
    extends Binder
    implements g {
        public com.bytedance.sdk.component.e.a.g$a() {
            this.attachInterface((IInterface)this, "com.bytedance.sdk.component.log.impl.IListenerEventManager");
        }

        public static g a() {
            return a.a;
        }

        public static g a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterface = iBinder.queryLocalInterface("com.bytedance.sdk.component.log.impl.IListenerEventManager");
            if (iInterface != null && iInterface instanceof g) {
                return (g)iInterface;
            }
            return new a(iBinder);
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
                                parcel2.writeString("com.bytedance.sdk.component.log.impl.IListenerEventManager");
                                return true;
                            }
                            parcel.enforceInterface("com.bytedance.sdk.component.log.impl.IListenerEventManager");
                            Uri uri = parcel.readInt() != 0 ? (Uri)Uri.CREATOR.createFromParcel(parcel) : null;
                            int n4 = parcel.readInt();
                            ContentValues contentValues = null;
                            if (n4 != 0) {
                                contentValues = (ContentValues)ContentValues.CREATOR.createFromParcel(parcel);
                            }
                            int n5 = this.a(uri, contentValues, parcel.readString(), parcel.createStringArray());
                            parcel2.writeNoException();
                            parcel2.writeInt(n5);
                            return true;
                        }
                        parcel.enforceInterface("com.bytedance.sdk.component.log.impl.IListenerEventManager");
                        int n6 = parcel.readInt();
                        Uri uri = null;
                        if (n6 != 0) {
                            uri = (Uri)Uri.CREATOR.createFromParcel(parcel);
                        }
                        int n7 = this.a(uri, parcel.readString(), parcel.createStringArray());
                        parcel2.writeNoException();
                        parcel2.writeInt(n7);
                        return true;
                    }
                    parcel.enforceInterface("com.bytedance.sdk.component.log.impl.IListenerEventManager");
                    Uri uri = parcel.readInt() != 0 ? (Uri)Uri.CREATOR.createFromParcel(parcel) : null;
                    int n8 = parcel.readInt();
                    ContentValues contentValues = null;
                    if (n8 != 0) {
                        contentValues = (ContentValues)ContentValues.CREATOR.createFromParcel(parcel);
                    }
                    String string = this.a(uri, contentValues);
                    parcel2.writeNoException();
                    parcel2.writeString(string);
                    return true;
                }
                parcel.enforceInterface("com.bytedance.sdk.component.log.impl.IListenerEventManager");
                int n9 = parcel.readInt();
                Uri uri = null;
                if (n9 != 0) {
                    uri = (Uri)Uri.CREATOR.createFromParcel(parcel);
                }
                String string = this.a(uri);
                parcel2.writeNoException();
                parcel2.writeString(string);
                return true;
            }
            parcel.enforceInterface("com.bytedance.sdk.component.log.impl.IListenerEventManager");
            int n10 = parcel.readInt();
            Uri uri = null;
            if (n10 != 0) {
                uri = (Uri)Uri.CREATOR.createFromParcel(parcel);
            }
            Map map = this.a(uri, parcel.createStringArray(), parcel.readString(), parcel.createStringArray(), parcel.readString());
            parcel2.writeNoException();
            parcel2.writeMap(map);
            return true;
        }

        private static class a
        implements g {
            public static g a;
            private IBinder b;

            a(IBinder iBinder) {
                this.b = iBinder;
            }

            @Override
            public int a(Uri uri, ContentValues contentValues, String string, String[] arrstring) throws RemoteException {
                Parcel parcel = Parcel.obtain();
                Parcel parcel2 = Parcel.obtain();
                try {
                    parcel.writeInterfaceToken("com.bytedance.sdk.component.log.impl.IListenerEventManager");
                    if (uri != null) {
                        parcel.writeInt(1);
                        uri.writeToParcel(parcel, 0);
                    } else {
                        parcel.writeInt(0);
                    }
                    if (contentValues != null) {
                        parcel.writeInt(1);
                        contentValues.writeToParcel(parcel, 0);
                    } else {
                        parcel.writeInt(0);
                    }
                    parcel.writeString(string);
                    parcel.writeStringArray(arrstring);
                    if (!this.b.transact(5, parcel, parcel2, 0) && com.bytedance.sdk.component.e.a.g$a.a() != null) {
                        int n2 = com.bytedance.sdk.component.e.a.g$a.a().a(uri, contentValues, string, arrstring);
                        return n2;
                    }
                    parcel2.readException();
                    int n3 = parcel2.readInt();
                    return n3;
                }
                finally {
                    parcel2.recycle();
                    parcel.recycle();
                }
            }

            @Override
            public int a(Uri uri, String string, String[] arrstring) throws RemoteException {
                Parcel parcel = Parcel.obtain();
                Parcel parcel2 = Parcel.obtain();
                try {
                    parcel.writeInterfaceToken("com.bytedance.sdk.component.log.impl.IListenerEventManager");
                    if (uri != null) {
                        parcel.writeInt(1);
                        uri.writeToParcel(parcel, 0);
                    } else {
                        parcel.writeInt(0);
                    }
                    parcel.writeString(string);
                    parcel.writeStringArray(arrstring);
                    if (!this.b.transact(4, parcel, parcel2, 0) && com.bytedance.sdk.component.e.a.g$a.a() != null) {
                        int n2 = com.bytedance.sdk.component.e.a.g$a.a().a(uri, string, arrstring);
                        return n2;
                    }
                    parcel2.readException();
                    int n3 = parcel2.readInt();
                    return n3;
                }
                finally {
                    parcel2.recycle();
                    parcel.recycle();
                }
            }

            @Override
            public String a(Uri uri) throws RemoteException {
                Parcel parcel = Parcel.obtain();
                Parcel parcel2 = Parcel.obtain();
                try {
                    parcel.writeInterfaceToken("com.bytedance.sdk.component.log.impl.IListenerEventManager");
                    if (uri != null) {
                        parcel.writeInt(1);
                        uri.writeToParcel(parcel, 0);
                    } else {
                        parcel.writeInt(0);
                    }
                    if (!this.b.transact(2, parcel, parcel2, 0) && com.bytedance.sdk.component.e.a.g$a.a() != null) {
                        String string = com.bytedance.sdk.component.e.a.g$a.a().a(uri);
                        return string;
                    }
                    parcel2.readException();
                    String string = parcel2.readString();
                    return string;
                }
                finally {
                    parcel2.recycle();
                    parcel.recycle();
                }
            }

            @Override
            public String a(Uri uri, ContentValues contentValues) throws RemoteException {
                Parcel parcel = Parcel.obtain();
                Parcel parcel2 = Parcel.obtain();
                try {
                    parcel.writeInterfaceToken("com.bytedance.sdk.component.log.impl.IListenerEventManager");
                    if (uri != null) {
                        parcel.writeInt(1);
                        uri.writeToParcel(parcel, 0);
                    } else {
                        parcel.writeInt(0);
                    }
                    if (contentValues != null) {
                        parcel.writeInt(1);
                        contentValues.writeToParcel(parcel, 0);
                    } else {
                        parcel.writeInt(0);
                    }
                    if (!this.b.transact(3, parcel, parcel2, 0) && com.bytedance.sdk.component.e.a.g$a.a() != null) {
                        String string = com.bytedance.sdk.component.e.a.g$a.a().a(uri, contentValues);
                        return string;
                    }
                    parcel2.readException();
                    String string = parcel2.readString();
                    return string;
                }
                finally {
                    parcel2.recycle();
                    parcel.recycle();
                }
            }

            @Override
            public Map a(Uri uri, String[] arrstring, String string, String[] arrstring2, String string2) throws RemoteException {
                Parcel parcel = Parcel.obtain();
                Parcel parcel2 = Parcel.obtain();
                try {
                    parcel.writeInterfaceToken("com.bytedance.sdk.component.log.impl.IListenerEventManager");
                    if (uri != null) {
                        parcel.writeInt(1);
                        uri.writeToParcel(parcel, 0);
                    } else {
                        parcel.writeInt(0);
                    }
                    parcel.writeStringArray(arrstring);
                    parcel.writeString(string);
                    parcel.writeStringArray(arrstring2);
                    parcel.writeString(string2);
                    if (!this.b.transact(1, parcel, parcel2, 0) && com.bytedance.sdk.component.e.a.g$a.a() != null) {
                        Map map = com.bytedance.sdk.component.e.a.g$a.a().a(uri, arrstring, string, arrstring2, string2);
                        return map;
                    }
                    parcel2.readException();
                    HashMap hashMap = parcel2.readHashMap(this.getClass().getClassLoader());
                    return hashMap;
                }
                finally {
                    parcel2.recycle();
                    parcel.recycle();
                }
            }

            public IBinder asBinder() {
                return this.b;
            }
        }

    }

}

