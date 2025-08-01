/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.out.Campaign
 *  com.mbridge.msdk.out.Frame
 *  java.lang.Object
 *  java.lang.String
 *  java.util.List
 */
package com.mbridge.msdk.out;

import com.mbridge.msdk.out.BaseTrackingListener;
import com.mbridge.msdk.out.Campaign;
import com.mbridge.msdk.out.Frame;
import java.util.List;

public class NativeListener {

    public static interface FilpListener {
        public void filpEvent(int var1);
    }

    public static interface NativeTrackingListener
    extends BaseTrackingListener {
        public void onDismissLoading(Campaign var1);

        public void onDownloadFinish(Campaign var1);

        public void onDownloadProgress(int var1);

        public void onDownloadStart(Campaign var1);

        public boolean onInterceptDefaultLoadingDialog();

        public void onShowLoading(Campaign var1);
    }

    public static class Template {
        private int adNum;
        private int id;

        public Template(int n2, int n3) {
            this.id = n2;
            this.adNum = n3;
        }

        public int getAdNum() {
            return this.adNum;
        }

        public int getId() {
            return this.id;
        }

        public void setAdNum(int n2) {
            this.adNum = n2;
        }

        public void setId(int n2) {
            this.id = n2;
        }
    }

    public static interface TrackingExListener
    extends NativeTrackingListener {
        public void onLeaveApp();
    }

}

