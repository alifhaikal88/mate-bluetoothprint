/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.RemoteException
 *  com.bytedance.sdk.openadsdk.ICommonDialogListener
 *  com.bytedance.sdk.openadsdk.IRewardAdInteractionListener
 *  java.lang.String
 */
package com.bytedance.sdk.openadsdk.multipro.aidl.a;

import android.os.RemoteException;
import com.bytedance.sdk.openadsdk.IAppOpenAdInteractionListener;
import com.bytedance.sdk.openadsdk.ICommonDialogListener;
import com.bytedance.sdk.openadsdk.ICommonPermissionListener;
import com.bytedance.sdk.openadsdk.IDislikeClosedListener;
import com.bytedance.sdk.openadsdk.IFullScreenVideoAdInteractionListener;
import com.bytedance.sdk.openadsdk.IListenerManager;
import com.bytedance.sdk.openadsdk.IRewardAdInteractionListener;

public abstract class a
extends IListenerManager.Stub {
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

