package p239oO00oO00;

import android.graphics.SurfaceTexture;
import android.media.MediaFormat;
import android.opengl.GLES20;
import android.opengl.Matrix;
import com.google.android.exoplayer2.C4857o0o0o0o0;
import com.google.android.exoplayer2.util.GlUtil;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;
import p184o00Oo00O.O0Oo0O0Oo0;
import p232o0ooo0oo.AbstractC6447O0oo0O0oo0;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;
import p232o0ooo0oo.C6458OoOooOoOoo;

/* renamed from: oO00ɟoO00ගɟ.O0OOoŨO0OOoચŨ, reason: invalid class name */
/* loaded from: classes4.dex */
public final class O0OOoO0OOo implements O0Oo0O0Oo0, InterfaceC6478oOooOoOooO {

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public int f17818O0o0OO0o0O;

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public SurfaceTexture f17819O0o0oO0o0o;

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    public byte[] f17822O0oOoO0oOo;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final AtomicBoolean f17823oOOoooOOoo = new AtomicBoolean();

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final AtomicBoolean f17811O000oO000o = new AtomicBoolean(true);

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final O00ooO00oo f17812O00ooO00oo = new O00ooO00oo();

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final oOoOoOoO f17813O0O0oO0O0o = new oOoOoOoO();

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public final C6458OoOooOoOoo f17814O0OOoO0OOo = new C6458OoOooOoOoo();

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public final C6458OoOooOoOoo f17815O0Oo0O0Oo0 = new C6458OoOooOoOoo();

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public final float[] f17816O0OooO0Ooo = new float[16];

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public final float[] f17817O0o00O0o00 = new float[16];

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public volatile int f17820O0oO0O0oO0 = 0;

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public int f17821O0oOOO0oOO = -1;

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public void m17807O000oO000o(int i) {
        this.f17820O0oO0O0oO0 = i;
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final void m17808O00ooO00oo(byte[] bArr, int i, long j) {
        byte[] bArr2 = this.f17822O0oOoO0oOo;
        int i2 = this.f17821O0oOOO0oOO;
        this.f17822O0oOoO0oOo = bArr;
        if (i == -1) {
            i = this.f17820O0oO0O0oO0;
        }
        this.f17821O0oOOO0oOO = i;
        if (i2 == i && Arrays.equals(bArr2, this.f17822O0oOoO0oOo)) {
            return;
        }
        byte[] bArr3 = this.f17822O0oOoO0oOo;
        oOOoooOOoo ooooooooooM17796oOooOoOooO = bArr3 != null ? O000oO000o.m17796oOooOoOooO(bArr3, this.f17821O0oOOO0oOO) : null;
        if (ooooooooooM17796oOooOoOooO == null || !O00ooO00oo.m17798oOoOoOoO(ooooooooooM17796oOooOoOooO)) {
            ooooooooooM17796oOooOoOooO = oOOoooOOoo.m17812oOooooOooo(this.f17821O0oOOO0oOO);
        }
        this.f17815O0Oo0O0Oo0.m17570oOooOoOooO(j, ooooooooooM17796oOooOoOooO);
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public SurfaceTexture m17809oOOoooOOoo() {
        try {
            GLES20.glClearColor(0.5f, 0.5f, 0.5f, 1.0f);
            GlUtil.m10136oOooooOooo();
            this.f17812O00ooO00oo.m17801oOooooOooo();
            GlUtil.m10136oOooooOooo();
            this.f17818O0o0OO0o0O = GlUtil.m10128O00ooO00oo();
        } catch (GlUtil.GlException e) {
            AbstractC6447O0oo0O0oo0.m17412oOOoooOOoo("SceneRenderer", "Failed to initialize the renderer", e);
        }
        SurfaceTexture surfaceTexture = new SurfaceTexture(this.f17818O0o0OO0o0O);
        this.f17819O0o0oO0o0o = surfaceTexture;
        surfaceTexture.setOnFrameAvailableListener(new SurfaceTexture.OnFrameAvailableListener() { // from class: oO00ɟoO00ගɟ.O0O0oŦO0O0oࢼŦ
            @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
            public final void onFrameAvailable(SurfaceTexture surfaceTexture2) {
                this.f17810oOOoooOOoo.f17823oOOoooOOoo.set(true);
            }
        });
        return this.f17819O0o0oO0o0o;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public void m17810oOoOoOoO(float[] fArr, boolean z) {
        GLES20.glClear(16384);
        try {
            GlUtil.m10136oOooooOooo();
        } catch (GlUtil.GlException e) {
            AbstractC6447O0oo0O0oo0.m17412oOOoooOOoo("SceneRenderer", "Failed to draw a frame", e);
        }
        if (this.f17823oOOoooOOoo.compareAndSet(true, false)) {
            ((SurfaceTexture) AbstractC6466oOooOoOooO.m17693O000oO000o(this.f17819O0o0oO0o0o)).updateTexImage();
            try {
                GlUtil.m10136oOooooOooo();
            } catch (GlUtil.GlException e2) {
                AbstractC6447O0oo0O0oo0.m17412oOOoooOOoo("SceneRenderer", "Failed to draw a frame", e2);
            }
            if (this.f17811O000oO000o.compareAndSet(true, false)) {
                GlUtil.m10132O0OooO0Ooo(this.f17816O0OooO0Ooo);
            }
            long timestamp = this.f17819O0o0oO0o0o.getTimestamp();
            Long l = (Long) this.f17814O0OOoO0OOo.m17562O0O0oO0O0o(timestamp);
            if (l != null) {
                this.f17813O0O0oO0O0o.m17820oOoOoOoO(this.f17816O0OooO0Ooo, l.longValue());
            }
            oOOoooOOoo oooooooooo = (oOOoooOOoo) this.f17815O0Oo0O0Oo0.m17565O0OooO0Ooo(timestamp);
            if (oooooooooo != null) {
                this.f17812O00ooO00oo.m17799oOOoooOOoo(oooooooooo);
            }
        }
        Matrix.multiplyMM(this.f17817O0o00O0o00, 0, fArr, 0, this.f17816O0OooO0Ooo, 0);
        this.f17812O00ooO00oo.m17800oOooOoOooO(this.f17818O0o0OO0o0O, this.f17817O0o00O0o00, z);
    }

    @Override // p184o00Oo00O.O0Oo0O0Oo0
    /* renamed from: oOooOęoOooOၑę */
    public void mo9062oOooOoOooO(long j, long j2, C4857o0o0o0o0 c4857o0o0o0o0, MediaFormat mediaFormat) {
        this.f17814O0OOoO0OOo.m17570oOooOoOooO(j2, Long.valueOf(j));
        m17808O00ooO00oo(c4857o0o0o0o0.f10930Oo0OoOo0Oo, c4857o0o0o0o0.f10931Oo0o0Oo0o0, j2);
    }

    @Override // p239oO00oO00.InterfaceC6478oOooOoOooO
    public void onCameraMotion(long j, float[] fArr) {
        this.f17813O0O0oO0O0o.m17818O000oO000o(j, fArr);
    }

    @Override // p239oO00oO00.InterfaceC6478oOooOoOooO
    public void onCameraMotionReset() {
        this.f17814O0OOoO0OOo.m17569oOoOoOoO();
        this.f17813O0O0oO0O0o.m17819oOOoooOOoo();
        this.f17811O000oO000o.set(true);
    }
}
