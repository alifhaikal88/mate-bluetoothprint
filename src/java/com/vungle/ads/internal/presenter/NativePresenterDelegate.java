/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.UnsupportedOperationException
 *  java.util.List
 *  kotlin.Metadata
 */
package com.vungle.ads.internal.presenter;

import java.util.List;
import kotlin.Metadata;

@Metadata(d1={"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\n\u0010\u0002\u001a\u0004\u0018\u00010\u0003H&J\n\u0010\u0004\u001a\u0004\u0018\u00010\u0003H&J\n\u0010\u0005\u001a\u0004\u0018\u00010\u0003H&J\u0010\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007H&J\n\u0010\b\u001a\u0004\u0018\u00010\u0003H&J$\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003H&\u00a8\u0006\f"}, d2={"Lcom/vungle/ads/internal/presenter/NativePresenterDelegate;", "", "getCreativeId", "", "getDeepLinkUrl", "getEventId", "getImpressionUrls", "", "getPlacementRefId", "getTpatUrls", "tpatEvent", "value", "vungle-ads_release"}, k=1, mv={1, 7, 1}, xi=48)
public interface NativePresenterDelegate {
    public String getCreativeId();

    public String getDeepLinkUrl();

    public String getEventId();

    public List<String> getImpressionUrls();

    public String getPlacementRefId();

    public List<String> getTpatUrls(String var1, String var2);

    @Metadata(k=3, mv={1, 7, 1}, xi=48)
    public static final class DefaultImpls {
        public static /* synthetic */ List getTpatUrls$default(NativePresenterDelegate nativePresenterDelegate, String string2, String string3, int n, Object object) {
            if (object == null) {
                if ((n & 2) != 0) {
                    string3 = null;
                }
                return nativePresenterDelegate.getTpatUrls(string2, string3);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getTpatUrls");
        }
    }

}

