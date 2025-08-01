/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.graphics.Bitmap
 *  android.graphics.Bitmap$Config
 *  android.graphics.Matrix
 *  android.graphics.Rect
 *  android.media.Image
 *  android.media.Image$Plane
 *  android.os.RemoteException
 *  android.os.SystemClock
 *  android.util.Log
 *  com.google.android.gms.common.internal.Preconditions
 *  com.google.android.gms.dynamic.IObjectWrapper
 *  com.google.android.gms.dynamic.ObjectWrapper
 *  com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbabc
 *  com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbabo
 *  com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbaca
 *  com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbacc
 *  com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbbb
 *  com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbbe
 *  com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbiv
 *  com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbiy
 *  com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbkh
 *  com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbki
 *  com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbkk
 *  com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbkw
 *  com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbkz
 *  com.google.android.gms.internal.mlkit_vision_text_bundled_common.zble
 *  com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbnz
 *  com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbog
 *  com.google.android.gms.internal.mlkit_vision_text_bundled_common.zboi
 *  com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbok
 *  com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbom
 *  com.google.android.gms.internal.mlkit_vision_text_bundled_common.zboq
 *  com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbpd
 *  com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbph
 *  com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbpi
 *  com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbpk
 *  com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbpm
 *  com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuk
 *  com.google.android.libraries.vision.visionkit.pipeline.AndroidAssetUtil
 *  com.google.android.libraries.vision.visionkit.pipeline.alt.PipelineException
 *  com.google.android.libraries.vision.visionkit.pipeline.zbbe
 *  com.google.android.libraries.vision.visionkit.pipeline.zbbz
 *  com.google.android.libraries.vision.visionkit.pipeline.zbca
 *  com.google.android.libraries.vision.visionkit.pipeline.zbcx
 *  com.google.android.libraries.vision.visionkit.pipeline.zbdj
 *  com.google.android.libraries.vision.visionkit.pipeline.zbdm
 *  com.google.android.libraries.vision.visionkit.pipeline.zbez
 *  com.google.android.libraries.vision.visionkit.pipeline.zbfa
 *  com.google.mlkit.vision.common.internal.ImageUtils
 *  com.google.mlkit.vision.text.pipeline.VkpTextRecognizerOptions
 *  com.google.mlkit.vision.text.pipeline.zba
 *  com.google.mlkit.vision.text.pipeline.zbf
 *  com.google.mlkit.vision.text.pipeline.zbg
 *  com.google.mlkit.vision.text.pipeline.zbh
 *  java.lang.Integer
 *  java.lang.Iterable
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.nio.ByteBuffer
 *  java.util.Collection
 *  java.util.HashMap
 *  java.util.Iterator
 *  java.util.List
 */
package com.google.mlkit.vision.text.pipeline;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.media.Image;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbabc;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbabo;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbaca;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbacc;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbbb;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbiv;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbiy;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbkh;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbki;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbkk;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbkw;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbkz;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zble;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbnz;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbog;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zboi;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbok;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbom;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zboq;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbpd;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbph;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbpi;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbpk;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbpm;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuk;
import com.google.android.libraries.vision.visionkit.pipeline.AndroidAssetUtil;
import com.google.android.libraries.vision.visionkit.pipeline.alt.PipelineException;
import com.google.android.libraries.vision.visionkit.pipeline.zbbe;
import com.google.android.libraries.vision.visionkit.pipeline.zbbz;
import com.google.android.libraries.vision.visionkit.pipeline.zbca;
import com.google.android.libraries.vision.visionkit.pipeline.zbcx;
import com.google.android.libraries.vision.visionkit.pipeline.zbdj;
import com.google.android.libraries.vision.visionkit.pipeline.zbdm;
import com.google.android.libraries.vision.visionkit.pipeline.zbez;
import com.google.android.libraries.vision.visionkit.pipeline.zbfa;
import com.google.mlkit.common.MlKitException;
import com.google.mlkit.vision.common.internal.ImageConvertUtils;
import com.google.mlkit.vision.common.internal.ImageUtils;
import com.google.mlkit.vision.text.pipeline.VkpTextRecognizerOptions;
import com.google.mlkit.vision.text.pipeline.zba;
import com.google.mlkit.vision.text.pipeline.zbf;
import com.google.mlkit.vision.text.pipeline.zbg;
import com.google.mlkit.vision.text.pipeline.zbh;
import com.google.mlkit.vision.text.pipeline.zbj;
import com.google.mlkit.vision.text.pipeline.zbk;
import com.google.mlkit.vision.text.pipeline.zbl;
import com.google.mlkit.vision.text.pipeline.zbm;
import com.google.mlkit.vision.text.pipeline.zbn;
import com.google.mlkit.vision.text.pipeline.zbo;
import java.nio.ByteBuffer;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

public final class zbi {
    zbh zba;
    boolean zbb;
    private final Context zbc;
    private final VkpTextRecognizerOptions zbd;
    private boolean zbe = true;

    private zbi(Context context, VkpTextRecognizerOptions vkpTextRecognizerOptions) {
        this.zbc = context;
        this.zbd = vkpTextRecognizerOptions;
    }

    public static zbi zba(Context context, VkpTextRecognizerOptions vkpTextRecognizerOptions) {
        return new zbi(context, vkpTextRecognizerOptions);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final zbn zbb(IObjectWrapper iObjectWrapper, zbnz zbnz2, boolean bl) {
        Iterator iterator;
        Matrix matrix;
        HashMap hashMap;
        zbo zbo2;
        List list;
        HashMap hashMap2;
        HashMap hashMap3;
        int n2;
        int n3;
        boolean bl2;
        block27 : {
            block26 : {
                zbkk zbkk2;
                block25 : {
                    zbo zbo3 = this.zbc();
                    if (!zbo3.zbe()) {
                        return zbn.zbe(zbo3);
                    }
                    try {
                        int n4 = zbnz2.zbb();
                        n3 = 3;
                        n2 = 1;
                        if (n4 == -1) {
                            Bitmap bitmap = (Bitmap)Preconditions.checkNotNull((Object)((Bitmap)ObjectWrapper.unwrap((IObjectWrapper)iObjectWrapper)));
                            if (bitmap.getConfig() != Bitmap.Config.ARGB_8888) {
                                String string2 = String.valueOf((Object)bitmap.getConfig());
                                StringBuilder stringBuilder = new StringBuilder();
                                stringBuilder.append("Input bitmap is not ARGB_8888 config. Converting it to ARGB_8888 from ");
                                stringBuilder.append(string2);
                                Log.d((String)"PipelineManager", (String)stringBuilder.toString());
                                bitmap = bitmap.copy(Bitmap.Config.ARGB_8888, bitmap.isMutable());
                            }
                            zbkk2 = ((zbh)Preconditions.checkNotNull((Object)this.zba)).zbg(1000L * SystemClock.elapsedRealtime(), bitmap, zbj.zbb(zbnz2.zbc()));
                            break block25;
                        }
                        if (zbnz2.zbb() == 35) {
                            Image.Plane[] arrplane = ((Image)Preconditions.checkNotNull((Object)ObjectWrapper.unwrap((IObjectWrapper)iObjectWrapper))).getPlanes();
                            zbkk2 = ((zbh)Preconditions.checkNotNull((Object)this.zba)).zbh(1000L * SystemClock.elapsedRealtime(), ((Image.Plane)Preconditions.checkNotNull((Object)arrplane[0])).getBuffer(), ((Image.Plane)Preconditions.checkNotNull((Object)arrplane[n2])).getBuffer(), ((Image.Plane)Preconditions.checkNotNull((Object)arrplane[2])).getBuffer(), zbnz2.zbd(), zbnz2.zba(), ((Image.Plane)Preconditions.checkNotNull((Object)arrplane[0])).getRowStride(), ((Image.Plane)Preconditions.checkNotNull((Object)arrplane[n2])).getRowStride(), ((Image.Plane)Preconditions.checkNotNull((Object)arrplane[n2])).getPixelStride(), zbj.zbb(zbnz2.zbc()));
                            break block25;
                        }
                        if (zbnz2.zbb() == 17) {
                            ByteBuffer byteBuffer = ImageConvertUtils.bufferWithBackingArray((ByteBuffer)Preconditions.checkNotNull((Object)((ByteBuffer)ObjectWrapper.unwrap((IObjectWrapper)iObjectWrapper))));
                            zbkk2 = ((zbh)Preconditions.checkNotNull((Object)this.zba)).zbc(zbj.zba(byteBuffer, zbnz2));
                            break block25;
                        }
                        if (zbnz2.zbb() != 842094169) break block26;
                        ByteBuffer byteBuffer = ImageConvertUtils.yv12ToNv21Buffer((ByteBuffer)Preconditions.checkNotNull((Object)ObjectWrapper.unwrap((IObjectWrapper)iObjectWrapper)), (boolean)n2);
                        zbkk2 = ((zbh)Preconditions.checkNotNull((Object)this.zba)).zbc(zbj.zba(byteBuffer, zbnz2));
                    }
                    catch (MlKitException mlKitException) {
                        return zbn.zbe(zbo.zbc(2, new RemoteException("Failed to process input image.".concat(String.valueOf((Object)mlKitException.getMessage())))));
                    }
                }
                if (!zbkk2.zbc()) {
                    return zbn.zbe(zbo.zbc(n3, new RemoteException("VisionKit pipeline returns empty result.")));
                }
                Object object = zbkk2.zba();
                matrix = ImageUtils.getInstance().getUprightRotationMatrix(zbnz2.zbd(), zbnz2.zba(), zbnz2.zbc());
                bl2 = this.zbe;
                zbo2 = zbo.zbd();
                list = ((zbcx)object).zbe().zbg();
                hashMap2 = new HashMap();
                hashMap3 = new HashMap();
                hashMap = new HashMap();
                iterator = list.iterator();
                break block27;
            }
            int n5 = zbnz2.zbb();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Unsupported image format: ");
            stringBuilder.append(n5);
            throw new MlKitException(stringBuilder.toString(), 3);
        }
        while (iterator.hasNext()) {
            zbkw zbkw2;
            zbaca zbaca2 = (zbaca)iterator.next();
            if (zbaca2.zbI() != 6) continue;
            zbpd zbpd2 = zbf.zbb((zbabc)zbaca2.zbg());
            List list2 = zbf.zbc((zbpd)zbpd2);
            zboq zboq2 = new zboq(zbaca2.zbH(), zbf.zba((List)list2, (Matrix)matrix), list2, zbaca2.zbc(), zbpd2.zba());
            Integer n6 = zbaca2.zbe();
            if (hashMap3.containsKey((Object)n6)) {
                zbkw2 = (zbkw)hashMap3.get((Object)n6);
            } else {
                zbkw zbkw3 = new zbkw();
                hashMap3.put((Object)n6, (Object)zbkw3);
                zbkw2 = zbkw3;
            }
            ((zbkw)Preconditions.checkNotNull((Object)zbkw2)).zba((Object)zboq2);
        }
        for (int j = 0; j < list.size(); ++j) {
            zbaca zbaca3 = (zbaca)list.get(j);
            if (zbaca3.zbI() == n2) {
                zbkw zbkw4;
                zbpd zbpd3 = zbf.zbb((zbabc)zbaca3.zbg());
                List list3 = zbf.zbc((zbpd)zbpd3);
                Integer n7 = j;
                zbkz zbkz2 = hashMap3.containsKey((Object)n7) ? ((zbkw)Preconditions.checkNotNull((Object)((zbkw)hashMap3.get((Object)n7)))).zbb() : zbkz.zbh();
                zboi zboi2 = new zboi(zbaca3.zbH(), zbf.zba((List)list3, (Matrix)matrix), list3, zbg.zba((List)zbaca3.zbh().zbf()), zbaca3.zbc(), zbpd3.zba(), (List)Preconditions.checkNotNull((Object)zbkz2));
                Integer n8 = zbaca3.zbe();
                if (hashMap2.containsKey((Object)n8)) {
                    zbkw4 = (zbkw)hashMap2.get((Object)n8);
                } else {
                    zbkw zbkw5 = new zbkw();
                    hashMap2.put((Object)n8, (Object)zbkw5);
                    zbkw4 = zbkw5;
                }
                ((zbkw)Preconditions.checkNotNull((Object)zbkw4)).zba((Object)zboi2);
            }
            n2 = 1;
        }
        for (int j = 0; j < list.size(); ++j) {
            zbaca zbaca4 = (zbaca)list.get(j);
            if (zbaca4.zbI() == n3) {
                zbkw zbkw6;
                zbpd zbpd4 = zbf.zbb((zbabc)zbaca4.zbg());
                List list4 = zbf.zbc((zbpd)zbpd4);
                Integer n9 = j;
                zbkz zbkz3 = hashMap2.containsKey((Object)n9) ? ((zbkw)Preconditions.checkNotNull((Object)((zbkw)hashMap2.get((Object)n9)))).zbb() : zbkz.zbh();
                zbok zbok2 = new zbok(zbaca4.zbH(), zbf.zba((List)list4, (Matrix)matrix), list4, zbg.zba((List)zbaca4.zbh().zbf()), (List)Preconditions.checkNotNull((Object)zbkz3), zbaca4.zbc(), zbpd4.zba());
                Integer n10 = zbaca4.zbe();
                if (hashMap.containsKey((Object)n10)) {
                    zbkw6 = (zbkw)hashMap.get((Object)n10);
                } else {
                    zbkw zbkw7 = new zbkw();
                    hashMap.put((Object)zbaca4.zbe(), (Object)zbkw7);
                    zbkw6 = zbkw7;
                }
                ((zbkw)Preconditions.checkNotNull((Object)zbkw6)).zba((Object)zbok2);
            }
            n3 = 3;
        }
        zbkw zbkw8 = new zbkw();
        for (int j = 0; j < list.size(); ++j) {
            zbaca zbaca5 = (zbaca)list.get(j);
            if (zbaca5.zbI() != 4) continue;
            List list5 = zbf.zbc((zbpd)zbf.zbb((zbabc)zbaca5.zbg()));
            zbkz zbkz4 = zbkz.zbh();
            Integer n11 = j;
            if (hashMap.containsKey((Object)n11)) {
                zbkz4 = ((zbkw)Preconditions.checkNotNull((Object)((zbkw)hashMap.get((Object)n11)))).zbb();
                hashMap.remove((Object)n11);
            }
            zbog zbog2 = new zbog(zbm.zba.zbb((Iterable)zble.zba((List)zbkz4, (zbkh)zbk.zba)), zbf.zba((List)list5, (Matrix)matrix), list5, zbg.zba((List)zbaca5.zbh().zbf()), (List)Preconditions.checkNotNull((Object)zbkz4));
            zbkw8.zba((Object)zbog2);
        }
        Iterator iterator2 = hashMap.values().iterator();
        block7 : do {
            if (!iterator2.hasNext()) {
                zbkz zbkz5 = zbkw8.zbb();
                zba zba2 = new zba(zbo2, new zbom(zbm.zba.zbb((Iterable)zble.zba((List)zbkz5, (zbkh)zbl.zba)), (List)zbkz5), zbkz.zbh(), bl2);
                this.zbe = false;
                return zba2;
            }
            zbkz zbkz6 = ((zbkw)iterator2.next()).zbb();
            int n12 = zbkz6.size();
            int n13 = 0;
            do {
                if (n13 >= n12) continue block7;
                zbok zbok3 = (zbok)zbkz6.get(n13);
                String string3 = zbok3.zbc();
                Rect rect = zbok3.zba();
                List list6 = zbok3.zbd();
                String string4 = zbok3.zbb();
                zbkz zbkz7 = zbkz.zbi((Object)zbok3);
                Iterator iterator3 = iterator2;
                zbog zbog3 = new zbog(string3, rect, list6, string4, (List)zbkz7);
                zbkw8.zba((Object)zbog3);
                ++n13;
                iterator2 = iterator3;
            } while (true);
            break;
        } while (true);
    }

    public final zbo zbc() {
        if (this.zbb) {
            return zbo.zbd();
        }
        if (this.zba == null) {
            if (!AndroidAssetUtil.zba((Context)this.zbc)) {
                Log.d((String)"PipelineManager", (String)"Failed to initiate native asset manager.");
            }
            VkpTextRecognizerOptions vkpTextRecognizerOptions = this.zbd;
            String string2 = vkpTextRecognizerOptions.zba();
            String string3 = vkpTextRecognizerOptions.zbc();
            String string4 = vkpTextRecognizerOptions.zbb();
            zbbz zbbz2 = zbca.zbc();
            zbdj zbdj2 = zbdm.zba();
            zbbb zbbb2 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbbe.zba();
            zbbb2.zbd(string3);
            zbbb2.zba(string2);
            zbbb2.zbe(true);
            zbbb2.zbb(true);
            if (!string4.isEmpty()) {
                zbph zbph2 = zbpi.zba();
                zbpk zbpk2 = zbpm.zba();
                zbpk2.zba(string4);
                zbph2.zba(zbpk2);
                zbbb2.zbc(zbph2);
            }
            zbdj2.zbb(zbbb2);
            zbiv zbiv2 = zbiy.zba();
            zbiv2.zba("PassThroughCoarseClassifier");
            zbdj2.zba(zbiv2);
            zbbz2.zba(zbdj2);
            zbez zbez2 = zbfa.zba();
            zbez2.zba(2);
            zbbz2.zbb(zbez2);
            this.zba = new zbh((zbca)zbbz2.zbi(), this.zbd.zba(), "mlkit_google_ocr_pipeline");
        }
        try {
            ((zbh)Preconditions.checkNotNull((Object)this.zba)).zbe();
        }
        catch (PipelineException pipelineException) {
            return zbo.zbc(1, new RemoteException("Failed to initialize detector. ".concat((String)pipelineException.getRootCauseMessage().zbb((Object)""))));
        }
        this.zbb = true;
        return zbo.zbd();
    }

    public final void zbd() {
        zbh zbh2 = this.zba;
        if (zbh2 != null) {
            if (this.zbb) {
                zbh2.zbf();
            }
            this.zba.zbd();
            this.zba = null;
        }
        this.zbb = false;
        this.zbe = true;
    }
}

