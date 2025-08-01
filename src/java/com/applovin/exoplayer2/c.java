/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.media.AudioAttributes
 *  android.media.AudioFocusRequest
 *  android.media.AudioFocusRequest$Builder
 *  android.media.AudioManager
 *  android.media.AudioManager$OnAudioFocusChangeListener
 *  android.os.Handler
 *  com.applovin.exoplayer2.c$a$
 *  com.applovin.exoplayer2.c$a$$ExternalSyntheticLambda0
 *  com.applovin.exoplayer2.l.ai
 *  com.applovin.exoplayer2.l.q
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 */
package com.applovin.exoplayer2;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Handler;
import com.applovin.exoplayer2.b.d;
import com.applovin.exoplayer2.c$a$;
import com.applovin.exoplayer2.l.ai;
import com.applovin.exoplayer2.l.q;

final class c {
    private final AudioManager a;
    private final a b;
    private b c;
    private d d;
    private int e;
    private int f;
    private float g = 1.0f;
    private AudioFocusRequest h;
    private boolean i;

    public c(Context context, Handler handler, b b2) {
        this.a = com.applovin.exoplayer2.l.a.b((AudioManager)context.getApplicationContext().getSystemService("audio"));
        this.c = b2;
        this.b = new a(handler);
        this.e = 0;
    }

    private boolean a(int n2) {
        int n3 = 1;
        if (n2 != n3) {
            if (this.f != n3) {
                return n3;
            }
            n3 = 0;
        }
        return n3;
    }

    private static int b(d d2) {
        if (d2 == null) {
            return 0;
        }
        switch (d2.d) {
            default: {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unidentified audio usage: ");
                stringBuilder.append(d2.d);
                q.c((String)"AudioFocusManager", (String)stringBuilder.toString());
                return 0;
            }
            case 16: {
                if (ai.a >= 19) {
                    return 4;
                }
                return 2;
            }
            case 11: {
                if (d2.b == 1) {
                    return 2;
                }
            }
            case 5: 
            case 6: 
            case 7: 
            case 8: 
            case 9: 
            case 10: 
            case 12: 
            case 13: {
                return 3;
            }
            case 3: {
                return 0;
            }
            case 2: 
            case 4: {
                return 2;
            }
            case 1: 
            case 14: {
                return 1;
            }
            case 0: 
        }
        q.c((String)"AudioFocusManager", (String)"Specify a proper usage in the audio attributes for audio focus handling. Using AUDIOFOCUS_GAIN by default.");
        return 1;
    }

    private void b(int n2) {
        if (this.e == n2) {
            return;
        }
        this.e = n2;
        float f2 = n2 == 3 ? 0.2f : 1.0f;
        if (this.g == f2) {
            return;
        }
        this.g = f2;
        b b2 = this.c;
        if (b2 != null) {
            b2.a(f2);
        }
    }

    private int c() {
        if (this.e == 1) {
            return 1;
        }
        int n2 = ai.a >= 26 ? this.f() : this.e();
        if (n2 == 1) {
            this.b(1);
            return 1;
        }
        this.b(0);
        return -1;
    }

    private void c(int n2) {
        if (n2 != -3 && n2 != -2) {
            if (n2 != -1) {
                if (n2 != 1) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Unknown focus change type: ");
                    stringBuilder.append(n2);
                    q.c((String)"AudioFocusManager", (String)stringBuilder.toString());
                    return;
                }
                this.b(1);
                this.d(1);
                return;
            }
            this.d(-1);
            this.d();
            return;
        }
        if (n2 != -2 && !this.i()) {
            this.b(3);
            return;
        }
        this.d(0);
        this.b(2);
    }

    private void d() {
        if (this.e == 0) {
            return;
        }
        if (ai.a >= 26) {
            this.h();
        } else {
            this.g();
        }
        this.b(0);
    }

    private void d(int n2) {
        b b2 = this.c;
        if (b2 != null) {
            b2.a(n2);
        }
    }

    private int e() {
        return this.a.requestAudioFocus((AudioManager.OnAudioFocusChangeListener)this.b, ai.g((int)com.applovin.exoplayer2.l.a.b(this.d).d), this.f);
    }

    private int f() {
        AudioFocusRequest audioFocusRequest = this.h;
        if (audioFocusRequest == null || this.i) {
            AudioFocusRequest.Builder builder = audioFocusRequest == null ? new AudioFocusRequest.Builder(this.f) : new AudioFocusRequest.Builder(this.h);
            boolean bl = this.i();
            this.h = builder.setAudioAttributes(com.applovin.exoplayer2.l.a.b(this.d).a()).setWillPauseWhenDucked(bl).setOnAudioFocusChangeListener((AudioManager.OnAudioFocusChangeListener)this.b).build();
            this.i = false;
        }
        return this.a.requestAudioFocus(this.h);
    }

    private void g() {
        this.a.abandonAudioFocus((AudioManager.OnAudioFocusChangeListener)this.b);
    }

    private void h() {
        AudioFocusRequest audioFocusRequest = this.h;
        if (audioFocusRequest != null) {
            this.a.abandonAudioFocusRequest(audioFocusRequest);
        }
    }

    private boolean i() {
        d d2 = this.d;
        return d2 != null && d2.b == 1;
    }

    public float a() {
        return this.g;
    }

    public int a(boolean bl, int n2) {
        boolean bl2 = this.a(n2);
        int n3 = -1;
        if (bl2) {
            this.d();
            if (bl) {
                n3 = 1;
            }
            return n3;
        }
        if (bl) {
            n3 = this.c();
        }
        return n3;
    }

    public void a(d d2) {
        if (!ai.a((Object)this.d, (Object)d2)) {
            this.d = d2;
            boolean bl = c.b(d2);
            this.f = bl;
            boolean bl2 = true;
            if (bl != bl2 && bl) {
                bl2 = false;
            }
            com.applovin.exoplayer2.l.a.a(bl2, (Object)"Automatic handling of audio focus is only available for USAGE_MEDIA and USAGE_GAME.");
        }
    }

    public void b() {
        this.c = null;
        this.d();
    }

    private class a
    implements AudioManager.OnAudioFocusChangeListener {
        private final Handler b;

        public static /* synthetic */ void $r8$lambda$U9Yuu2VuPlsGuIEXO0d9fdwv63s(a a2, int n2) {
            a2.a(n2);
        }

        public a(Handler handler) {
            this.b = handler;
        }

        private /* synthetic */ void a(int n2) {
            c.this.c(n2);
        }

        public void onAudioFocusChange(int n2) {
            this.b.post((Runnable)new a$$ExternalSyntheticLambda0(this, n2));
        }
    }

    public static interface b {
        public void a(float var1);

        public void a(int var1);
    }

}

