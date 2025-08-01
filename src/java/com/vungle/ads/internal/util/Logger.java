/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.util.Log
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 *  kotlin.Metadata
 *  kotlin.jvm.JvmStatic
 *  kotlin.jvm.internal.DefaultConstructorMarker
 */
package com.vungle.ads.internal.util;

import android.util.Log;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;

@Metadata(d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u0000 \u00032\u00020\u0001:\u0001\u0003B\u0005\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0004"}, d2={"Lcom/vungle/ads/internal/util/Logger;", "", "()V", "Companion", "vungle-ads_release"}, k=1, mv={1, 7, 1}, xi=48)
public final class Logger {
    public static final Companion Companion = new Companion(null);
    private static boolean enabled;

    public static final /* synthetic */ void access$setEnabled$cp(boolean bl) {
        enabled = bl;
    }

    @JvmStatic
    public static final int d(String string, String string2) {
        return Companion.d(string, string2);
    }

    @JvmStatic
    public static final int e(String string, String string2) {
        return Companion.e(string, string2);
    }

    @JvmStatic
    public static final int e(String string, String string2, Throwable throwable) {
        return Companion.e(string, string2, throwable);
    }

    @JvmStatic
    public static final int w(String string, String string2) {
        return Companion.w(string, string2);
    }

    @JvmStatic
    public static final int w(String string, String string2, Throwable throwable) {
        return Companion.w(string, string2, throwable);
    }

    @Metadata(d1={"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u001c\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0007J\u001c\u0010\n\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0007J&\u0010\n\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0007J\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u0004J\u001c\u0010\u000f\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0007J&\u0010\u000f\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0010"}, d2={"Lcom/vungle/ads/internal/util/Logger$Companion;", "", "()V", "enabled", "", "d", "", "tag", "", "message", "e", "throwable", "", "enable", "", "w", "vungle-ads_release"}, k=1, mv={1, 7, 1}, xi=48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final int d(String string, String string2) {
            if (enabled && string != null && string2 != null) {
                return Log.d((String)string, (String)string2);
            }
            return -1;
        }

        @JvmStatic
        public final int e(String string, String string2) {
            if (enabled && string != null && string2 != null) {
                return Log.e((String)string, (String)string2);
            }
            return -1;
        }

        @JvmStatic
        public final int e(String string, String string2, Throwable throwable) {
            if (enabled && string != null && string2 != null) {
                return Log.e((String)string, (String)string2, (Throwable)throwable);
            }
            return -1;
        }

        public final void enable(boolean bl) {
            Logger.access$setEnabled$cp(bl);
        }

        @JvmStatic
        public final int w(String string, String string2) {
            if (enabled && string != null && string2 != null) {
                return Log.w((String)string, (String)string2);
            }
            return -1;
        }

        @JvmStatic
        public final int w(String string, String string2, Throwable throwable) {
            if (enabled && string2 != null && throwable != null) {
                Log.w((String)string, (String)string2, (Throwable)throwable);
            }
            return -1;
        }
    }

}

