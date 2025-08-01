/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.os.IBinder
 *  android.os.RemoteException
 *  android.os.SystemClock
 *  com.google.android.gms.common.GoogleApiAvailabilityLight
 *  com.google.android.gms.common.internal.Preconditions
 *  com.google.android.gms.dynamic.IObjectWrapper
 *  com.google.android.gms.dynamic.ObjectWrapper
 *  com.google.android.gms.dynamite.DynamiteModule
 *  com.google.android.gms.dynamite.DynamiteModule$LoadingException
 *  com.google.android.gms.dynamite.DynamiteModule$VersionPolicy
 *  com.google.android.gms.internal.mlkit_language_id.zzhl
 *  com.google.android.gms.internal.mlkit_language_id.zzhn
 *  com.google.android.gms.internal.mlkit_language_id.zzht
 *  com.google.android.gms.internal.mlkit_language_id.zzhu
 *  com.google.android.gms.internal.mlkit_language_id.zzhv
 *  com.google.android.gms.internal.mlkit_language_id.zzhw
 *  com.google.android.gms.internal.mlkit_language_id.zzir
 *  com.google.android.gms.internal.mlkit_language_id.zziw
 *  com.google.android.gms.internal.mlkit_language_id.zzko
 *  com.google.android.gms.internal.mlkit_language_id.zzkq
 *  com.google.android.gms.internal.mlkit_language_id.zzks
 *  com.google.android.gms.internal.mlkit_language_id.zzku
 *  com.google.android.gms.internal.mlkit_language_id.zzkz
 *  com.google.android.gms.internal.mlkit_language_id.zzlh
 *  com.google.android.gms.internal.mlkit_language_id.zzli
 *  com.google.android.gms.internal.mlkit_language_id.zzlq
 *  com.google.android.gms.internal.mlkit_language_id.zzs
 *  com.google.mlkit.common.sdkinternal.OptionalModuleUtils
 *  com.google.mlkit.nl.languageid.IdentifiedLanguage
 *  com.google.mlkit.nl.languageid.internal.LanguageIdentifierDelegate
 *  java.lang.Float
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 *  java.util.ArrayList
 *  java.util.List
 */
package com.google.mlkit.nl.languageid.thin.internal;

import android.content.Context;
import android.os.IBinder;
import android.os.RemoteException;
import android.os.SystemClock;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.internal.mlkit_language_id.zzhl;
import com.google.android.gms.internal.mlkit_language_id.zzhn;
import com.google.android.gms.internal.mlkit_language_id.zzht;
import com.google.android.gms.internal.mlkit_language_id.zzhu;
import com.google.android.gms.internal.mlkit_language_id.zzhv;
import com.google.android.gms.internal.mlkit_language_id.zzhw;
import com.google.android.gms.internal.mlkit_language_id.zzir;
import com.google.android.gms.internal.mlkit_language_id.zziw;
import com.google.android.gms.internal.mlkit_language_id.zzko;
import com.google.android.gms.internal.mlkit_language_id.zzkq;
import com.google.android.gms.internal.mlkit_language_id.zzks;
import com.google.android.gms.internal.mlkit_language_id.zzku;
import com.google.android.gms.internal.mlkit_language_id.zzkz;
import com.google.android.gms.internal.mlkit_language_id.zzlh;
import com.google.android.gms.internal.mlkit_language_id.zzli;
import com.google.android.gms.internal.mlkit_language_id.zzlq;
import com.google.android.gms.internal.mlkit_language_id.zzs;
import com.google.mlkit.common.MlKitException;
import com.google.mlkit.common.sdkinternal.OptionalModuleUtils;
import com.google.mlkit.nl.languageid.IdentifiedLanguage;
import com.google.mlkit.nl.languageid.LanguageIdentificationOptions;
import com.google.mlkit.nl.languageid.internal.LanguageIdentifierDelegate;
import java.util.ArrayList;
import java.util.List;

public final class zzb
implements LanguageIdentifierDelegate {
    private static final zzs zza = zzs.zzj((Object)"com.google.android.gms.mlkit.langid", (Object)"com.google.android.gms.mlkit.nlclassifier", (Object)"com.google.android.gms.tflite_dynamite");
    private final Context zzb;
    private final LanguageIdentificationOptions zzc;
    private final zzlh zzd;
    private boolean zze;
    private zzko zzf;

    zzb(Context context, LanguageIdentificationOptions languageIdentificationOptions) {
        this.zzb = context;
        this.zzc = languageIdentificationOptions;
        this.zzd = zzlq.zzb((String)"play-services-mlkit-language-id");
    }

    private final void zzb(long l2, zzhu zzhu2) {
        long l3 = SystemClock.elapsedRealtime();
        zzlh zzlh2 = this.zzd;
        zzhw zzhw2 = new zzhw();
        zzhw2.zzc(zzht.zzb);
        zzir zzir2 = new zzir();
        zzhl zzhl2 = new zzhl();
        zzhl2.zza(Long.valueOf((long)(l3 - l2)));
        zzhl2.zzb(zzhu2);
        zzir2.zzb(zzhl2.zzc());
        zzhw2.zze(zzir2.zzc());
        zzlh2.zzc(zzli.zze((zzhw)zzhw2), zzhv.zzy);
    }

    public final List identifyPossibleLanguages(String string, float f2) throws MlKitException {
        List list;
        if (this.zzf == null) {
            this.zza();
        }
        zzko zzko2 = (zzko)Preconditions.checkNotNull((Object)this.zzf);
        try {
            list = zzko2.zzd(string, f2);
        }
        catch (RemoteException remoteException) {
            MlKitException mlKitException;
            mlKitException = new MlKitException("Failed to run language identifier.", 14, remoteException);
            throw mlKitException;
        }
        ArrayList arrayList = new ArrayList();
        for (zzks zzks2 : list) {
            arrayList.add((Object)new IdentifiedLanguage(zzks2.zzb(), zzks2.zza()));
        }
        return arrayList;
    }

    public final void init() throws MlKitException {
        this.zza();
    }

    /*
     * Exception decompiling
     */
    public final void release() {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl13 : ALOAD_0 : trying to set 1 previously set to 0
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:203)
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:1489)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:308)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:182)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:127)
        // org.benf.cfr.reader.entities.attributes.f.c(AttributeCode.java:96)
        // org.benf.cfr.reader.entities.g.p(Method.java:396)
        // org.benf.cfr.reader.entities.d.e(ClassFile.java:890)
        // org.benf.cfr.reader.entities.d.b(ClassFile.java:792)
        // org.benf.cfr.reader.b.a(Driver.java:128)
        // org.benf.cfr.reader.a.a(CfrDriverImpl.java:63)
        // com.njlabs.showjava.decompilers.JavaExtractionWorker.decompileWithCFR(JavaExtractionWorker.kt:61)
        // com.njlabs.showjava.decompilers.JavaExtractionWorker.doWork(JavaExtractionWorker.kt:130)
        // com.njlabs.showjava.decompilers.BaseDecompiler.withAttempt(BaseDecompiler.kt:108)
        // com.njlabs.showjava.workers.DecompilerWorker$b.run(DecompilerWorker.kt:118)
        // java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1167)
        // java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:641)
        // java.lang.Thread.run(Thread.java:929)
        throw new IllegalStateException("Decompilation failed");
    }

    /*
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    final void zza() throws MlKitException {
        zzko zzko2;
        if (this.zzf != null) {
            return;
        }
        long l2 = SystemClock.elapsedRealtime();
        if (GoogleApiAvailabilityLight.getInstance().getApkVersion(this.zzb) < 211800000) {
            this.zzb(l2, zzhu.zzB);
            throw new MlKitException("Language identification module is not supported on current google play service version, please upgrade", 14);
        }
        if (!OptionalModuleUtils.areAllRequiredModulesAvailable((Context)this.zzb, (List)zza)) {
            if (!this.zze) {
                OptionalModuleUtils.requestDownload((Context)this.zzb, (List)zzs.zzj((Object)"langid", (Object)"nlclassifier", (Object)"tflite_dynamite"));
                this.zze = true;
            }
            this.zzb(l2, zzhu.zzB);
            throw new MlKitException("Waiting for the langid optional module to be downloaded. Please wait.", 14);
        }
        DynamiteModule.VersionPolicy versionPolicy = DynamiteModule.PREFER_REMOTE;
        this.zzf = zzko2 = zzkq.zza((IBinder)DynamiteModule.load((Context)this.zzb, (DynamiteModule.VersionPolicy)versionPolicy, (String)"com.google.android.gms.mlkit.langid").instantiate("com.google.android.gms.mlkit.langid.LanguageIdentifierCreator")).zzd(ObjectWrapper.wrap((Object)this.zzb), new zzku(this.zzc.getConfidenceThreshold()));
        try {
            zzko2.zze();
        }
        catch (RemoteException remoteException) {
            this.zzf = null;
            this.zzb(l2, zzhu.zzC);
            throw new MlKitException("Failed to init language identifier.", 13, remoteException);
        }
        this.zzb(l2, zzhu.zza);
        return;
        catch (RemoteException remoteException) {
            this.zzb(l2, zzhu.zzH);
            throw new MlKitException("Failed to create thin language identifier.", 13, remoteException);
        }
        catch (DynamiteModule.LoadingException loadingException) {
            this.zzb(l2, zzhu.zzB);
            throw new MlKitException("Waiting for the langid optional module to be downloaded. Please wait.", 14, loadingException);
        }
    }
}

