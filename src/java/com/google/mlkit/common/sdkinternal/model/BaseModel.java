/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Enum
 *  java.lang.Object
 *  java.lang.String
 */
package com.google.mlkit.common.sdkinternal.model;

public final class BaseModel
extends Enum<BaseModel> {
    public static final /* enum */ BaseModel ENTITY_EXTRACTION;
    public static final /* enum */ BaseModel IMAGE_CAPTIONING;
    public static final /* enum */ BaseModel TOXICITY_DETECTION;
    public static final /* enum */ BaseModel TRANSLATE;
    public static final /* enum */ BaseModel zza;
    public static final /* enum */ BaseModel zzb;
    private static final /* synthetic */ BaseModel[] zzc;

    static {
        BaseModel baseModel;
        BaseModel baseModel2;
        BaseModel baseModel3;
        BaseModel baseModel4;
        BaseModel baseModel5;
        BaseModel baseModel6;
        zza = baseModel5 = new BaseModel();
        zzb = baseModel4 = new BaseModel();
        TRANSLATE = baseModel = new BaseModel();
        ENTITY_EXTRACTION = baseModel6 = new BaseModel();
        TOXICITY_DETECTION = baseModel3 = new BaseModel();
        IMAGE_CAPTIONING = baseModel2 = new BaseModel();
        zzc = new BaseModel[]{baseModel5, baseModel4, baseModel, baseModel6, baseModel3, baseModel2};
    }

    public static BaseModel[] values() {
        return (BaseModel[])zzc.clone();
    }
}

