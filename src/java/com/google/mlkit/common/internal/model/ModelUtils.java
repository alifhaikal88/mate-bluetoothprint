/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.content.res.AssetManager
 *  com.google.android.gms.common.internal.GmsLogger
 *  com.google.android.gms.internal.mlkit_common.zzag
 *  java.io.File
 *  java.io.FileInputStream
 *  java.io.IOException
 *  java.io.InputStream
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.security.MessageDigest
 *  java.security.NoSuchAlgorithmException
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.google.mlkit.common.internal.model;

import android.content.Context;
import android.content.res.AssetManager;
import com.google.android.gms.common.internal.GmsLogger;
import com.google.android.gms.internal.mlkit_common.zzag;
import com.google.mlkit.common.internal.model.AutoValue_ModelUtils_AutoMLManifest;
import com.google.mlkit.common.internal.model.AutoValue_ModelUtils_ModelLoggingInfo;
import com.google.mlkit.common.internal.model.zzh;
import com.google.mlkit.common.model.LocalModel;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import org.json.JSONException;
import org.json.JSONObject;

public class ModelUtils {
    private static final GmsLogger zza = new GmsLogger("ModelUtils", "");

    private ModelUtils() {
    }

    /*
     * Exception decompiling
     */
    public static ModelLoggingInfo getModelLoggingInfo(Context var0, LocalModel var1_1) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Started 2 blocks at once
        // org.benf.cfr.reader.b.a.a.j.b(Op04StructuredStatement.java:409)
        // org.benf.cfr.reader.b.a.a.j.d(Op04StructuredStatement.java:487)
        // org.benf.cfr.reader.b.a.a.i.a(Op03SimpleStatement.java:607)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:692)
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
     * Exception decompiling
     */
    public static String getSHA256(File var0) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Started 2 blocks at once
        // org.benf.cfr.reader.b.a.a.j.b(Op04StructuredStatement.java:409)
        // org.benf.cfr.reader.b.a.a.j.d(Op04StructuredStatement.java:487)
        // org.benf.cfr.reader.b.a.a.i.a(Op03SimpleStatement.java:607)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:692)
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
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    public static AutoMLManifest parseManifestFile(String var0, boolean var1_1, Context var2_2) {
        block17 : {
            block19 : {
                block20 : {
                    block18 : {
                        block16 : {
                            block21 : {
                                var3_3 = String.valueOf((Object)var0);
                                var4_4 = ModelUtils.zza;
                                var4_4.d("ModelUtils", "Manifest file path: ".concat(var3_3));
                                if (var1_1) {
                                    var21_5 = var2_2.getAssets().open(var0);
                                    if (var21_5 != null) {
                                        var21_5.close();
                                    }
                                    break block16;
                                }
                                if (new File(var0).exists()) break block16;
                                break block21;
                                catch (IOException v0) {}
                            }
                            ModelUtils.zza.e("ModelUtils", "Manifest file does not exist.");
                            return null;
                        }
                        if (var0.isEmpty()) {
                            var6_6 = new byte[]{};
                            break block17;
                        }
                        if (var1_1) {
                            var13_7 = var2_2.getAssets().open(var0);
                            break block18;
                        }
                        var19_8 = new FileInputStream(new File(var0));
                        var13_7 = var19_8;
                    }
                    try {
                        var16_9 = var13_7.available();
                        var17_10 = new byte[var16_9];
                        var13_7.read(var17_10, 0, var16_9);
                        ** if (var13_7 == null) goto lbl-1000
                    }
                    catch (Throwable var14_15) {
                        if (var13_7 == null) throw var14_15;
                        try {
                            var13_7.close();
                            throw var14_15;
                        }
                        catch (Throwable var15_16) {
                            try {
                                zzh.zza(var14_15, var15_16);
                                throw var14_15;
                            }
                            catch (IOException var5_17) {
                                break block20;
                            }
                            catch (JSONException var5_18) {
                                // empty catch block
                            }
                        }
                    }
lbl-1000: // 1 sources:
                    {
                        var13_7.close();
                    }
lbl-1000: // 2 sources:
                    {
                        break block19;
                    }
                }
                ModelUtils.zza.e("ModelUtils", "Error parsing the manifest file.", (Throwable)var5_19);
                return null;
            }
            var6_6 = var17_10;
        }
        var7_11 = new String(var6_6, "UTF-8");
        var8_12 = new StringBuilder();
        var8_12.append("Json string from the manifest file: ");
        var8_12.append(var7_11);
        var4_4.d("ModelUtils", var8_12.toString());
        var11_13 = new JSONObject(var7_11);
        return new AutoValue_ModelUtils_AutoMLManifest(var11_13.getString("modelType"), var11_13.getString("modelFile"), var11_13.getString("labelsFile"));
    }

    public static boolean zza(File file, String string) {
        String string2 = ModelUtils.getSHA256(file);
        String string3 = String.valueOf((Object)string2);
        zza.d("ModelUtils", "Calculated hash value is: ".concat(string3));
        return string.equals((Object)string2);
    }

    private static String zzb(Context context, String string, boolean bl) {
        AutoMLManifest autoMLManifest = ModelUtils.parseManifestFile(string, bl, context);
        if (autoMLManifest == null) {
            zza.e("ModelUtils", "Failed to parse manifest file.");
            return null;
        }
        return new File(new File(string).getParent(), autoMLManifest.getModelFile()).toString();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static String zzc(InputStream inputStream) {
        try {
            int n;
            MessageDigest messageDigest = MessageDigest.getInstance((String)"SHA-256");
            byte[] arrby = new byte[1048576];
            do {
                int n2 = inputStream.read(arrby);
                n = 0;
                if (n2 == -1) break;
                messageDigest.update(arrby, 0, n2);
            } while (true);
            byte[] arrby2 = messageDigest.digest();
            StringBuilder stringBuilder = new StringBuilder();
            while (n < arrby2.length) {
                String string = Integer.toHexString((int)(255 & arrby2[n]));
                if (string.length() == 1) {
                    stringBuilder.append('0');
                }
                stringBuilder.append(string);
                ++n;
            }
            return stringBuilder.toString();
        }
        catch (IOException throwable) {
            zza.e("ModelUtils", "Failed to read model file");
            return null;
        }
        catch (NoSuchAlgorithmException throwable) {
            zza.e("ModelUtils", "Do not have SHA-256 algorithm");
        }
        return null;
    }

    public static abstract class AutoMLManifest {
        public abstract String getLabelsFile();

        public abstract String getModelFile();

        public abstract String getModelType();
    }

    public static abstract class ModelLoggingInfo {
        static ModelLoggingInfo zza(long l, String string, boolean bl) {
            return new AutoValue_ModelUtils_ModelLoggingInfo(l, zzag.zzb((String)string), bl);
        }

        public abstract String getHash();

        public abstract long getSize();

        public abstract boolean isManifestModel();
    }

}

