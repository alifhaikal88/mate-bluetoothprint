/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.database.Cursor
 *  com.mbridge.msdk.foundation.download.database.DownloadModel
 *  java.lang.Object
 *  java.lang.String
 *  java.util.List
 */
package com.mbridge.msdk.foundation.download.database;

import android.database.Cursor;
import com.mbridge.msdk.foundation.download.database.DownloadModel;
import java.util.List;

public interface IDatabaseHelper {
    public static final String TAG = "DatabaseHelper";

    public void clear();

    public void find(String var1, String var2, IDatabaseListener var3);

    public List<DownloadModel> findAll();

    public void findByDownloadUrl(String var1, IDatabaseListener var2);

    public List<DownloadModel> getUnwantedModels(long var1);

    public void insert(DownloadModel var1);

    public Cursor rawQuery(String var1, String[] var2);

    public void remove(String var1);

    public void remove(String var1, String var2);

    public void update(DownloadModel var1, String var2);

    public void updateProgress(String var1, String var2, DownloadModel var3);

    public void updateUnzipResource(String var1, String var2, long var3);

    public static interface IDatabaseListener {
        public void onDatabase(DownloadModel var1);
    }

}

