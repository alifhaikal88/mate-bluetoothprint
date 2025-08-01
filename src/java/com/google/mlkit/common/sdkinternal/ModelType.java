/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Enum
 *  java.lang.Object
 *  java.lang.String
 */
package com.google.mlkit.common.sdkinternal;

public final class ModelType
extends Enum<ModelType> {
    public static final /* enum */ ModelType BASE;
    public static final /* enum */ ModelType CUSTOM;
    public static final /* enum */ ModelType DIGITAL_INK;
    public static final /* enum */ ModelType DIGITAL_INK_SEGMENTATION;
    public static final /* enum */ ModelType ENTITY_EXTRACTION;
    public static final /* enum */ ModelType IMAGE_CAPTIONING;
    public static final /* enum */ ModelType TOXICITY_DETECTION;
    public static final /* enum */ ModelType TRANSLATE;
    public static final /* enum */ ModelType UNKNOWN;
    private static final /* synthetic */ ModelType[] zza;

    static {
        ModelType modelType;
        ModelType modelType2;
        ModelType modelType3;
        ModelType modelType4;
        ModelType modelType5;
        ModelType modelType6;
        ModelType modelType7;
        ModelType modelType8;
        ModelType modelType9;
        UNKNOWN = modelType7 = new ModelType();
        BASE = modelType5 = new ModelType();
        TRANSLATE = modelType3 = new ModelType();
        ENTITY_EXTRACTION = modelType2 = new ModelType();
        CUSTOM = modelType8 = new ModelType();
        DIGITAL_INK = modelType4 = new ModelType();
        DIGITAL_INK_SEGMENTATION = modelType9 = new ModelType();
        TOXICITY_DETECTION = modelType = new ModelType();
        IMAGE_CAPTIONING = modelType6 = new ModelType();
        zza = new ModelType[]{modelType7, modelType5, modelType3, modelType2, modelType8, modelType4, modelType9, modelType, modelType6};
    }

    public static ModelType[] values() {
        return (ModelType[])zza.clone();
    }
}

