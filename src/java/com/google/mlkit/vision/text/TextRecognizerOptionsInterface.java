/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.annotation.Annotation
 *  java.lang.annotation.Retention
 *  java.lang.annotation.RetentionPolicy
 *  java.util.concurrent.Executor
 */
package com.google.mlkit.vision.text;

import java.lang.annotation.Annotation;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.concurrent.Executor;

public interface TextRecognizerOptionsInterface {
    public static final int CREDIT_CARD = 6;
    public static final int DOCUMENT = 7;
    public static final int LATIN = 1;
    public static final int LATIN_AND_CHINESE = 2;
    public static final int LATIN_AND_DEVANAGARI = 3;
    public static final int LATIN_AND_JAPANESE = 4;
    public static final int LATIN_AND_KOREAN = 5;

    public String getConfigLabel();

    public Executor getExecutor();

    public boolean getIsThickClient();

    public String getLanguageHint();

    public int getLoggingEventId();

    public int getLoggingLanguageOption();

    public String getLoggingLibraryName();

    public String getLoggingLibraryNameForOptionalModule();

    public String getModuleId();

    @Retention(value=RetentionPolicy.CLASS)
    public static @interface LanguageOption {
    }

}

