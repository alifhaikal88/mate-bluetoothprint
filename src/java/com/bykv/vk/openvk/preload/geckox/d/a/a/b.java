/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.net.Uri
 *  android.text.TextUtils
 *  android.util.Pair
 *  com.bykv.vk.openvk.preload.geckox.buffer.a
 *  com.bykv.vk.openvk.preload.geckox.h.b
 *  com.bykv.vk.openvk.preload.geckox.net.INetWork
 *  java.io.File
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.RuntimeException
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 */
package com.bykv.vk.openvk.preload.geckox.d.a.a;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Pair;
import com.bykv.vk.openvk.preload.b.d;
import com.bykv.vk.openvk.preload.geckox.buffer.a.a;
import com.bykv.vk.openvk.preload.geckox.buffer.stream.BufferOutputStream;
import com.bykv.vk.openvk.preload.geckox.model.UpdatePackage;
import com.bykv.vk.openvk.preload.geckox.net.INetWork;
import java.io.File;

public class b
extends d<Pair<Uri, UpdatePackage>, Pair<com.bykv.vk.openvk.preload.geckox.buffer.a, UpdatePackage>> {
    private com.bykv.vk.openvk.preload.geckox.b g;
    private File h;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    @Override
    private Object a(com.bykv.vk.openvk.preload.b.b<Pair<com.bykv.vk.openvk.preload.geckox.buffer.a, UpdatePackage>> b2, Pair<Uri, UpdatePackage> pair) throws Throwable {
        Throwable throwable3222;
        Object[] arrobject = new Object[]{"start download full single file channel:", ((UpdatePackage)pair.second).getChannel()};
        com.bykv.vk.openvk.preload.geckox.h.b.a((String)"gecko-debug-tag", (Object[])arrobject);
        UpdatePackage updatePackage = (UpdatePackage)pair.second;
        String string2 = ((Uri)pair.first).toString();
        long l2 = updatePackage.getFullPackage().getLength();
        File file = this.h;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(updatePackage.getAccessKey());
        stringBuilder.append(File.separator);
        stringBuilder.append(updatePackage.getChannel());
        stringBuilder.append(File.separator);
        stringBuilder.append(updatePackage.getVersion());
        stringBuilder.append("--updating");
        File file2 = new File(file, stringBuilder.toString());
        file2.mkdirs();
        StringBuilder stringBuilder2 = new StringBuilder("res");
        stringBuilder2.append(File.separator);
        stringBuilder2.append(b.a(updatePackage, string2));
        com.bykv.vk.openvk.preload.geckox.buffer.a a2 = a.a(new File(file2, stringBuilder2.toString()), l2);
        try {
            this.g.f.downloadFile(string2, l2, new BufferOutputStream(a2));
        }
        catch (Throwable throwable2) {
            a2.e();
            StringBuilder stringBuilder3 = new StringBuilder("download full single file failed! url:");
            stringBuilder3.append(string2);
            stringBuilder3.append(", channel:");
            stringBuilder3.append(updatePackage.getChannel());
            stringBuilder3.append(", pkg id:");
            stringBuilder3.append(updatePackage.getFullPackage().getId());
            stringBuilder3.append(", caused by:");
            stringBuilder3.append(throwable2.getMessage());
            throw new com.bykv.vk.openvk.preload.geckox.b.a(stringBuilder3.toString(), throwable2);
        }
        Object object = b2.a((Pair<com.bykv.vk.openvk.preload.geckox.buffer.a, UpdatePackage>)new Pair((Object)a2, (Object)updatePackage));
        try {
            a2.e();
            return object;
        }
        catch (Exception exception) {
            com.bykv.vk.openvk.preload.geckox.h.b.a((String)"gecko-debug-tag", (String)"DownloadFullSingleFile-release:", (Throwable)exception);
            return object;
        }
        {
            catch (Throwable throwable3222) {
            }
            catch (Exception exception) {}
            {
                throw exception;
            }
        }
        try {
            a2.e();
            throw throwable3222;
        }
        catch (Exception exception) {
            com.bykv.vk.openvk.preload.geckox.h.b.a((String)"gecko-debug-tag", (String)"DownloadFullSingleFile-release:", (Throwable)exception);
        }
        throw throwable3222;
    }

    public static String a(UpdatePackage updatePackage, String string2) {
        if (!TextUtils.isEmpty((CharSequence)string2)) {
            int n2 = string2.lastIndexOf("/");
            if (n2 != -1) {
                String string3 = string2.substring(n2 + 1);
                if (!TextUtils.isEmpty((CharSequence)string3)) {
                    return string3;
                }
                throw new RuntimeException("url path illegal, url:".concat(String.valueOf((Object)string2)));
            }
            throw new RuntimeException("url path illegal, url:".concat(String.valueOf((Object)string2)));
        }
        StringBuilder stringBuilder = new StringBuilder("url empty, channel:");
        stringBuilder.append(updatePackage.getChannel());
        throw new RuntimeException(stringBuilder.toString());
    }

    @Override
    public final /* varargs */ void a(Object ... arrobject) {
        super.a(arrobject);
        this.g = (com.bykv.vk.openvk.preload.geckox.b)arrobject[0];
        this.h = (File)arrobject[1];
    }
}

