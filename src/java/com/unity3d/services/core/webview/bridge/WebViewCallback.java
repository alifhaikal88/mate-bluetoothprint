/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Parcel
 *  android.os.Parcelable
 *  android.os.Parcelable$Creator
 *  java.lang.Enum
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.ArrayList
 *  java.util.Arrays
 *  java.util.Collection
 */
package com.unity3d.services.core.webview.bridge;

import android.os.Parcel;
import android.os.Parcelable;
import com.unity3d.services.core.log.DeviceLog;
import com.unity3d.services.core.webview.bridge.CallbackStatus;
import com.unity3d.services.core.webview.bridge.Invocation;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;

public class WebViewCallback
implements Parcelable {
    public static final Parcelable.Creator<WebViewCallback> CREATOR = new Parcelable.Creator<WebViewCallback>(){

        public WebViewCallback createFromParcel(Parcel parcel) {
            return new WebViewCallback(parcel);
        }

        public WebViewCallback[] newArray(int n2) {
            return new WebViewCallback[n2];
        }
    };
    private String _callbackId;
    private int _invocationId;
    private boolean _invoked;

    public WebViewCallback(Parcel parcel) {
        this._callbackId = parcel.readString();
        boolean bl = parcel.readByte() != 0;
        this._invoked = bl;
        this._invocationId = parcel.readInt();
    }

    public WebViewCallback(String string2, int n2) {
        this._callbackId = string2;
        this._invocationId = n2;
    }

    private /* varargs */ void invoke(CallbackStatus callbackStatus, Enum enum_, Object ... arrobject) {
        String string2;
        if (!this._invoked && (string2 = this._callbackId) != null) {
            if (string2.length() == 0) {
                return;
            }
            this._invoked = true;
            ArrayList arrayList = new ArrayList();
            arrayList.addAll((Collection)Arrays.asList((Object[])arrobject));
            arrayList.add(0, (Object)this._callbackId);
            Invocation invocation = Invocation.getInvocationById(this._invocationId);
            if (invocation == null) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Couldn't get batch with id: ");
                stringBuilder.append(this.getInvocationId());
                DeviceLog.error(stringBuilder.toString());
                return;
            }
            invocation.setInvocationResponse(callbackStatus, enum_, arrayList.toArray());
        }
    }

    public int describeContents() {
        return 45678;
    }

    public /* varargs */ void error(Enum enum_, Object ... arrobject) {
        this.invoke(CallbackStatus.ERROR, enum_, arrobject);
    }

    public String getCallbackId() {
        return this._callbackId;
    }

    public int getInvocationId() {
        return this._invocationId;
    }

    public /* varargs */ void invoke(Object ... arrobject) {
        this.invoke(CallbackStatus.OK, null, arrobject);
    }

    public void writeToParcel(Parcel parcel, int n2) {
        parcel.writeString(this._callbackId);
        parcel.writeByte((byte)(this._invoked ? 1 : 0));
        parcel.writeInt(this._invocationId);
    }

}

