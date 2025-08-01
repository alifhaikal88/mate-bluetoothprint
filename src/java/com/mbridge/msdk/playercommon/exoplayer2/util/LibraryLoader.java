/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.playercommon.exoplayer2.util.Assertions
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.System
 *  java.lang.UnsatisfiedLinkError
 */
package com.mbridge.msdk.playercommon.exoplayer2.util;

import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;

public final class LibraryLoader {
    private boolean isAvailable;
    private boolean loadAttempted;
    private String[] nativeLibraries;

    public /* varargs */ LibraryLoader(String ... arrstring) {
        this.nativeLibraries = arrstring;
    }

    /*
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    public final boolean isAvailable() {
        LibraryLoader libraryLoader = this;
        // MONITORENTER : libraryLoader
        if (this.loadAttempted) {
            boolean bl = this.isAvailable;
            // MONITOREXIT : libraryLoader
            return bl;
        }
        this.loadAttempted = true;
        String[] arrstring = this.nativeLibraries;
        int n2 = arrstring.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            System.loadLibrary((String)arrstring[i2]);
        }
        {
            catch (UnsatisfiedLinkError unsatisfiedLinkError) {}
        }
        this.isAvailable = true;
        boolean bl = this.isAvailable;
        {
            // MONITOREXIT : libraryLoader
            return bl;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final /* varargs */ void setLibraries(String ... arrstring) {
        LibraryLoader libraryLoader = this;
        synchronized (libraryLoader) {
            boolean bl = !this.loadAttempted;
            Assertions.checkState((boolean)bl, (Object)"Cannot set libraries after loading");
            this.nativeLibraries = arrstring;
            return;
        }
    }
}

