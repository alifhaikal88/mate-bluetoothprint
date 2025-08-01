/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.graphics.Matrix
 *  android.os.IBinder
 *  android.os.RemoteException
 *  android.os.SystemClock
 *  android.util.Log
 *  com.google.android.gms.common.internal.Preconditions
 *  com.google.android.gms.dynamic.IObjectWrapper
 *  com.google.android.gms.dynamic.ObjectWrapper
 *  com.google.android.gms.dynamite.DynamiteModule
 *  com.google.android.gms.dynamite.DynamiteModule$LoadingException
 *  com.google.android.gms.dynamite.DynamiteModule$VersionPolicy
 *  com.google.android.gms.internal.mlkit_vision_text_common.zzmv
 *  com.google.android.gms.internal.mlkit_vision_text_common.zzrd
 *  com.google.android.gms.internal.mlkit_vision_text_common.zzrr
 *  com.google.android.gms.internal.mlkit_vision_text_common.zzru
 *  com.google.android.gms.internal.mlkit_vision_text_common.zzrw
 *  com.google.android.gms.internal.mlkit_vision_text_common.zzry
 *  com.google.android.gms.internal.mlkit_vision_text_common.zzrz
 *  com.google.android.gms.internal.mlkit_vision_text_common.zzsg
 *  com.google.android.gms.internal.mlkit_vision_text_common.zzsi
 *  com.google.mlkit.vision.common.internal.ImageUtils
 *  com.google.mlkit.vision.text.Text
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 */
package com.google.mlkit.vision.text.internal;

import android.content.Context;
import android.graphics.Matrix;
import android.os.IBinder;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.internal.mlkit_vision_text_common.zzmv;
import com.google.android.gms.internal.mlkit_vision_text_common.zzrd;
import com.google.android.gms.internal.mlkit_vision_text_common.zzrr;
import com.google.android.gms.internal.mlkit_vision_text_common.zzru;
import com.google.android.gms.internal.mlkit_vision_text_common.zzrw;
import com.google.android.gms.internal.mlkit_vision_text_common.zzry;
import com.google.android.gms.internal.mlkit_vision_text_common.zzrz;
import com.google.android.gms.internal.mlkit_vision_text_common.zzsg;
import com.google.android.gms.internal.mlkit_vision_text_common.zzsi;
import com.google.mlkit.common.MlKitException;
import com.google.mlkit.common.sdkinternal.OptionalModuleUtils;
import com.google.mlkit.vision.common.InputImage;
import com.google.mlkit.vision.common.internal.CommonConvertUtils;
import com.google.mlkit.vision.common.internal.ImageUtils;
import com.google.mlkit.vision.text.Text;
import com.google.mlkit.vision.text.TextRecognizerOptionsInterface;
import com.google.mlkit.vision.text.internal.LoggingUtils;
import com.google.mlkit.vision.text.internal.TextOptionalModuleUtils;
import com.google.mlkit.vision.text.internal.zzb;
import com.google.mlkit.vision.text.internal.zzl;

final class zzc
implements zzl {
    private final Context zza;
    private final TextRecognizerOptionsInterface zzb;
    private boolean zzc;
    private boolean zzd;
    private final zzrd zze;
    private zzrw zzf;

    zzc(Context context, TextRecognizerOptionsInterface textRecognizerOptionsInterface, zzrd zzrd2) {
        this.zza = context;
        this.zzb = textRecognizerOptionsInterface;
        this.zze = zzrd2;
    }

    private static zzsi zzd(TextRecognizerOptionsInterface textRecognizerOptionsInterface, String string) {
        int n;
        String string2 = textRecognizerOptionsInterface.getConfigLabel();
        String string3 = textRecognizerOptionsInterface.getLoggingLibraryNameForOptionalModule();
        switch (textRecognizerOptionsInterface.getLoggingLanguageOption()) {
            default: {
                n = 1;
                break;
            }
            case 7: {
                n = 8;
                break;
            }
            case 6: {
                n = 7;
                break;
            }
            case 5: {
                n = 6;
                break;
            }
            case 4: {
                n = 5;
                break;
            }
            case 3: {
                n = 4;
                break;
            }
            case 2: {
                n = 3;
                break;
            }
            case 1: {
                n = 2;
            }
        }
        zzsi zzsi2 = new zzsi(string2, string3, string, true, n - 1, textRecognizerOptionsInterface.getLanguageHint());
        return zzsi2;
    }

    @Override
    public final Text zza(InputImage inputImage) throws MlKitException {
        if (this.zzf == null) {
            this.zzb();
        }
        zzrw zzrw2 = (zzrw)Preconditions.checkNotNull((Object)this.zzf);
        if (!this.zzc) {
            try {
                zzrw2.zze();
                this.zzc = true;
            }
            catch (RemoteException remoteException) {
                throw new MlKitException("Failed to init text recognizer ".concat(String.valueOf((Object)this.zzb.getLoggingLibraryName())), 13, remoteException);
            }
        }
        zzrr zzrr2 = new zzrr(inputImage.getFormat(), inputImage.getWidth(), inputImage.getHeight(), CommonConvertUtils.convertToMVRotation(inputImage.getRotationDegrees()), SystemClock.elapsedRealtime());
        IObjectWrapper iObjectWrapper = ImageUtils.getInstance().getImageDataWrapper(inputImage);
        try {
            Text text = new Text(zzrw2.zzd(iObjectWrapper, zzrr2), inputImage.getCoordinatesMatrix());
            return text;
        }
        catch (RemoteException remoteException) {
            throw new MlKitException("Failed to run text recognizer ".concat(String.valueOf((Object)this.zzb.getLoggingLibraryName())), 13, remoteException);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public final void zzb() throws MlKitException {
        boolean bl;
        zzrw zzrw2;
        String string;
        if (this.zzf != null) return;
        try {
            TextRecognizerOptionsInterface textRecognizerOptionsInterface = this.zzb;
            bl = textRecognizerOptionsInterface instanceof zzb;
            string = bl ? ((zzb)((Object)textRecognizerOptionsInterface)).zza() : null;
        }
        catch (RemoteException remoteException) {
            LoggingUtils.zzb(this.zze, this.zzb.getIsThickClient(), zzmv.zzC);
            throw new MlKitException("Failed to create text recognizer ".concat(String.valueOf((Object)this.zzb.getLoggingLibraryName())), 13, remoteException);
        }
        catch (DynamiteModule.LoadingException loadingException) {
            LoggingUtils.zzb(this.zze, this.zzb.getIsThickClient(), zzmv.zzB);
            if (this.zzb.getIsThickClient()) {
                Object[] arrobject = new Object[]{this.zzb.getLoggingLibraryName(), loadingException.getMessage()};
                throw new MlKitException(String.format((String)"Failed to load text module %s. %s", (Object[])arrobject), 13, loadingException);
            }
            if (this.zzd) {
                throw new MlKitException("Waiting for the text optional module to be downloaded. Please wait.", 14);
            }
            OptionalModuleUtils.requestDownload(this.zza, TextOptionalModuleUtils.zza(this.zzb));
            this.zzd = true;
            throw new MlKitException("Waiting for the text optional module to be downloaded. Please wait.", 14);
        }
        if (this.zzb.getIsThickClient()) {
            zzrw2 = zzry.zza((IBinder)DynamiteModule.load((Context)this.zza, (DynamiteModule.VersionPolicy)DynamiteModule.PREFER_LOCAL, (String)this.zzb.getModuleId()).instantiate("com.google.mlkit.vision.text.bundled.common.BundledTextRecognizerCreator")).zze(ObjectWrapper.wrap((Object)this.zza), zzc.zzd(this.zzb, string));
        } else if (bl) {
            zzrw2 = zzru.zza((IBinder)DynamiteModule.load((Context)this.zza, (DynamiteModule.VersionPolicy)DynamiteModule.PREFER_REMOTE, (String)this.zzb.getModuleId()).instantiate("com.google.android.gms.vision.text.mlkit.CommonTextRecognizerCreator")).zzd(ObjectWrapper.wrap((Object)this.zza), null, zzc.zzd(this.zzb, string));
        } else {
            zzrz zzrz2 = zzry.zza((IBinder)DynamiteModule.load((Context)this.zza, (DynamiteModule.VersionPolicy)DynamiteModule.PREFER_REMOTE, (String)this.zzb.getModuleId()).instantiate("com.google.android.gms.vision.text.mlkit.TextRecognizerCreator"));
            zzrw2 = this.zzb.getLoggingLanguageOption() == 1 ? zzrz2.zzd(ObjectWrapper.wrap((Object)this.zza)) : zzrz2.zze(ObjectWrapper.wrap((Object)this.zza), zzc.zzd(this.zzb, string));
        }
        this.zzf = zzrw2;
        LoggingUtils.zzb(this.zze, this.zzb.getIsThickClient(), zzmv.zza);
    }

    @Override
    public final void zzc() {
        zzrw zzrw2 = this.zzf;
        if (zzrw2 != null) {
            try {
                zzrw2.zzf();
            }
            catch (RemoteException remoteException) {
                Log.e((String)"DecoupledTextDelegate", (String)"Failed to release text recognizer ".concat(String.valueOf((Object)this.zzb.getLoggingLibraryName())), (Throwable)remoteException);
            }
            this.zzf = null;
        }
        this.zzc = false;
    }
}

