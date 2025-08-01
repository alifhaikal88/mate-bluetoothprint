/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.content.Intent
 *  android.content.pm.ApplicationInfo
 *  android.text.TextUtils
 *  android.util.Log
 *  com.google.android.gms.common.Feature
 *  com.google.android.gms.common.GoogleApiAvailabilityLight
 *  com.google.android.gms.common.api.OptionalModuleApi
 *  com.google.android.gms.common.internal.Preconditions
 *  com.google.android.gms.common.moduleinstall.ModuleAvailabilityResponse
 *  com.google.android.gms.common.moduleinstall.ModuleInstall
 *  com.google.android.gms.common.moduleinstall.ModuleInstallClient
 *  com.google.android.gms.common.moduleinstall.ModuleInstallRequest
 *  com.google.android.gms.common.moduleinstall.ModuleInstallRequest$Builder
 *  com.google.android.gms.dynamite.DynamiteModule
 *  com.google.android.gms.dynamite.DynamiteModule$LoadingException
 *  com.google.android.gms.dynamite.DynamiteModule$VersionPolicy
 *  com.google.android.gms.internal.mlkit_common.zzar
 *  com.google.android.gms.internal.mlkit_common.zzat
 *  com.google.android.gms.internal.mlkit_common.zzau
 *  com.google.android.gms.tasks.OnFailureListener
 *  com.google.android.gms.tasks.Task
 *  com.google.android.gms.tasks.Tasks
 *  java.lang.CharSequence
 *  java.lang.Deprecated
 *  java.lang.InterruptedException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 *  java.util.List
 *  java.util.Map
 *  java.util.concurrent.ExecutionException
 */
package com.google.mlkit.common.sdkinternal;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.gms.common.api.OptionalModuleApi;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.moduleinstall.ModuleAvailabilityResponse;
import com.google.android.gms.common.moduleinstall.ModuleInstall;
import com.google.android.gms.common.moduleinstall.ModuleInstallClient;
import com.google.android.gms.common.moduleinstall.ModuleInstallRequest;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.internal.mlkit_common.zzar;
import com.google.android.gms.internal.mlkit_common.zzat;
import com.google.android.gms.internal.mlkit_common.zzau;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.mlkit.common.sdkinternal.zzo;
import com.google.mlkit.common.sdkinternal.zzp;
import com.google.mlkit.common.sdkinternal.zzq;
import com.google.mlkit.common.sdkinternal.zzr;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;

public class OptionalModuleUtils {
    public static final String BARCODE = "barcode";
    public static final String BARCODE_MODULE_ID = "com.google.android.gms.vision.barcode";
    public static final String CUSTOM_ICA = "custom_ica";
    public static final String CUSTOM_ICA_MODULE_ID = "com.google.android.gms.vision.custom.ica";
    public static final String DEPRECATED_DYNAMITE_MODULE_ID = "com.google.android.gms.vision.dynamite";
    public static final String DOCSCAN_CROP_MODULE_ID = "com.google.android.gms.mlkit_docscan_crop";
    public static final String DOCSCAN_DETECT_MODULE_ID = "com.google.android.gms.mlkit_docscan_detect";
    public static final String DOCSCAN_ENHANCE_MODULE_ID = "com.google.android.gms.mlkit_docscan_enhance";
    public static final Feature[] EMPTY_FEATURES;
    public static final String FACE = "face";
    public static final String FACE_MODULE_ID = "com.google.android.gms.vision.face";
    public static final Feature FEATURE_BARCODE;
    public static final Feature FEATURE_CUSTOM_ICA;
    public static final Feature FEATURE_DOCSCAN_CROP;
    public static final Feature FEATURE_DOCSCAN_DETECT;
    public static final Feature FEATURE_DOCSCAN_ENHANCE;
    public static final Feature FEATURE_FACE;
    public static final Feature FEATURE_ICA;
    public static final Feature FEATURE_IMAGE_CAPTION;
    public static final Feature FEATURE_IMAGE_QUALITY_AESTHETIC;
    public static final Feature FEATURE_IMAGE_QUALITY_TECHNICAL;
    public static final Feature FEATURE_LANGID;
    public static final Feature FEATURE_MLKIT_BARCODE_UI;
    public static final Feature FEATURE_NLCLASSIFIER;
    public static final Feature FEATURE_OCR;
    public static final Feature FEATURE_OCR_CHINESE;
    public static final Feature FEATURE_OCR_COMMON;
    public static final Feature FEATURE_OCR_DEVANAGARI;
    public static final Feature FEATURE_OCR_JAPANESE;
    public static final Feature FEATURE_OCR_KOREAN;
    public static final Feature FEATURE_SMART_REPLY;
    public static final Feature FEATURE_TFLITE_DYNAMITE;
    public static final String ICA = "ica";
    public static final String ICA_MODULE_ID = "com.google.android.gms.vision.ica";
    public static final String IMAGE_CAPTION_MODULE_ID = "com.google.android.gms.mlkit_image_caption";
    public static final String IMAGE_QUALITY_AESTHETIC_MODULE_ID = "com.google.android.gms.mlkit_quality_aesthetic";
    public static final String IMAGE_QUALITY_TECHNICAL_MODULE_ID = "com.google.android.gms.mlkit_quality_technical";
    public static final String LANGID = "langid";
    public static final String LANGID_MODULE_ID = "com.google.android.gms.mlkit.langid";
    public static final String MLKIT_BARCODE_UI = "barcode_ui";
    public static final String NLCLASSIFIER = "nlclassifier";
    public static final String NLCLASSIFIER_MODULE_ID = "com.google.android.gms.mlkit.nlclassifier";
    public static final String OCR = "ocr";
    public static final String OCR_CHINESE_MODULE_ID = "com.google.android.gms.mlkit_ocr_chinese";
    public static final String OCR_COMMON_MODULE_ID = "com.google.android.gms.mlkit_ocr_common";
    public static final String OCR_DEVANAGARI_MODULE_ID = "com.google.android.gms.mlkit_ocr_devanagari";
    public static final String OCR_JAPANESE_MODULE_ID = "com.google.android.gms.mlkit_ocr_japanese";
    public static final String OCR_KOREAN_MODULE_ID = "com.google.android.gms.mlkit_ocr_korean";
    public static final String OCR_MODULE_ID = "com.google.android.gms.vision.ocr";
    public static final String SMART_REPLY = "smart_reply";
    public static final String SMART_REPLY_MODULE_ID = "com.google.android.gms.mlkit_smartreply";
    public static final String TFLITE_DYNAMITE = "tflite_dynamite";
    public static final String TFLITE_DYNAMITE_MODULE_ID = "com.google.android.gms.tflite_dynamite";
    private static final zzau zza;
    private static final zzau zzb;

    static {
        Feature feature;
        Feature feature2;
        Feature feature3;
        Feature feature4;
        Feature feature5;
        Feature feature6;
        Feature feature7;
        Feature feature8;
        Feature feature9;
        Feature feature10;
        EMPTY_FEATURES = new Feature[0];
        FEATURE_BARCODE = feature4 = new Feature("vision.barcode", 1L);
        FEATURE_CUSTOM_ICA = feature8 = new Feature("vision.custom.ica", 1L);
        FEATURE_FACE = feature2 = new Feature("vision.face", 1L);
        FEATURE_ICA = feature6 = new Feature("vision.ica", 1L);
        FEATURE_OCR = feature7 = new Feature("vision.ocr", 1L);
        FEATURE_OCR_CHINESE = new Feature("mlkit.ocr.chinese", 1L);
        FEATURE_OCR_COMMON = new Feature("mlkit.ocr.common", 1L);
        FEATURE_OCR_DEVANAGARI = new Feature("mlkit.ocr.devanagari", 1L);
        FEATURE_OCR_JAPANESE = new Feature("mlkit.ocr.japanese", 1L);
        FEATURE_OCR_KOREAN = new Feature("mlkit.ocr.korean", 1L);
        FEATURE_LANGID = feature3 = new Feature("mlkit.langid", 1L);
        FEATURE_NLCLASSIFIER = feature = new Feature("mlkit.nlclassifier", 1L);
        FEATURE_TFLITE_DYNAMITE = feature9 = new Feature(TFLITE_DYNAMITE, 1L);
        FEATURE_MLKIT_BARCODE_UI = feature5 = new Feature("mlkit.barcode.ui", 1L);
        FEATURE_SMART_REPLY = feature10 = new Feature("mlkit.smartreply", 1L);
        FEATURE_IMAGE_CAPTION = new Feature("mlkit.image.caption", 1L);
        FEATURE_DOCSCAN_DETECT = new Feature("mlkit.docscan.detect", 1L);
        FEATURE_DOCSCAN_CROP = new Feature("mlkit.docscan.crop", 1L);
        FEATURE_DOCSCAN_ENHANCE = new Feature("mlkit.docscan.enhance", 1L);
        FEATURE_IMAGE_QUALITY_AESTHETIC = new Feature("mlkit.quality.aesthetic", 1L);
        FEATURE_IMAGE_QUALITY_TECHNICAL = new Feature("mlkit.quality.technical", 1L);
        zzat zzat2 = new zzat();
        zzat2.zza((Object)BARCODE, (Object)feature4);
        zzat2.zza((Object)CUSTOM_ICA, (Object)feature8);
        zzat2.zza((Object)FACE, (Object)feature2);
        zzat2.zza((Object)ICA, (Object)feature6);
        zzat2.zza((Object)OCR, (Object)feature7);
        zzat2.zza((Object)LANGID, (Object)feature3);
        zzat2.zza((Object)NLCLASSIFIER, (Object)feature);
        zzat2.zza((Object)TFLITE_DYNAMITE, (Object)feature9);
        zzat2.zza((Object)MLKIT_BARCODE_UI, (Object)feature5);
        zzat2.zza((Object)SMART_REPLY, (Object)feature10);
        zza = zzat2.zzb();
        zzat zzat3 = new zzat();
        zzat3.zza((Object)BARCODE_MODULE_ID, (Object)feature4);
        zzat3.zza((Object)CUSTOM_ICA_MODULE_ID, (Object)feature8);
        zzat3.zza((Object)FACE_MODULE_ID, (Object)feature2);
        zzat3.zza((Object)ICA_MODULE_ID, (Object)feature6);
        zzat3.zza((Object)OCR_MODULE_ID, (Object)feature7);
        zzat3.zza((Object)LANGID_MODULE_ID, (Object)feature3);
        zzat3.zza((Object)NLCLASSIFIER_MODULE_ID, (Object)feature);
        zzat3.zza((Object)TFLITE_DYNAMITE_MODULE_ID, (Object)feature9);
        zzat3.zza((Object)SMART_REPLY_MODULE_ID, (Object)feature10);
        zzb = zzat3.zzb();
    }

    private OptionalModuleUtils() {
    }

    @Deprecated
    public static boolean areAllRequiredModulesAvailable(Context context, List<String> list) {
        if (GoogleApiAvailabilityLight.getInstance().getApkVersion(context) >= 221500000) {
            return OptionalModuleUtils.areAllRequiredModulesAvailable(context, OptionalModuleUtils.zza((Map)zzb, list));
        }
        try {
            for (String string : list) {
                DynamiteModule.load((Context)context, (DynamiteModule.VersionPolicy)DynamiteModule.PREFER_REMOTE, (String)string);
            }
            return true;
        }
        catch (DynamiteModule.LoadingException loadingException) {
            return false;
        }
    }

    public static boolean areAllRequiredModulesAvailable(Context context, Feature[] arrfeature) {
        void var2_7;
        try {
            ModuleInstallClient moduleInstallClient = ModuleInstall.getClient((Context)context);
            OptionalModuleApi[] arroptionalModuleApi = new OptionalModuleApi[]{new zzo(arrfeature)};
            boolean bl = ((ModuleAvailabilityResponse)Tasks.await((Task)moduleInstallClient.areModulesAvailable(arroptionalModuleApi).addOnFailureListener((OnFailureListener)zzp.zza))).areModulesAvailable();
            return bl;
        }
        catch (InterruptedException interruptedException) {
        }
        catch (ExecutionException executionException) {
            // empty catch block
        }
        Log.e((String)"OptionalModuleUtils", (String)"Failed to complete the task of features availability check", (Throwable)var2_7);
        return false;
    }

    @Deprecated
    public static void requestDownload(Context context, String string) {
        OptionalModuleUtils.requestDownload(context, (List<String>)zzar.zzh((Object)string));
    }

    @Deprecated
    public static void requestDownload(Context context, List<String> list) {
        if (GoogleApiAvailabilityLight.getInstance().getApkVersion(context) >= 221500000) {
            OptionalModuleUtils.requestDownload(context, OptionalModuleUtils.zza((Map)zza, list));
            return;
        }
        Intent intent = new Intent();
        intent.setClassName("com.google.android.gms", "com.google.android.gms.vision.DependencyBroadcastReceiverProxy");
        intent.setAction("com.google.android.gms.vision.DEPENDENCY");
        intent.putExtra("com.google.android.gms.vision.DEPENDENCIES", TextUtils.join((CharSequence)",", list));
        intent.putExtra("requester_app_package", context.getApplicationInfo().packageName);
        context.sendBroadcast(intent);
    }

    public static void requestDownload(Context context, Feature[] arrfeature) {
        ModuleInstallRequest moduleInstallRequest = ModuleInstallRequest.newBuilder().addApi((OptionalModuleApi)new zzq(arrfeature)).build();
        ModuleInstall.getClient((Context)context).installModules(moduleInstallRequest).addOnFailureListener((OnFailureListener)zzr.zza);
    }

    private static Feature[] zza(Map map, List list) {
        Feature[] arrfeature = new Feature[list.size()];
        for (int i2 = 0; i2 < list.size(); ++i2) {
            arrfeature[i2] = (Feature)Preconditions.checkNotNull((Object)((Feature)map.get(list.get(i2))));
        }
        return arrfeature;
    }
}

