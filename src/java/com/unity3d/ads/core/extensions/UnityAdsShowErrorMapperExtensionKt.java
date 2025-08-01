/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.unity3d.ads.UnityAds
 *  com.unity3d.ads.UnityAds$UnityAdsShowError
 *  java.lang.NoSuchFieldError
 *  java.lang.Object
 *  java.lang.String
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 */
package com.unity3d.ads.core.extensions;

import com.unity3d.ads.UnityAds;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1={"\u0000\f\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u00a8\u0006\u0003"}, d2={"toDiagnosticReason", "", "Lcom/unity3d/ads/UnityAds$UnityAdsShowError;", "unity-ads_release"}, k=2, mv={1, 8, 0}, xi=48)
public final class UnityAdsShowErrorMapperExtensionKt {
    public static final String toDiagnosticReason(UnityAds.UnityAdsShowError unityAdsShowError) {
        Intrinsics.checkNotNullParameter((Object)unityAdsShowError, (String)"<this>");
        switch (WhenMappings.$EnumSwitchMapping$0[unityAdsShowError.ordinal()]) {
            default: {
                return "unknown";
            }
            case 8: {
                return "timeout";
            }
            case 7: {
                return "internal";
            }
            case 6: {
                return "already_showing";
            }
            case 5: {
                return "no_connection";
            }
            case 4: {
                return "invalid";
            }
            case 3: {
                return "player";
            }
            case 2: {
                return "not_ready";
            }
            case 1: 
        }
        return "init_failed";
    }

    @Metadata(k=3, mv={1, 8, 0}, xi=48)
    public final class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        /*
         * Unable to fully structure code
         * Enabled aggressive block sorting
         * Enabled unnecessary exception pruning
         * Enabled aggressive exception aggregation
         * Lifted jumps to return sites
         */
        static {
            var0 = new int[UnityAds.UnityAdsShowError.values().length];
            try {
                var0[UnityAds.UnityAdsShowError.NOT_INITIALIZED.ordinal()] = 1;
                ** GOTO lbl-1000
            }
            catch (NoSuchFieldError v0) {
                try lbl-1000: // 2 sources:
                {
                    var0[UnityAds.UnityAdsShowError.NOT_READY.ordinal()] = 2;
                    ** GOTO lbl-1000
                }
                catch (NoSuchFieldError v1) {
                    try lbl-1000: // 2 sources:
                    {
                        var0[UnityAds.UnityAdsShowError.VIDEO_PLAYER_ERROR.ordinal()] = 3;
                        ** GOTO lbl-1000
                    }
                    catch (NoSuchFieldError v2) {
                        try lbl-1000: // 2 sources:
                        {
                            var0[UnityAds.UnityAdsShowError.INVALID_ARGUMENT.ordinal()] = 4;
                            ** GOTO lbl-1000
                        }
                        catch (NoSuchFieldError v3) {
                            try lbl-1000: // 2 sources:
                            {
                                var0[UnityAds.UnityAdsShowError.NO_CONNECTION.ordinal()] = 5;
                                ** GOTO lbl-1000
                            }
                            catch (NoSuchFieldError v4) {
                                try lbl-1000: // 2 sources:
                                {
                                    var0[UnityAds.UnityAdsShowError.ALREADY_SHOWING.ordinal()] = 6;
                                    ** GOTO lbl-1000
                                }
                                catch (NoSuchFieldError v5) {
                                    try lbl-1000: // 2 sources:
                                    {
                                        var0[UnityAds.UnityAdsShowError.INTERNAL_ERROR.ordinal()] = 7;
                                        ** GOTO lbl-1000
                                    }
                                    catch (NoSuchFieldError v6) {
                                        try lbl-1000: // 2 sources:
                                        {
                                            var0[UnityAds.UnityAdsShowError.TIMEOUT.ordinal()] = 8;
                                        }
                                        catch (NoSuchFieldError v7) {}
                                    }
                                }
                            }
                        }
                    }
                }
            }
            WhenMappings.$EnumSwitchMapping$0 = var0;
        }
    }

}

