/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  dalvik.annotation.MethodParameters
 *  java.lang.CharSequence
 *  java.lang.IllegalStateException
 *  java.lang.Iterable
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Arrays
 *  java.util.Collection
 *  java.util.LinkedHashSet
 *  java.util.List
 *  java.util.Set
 */
package net.openid.appauth;

import android.text.TextUtils;
import dalvik.annotation.MethodParameters;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import net.openid.appauth.Preconditions;

final class AsciiStringListUtil {
    private AsciiStringListUtil() {
        throw new IllegalStateException("This type is not intended to be instantiated");
    }

    @MethodParameters(accessFlags={0}, names={"strings"})
    public static String iterableToString(Iterable<String> iterable) {
        if (iterable == null) {
            return null;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (String string2 : iterable) {
            Preconditions.checkArgument(true ^ TextUtils.isEmpty((CharSequence)string2), "individual scopes cannot be null or empty");
            linkedHashSet.add((Object)string2);
        }
        if (linkedHashSet.isEmpty()) {
            return null;
        }
        return TextUtils.join((CharSequence)" ", (Iterable)linkedHashSet);
    }

    @MethodParameters(accessFlags={0}, names={"spaceDelimitedStr"})
    public static Set<String> stringToSet(String string2) {
        if (string2 == null) {
            return null;
        }
        List list = Arrays.asList((Object[])TextUtils.split((String)string2, (String)" "));
        LinkedHashSet linkedHashSet = new LinkedHashSet(list.size());
        linkedHashSet.addAll((Collection)list);
        return linkedHashSet;
    }
}

