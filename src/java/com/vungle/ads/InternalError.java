/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Class
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.String
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 */
package com.vungle.ads;

import com.vungle.ads.VungleError;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0002\u0010\u0006J\u0013\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0096\u0002J\b\u0010\u000b\u001a\u00020\u0003H\u0016\u00a8\u0006\f"}, d2={"Lcom/vungle/ads/InternalError;", "Lcom/vungle/ads/VungleError;", "errorCode", "", "errorMessage", "", "(ILjava/lang/String;)V", "equals", "", "other", "", "hashCode", "vungle-ads_release"}, k=1, mv={1, 7, 1}, xi=48)
public final class InternalError
extends VungleError {
    public InternalError(int n2, String string) {
        super(n2, null, string, null, null, null, 58, null);
    }

    public /* synthetic */ InternalError(int n2, String string, int n3, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n3 & 2) != 0) {
            string = null;
        }
        this(n2, string);
    }

    public boolean equals(Object object) {
        Class class_;
        if (this == object) {
            return true;
        }
        Class class_2 = this.getClass();
        if (!Intrinsics.areEqual((Object)class_2, (Object)(class_ = object != null ? object.getClass() : null))) {
            return false;
        }
        int n2 = this.getCode();
        Intrinsics.checkNotNull((Object)object, (String)"null cannot be cast to non-null type com.vungle.ads.InternalError");
        return n2 == ((InternalError)((Object)object)).getCode();
    }

    public int hashCode() {
        return this.getClass().hashCode();
    }
}

