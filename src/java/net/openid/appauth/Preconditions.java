/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  dalvik.annotation.MethodParameters
 *  java.lang.CharSequence
 *  java.lang.IllegalArgumentException
 *  java.lang.IllegalStateException
 *  java.lang.NullPointerException
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Collection
 *  java.util.Objects
 */
package net.openid.appauth;

import android.text.TextUtils;
import dalvik.annotation.MethodParameters;
import java.util.Collection;
import java.util.Objects;

public final class Preconditions {
    private Preconditions() {
        throw new IllegalStateException("This type is not intended to be instantiated");
    }

    @MethodParameters(accessFlags={0}, names={"expression"})
    public static void checkArgument(boolean bl) {
        if (bl) {
            return;
        }
        throw new IllegalArgumentException();
    }

    @MethodParameters(accessFlags={0, 0}, names={"expression", "errorMessage"})
    public static void checkArgument(boolean bl, Object object) {
        if (bl) {
            return;
        }
        throw new IllegalArgumentException(String.valueOf((Object)object));
    }

    @MethodParameters(accessFlags={0, 0, 0}, names={"expression", "errorTemplate", "params"})
    public static /* varargs */ void checkArgument(boolean bl, String string2, Object ... arrobject) {
        if (bl) {
            return;
        }
        throw new IllegalArgumentException(String.format((String)string2, (Object[])arrobject));
    }

    @MethodParameters(accessFlags={0, 0}, names={"collection", "errorMessage"})
    public static <T extends Collection<?>> T checkCollectionNotEmpty(T t2, Object object) {
        Preconditions.checkNotNull(t2, object);
        Preconditions.checkArgument(true ^ t2.isEmpty(), object);
        return t2;
    }

    @MethodParameters(accessFlags={0, 0}, names={"str", "errorMessage"})
    public static String checkNotEmpty(String string2, Object object) {
        Preconditions.checkNotNull(string2, object);
        Preconditions.checkArgument(true ^ TextUtils.isEmpty((CharSequence)string2), object);
        return string2;
    }

    @MethodParameters(accessFlags={0}, names={"reference"})
    public static <T> T checkNotNull(T t2) {
        Objects.requireNonNull(t2);
        return t2;
    }

    @MethodParameters(accessFlags={0, 0}, names={"reference", "errorMessage"})
    public static <T> T checkNotNull(T t2, Object object) {
        if (t2 != null) {
            return t2;
        }
        throw new NullPointerException(String.valueOf((Object)object));
    }

    @MethodParameters(accessFlags={0, 0}, names={"str", "errorMessage"})
    public static String checkNullOrNotEmpty(String string2, Object object) {
        if (string2 != null) {
            Preconditions.checkNotEmpty(string2, object);
        }
        return string2;
    }
}

