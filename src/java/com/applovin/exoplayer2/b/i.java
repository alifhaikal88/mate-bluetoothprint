/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.media.AudioTimestamp
 *  android.media.AudioTrack
 *  com.applovin.exoplayer2.l.ai
 *  java.lang.IllegalStateException
 *  java.lang.Object
 *  java.lang.System
 */
package com.applovin.exoplayer2.b;

import android.media.AudioTimestamp;
import android.media.AudioTrack;
import com.applovin.exoplayer2.l.ai;

final class i {
    private final a a;
    private int b;
    private long c;
    private long d;
    private long e;
    private long f;

    public i(AudioTrack audioTrack) {
        if (ai.a >= 19) {
            this.a = new a(audioTrack);
            this.d();
            return;
        }
        this.a = null;
        this.a(3);
    }

    private void a(int n2) {
        this.b = n2;
        if (n2 != 0) {
            if (n2 != 1) {
                if (n2 != 2 && n2 != 3) {
                    if (n2 == 4) {
                        this.d = 500000L;
                        return;
                    }
                    throw new IllegalStateException();
                }
                this.d = 10000000L;
                return;
            }
            this.d = 10000L;
            return;
        }
        this.e = 0L;
        this.f = -1L;
        this.c = System.nanoTime() / 1000L;
        this.d = 10000L;
    }

    public void a() {
        this.a(4);
    }

    public boolean a(long l2) {
        boolean bl;
        block14 : {
            boolean bl2;
            block16 : {
                block17 : {
                    block15 : {
                        a a2 = this.a;
                        bl = false;
                        if (a2 == null) break block14;
                        if (l2 - this.e < this.d) {
                            return false;
                        }
                        this.e = l2;
                        bl2 = a2.a();
                        int n2 = this.b;
                        if (n2 == 0) break block15;
                        if (n2 != 1) {
                            if (n2 != 2) {
                                if (n2 != 3) {
                                    if (n2 != 4) {
                                        throw new IllegalStateException();
                                    }
                                } else if (bl2) {
                                    this.d();
                                }
                            } else if (!bl2) {
                                this.d();
                            }
                        } else if (bl2) {
                            if (this.a.c() > this.f) {
                                this.a(2);
                            }
                        } else {
                            this.d();
                        }
                        break block16;
                    }
                    if (!bl2) break block17;
                    long l3 = this.a.b() LCMP this.c;
                    bl = false;
                    if (l3 < 0) break block14;
                    this.f = this.a.c();
                    this.a(1);
                    break block16;
                }
                if (l2 - this.c > 500000L) {
                    this.a(3);
                }
            }
            bl = bl2;
        }
        return bl;
    }

    public void b() {
        if (this.b == 4) {
            this.d();
        }
    }

    public boolean c() {
        return this.b == 2;
    }

    public void d() {
        if (this.a != null) {
            this.a(0);
        }
    }

    public long e() {
        a a2 = this.a;
        if (a2 != null) {
            return a2.b();
        }
        return -9223372036854775807L;
    }

    public long f() {
        a a2 = this.a;
        if (a2 != null) {
            return a2.c();
        }
        return -1L;
    }

    private static final class a {
        private final AudioTrack a;
        private final AudioTimestamp b;
        private long c;
        private long d;
        private long e;

        public a(AudioTrack audioTrack) {
            this.a = audioTrack;
            this.b = new AudioTimestamp();
        }

        public boolean a() {
            boolean bl = this.a.getTimestamp(this.b);
            if (bl) {
                long l2 = this.b.framePosition;
                if (this.d > l2) {
                    this.c = 1L + this.c;
                }
                this.d = l2;
                this.e = l2 + (this.c << 32);
            }
            return bl;
        }

        public long b() {
            return this.b.nanoTime / 1000L;
        }

        public long c() {
            return this.e;
        }
    }

}

