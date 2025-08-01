/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.io.File
 *  java.lang.Enum
 *  java.lang.Object
 *  java.lang.String
 */
package com.google.mlkit.common.sdkinternal.model;

import com.google.mlkit.common.model.RemoteModel;
import java.io.File;

public interface ModelValidator {
    public ValidationResult validateModel(File var1, RemoteModel var2);

    public static class ValidationResult {
        public static final ValidationResult VALID = new ValidationResult(ErrorCode.OK, null);
        private final ErrorCode zza;
        private final String zzb;

        public ValidationResult(ErrorCode errorCode, String string) {
            this.zza = errorCode;
            this.zzb = string;
        }

        public ErrorCode getErrorCode() {
            return this.zza;
        }

        public String getErrorMessage() {
            return this.zzb;
        }

        public boolean isValid() {
            return this.zza == ErrorCode.OK;
        }

        public static final class ErrorCode
        extends Enum<ErrorCode> {
            public static final /* enum */ ErrorCode MODEL_FORMAT_INVALID;
            public static final /* enum */ ErrorCode OK;
            public static final /* enum */ ErrorCode TFLITE_VERSION_INCOMPATIBLE;
            private static final /* synthetic */ ErrorCode[] zza;

            static {
                ErrorCode errorCode;
                ErrorCode errorCode2;
                ErrorCode errorCode3;
                OK = errorCode = new ErrorCode();
                TFLITE_VERSION_INCOMPATIBLE = errorCode3 = new ErrorCode();
                MODEL_FORMAT_INVALID = errorCode2 = new ErrorCode();
                zza = new ErrorCode[]{errorCode, errorCode3, errorCode2};
            }

            public static ErrorCode[] values() {
                return (ErrorCode[])zza.clone();
            }
        }

    }

}

