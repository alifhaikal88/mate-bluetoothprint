/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.media.DeniedByServerException
 *  android.media.MediaCrypto
 *  android.media.MediaCryptoException
 *  android.media.MediaDrm
 *  android.media.MediaDrm$KeyRequest
 *  android.media.MediaDrm$OnEventListener
 *  android.media.MediaDrm$ProvisionRequest
 *  android.media.MediaDrmException
 *  android.media.NotProvisionedException
 *  android.media.UnsupportedSchemeException
 *  android.text.TextUtils
 *  com.applovin.exoplayer2.c.b
 *  com.applovin.exoplayer2.common.base.Charsets
 *  com.applovin.exoplayer2.d.a
 *  com.applovin.exoplayer2.d.e
 *  com.applovin.exoplayer2.d.e$a
 *  com.applovin.exoplayer2.d.k
 *  com.applovin.exoplayer2.d.m
 *  com.applovin.exoplayer2.d.m$a
 *  com.applovin.exoplayer2.d.m$b
 *  com.applovin.exoplayer2.d.m$c
 *  com.applovin.exoplayer2.d.m$d
 *  com.applovin.exoplayer2.d.n
 *  com.applovin.exoplayer2.d.o$
 *  com.applovin.exoplayer2.d.o$$ExternalSyntheticLambda0
 *  com.applovin.exoplayer2.d.o$$ExternalSyntheticLambda1
 *  com.applovin.exoplayer2.d.t
 *  com.applovin.exoplayer2.e.g.h
 *  com.applovin.exoplayer2.h
 *  com.applovin.exoplayer2.l.a
 *  com.applovin.exoplayer2.l.ai
 *  com.applovin.exoplayer2.l.q
 *  com.applovin.exoplayer2.l.y
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.nio.ByteBuffer
 *  java.nio.ByteOrder
 *  java.nio.charset.Charset
 *  java.util.HashMap
 *  java.util.List
 *  java.util.Map
 *  java.util.UUID
 */
package com.applovin.exoplayer2.d;

import android.media.DeniedByServerException;
import android.media.MediaCrypto;
import android.media.MediaCryptoException;
import android.media.MediaDrm;
import android.media.MediaDrmException;
import android.media.NotProvisionedException;
import android.media.UnsupportedSchemeException;
import android.text.TextUtils;
import com.applovin.exoplayer2.c.b;
import com.applovin.exoplayer2.common.base.Charsets;
import com.applovin.exoplayer2.d.e;
import com.applovin.exoplayer2.d.k;
import com.applovin.exoplayer2.d.m;
import com.applovin.exoplayer2.d.n;
import com.applovin.exoplayer2.d.o$;
import com.applovin.exoplayer2.d.t;
import com.applovin.exoplayer2.h;
import com.applovin.exoplayer2.l.ai;
import com.applovin.exoplayer2.l.q;
import com.applovin.exoplayer2.l.y;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

public final class o
implements m {
    public static final m.c a = $ExternalSyntheticLambda1.INSTANCE;
    private final UUID b;
    private final MediaDrm c;
    private int d;

    public static /* synthetic */ m $r8$lambda$6atr8ZxrBCPYtZ7OeGo8xonInPg(UUID uUID) {
        return o.c(uUID);
    }

    public static /* synthetic */ void $r8$lambda$MHIuXbH6Dhv1oHQBcMk4SRHiZrk(o o2, m.b b2, MediaDrm mediaDrm, byte[] arrby, int n2, int n3, byte[] arrby2) {
        o2.a(b2, mediaDrm, arrby, n2, n3, arrby2);
    }

    private o(UUID uUID) throws UnsupportedSchemeException {
        MediaDrm mediaDrm;
        com.applovin.exoplayer2.l.a.b((Object)uUID);
        com.applovin.exoplayer2.l.a.a((boolean)(true ^ h.b.equals((Object)uUID)), (Object)"Use C.CLEARKEY_UUID instead");
        this.b = uUID;
        this.c = mediaDrm = new MediaDrm(o.b(uUID));
        this.d = 1;
        if (h.d.equals((Object)uUID) && o.e()) {
            o.a(mediaDrm);
        }
    }

    private static e.a a(UUID uUID, List<e.a> list) {
        if (!h.d.equals((Object)uUID)) {
            return (e.a)list.get(0);
        }
        if (ai.a >= 28 && list.size() > 1) {
            e.a a2;
            boolean bl;
            int n2;
            block8 : {
                a2 = (e.a)list.get(0);
                n2 = 0;
                for (int i2 = 0; i2 < list.size(); ++i2) {
                    e.a a3 = (e.a)list.get(i2);
                    byte[] arrby = (byte[])com.applovin.exoplayer2.l.a.b((Object)a3.d);
                    if (ai.a((Object)a3.c, (Object)a2.c) && ai.a((Object)a3.b, (Object)a2.b) && com.applovin.exoplayer2.e.g.h.a((byte[])arrby)) {
                        n2 += arrby.length;
                        continue;
                    }
                    bl = false;
                    break block8;
                }
                bl = true;
            }
            if (bl) {
                byte[] arrby = new byte[n2];
                int n3 = 0;
                for (int i3 = 0; i3 < list.size(); ++i3) {
                    byte[] arrby2 = (byte[])com.applovin.exoplayer2.l.a.b((Object)((e.a)list.get((int)i3)).d);
                    int n4 = arrby2.length;
                    System.arraycopy((Object)arrby2, (int)0, (Object)arrby, (int)n3, (int)n4);
                    n3 += n4;
                }
                return a2.a(arrby);
            }
        }
        for (int i4 = 0; i4 < list.size(); ++i4) {
            e.a a4 = (e.a)list.get(i4);
            int n5 = com.applovin.exoplayer2.e.g.h.c((byte[])((byte[])com.applovin.exoplayer2.l.a.b((Object)a4.d)));
            if (ai.a < 23 && n5 == 0) {
                return a4;
            }
            if (ai.a < 23 || n5 != 1) continue;
            return a4;
        }
        return (e.a)list.get(0);
    }

    public static o a(UUID uUID) throws t {
        try {
            o o2 = new o(uUID);
            return o2;
        }
        catch (Exception exception) {
            throw new t(2, exception);
        }
        catch (UnsupportedSchemeException unsupportedSchemeException) {
            throw new t(1, (Exception)((Object)unsupportedSchemeException));
        }
    }

    private static String a(UUID uUID, String string2) {
        if (ai.a < 26 && h.c.equals((Object)uUID) && ("video/mp4".equals((Object)string2) || "audio/mp4".equals((Object)string2))) {
            return "cenc";
        }
        return string2;
    }

    private static void a(MediaDrm mediaDrm) {
        mediaDrm.setPropertyString("securityLevel", "L3");
    }

    private /* synthetic */ void a(m.b b2, MediaDrm mediaDrm, byte[] arrby, int n2, int n3, byte[] arrby2) {
        b2.a((m)this, arrby, n2, n3, arrby2);
    }

    private static byte[] a(UUID uUID, byte[] arrby) {
        byte[] arrby2;
        if (h.e.equals((Object)uUID)) {
            byte[] arrby3 = com.applovin.exoplayer2.e.g.h.a((byte[])arrby, (UUID)uUID);
            if (arrby3 != null) {
                arrby = arrby3;
            }
            arrby = com.applovin.exoplayer2.e.g.h.a((UUID)h.e, (byte[])o.f(arrby));
        }
        if ((ai.a < 23 && h.d.equals((Object)uUID) || h.e.equals((Object)uUID) && "Amazon".equals((Object)ai.c) && ("AFTB".equals((Object)ai.d) || "AFTS".equals((Object)ai.d) || "AFTM".equals((Object)ai.d) || "AFTT".equals((Object)ai.d))) && (arrby2 = com.applovin.exoplayer2.e.g.h.a((byte[])arrby, (UUID)uUID)) != null) {
            return arrby2;
        }
        return arrby;
    }

    private static UUID b(UUID uUID) {
        if (ai.a < 27 && h.c.equals((Object)uUID)) {
            uUID = h.b;
        }
        return uUID;
    }

    private static byte[] b(UUID uUID, byte[] arrby) {
        if (h.c.equals((Object)uUID)) {
            return com.applovin.exoplayer2.d.a.a((byte[])arrby);
        }
        return arrby;
    }

    private static /* synthetic */ m c(UUID uUID) {
        try {
            o o2 = o.a(uUID);
            return o2;
        }
        catch (t t2) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Failed to instantiate a FrameworkMediaDrm for uuid: ");
            stringBuilder.append((Object)uUID);
            stringBuilder.append(".");
            q.d((String)"FrameworkMediaDrm", (String)stringBuilder.toString());
            return new k();
        }
    }

    private static boolean e() {
        return "ASUS_Z00AD".equals((Object)ai.d);
    }

    private static byte[] f(byte[] arrby) {
        y y2 = new y(arrby);
        int n2 = y2.r();
        short s2 = y2.l();
        short s3 = y2.l();
        if (s2 == 1 && s3 == 1) {
            String string2 = y2.a((int)y2.l(), Charsets.UTF_16LE);
            if (string2.contains((CharSequence)"<LA_URL>")) {
                return arrby;
            }
            int n3 = string2.indexOf("</DATA>");
            if (n3 == -1) {
                q.c((String)"FrameworkMediaDrm", (String)"Could not find the </DATA> tag. Skipping LA_URL workaround.");
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string2.substring(0, n3));
            stringBuilder.append("<LA_URL>https://x</LA_URL>");
            stringBuilder.append(string2.substring(n3));
            String string3 = stringBuilder.toString();
            int n4 = n2 + 52;
            ByteBuffer byteBuffer = ByteBuffer.allocate((int)n4);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            byteBuffer.putInt(n4);
            byteBuffer.putShort(s2);
            byteBuffer.putShort(s3);
            byteBuffer.putShort((short)(2 * string3.length()));
            byteBuffer.put(string3.getBytes(Charsets.UTF_16LE));
            return byteBuffer.array();
        }
        q.b((String)"FrameworkMediaDrm", (String)"Unexpected record count or type. Skipping LA_URL workaround.");
        return arrby;
    }

    public m.a a(byte[] arrby, List<e.a> list, int n2, HashMap<String, String> hashMap) throws NotProvisionedException {
        String string2;
        byte[] arrby2;
        e.a a2 = null;
        if (list != null) {
            a2 = o.a(this.b, list);
            byte[] arrby3 = o.a(this.b, (byte[])com.applovin.exoplayer2.l.a.b((Object)a2.d));
            String string3 = o.a(this.b, a2.c);
            arrby2 = arrby3;
            string2 = string3;
        } else {
            arrby2 = null;
            string2 = null;
        }
        MediaDrm.KeyRequest keyRequest = this.c.getKeyRequest(arrby, arrby2, string2, n2, hashMap);
        byte[] arrby4 = o.b(this.b, keyRequest.getData());
        String string4 = keyRequest.getDefaultUrl();
        if ("https://x".equals((Object)string4)) {
            string4 = "";
        }
        if (TextUtils.isEmpty((CharSequence)string4) && a2 != null && !TextUtils.isEmpty((CharSequence)a2.b)) {
            string4 = a2.b;
        }
        int n3 = ai.a >= 23 ? keyRequest.getRequestType() : Integer.MIN_VALUE;
        return new m.a(arrby4, string4, n3);
    }

    public String a(String string2) {
        return this.c.getPropertyString(string2);
    }

    public void a(m.b b2) {
        MediaDrm mediaDrm = this.c;
        $ExternalSyntheticLambda0 externalSyntheticLambda0 = b2 == null ? null : new $ExternalSyntheticLambda0(this, b2);
        mediaDrm.setOnEventListener(externalSyntheticLambda0);
    }

    public void a(byte[] arrby) {
        this.c.closeSession(arrby);
    }

    public boolean a(byte[] arrby, String string2) {
        MediaCrypto mediaCrypto;
        if (ai.a >= 31) {
            return a.a(this.c, string2);
        }
        try {
            mediaCrypto = new MediaCrypto(this.b, arrby);
        }
        catch (MediaCryptoException mediaCryptoException) {
            return true;
        }
        try {
            boolean bl = mediaCrypto.requiresSecureDecoderComponent(string2);
            return bl;
        }
        finally {
            mediaCrypto.release();
        }
    }

    public byte[] a() throws MediaDrmException {
        return this.c.openSession();
    }

    public byte[] a(byte[] arrby, byte[] arrby2) throws NotProvisionedException, DeniedByServerException {
        if (h.c.equals((Object)this.b)) {
            arrby2 = com.applovin.exoplayer2.d.a.b((byte[])arrby2);
        }
        return this.c.provideKeyResponse(arrby, arrby2);
    }

    public m.d b() {
        MediaDrm.ProvisionRequest provisionRequest = this.c.getProvisionRequest();
        return new m.d(provisionRequest.getData(), provisionRequest.getDefaultUrl());
    }

    public void b(byte[] arrby) throws DeniedByServerException {
        this.c.provideProvisionResponse(arrby);
    }

    public void b(byte[] arrby, byte[] arrby2) {
        this.c.restoreKeys(arrby, arrby2);
    }

    public Map<String, String> c(byte[] arrby) {
        return this.c.queryKeyStatus(arrby);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void c() {
        o o2 = this;
        synchronized (o2) {
            int n2;
            this.d = n2 = -1 + this.d;
            if (n2 == 0) {
                this.c.release();
            }
            return;
        }
    }

    public int d() {
        return 2;
    }

    public /* synthetic */ b d(byte[] arrby) throws MediaCryptoException {
        return this.e(arrby);
    }

    public n e(byte[] arrby) throws MediaCryptoException {
        boolean bl = ai.a < 21 && h.d.equals((Object)this.b) && "L3".equals((Object)this.a("securityLevel"));
        return new n(o.b(this.b), arrby, bl);
    }

    private static class a {
        public static boolean a(MediaDrm mediaDrm, String string2) {
            return mediaDrm.requiresSecureDecoder(string2);
        }
    }

}

