/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Date
 *  java.util.Set
 *  org.chromium.net.CronetEngine
 *  org.chromium.net.CronetEngine$Builder
 *  org.chromium.net.CronetEngine$Builder$LibraryLoader
 *  org.chromium.net.ExperimentalCronetEngine
 */
package org.chromium.net;

import java.util.Date;
import java.util.Set;
import org.chromium.net.CronetEngine;
import org.chromium.net.ExperimentalCronetEngine;

public abstract class ICronetEngineBuilder {
    public abstract ICronetEngineBuilder addPublicKeyPins(String var1, Set<byte[]> var2, boolean var3, Date var4);

    public abstract ICronetEngineBuilder addQuicHint(String var1, int var2, int var3);

    public abstract ExperimentalCronetEngine build();

    public ICronetEngineBuilder enableBrotli(boolean bl) {
        return this;
    }

    public abstract ICronetEngineBuilder enableHttp2(boolean var1);

    public abstract ICronetEngineBuilder enableHttpCache(int var1, long var2);

    public ICronetEngineBuilder enableNetworkQualityEstimator(boolean bl) {
        return this;
    }

    public abstract ICronetEngineBuilder enablePublicKeyPinningBypassForLocalTrustAnchors(boolean var1);

    public abstract ICronetEngineBuilder enableQuic(boolean var1);

    public abstract ICronetEngineBuilder enableSdch(boolean var1);

    public abstract String getDefaultUserAgent();

    public abstract ICronetEngineBuilder setExperimentalOptions(String var1);

    public abstract ICronetEngineBuilder setLibraryLoader(CronetEngine.Builder.LibraryLoader var1);

    public abstract ICronetEngineBuilder setStoragePath(String var1);

    public ICronetEngineBuilder setThreadPriority(int n2) {
        return this;
    }

    public abstract ICronetEngineBuilder setUserAgent(String var1);
}

