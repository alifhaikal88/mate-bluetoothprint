/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Handler
 *  android.os.Looper
 *  com.mbridge.msdk.playercommon.exoplayer2.offline.DownloadAction
 *  com.mbridge.msdk.playercommon.exoplayer2.offline.TrackKey
 *  com.mbridge.msdk.playercommon.exoplayer2.source.TrackGroupArray
 *  java.io.IOException
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.Thread
 *  java.util.List
 */
package com.mbridge.msdk.playercommon.exoplayer2.offline;

import android.os.Handler;
import android.os.Looper;
import com.mbridge.msdk.playercommon.exoplayer2.offline.DownloadAction;
import com.mbridge.msdk.playercommon.exoplayer2.offline.TrackKey;
import com.mbridge.msdk.playercommon.exoplayer2.source.TrackGroupArray;
import java.io.IOException;
import java.util.List;

public abstract class DownloadHelper {
    public abstract DownloadAction getDownloadAction(byte[] var1, List<TrackKey> var2);

    public abstract int getPeriodCount();

    public abstract DownloadAction getRemoveAction(byte[] var1);

    public abstract TrackGroupArray getTrackGroups(int var1);

    public void prepare(Callback callback) {
        Looper looper = Looper.myLooper() != null ? Looper.myLooper() : Looper.getMainLooper();
        new Thread(new Handler(looper), callback){
            final /* synthetic */ Callback val$callback;
            final /* synthetic */ Handler val$handler;
            {
                this.val$handler = handler;
                this.val$callback = callback;
            }

            public void run() {
                try {
                    DownloadHelper.this.prepareInternal();
                    this.val$handler.post(new Runnable(){

                        public void run() {
                            1.this.val$callback.onPrepared(DownloadHelper.this);
                        }
                    });
                    return;
                }
                catch (IOException iOException) {
                    this.val$handler.post(new Runnable(){

                        public void run() {
                            1.this.val$callback.onPrepareError(DownloadHelper.this, iOException);
                        }
                    });
                    return;
                }
            }

        }.start();
    }

    protected abstract void prepareInternal() throws IOException;

    public static interface Callback {
        public void onPrepareError(DownloadHelper var1, IOException var2);

        public void onPrepared(DownloadHelper var1);
    }

}

