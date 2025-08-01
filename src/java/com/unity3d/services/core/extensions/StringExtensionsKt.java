/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  kotlin.Metadata
 */
package com.unity3d.services.core.extensions;

import kotlin.Metadata;

@Metadata(d1={"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u0004\u0018\u00010\u0001\u00a8\u0006\u0002"}, d2={"toUnityMessage", "", "unity-ads_release"}, k=2, mv={1, 8, 0}, xi=48)
public final class StringExtensionsKt {
    public static final String toUnityMessage(String string) {
        CharSequence charSequence = string;
        boolean bl = charSequence == null || charSequence.length() == 0;
        if (bl) {
            return "[Unity Ads] Internal error";
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("[Unity Ads] ");
        stringBuilder.append(string);
        return stringBuilder.toString();
    }
}

