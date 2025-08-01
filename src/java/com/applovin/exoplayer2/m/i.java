/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.opengl.GLES20
 *  android.opengl.GLSurfaceView
 *  android.opengl.GLSurfaceView$Renderer
 *  java.lang.Deprecated
 *  java.lang.Object
 *  java.lang.String
 *  java.nio.Buffer
 *  java.nio.ByteBuffer
 *  java.nio.FloatBuffer
 *  java.util.concurrent.atomic.AtomicReference
 *  javax.microedition.khronos.egl.EGLConfig
 *  javax.microedition.khronos.opengles.GL10
 */
package com.applovin.exoplayer2.m;

import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import com.applovin.exoplayer2.l.n;
import com.applovin.exoplayer2.m.j;
import com.applovin.exoplayer2.m.k;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
import java.util.concurrent.atomic.AtomicReference;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

public final class i
extends GLSurfaceView
implements k {
    private final a a;

    @Deprecated
    public k getVideoDecoderOutputBufferRenderer() {
        return this;
    }

    protected void onMeasure(int n2, int n3) {
        if (!true) {
            this.setMeasuredDimension(0, 0);
            return;
        }
        super.onMeasure(n2, n3);
    }

    public void setOutputBuffer(j j2) {
        this.a.a(j2);
    }

    private static final class a
    implements GLSurfaceView.Renderer {
        private static final float[] a = new float[]{1.164f, 1.164f, 1.164f, 0.0f, -0.392f, 2.017f, 1.596f, -0.813f, 0.0f};
        private static final float[] b = new float[]{1.164f, 1.164f, 1.164f, 0.0f, -0.213f, 2.112f, 1.793f, -0.533f, 0.0f};
        private static final float[] c = new float[]{1.168f, 1.168f, 1.168f, 0.0f, -0.188f, 2.148f, 1.683f, -0.652f, 0.0f};
        private static final String[] d = new String[]{"y_tex", "u_tex", "v_tex"};
        private static final FloatBuffer e = n.a(new float[]{-1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f, -1.0f});
        private final GLSurfaceView f;
        private final int[] g;
        private final int[] h;
        private final int[] i;
        private final int[] j;
        private final AtomicReference<j> k;
        private final FloatBuffer[] l;
        private int m;
        private int n;
        private j o;

        private void a() {
            int[] arrn = this.g;
            GLES20.glGenTextures((int)3, (int[])arrn, (int)0);
            for (int i2 = 0; i2 < 3; ++i2) {
                GLES20.glUniform1i((int)GLES20.glGetUniformLocation((int)this.m, (String)d[i2]), (int)i2);
                GLES20.glActiveTexture((int)(33984 + i2));
                GLES20.glBindTexture((int)3553, (int)this.g[i2]);
                GLES20.glTexParameterf((int)3553, (int)10241, (float)9729.0f);
                GLES20.glTexParameterf((int)3553, (int)10240, (float)9729.0f);
                GLES20.glTexParameterf((int)3553, (int)10242, (float)33071.0f);
                GLES20.glTexParameterf((int)3553, (int)10243, (float)33071.0f);
            }
            n.b();
        }

        public void a(j j2) {
            j j3 = (j)((Object)this.k.getAndSet((Object)j2));
            if (j3 != null) {
                j3.f();
            }
            this.f.requestRender();
        }

        public void onDrawFrame(GL10 gL10) {
            int n2;
            j j2 = (j)((Object)this.k.getAndSet(null));
            if (j2 == null && this.o == null) {
                return;
            }
            if (j2 != null) {
                j j3 = this.o;
                if (j3 != null) {
                    j3.f();
                }
                this.o = j2;
            }
            j j4 = com.applovin.exoplayer2.l.a.b(this.o);
            float[] arrf = b;
            int n3 = j4.g;
            if (n3 != 1) {
                if (n3 == 3) {
                    arrf = c;
                }
            } else {
                arrf = a;
            }
            GLES20.glUniformMatrix3fv((int)this.n, (int)1, (boolean)false, (float[])arrf, (int)0);
            int[] arrn = com.applovin.exoplayer2.l.a.b(j4.f);
            ByteBuffer[] arrbyteBuffer = com.applovin.exoplayer2.l.a.b(j4.e);
            for (int i2 = 0; i2 < 3; ++i2) {
                int n4 = i2 == 0 ? j4.d : (1 + j4.d) / 2;
                int n5 = n4;
                GLES20.glActiveTexture((int)(33984 + i2));
                GLES20.glBindTexture((int)3553, (int)this.g[i2]);
                GLES20.glPixelStorei((int)3317, (int)1);
                GLES20.glTexImage2D((int)3553, (int)0, (int)6409, (int)arrn[i2], (int)n5, (int)0, (int)6409, (int)5121, (Buffer)arrbyteBuffer[i2]);
            }
            int[] arrn2 = new int[3];
            arrn2[0] = j4.c;
            arrn2[2] = n2 = (1 + arrn2[0]) / 2;
            arrn2[1] = n2;
            for (int i3 = 0; i3 < 3; ++i3) {
                if (this.i[i3] == arrn2[i3] && this.j[i3] == arrn[i3]) continue;
                boolean bl = arrn[i3] != 0;
                com.applovin.exoplayer2.l.a.b(bl);
                float f2 = (float)arrn2[i3] / (float)arrn[i3];
                this.l[i3] = n.a(new float[]{0.0f, 0.0f, 0.0f, 1.0f, f2, 0.0f, f2, 1.0f});
                GLES20.glVertexAttribPointer((int)this.h[i3], (int)2, (int)5126, (boolean)false, (int)0, (Buffer)this.l[i3]);
                this.i[i3] = arrn2[i3];
                this.j[i3] = arrn[i3];
            }
            GLES20.glClear((int)16384);
            GLES20.glDrawArrays((int)5, (int)0, (int)4);
            n.b();
        }

        public void onSurfaceChanged(GL10 gL10, int n2, int n3) {
            GLES20.glViewport((int)0, (int)0, (int)n2, (int)n3);
        }

        public void onSurfaceCreated(GL10 gL10, EGLConfig eGLConfig) {
            int n2;
            this.m = n2 = n.a("varying vec2 interp_tc_y;\nvarying vec2 interp_tc_u;\nvarying vec2 interp_tc_v;\nattribute vec4 in_pos;\nattribute vec2 in_tc_y;\nattribute vec2 in_tc_u;\nattribute vec2 in_tc_v;\nvoid main() {\n  gl_Position = in_pos;\n  interp_tc_y = in_tc_y;\n  interp_tc_u = in_tc_u;\n  interp_tc_v = in_tc_v;\n}\n", "precision mediump float;\nvarying vec2 interp_tc_y;\nvarying vec2 interp_tc_u;\nvarying vec2 interp_tc_v;\nuniform sampler2D y_tex;\nuniform sampler2D u_tex;\nuniform sampler2D v_tex;\nuniform mat3 mColorConversion;\nvoid main() {\n  vec3 yuv;\n  yuv.x = texture2D(y_tex, interp_tc_y).r - 0.0625;\n  yuv.y = texture2D(u_tex, interp_tc_u).r - 0.5;\n  yuv.z = texture2D(v_tex, interp_tc_v).r - 0.5;\n  gl_FragColor = vec4(mColorConversion * yuv, 1.0);\n}\n");
            GLES20.glUseProgram((int)n2);
            int n3 = GLES20.glGetAttribLocation((int)this.m, (String)"in_pos");
            GLES20.glEnableVertexAttribArray((int)n3);
            GLES20.glVertexAttribPointer((int)n3, (int)2, (int)5126, (boolean)false, (int)0, (Buffer)e);
            this.h[0] = GLES20.glGetAttribLocation((int)this.m, (String)"in_tc_y");
            GLES20.glEnableVertexAttribArray((int)this.h[0]);
            this.h[1] = GLES20.glGetAttribLocation((int)this.m, (String)"in_tc_u");
            GLES20.glEnableVertexAttribArray((int)this.h[1]);
            this.h[2] = GLES20.glGetAttribLocation((int)this.m, (String)"in_tc_v");
            GLES20.glEnableVertexAttribArray((int)this.h[2]);
            n.b();
            this.n = GLES20.glGetUniformLocation((int)this.m, (String)"mColorConversion");
            n.b();
            this.a();
            n.b();
        }
    }

}

