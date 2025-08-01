/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.util.SparseArray
 *  com.mbridge.msdk.playercommon.exoplayer2.upstream.cache.CachedContent
 *  com.mbridge.msdk.playercommon.exoplayer2.upstream.cache.DefaultContentMetadata
 *  com.mbridge.msdk.playercommon.exoplayer2.util.Assertions
 *  com.mbridge.msdk.playercommon.exoplayer2.util.ReusableBufferedOutputStream
 *  java.io.BufferedInputStream
 *  java.io.Closeable
 *  java.io.DataInputStream
 *  java.io.DataOutputStream
 *  java.io.File
 *  java.io.IOException
 *  java.io.InputStream
 *  java.io.OutputStream
 *  java.lang.IllegalStateException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 *  java.security.InvalidAlgorithmParameterException
 *  java.security.InvalidKeyException
 *  java.security.Key
 *  java.security.NoSuchAlgorithmException
 *  java.security.spec.AlgorithmParameterSpec
 *  java.util.Collection
 *  java.util.HashMap
 *  java.util.Random
 *  java.util.Set
 *  javax.crypto.Cipher
 *  javax.crypto.CipherInputStream
 *  javax.crypto.CipherOutputStream
 *  javax.crypto.NoSuchPaddingException
 *  javax.crypto.spec.IvParameterSpec
 *  javax.crypto.spec.SecretKeySpec
 */
package com.mbridge.msdk.playercommon.exoplayer2.upstream.cache;

import android.util.SparseArray;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.cache.Cache;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.cache.CachedContent;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.cache.ContentMetadata;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.cache.ContentMetadataMutations;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.cache.DefaultContentMetadata;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;
import com.mbridge.msdk.playercommon.exoplayer2.util.AtomicFile;
import com.mbridge.msdk.playercommon.exoplayer2.util.ReusableBufferedOutputStream;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;
import java.io.BufferedInputStream;
import java.io.Closeable;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.security.spec.AlgorithmParameterSpec;
import java.util.Collection;
import java.util.HashMap;
import java.util.Random;
import java.util.Set;
import javax.crypto.Cipher;
import javax.crypto.CipherInputStream;
import javax.crypto.CipherOutputStream;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

class CachedContentIndex {
    public static final String FILE_NAME = "cached_content_index.exi";
    private static final int FLAG_ENCRYPTED_INDEX = 1;
    private static final int VERSION = 2;
    private final AtomicFile atomicFile;
    private ReusableBufferedOutputStream bufferedOutputStream;
    private boolean changed;
    private final Cipher cipher;
    private final boolean encrypt;
    private final SparseArray<String> idToKey;
    private final HashMap<String, CachedContent> keyToContent;
    private final SecretKeySpec secretKeySpec;

    public CachedContentIndex(File file) {
        this(file, null);
    }

    public CachedContentIndex(File file, byte[] arrby) {
        boolean bl = arrby != null;
        this(file, arrby, bl);
    }

    public CachedContentIndex(File file, byte[] arrby, boolean bl) {
        block5 : {
            this.encrypt = bl;
            boolean bl2 = true;
            if (arrby != null) {
                void var5_7;
                if (arrby.length != 16) {
                    bl2 = false;
                }
                Assertions.checkArgument((boolean)bl2);
                try {
                    this.cipher = CachedContentIndex.getCipher();
                    this.secretKeySpec = new SecretKeySpec(arrby, "AES");
                    break block5;
                }
                catch (NoSuchPaddingException noSuchPaddingException) {
                }
                catch (NoSuchAlgorithmException noSuchAlgorithmException) {
                    // empty catch block
                }
                throw new IllegalStateException((Throwable)var5_7);
            }
            Assertions.checkState((boolean)(bl ^ true));
            this.cipher = null;
            this.secretKeySpec = null;
        }
        this.keyToContent = new HashMap();
        this.idToKey = new SparseArray();
        this.atomicFile = new AtomicFile(new File(file, FILE_NAME));
    }

    private void add(CachedContent cachedContent) {
        this.keyToContent.put((Object)cachedContent.key, (Object)cachedContent);
        this.idToKey.put(cachedContent.id, (Object)cachedContent.key);
    }

    private CachedContent addNew(String string2) {
        CachedContent cachedContent = new CachedContent(CachedContentIndex.getNewId(this.idToKey), string2);
        this.add(cachedContent);
        this.changed = true;
        return cachedContent;
    }

    /*
     * Exception decompiling
     */
    private static Cipher getCipher() throws NoSuchPaddingException, NoSuchAlgorithmException {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl10.1 : LDC : trying to set 0 previously set to 1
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

    public static int getNewId(SparseArray<String> sparseArray) {
        int n2 = sparseArray.size();
        int n3 = n2 == 0 ? 0 : 1 + sparseArray.keyAt(n2 - 1);
        if (n3 < 0) {
            int n4;
            for (n4 = 0; n4 < n2 && n4 == sparseArray.keyAt(n4); ++n4) {
            }
            n3 = n4;
        }
        return n3;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    private boolean readFile() {
        block15 : {
            block14 : {
                block16 : {
                    block18 : {
                        block17 : {
                            block13 : {
                                var1_1 = null;
                                var2_2 = new BufferedInputStream(this.atomicFile.openRead());
                                var3_3 = new DataInputStream((InputStream)var2_2);
                                var5_4 = var3_3.readInt();
                                if (var5_4 < 0 || var5_4 > 2) ** GOTO lbl28
                                if ((1 & var3_3.readInt()) == 0) ** GOTO lbl22
                                var13_5 = this.cipher;
                                if (var13_5 != null) break block13;
                                Util.closeQuietly((Closeable)var3_3);
                                return false;
                            }
                            var14_6 = new byte[16];
                            var3_3.readFully(var14_6);
                            var15_7 = new IvParameterSpec(var14_6);
                            try {
                                this.cipher.init(2, (Key)this.secretKeySpec, (AlgorithmParameterSpec)var15_7);
                            }
                            catch (InvalidAlgorithmParameterException var16_9) {
                                throw new IllegalStateException((Throwable)var16_8);
                            }
                            catch (InvalidKeyException var16_10) {
                                throw new IllegalStateException((Throwable)var16_8);
                            }
                            var3_3 = new DataInputStream((InputStream)new CipherInputStream((InputStream)var2_2, this.cipher));
                            break block17;
lbl22: // 1 sources:
                            if (this.encrypt) {
                                this.changed = true;
                            }
                        }
                        var6_11 = var3_3.readInt();
                        var8_13 = 0;
                        break block18;
lbl28: // 1 sources:
                        Util.closeQuietly((Closeable)var3_3);
                        return false;
                        catch (Throwable var4_19) {
                            // empty catch block
                            break block14;
                        }
                        catch (IOException v0) {
                            // empty catch block
                            break block15;
                        }
                    }
                    for (var7_12 = 0; var7_12 < var6_11; var8_13 += var9_14.headerHashCode((int)var5_4), ++var7_12) {
                        var9_14 = CachedContent.readFromStream((int)var5_4, (DataInputStream)var3_3);
                        this.add(var9_14);
                    }
                    try {
                        var10_15 = var3_3.readInt();
                        var11_16 = var3_3.read();
                        var12_17 = var11_16 == -1;
                        if (var10_15 != var8_13 || !var12_17) break block16;
                    }
                    catch (Throwable var4_18) {
                        var1_1 = var3_3;
                        break block14;
                    }
                    catch (IOException v0) {
                        var1_1 = var3_3;
                        break block15;
                    }
                    Util.closeQuietly((Closeable)var3_3);
                    return true;
                }
                Util.closeQuietly((Closeable)var3_3);
                return false;
            }
            if (var1_1 == null) throw var4_20;
            Util.closeQuietly(var1_1);
            throw var4_20;
        }
        if (var1_1 == null) return false;
        Util.closeQuietly(var1_1);
        return false;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    private void writeFile() throws Cache.CacheException {
        Throwable throwable;
        DataOutputStream dataOutputStream;
        block14 : {
            IOException iOException;
            void var18_10;
            dataOutputStream = null;
            OutputStream outputStream = this.atomicFile.startWrite();
            ReusableBufferedOutputStream reusableBufferedOutputStream = this.bufferedOutputStream;
            dataOutputStream = null;
            if (reusableBufferedOutputStream == null) {
                this.bufferedOutputStream = new ReusableBufferedOutputStream(outputStream);
            } else {
                reusableBufferedOutputStream.reset(outputStream);
            }
            DataOutputStream dataOutputStream2 = new DataOutputStream((OutputStream)this.bufferedOutputStream);
            try {
                dataOutputStream2.writeInt(2);
                boolean bl = this.encrypt;
                int n2 = 0;
                int n3 = bl ? 1 : 0;
                dataOutputStream2.writeInt(n3);
                if (this.encrypt) {
                    byte[] arrby = new byte[16];
                    new Random().nextBytes(arrby);
                    dataOutputStream2.write(arrby);
                    IvParameterSpec ivParameterSpec = new IvParameterSpec(arrby);
                    this.cipher.init(1, (Key)this.secretKeySpec, (AlgorithmParameterSpec)ivParameterSpec);
                    dataOutputStream2.flush();
                    dataOutputStream2 = new DataOutputStream((OutputStream)new CipherOutputStream((OutputStream)this.bufferedOutputStream, this.cipher));
                }
                dataOutputStream2.writeInt(this.keyToContent.size());
                for (CachedContent cachedContent : this.keyToContent.values()) {
                    cachedContent.writeToStream(dataOutputStream2);
                    n2 += cachedContent.headerHashCode(2);
                }
                dataOutputStream2.writeInt(n2);
                this.atomicFile.endWrite((OutputStream)dataOutputStream2);
            }
            catch (Throwable throwable2) {
                DataOutputStream dataOutputStream3 = dataOutputStream2;
                throwable = throwable2;
                dataOutputStream = dataOutputStream3;
                break block14;
            }
            catch (IOException iOException2) {
                DataOutputStream dataOutputStream4 = dataOutputStream2;
                iOException = iOException2;
                dataOutputStream = dataOutputStream4;
                throw new Cache.CacheException(iOException);
            }
            Util.closeQuietly(null);
            return;
            catch (InvalidAlgorithmParameterException invalidAlgorithmParameterException) {
                throw new IllegalStateException((Throwable)var18_10);
            }
            catch (InvalidKeyException invalidKeyException) {
                throw new IllegalStateException((Throwable)var18_10);
            }
            catch (Throwable throwable3) {
                break block14;
            }
            catch (IOException iOException3) {
                // empty catch block
            }
            {
                throw new Cache.CacheException(iOException);
            }
        }
        Util.closeQuietly(dataOutputStream);
        throw throwable;
    }

    public void applyContentMetadataMutations(String string2, ContentMetadataMutations contentMetadataMutations) {
        if (this.getOrAdd(string2).applyMetadataMutations(contentMetadataMutations)) {
            this.changed = true;
        }
    }

    public int assignIdForKey(String string2) {
        return this.getOrAdd((String)string2).id;
    }

    public CachedContent get(String string2) {
        return (CachedContent)this.keyToContent.get((Object)string2);
    }

    public Collection<CachedContent> getAll() {
        return this.keyToContent.values();
    }

    public ContentMetadata getContentMetadata(String string2) {
        CachedContent cachedContent = this.get(string2);
        if (cachedContent != null) {
            return cachedContent.getMetadata();
        }
        return DefaultContentMetadata.EMPTY;
    }

    public String getKeyForId(int n2) {
        return (String)this.idToKey.get(n2);
    }

    public Set<String> getKeys() {
        return this.keyToContent.keySet();
    }

    public CachedContent getOrAdd(String string2) {
        CachedContent cachedContent = (CachedContent)this.keyToContent.get((Object)string2);
        if (cachedContent == null) {
            cachedContent = this.addNew(string2);
        }
        return cachedContent;
    }

    public void load() {
        Assertions.checkState((boolean)(true ^ this.changed));
        if (!this.readFile()) {
            this.atomicFile.delete();
            this.keyToContent.clear();
            this.idToKey.clear();
        }
    }

    public void maybeRemove(String string2) {
        CachedContent cachedContent = (CachedContent)this.keyToContent.get((Object)string2);
        if (cachedContent != null && cachedContent.isEmpty() && !cachedContent.isLocked()) {
            this.keyToContent.remove((Object)string2);
            this.idToKey.remove(cachedContent.id);
            this.changed = true;
        }
    }

    public void removeEmpty() {
        int n2 = this.keyToContent.size();
        Object[] arrobject = new String[n2];
        this.keyToContent.keySet().toArray(arrobject);
        for (int i2 = 0; i2 < n2; ++i2) {
            this.maybeRemove((String)arrobject[i2]);
        }
    }

    public void store() throws Cache.CacheException {
        if (!this.changed) {
            return;
        }
        this.writeFile();
        this.changed = false;
    }
}

