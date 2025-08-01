/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.Throwable
 */
package com.bykv.vk.openvk.component.video.a.d;

import com.bykv.vk.openvk.component.video.a.d.c;

public abstract class a
implements c {
    protected boolean a = false;
    private c.e b;
    private c.b c;
    private c.a d;
    private c.f e;
    private c.g f;
    private c.c g;
    private c.d h;

    public void a() {
        this.b = null;
        this.d = null;
        this.c = null;
        this.e = null;
        this.f = null;
        this.g = null;
        this.h = null;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    protected final void a(int n2) {
        c.a a2 = this.d;
        if (a2 == null) return;
        try {
            a2.a(this, n2);
            return;
        }
        catch (Throwable throwable) {
            com.bykv.vk.openvk.component.video.api.f.c.c("AbstractMediaPlayer", "AbstractMediaPlayer.notifyOnBufferingUpdate error: ", throwable);
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    protected final void a(int n2, int n3, int n4, int n5) {
        c.g g2 = this.f;
        if (g2 == null) return;
        try {
            g2.a(this, n2, n3, n4, n5);
            return;
        }
        catch (Throwable throwable) {
            com.bykv.vk.openvk.component.video.api.f.c.c("AbstractMediaPlayer", "AbstractMediaPlayer.notifyOnVideoSizeChanged error: ", throwable);
        }
    }

    @Override
    public final void a(c.a a2) {
        this.d = a2;
    }

    @Override
    public final void a(c.b b2) {
        this.c = b2;
    }

    @Override
    public final void a(c.c c2) {
        this.g = c2;
    }

    @Override
    public final void a(c.d d2) {
        this.h = d2;
    }

    @Override
    public final void a(c.e e2) {
        this.b = e2;
    }

    @Override
    public final void a(c.f f2) {
        this.e = f2;
    }

    @Override
    public final void a(c.g g2) {
        this.f = g2;
    }

    @Override
    public void a(boolean bl) {
        this.a = bl;
    }

    protected final boolean a(int n2, int n3) {
        boolean bl;
        block3 : {
            c.c c2;
            try {
                c2 = this.g;
                bl = false;
                if (c2 == null) break block3;
            }
            catch (Throwable throwable) {
                com.bykv.vk.openvk.component.video.api.f.c.c("AbstractMediaPlayer", "AbstractMediaPlayer.notifyOnError error: ", throwable);
                return false;
            }
            boolean bl2 = c2.a(this, n2, n3);
            bl = false;
            if (!bl2) break block3;
            bl = true;
        }
        return bl;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    protected final void b() {
        c.e e2 = this.b;
        if (e2 == null) return;
        try {
            e2.b(this);
            return;
        }
        catch (Throwable throwable) {
            com.bykv.vk.openvk.component.video.api.f.c.c("AbstractMediaPlayer", "AbstractMediaPlayer.notifyOnPrepared error: ", throwable);
        }
    }

    protected final boolean b(int n2, int n3) {
        boolean bl;
        block3 : {
            c.d d2;
            try {
                d2 = this.h;
                bl = false;
                if (d2 == null) break block3;
            }
            catch (Throwable throwable) {
                com.bykv.vk.openvk.component.video.api.f.c.c("AbstractMediaPlayer", "AbstractMediaPlayer.notifyOnInfo error: ", throwable);
                return false;
            }
            boolean bl2 = d2.b(this, n2, n3);
            bl = false;
            if (!bl2) break block3;
            bl = true;
        }
        return bl;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    protected final void c() {
        c.b b2 = this.c;
        if (b2 == null) return;
        try {
            b2.a(this);
            return;
        }
        catch (Throwable throwable) {
            com.bykv.vk.openvk.component.video.api.f.c.c("AbstractMediaPlayer", "AbstractMediaPlayer.notifyOnCompletion error: ", throwable);
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    protected final void d() {
        c.f f2 = this.e;
        if (f2 == null) return;
        try {
            f2.c(this);
            return;
        }
        catch (Throwable throwable) {
            com.bykv.vk.openvk.component.video.api.f.c.c("AbstractMediaPlayer", "AbstractMediaPlayer.notifyOnSeekComplete error: ", throwable);
        }
    }
}

