/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.ContentResolver
 *  android.content.Context
 *  android.content.res.AssetFileDescriptor
 *  android.media.ApplicationMediaCapabilities
 *  android.media.ApplicationMediaCapabilities$Builder
 *  android.net.Uri
 *  android.os.Bundle
 *  android.os.Parcelable
 *  com.applovin.exoplayer2.k.e
 *  com.applovin.exoplayer2.k.j
 *  java.io.FileDescriptor
 *  java.io.FileInputStream
 *  java.io.FileNotFoundException
 *  java.io.IOException
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.nio.channels.FileChannel
 */
package com.applovin.exoplayer2.k;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.media.ApplicationMediaCapabilities;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import com.applovin.exoplayer2.k.e;
import com.applovin.exoplayer2.k.j;
import com.applovin.exoplayer2.k.l;
import com.applovin.exoplayer2.l.ai;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.channels.FileChannel;

public final class f
extends e {
    private final ContentResolver a;
    private Uri b;
    private AssetFileDescriptor c;
    private FileInputStream d;
    private long e;
    private boolean f;

    public f(Context context) {
        super(false);
        this.a = context.getContentResolver();
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    public int a(byte[] var1_1, int var2_2, int var3_3) throws b {
        block5 : {
            if (var3_3 == 0) {
                return 0;
            }
            var4_4 = this.e;
            if (var4_4 == 0L) {
                return -1;
            }
            if (var4_4 == -1L) ** GOTO lbl10
            var6_5 = var3_3;
            try {
                var3_3 = (int)Math.min((long)var4_4, (long)var6_5);
lbl10: // 2 sources:
                var9_6 = ai.a(this.d).read(var1_1, var2_2, var3_3);
                if (var9_6 == -1) {
                    return -1;
                }
                var10_7 = this.e;
                if (var10_7 == -1L) break block5;
            }
            catch (IOException var8_8) {
                throw new b(var8_8, 2000);
            }
            this.e = var10_7 - (long)var9_6;
        }
        this.a(var9_6);
        return var9_6;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    public long a(l var1_1) throws b {
        block14 : {
            block13 : {
                block12 : {
                    var2_2 = 2000;
                    this.b = var5_3 = var1_1.a;
                    this.b(var1_1);
                    if ("content".equals((Object)var1_1.a.getScheme())) {
                        var6_4 = new Bundle();
                        if (ai.a >= 31) {
                            a.a(var6_4);
                        }
                        var7_5 = this.a.openTypedAssetFileDescriptor(var5_3, "*/*", var6_4);
                    } else {
                        var7_5 = this.a.openAssetFileDescriptor(var5_3, "r");
                    }
                    this.c = var7_5;
                    if (var7_5 == null) ** GOTO lbl45
                    var8_6 = var7_5.getLength();
                    this.d = var10_7 = new FileInputStream(var7_5.getFileDescriptor());
                    if (var8_6 != -1L) {
                        if (var1_1.g > var8_6) throw new b(null, 2008);
                    }
                    if ((var13_9 = var10_7.skip((var11_8 = var7_5.getStartOffset()) + var1_1.g) - var11_8) != var1_1.g) throw new b(null, 2008);
                    if (var8_6 != -1L) break block12;
                    var15_10 = var10_7.getChannel();
                    var16_11 = var15_10.size();
                    if (var16_11 == 0L) {
                        this.e = -1L;
                    } else {
                        this.e = var22_12 = var16_11 - var15_10.position();
                        if (var22_12 < 0L) throw new b(null, 2008);
                    }
                    break block13;
                }
                var24_13 = var8_6 - var13_9;
                this.e = var24_13;
                if (var24_13 < 0L) break block14;
            }
            if (var1_1.h != -1L) {
                var18_14 = this.e;
                var20_15 = var18_14 == -1L ? var1_1.h : Math.min((long)var18_14, (long)var1_1.h);
                this.e = var20_15;
            }
            this.f = true;
            this.c(var1_1);
            if (var1_1.h == -1L) return this.e;
            return var1_1.h;
        }
        try {
            throw new b(null, 2008);
lbl45: // 1 sources:
            var26_16 = new StringBuilder();
            var26_16.append("Could not open file descriptor for: ");
            var26_16.append((Object)var5_3);
            throw new b(new IOException(var26_16.toString()), var2_2);
        }
        catch (IOException var4_17) {
            if (var4_17 instanceof FileNotFoundException == false) throw new b(var4_17, var2_2);
            var2_2 = 2005;
            throw new b(var4_17, var2_2);
        }
        catch (b var3_18) {
            throw var3_18;
        }
    }

    public Uri a() {
        return this.b;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    public void c() throws b {
        Throwable throwable4222;
        Throwable throwable22222;
        block14 : {
            Throwable throwable32222;
            block13 : {
                block12 : {
                    this.b = null;
                    FileInputStream fileInputStream = this.d;
                    if (fileInputStream == null) break block12;
                    fileInputStream.close();
                }
                this.d = null;
                AssetFileDescriptor assetFileDescriptor = this.c;
                if (assetFileDescriptor == null) break block13;
                assetFileDescriptor.close();
            }
            this.c = null;
            if (!this.f) return;
            this.f = false;
            this.d();
            return;
            {
                catch (Throwable throwable32222) {
                }
                catch (IOException iOException) {}
                {
                    throw new b(iOException, 2000);
                }
            }
            this.c = null;
            if (!this.f) throw throwable32222;
            this.f = false;
            this.d();
            throw throwable32222;
            {
                catch (Throwable throwable4222) {
                }
                catch (IOException iOException) {}
                {
                    throw new b(iOException, 2000);
                }
            }
            this.d = null;
            AssetFileDescriptor assetFileDescriptor = this.c;
            if (assetFileDescriptor == null) break block14;
            assetFileDescriptor.close();
        }
        this.c = null;
        if (!this.f) throw throwable4222;
        this.f = false;
        this.d();
        throw throwable4222;
        {
            catch (Throwable throwable22222) {
            }
            catch (IOException iOException) {}
            {
                throw new b(iOException, 2000);
            }
        }
        this.c = null;
        if (!this.f) throw throwable22222;
        this.f = false;
        this.d();
        throw throwable22222;
    }

    private static final class a {
        public static void a(Bundle bundle) {
            bundle.putParcelable("android.provider.extra.MEDIA_CAPABILITIES", (Parcelable)new ApplicationMediaCapabilities.Builder().addSupportedVideoMimeType("video/hevc").addSupportedHdrType("android.media.feature.hdr.dolby_vision").addSupportedHdrType("android.media.feature.hdr.hdr10").addSupportedHdrType("android.media.feature.hdr.hdr10_plus").addSupportedHdrType("android.media.feature.hdr.hlg").build());
        }
    }

    public static class b
    extends j {
        public b(IOException iOException, int n2) {
            super((Throwable)iOException, n2);
        }
    }

}

