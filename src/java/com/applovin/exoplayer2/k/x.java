/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.content.res.AssetFileDescriptor
 *  android.content.res.Resources
 *  android.content.res.Resources$NotFoundException
 *  android.net.Uri
 *  android.text.TextUtils
 *  com.applovin.exoplayer2.k.e
 *  com.applovin.exoplayer2.k.j
 *  java.io.EOFException
 *  java.io.FileDescriptor
 *  java.io.FileInputStream
 *  java.io.IOException
 *  java.io.InputStream
 *  java.lang.CharSequence
 *  java.lang.Integer
 *  java.lang.Math
 *  java.lang.NumberFormatException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.nio.channels.FileChannel
 *  java.util.List
 */
package com.applovin.exoplayer2.k;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.net.Uri;
import android.text.TextUtils;
import com.applovin.exoplayer2.k.e;
import com.applovin.exoplayer2.k.j;
import com.applovin.exoplayer2.k.l;
import com.applovin.exoplayer2.l.ai;
import java.io.EOFException;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.FileChannel;
import java.util.List;

public final class x
extends e {
    private final Resources a;
    private final String b;
    private Uri c;
    private AssetFileDescriptor d;
    private InputStream e;
    private long f;
    private boolean g;

    public x(Context context) {
        super(false);
        this.a = context.getResources();
        this.b = context.getPackageName();
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    public int a(byte[] var1_1, int var2_2, int var3_3) throws a {
        block5 : {
            if (var3_3 == 0) {
                return 0;
            }
            var4_4 = this.f;
            if (var4_4 == 0L) {
                return -1;
            }
            if (var4_4 == -1L) ** GOTO lbl10
            var6_5 = var3_3;
            try {
                var3_3 = (int)Math.min((long)var4_4, (long)var6_5);
lbl10: // 2 sources:
                var9_6 = ai.a(this.e).read(var1_1, var2_2, var3_3);
                if (var9_6 != -1) break block5;
                if (this.f != -1L) throw new a("End of stream reached having not read sufficient data.", new EOFException(), 2000);
                return -1;
            }
            catch (IOException var8_8) {
                throw new a(null, var8_8, 2000);
            }
        }
        var10_7 = this.f;
        if (var10_7 != -1L) {
            this.f = var10_7 - (long)var9_6;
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
    public long a(l var1_1) throws a {
        block18 : {
            block17 : {
                this.c = var2_2 = var1_1.a;
                if (!(TextUtils.equals((CharSequence)"rawresource", (CharSequence)var2_2.getScheme()) || TextUtils.equals((CharSequence)"android.resource", (CharSequence)var2_2.getScheme()) && var2_2.getPathSegments().size() == 1 && com.applovin.exoplayer2.l.a.b(var2_2.getLastPathSegment()).matches("\\d+"))) {
                    if (TextUtils.equals((CharSequence)"android.resource", (CharSequence)var2_2.getScheme()) == false) throw new a("URI must either use scheme rawresource or android.resource", null, 1004);
                    var27_3 = com.applovin.exoplayer2.l.a.b(var2_2.getPath());
                    if (var27_3.startsWith("/")) {
                        var27_3 = var27_3.substring(1);
                    }
                    var28_4 = var2_2.getHost();
                    var29_5 = new StringBuilder();
                    if (TextUtils.isEmpty((CharSequence)var28_4)) {
                        var33_6 = "";
                    } else {
                        var30_7 = new StringBuilder();
                        var30_7.append(var28_4);
                        var30_7.append(":");
                        var33_6 = var30_7.toString();
                    }
                    var29_5.append(var33_6);
                    var29_5.append(var27_3);
                    var36_8 = var29_5.toString();
                    var3_9 = this.a.getIdentifier(var36_8, "raw", this.b);
                    if (var3_9 == 0) throw new a("Resource not found.", null, 2005);
                } else {
                    var3_9 = Integer.parseInt((String)com.applovin.exoplayer2.l.a.b(var2_2.getLastPathSegment()));
                }
                this.b(var1_1);
                try {}
                catch (Resources.NotFoundException var4_23) {
                    throw new a(null, var4_23, 2005);
                }
                this.d = var5_10 = this.a.openRawResourceFd(var3_9);
                if (var5_10 == null) {
                    var6_22 = new StringBuilder();
                    var6_22.append("Resource is compressed: ");
                    var6_22.append((Object)var2_2);
                    throw new a(var6_22.toString(), null, 2000);
                }
                var9_11 = var5_10.getLength();
                var11_12 = new FileInputStream(var5_10.getFileDescriptor());
                this.e = var11_12;
                if (var9_11 == -1L) ** GOTO lbl40
                if (var1_1.g > var9_11) throw new a(null, null, 2008);
lbl40: // 2 sources:
                if ((var16_14 = var11_12.skip((var14_13 = var5_10.getStartOffset()) + var1_1.g) - var14_13) != var1_1.g) throw new a(null, null, 2008);
                if (var9_11 != -1L) break block17;
                var18_15 = var11_12.getChannel();
                if (var18_15.size() == 0L) {
                    this.f = -1L;
                }
                this.f = var19_16 = var18_15.size() - var18_15.position();
                if (var19_16 < 0L) throw new a(null, null, 2008);
            }
            var25_17 = var9_11 - var16_14;
            this.f = var25_17;
            if (var25_17 < 0L) break block18;
            if (var1_1.h != -1L) {
                var21_18 = this.f;
                var23_19 = var21_18 == -1L ? var1_1.h : Math.min((long)var21_18, (long)var1_1.h);
                this.f = var23_19;
            }
            this.g = true;
            this.c(var1_1);
            if (var1_1.h == -1L) return this.f;
            return var1_1.h;
        }
        try {
            throw new j(2008);
        }
        catch (IOException var13_20) {
            throw new a(null, var13_20, 2000);
        }
        catch (a var12_21) {
            throw var12_21;
        }
        catch (NumberFormatException v0) {
            throw new a("Resource identifier must be an integer.", null, 1004);
        }
    }

    public Uri a() {
        return this.c;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    public void c() throws a {
        Throwable throwable4222;
        Throwable throwable22222;
        block14 : {
            Throwable throwable32222;
            block13 : {
                block12 : {
                    this.c = null;
                    InputStream inputStream = this.e;
                    if (inputStream == null) break block12;
                    inputStream.close();
                }
                this.e = null;
                AssetFileDescriptor assetFileDescriptor = this.d;
                if (assetFileDescriptor == null) break block13;
                assetFileDescriptor.close();
            }
            this.d = null;
            if (!this.g) return;
            this.g = false;
            this.d();
            return;
            {
                catch (Throwable throwable32222) {
                }
                catch (IOException iOException) {}
                {
                    throw new a(null, iOException, 2000);
                }
            }
            this.d = null;
            if (!this.g) throw throwable32222;
            this.g = false;
            this.d();
            throw throwable32222;
            {
                catch (Throwable throwable4222) {
                }
                catch (IOException iOException) {}
                {
                    throw new a(null, iOException, 2000);
                }
            }
            this.e = null;
            AssetFileDescriptor assetFileDescriptor = this.d;
            if (assetFileDescriptor == null) break block14;
            assetFileDescriptor.close();
        }
        this.d = null;
        if (!this.g) throw throwable4222;
        this.g = false;
        this.d();
        throw throwable4222;
        {
            catch (Throwable throwable22222) {
            }
            catch (IOException iOException) {}
            {
                throw new a(null, iOException, 2000);
            }
        }
        this.d = null;
        if (!this.g) throw throwable22222;
        this.g = false;
        this.d();
        throw throwable22222;
    }

    public static class a
    extends j {
        public a(String string, Throwable throwable, int n2) {
            super(string, throwable, n2);
        }
    }

}

