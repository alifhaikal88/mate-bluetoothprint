/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.graphics.Bitmap
 *  android.graphics.Matrix
 *  android.os.IBinder
 *  android.os.RemoteException
 *  android.util.Log
 *  com.google.android.gms.common.internal.Preconditions
 *  com.google.android.gms.dynamic.IObjectWrapper
 *  com.google.android.gms.dynamic.ObjectWrapper
 *  com.google.android.gms.dynamite.DynamiteModule
 *  com.google.android.gms.dynamite.DynamiteModule$LoadingException
 *  com.google.android.gms.dynamite.DynamiteModule$VersionPolicy
 *  com.google.android.gms.internal.mlkit_vision_text_common.zzd
 *  com.google.android.gms.internal.mlkit_vision_text_common.zzh
 *  com.google.android.gms.internal.mlkit_vision_text_common.zzj
 *  com.google.android.gms.internal.mlkit_vision_text_common.zzl
 *  com.google.android.gms.internal.mlkit_vision_text_common.zzp
 *  com.google.mlkit.vision.text.Text
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 */
package com.google.mlkit.vision.text.internal;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.internal.mlkit_vision_text_common.zzh;
import com.google.android.gms.internal.mlkit_vision_text_common.zzp;
import com.google.mlkit.common.MlKitException;
import com.google.mlkit.common.sdkinternal.OptionalModuleUtils;
import com.google.mlkit.vision.common.InputImage;
import com.google.mlkit.vision.common.internal.CommonConvertUtils;
import com.google.mlkit.vision.common.internal.ImageConvertUtils;
import com.google.mlkit.vision.text.Text;
import com.google.mlkit.vision.text.internal.zzj;
import com.google.mlkit.vision.text.internal.zzl;

final class zzd
implements zzl {
    private final Context zza;
    private final zzp zzb = new zzp(null);
    private boolean zzc;
    private zzh zzd;

    zzd(Context context) {
        this.zza = context;
    }

    @Override
    public final Text zza(InputImage inputImage) throws MlKitException {
        if (this.zzd == null) {
            this.zzb();
        }
        if (this.zzd != null) {
            Bitmap bitmap;
            int n;
            com.google.android.gms.internal.mlkit_vision_text_common.zzl[] arrzzl;
            if (inputImage.getFormat() == -1) {
                bitmap = inputImage.getBitmapInternal();
                n = CommonConvertUtils.convertToMVRotation(inputImage.getRotationDegrees());
            } else {
                bitmap = ImageConvertUtils.getInstance().convertToUpRightBitmap(inputImage);
                n = 0;
            }
            IObjectWrapper iObjectWrapper = ObjectWrapper.wrap((Object)bitmap);
            com.google.android.gms.internal.mlkit_vision_text_common.zzd zzd2 = new com.google.android.gms.internal.mlkit_vision_text_common.zzd(inputImage.getWidth(), inputImage.getHeight(), 0, 0L, n);
            try {
                arrzzl = ((zzh)Preconditions.checkNotNull((Object)this.zzd)).zze(iObjectWrapper, zzd2);
            }
            catch (RemoteException remoteException) {
                throw new MlKitException("Failed to run legacy text recognizer.", 13, remoteException);
            }
            return zzj.zza(arrzzl, inputImage.getCoordinatesMatrix());
        }
        throw new MlKitException("Waiting for the text recognition module to be downloaded. Please wait.", 14);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public final void zzb() throws MlKitException {
        zzh zzh2;
        if (this.zzd != null) return;
        this.zzd = zzh2 = com.google.android.gms.internal.mlkit_vision_text_common.zzj.zza((IBinder)DynamiteModule.load((Context)this.zza, (DynamiteModule.VersionPolicy)DynamiteModule.PREFER_REMOTE, (String)"com.google.android.gms.vision.dynamite").instantiate("com.google.android.gms.vision.text.ChimeraNativeTextRecognizerCreator")).zzd(ObjectWrapper.wrap((Object)this.zza), this.zzb);
        if (zzh2 != null) return;
        try {
            if (this.zzc) return;
            Log.d((String)"LegacyTextDelegate", (String)"Request OCR optional module download.");
            OptionalModuleUtils.requestDownload(this.zza, "ocr");
            this.zzc = true;
            return;
        }
        catch (DynamiteModule.LoadingException loadingException) {
            throw new MlKitException("Failed to load deprecated vision dynamite module.", 13, loadingException);
        }
        catch (RemoteException remoteException) {
            throw new MlKitException("Failed to create legacy text recognizer.", 13, remoteException);
        }
    }

    @Override
    public final void zzc() {
        zzh zzh2 = this.zzd;
        if (zzh2 != null) {
            try {
                zzh2.zzd();
            }
            catch (RemoteException remoteException) {
                Log.e((String)"LegacyTextDelegate", (String)"Failed to release legacy text recognizer.", (Throwable)remoteException);
            }
            this.zzd = null;
        }
    }
}

