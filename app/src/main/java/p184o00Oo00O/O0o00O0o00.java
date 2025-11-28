package p184o00Oo00O;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.view.Choreographer;
import android.view.Display;
import android.view.Surface;
import android.view.WindowManager;
import androidx.annotation.DoNotInline;
import com.google.android.exoplayer2.video.PlaceholderSurface;
import p232o0ooo0oo.AbstractC6447O0oo0O0oo0;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;

/* renamed from: o00Oɝo00Oඉɝ.O0o00ŬO0o00̹Ŭ, reason: invalid class name */
/* loaded from: classes4.dex */
public final class O0o00O0o00 {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public Surface f16298O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public float f16299O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public float f16300O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public float f16301O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public float f16302O0Oo0O0Oo0;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public int f16303O0OooO0Ooo;

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public long f16304O0o00O0o00;

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public long f16305O0o0OO0o0O;

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public long f16306O0o0oO0o0o;

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public long f16307O0oO0O0oO0;

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public long f16308O0oOOO0oOO;

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    public long f16309O0oOoO0oOo;

    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters */
    public long f16310O0oo0O0oo0;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public boolean f16311oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final O000oO000o f16312oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final p184o00Oo00O.O000oO000o f16313oOooOoOooO = new p184o00Oo00O.O000oO000o();

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final InterfaceC6172oOooooOooo f16314oOooooOooo;

    /* renamed from: o00Oɝo00Oඉɝ.O0o00ŬO0o00̹Ŭ$O000oŠO000o͗Š, reason: invalid class name */
    public static final class O000oO000o implements Choreographer.FrameCallback, Handler.Callback {

        /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
        public static final O000oO000o f16315O0Oo0O0Oo0 = new O000oO000o();

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public final Handler f16316O000oO000o;

        /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
        public final HandlerThread f16317O00ooO00oo;

        /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
        public Choreographer f16318O0O0oO0O0o;

        /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
        public int f16319O0OOoO0OOo;

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public volatile long f16320oOOoooOOoo = -9223372036854775807L;

        public O000oO000o() {
            HandlerThread handlerThread = new HandlerThread("ExoPlayer:FrameReleaseChoreographer");
            this.f16317O00ooO00oo = handlerThread;
            handlerThread.start();
            Handler handlerM17599OOOoOOOo = AbstractC6462OooOoOooOo.m17599OOOoOOOo(handlerThread.getLooper(), this);
            this.f16316O000oO000o = handlerM17599OOOoOOOo;
            handlerM17599OOOoOOOo.sendEmptyMessage(0);
        }

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public static O000oO000o m16248oOOoooOOoo() {
            return f16315O0Oo0O0Oo0;
        }

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public void m16249O000oO000o() {
            this.f16316O000oO000o.sendEmptyMessage(2);
        }

        /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
        public final void m16250O00ooO00oo() {
            Choreographer choreographer = this.f16318O0O0oO0O0o;
            if (choreographer != null) {
                int i = this.f16319O0OOoO0OOo - 1;
                this.f16319O0OOoO0OOo = i;
                if (i == 0) {
                    choreographer.removeFrameCallback(this);
                    this.f16320oOOoooOOoo = -9223372036854775807L;
                }
            }
        }

        @Override // android.view.Choreographer.FrameCallback
        public void doFrame(long j) {
            this.f16320oOOoooOOoo = j;
            ((Choreographer) AbstractC6466oOooOoOooO.m17693O000oO000o(this.f16318O0O0oO0O0o)).postFrameCallbackDelayed(this, 500L);
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i = message.what;
            if (i == 0) {
                m16251oOoOoOoO();
                return true;
            }
            if (i == 1) {
                m16253oOooooOooo();
                return true;
            }
            if (i != 2) {
                return false;
            }
            m16250O00ooO00oo();
            return true;
        }

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public final void m16251oOoOoOoO() {
            try {
                this.f16318O0O0oO0O0o = Choreographer.getInstance();
            } catch (RuntimeException e) {
                AbstractC6447O0oo0O0oo0.m17411O0OooO0Ooo("VideoFrameReleaseHelper", "Vsync sampling disabled due to platform error", e);
            }
        }

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public void m16252oOooOoOooO() {
            this.f16316O000oO000o.sendEmptyMessage(1);
        }

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final void m16253oOooooOooo() {
            Choreographer choreographer = this.f16318O0O0oO0O0o;
            if (choreographer != null) {
                int i = this.f16319O0OOoO0OOo + 1;
                this.f16319O0OOoO0OOo = i;
                if (i == 1) {
                    choreographer.postFrameCallback(this);
                }
            }
        }
    }

    /* renamed from: o00Oɝo00Oඉɝ.O0o00ŬO0o00̹Ŭ$oOooOęoOooOၑę, reason: invalid class name and case insensitive filesystem */
    public static final class C6171oOooOoOooO {
        @DoNotInline
        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public static void m16259oOooOoOooO(Surface surface, float f) {
            try {
                surface.setFrameRate(f, f == 0.0f ? 0 : 1);
            } catch (IllegalStateException e) {
                AbstractC6447O0oo0O0oo0.m17412oOOoooOOoo("VideoFrameReleaseHelper", "Failed to call Surface.setFrameRate", e);
            }
        }
    }

    /* renamed from: o00Oɝo00Oඉɝ.O0o00ŬO0o00̹Ŭ$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public interface InterfaceC6172oOooooOooo {

        /* renamed from: o00Oɝo00Oඉɝ.O0o00ŬO0o00̹Ŭ$oOoooĚoOoooюĚ$oOooOęoOooOၑę, reason: invalid class name */
        public interface oOooOoOooO {
            /* renamed from: oOooOęoOooOၑę */
            void mo16229oOooOoOooO(Display display);
        }

        /* renamed from: oOooOęoOooOၑę */
        void mo16256oOooOoOooO();

        /* renamed from: oOoooĚoOoooюĚ */
        void mo16257oOooooOooo(oOooOoOooO oooooooooo);
    }

    public O0o00O0o00(Context context) {
        InterfaceC6172oOooooOooo interfaceC6172oOooooOoooM16231O00ooO00oo = m16231O00ooO00oo(context);
        this.f16314oOooooOooo = interfaceC6172oOooooOoooM16231O00ooO00oo;
        this.f16312oOoOoOoO = interfaceC6172oOooooOoooM16231O00ooO00oo != null ? O000oO000o.m16248oOOoooOOoo() : null;
        this.f16304O0o00O0o00 = -9223372036854775807L;
        this.f16305O0o0OO0o0O = -9223372036854775807L;
        this.f16299O00ooO00oo = -1.0f;
        this.f16302O0Oo0O0Oo0 = 1.0f;
        this.f16303O0OooO0Ooo = 0;
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static long m16230O000oO000o(long j, long j2, long j3) {
        long j4;
        long j5 = j2 + (((j - j2) / j3) * j3);
        if (j <= j5) {
            j4 = j5 - j3;
        } else {
            long j6 = j3 + j5;
            j4 = j5;
            j5 = j6;
        }
        return j5 - j < j - j4 ? j5 : j4;
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static InterfaceC6172oOooooOooo m16231O00ooO00oo(Context context) {
        if (context != null) {
            Context applicationContext = context.getApplicationContext();
            interfaceC6172oOooooOoooM16254oOOoooOOoo = AbstractC6462OooOoOooOo.f17702oOooOoOooO >= 17 ? oOOoooOOoo.m16254oOOoooOOoo(applicationContext) : null;
            if (interfaceC6172oOooooOoooM16254oOOoooOOoo == null) {
                return oOoOoOoO.m16258oOoOoOoO(applicationContext);
            }
        }
        return interfaceC6172oOooooOoooM16254oOOoooOOoo;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static boolean m16232oOoOoOoO(long j, long j2) {
        return Math.abs(j - j2) <= 20000000;
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public void m16234O0O0oO0O0o(float f) {
        this.f16299O00ooO00oo = f;
        this.f16313oOooOoOooO.m16171O0O0oO0O0o();
        m16244O0oo0O0oo0();
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public void m16235O0OOoO0OOo(long j) {
        long j2 = this.f16307O0oO0O0oO0;
        if (j2 != -1) {
            this.f16309O0oOoO0oOo = j2;
            this.f16310O0oo0O0oo0 = this.f16308O0oOOO0oOO;
        }
        this.f16306O0o0oO0o0o++;
        this.f16313oOooOoOooO.m16170O00ooO00oo(j * 1000);
        m16244O0oo0O0oo0();
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public void m16236O0Oo0O0Oo0(float f) {
        this.f16302O0Oo0O0Oo0 = f;
        m16241O0oO0O0oO0();
        m16245O0ooO0oo(false);
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public void m16237O0OooO0Ooo() {
        m16241O0oO0O0oO0();
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public void m16238O0o00O0o00() {
        this.f16311oOOoooOOoo = true;
        m16241O0oO0O0oO0();
        if (this.f16314oOooooOooo != null) {
            ((O000oO000o) AbstractC6466oOooOoOooO.m17693O000oO000o(this.f16312oOoOoOoO)).m16252oOooOoOooO();
            this.f16314oOooooOooo.mo16257oOooooOooo(new InterfaceC6172oOooooOooo.oOooOoOooO() { // from class: o00Oɝo00Oඉɝ.O0OooūO0Oooېū
                @Override // p184o00Oo00O.O0o00O0o00.InterfaceC6172oOooooOooo.oOooOoOooO
                /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
                public final void mo16229oOooOoOooO(Display display) {
                    this.f16297oOooOoOooO.m16243O0oOoO0oOo(display);
                }
            });
        }
        m16245O0ooO0oo(false);
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public void m16239O0o0OO0o0O() {
        this.f16311oOOoooOOoo = false;
        InterfaceC6172oOooooOooo interfaceC6172oOooooOooo = this.f16314oOooooOooo;
        if (interfaceC6172oOooooOooo != null) {
            interfaceC6172oOooooOooo.mo16256oOooOoOooO();
            ((O000oO000o) AbstractC6466oOooOoOooO.m17693O000oO000o(this.f16312oOoOoOoO)).m16249O000oO000o();
        }
        m16246oOOoooOOoo();
    }

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public void m16240O0o0oO0o0o(Surface surface) {
        if (surface instanceof PlaceholderSurface) {
            surface = null;
        }
        if (this.f16298O000oO000o == surface) {
            return;
        }
        m16246oOOoooOOoo();
        this.f16298O000oO000o = surface;
        m16245O0ooO0oo(true);
    }

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public final void m16241O0oO0O0oO0() {
        this.f16306O0o0oO0o0o = 0L;
        this.f16309O0oOoO0oOo = -1L;
        this.f16307O0oO0O0oO0 = -1L;
    }

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public void m16242O0oOOO0oOO(int i) {
        if (this.f16303O0OooO0Ooo == i) {
            return;
        }
        this.f16303O0OooO0Ooo = i;
        m16245O0ooO0oo(true);
    }

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    public final void m16243O0oOoO0oOo(Display display) {
        if (display != null) {
            long refreshRate = (long) (1.0E9d / display.getRefreshRate());
            this.f16304O0o00O0o00 = refreshRate;
            this.f16305O0o0OO0o0O = (refreshRate * 80) / 100;
        } else {
            AbstractC6447O0oo0O0oo0.m17410O0Oo0O0Oo0("VideoFrameReleaseHelper", "Unable to query display refresh rate");
            this.f16304O0o00O0o00 = -9223372036854775807L;
            this.f16305O0o0OO0o0O = -9223372036854775807L;
        }
    }

    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters */
    public final void m16244O0oo0O0oo0() {
        if (AbstractC6462OooOoOooOo.f17702oOooOoOooO < 30 || this.f16298O000oO000o == null) {
            return;
        }
        float fM16175oOooooOooo = this.f16313oOooOoOooO.m16169O000oO000o() ? this.f16313oOooOoOooO.m16175oOooooOooo() : this.f16299O00ooO00oo;
        float f = this.f16300O0O0oO0O0o;
        if (fM16175oOooooOooo == f) {
            return;
        }
        if (fM16175oOooooOooo != -1.0f && f != -1.0f) {
            if (Math.abs(fM16175oOooooOooo - this.f16300O0O0oO0O0o) < ((!this.f16313oOooOoOooO.m16169O000oO000o() || this.f16313oOooOoOooO.m16172oOOoooOOoo() < 5000000000L) ? 1.0f : 0.02f)) {
                return;
            }
        } else if (fM16175oOooooOooo == -1.0f && this.f16313oOooOoOooO.m16173oOoOoOoO() < 30) {
            return;
        }
        this.f16300O0O0oO0O0o = fM16175oOooooOooo;
        m16245O0ooO0oo(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0021  */
    /* renamed from: O0ooŵO0ooॷŵ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m16245O0ooO0oo(boolean r4) {
        /*
            r3 = this;
            int r0 = p232o0ooo0oo.AbstractC6462OooOoOooOo.f17702oOooOoOooO
            r1 = 30
            if (r0 < r1) goto L30
            android.view.Surface r0 = r3.f16298O000oO000o
            if (r0 == 0) goto L30
            int r1 = r3.f16303O0OooO0Ooo
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r1 != r2) goto L11
            goto L30
        L11:
            boolean r1 = r3.f16311oOOoooOOoo
            if (r1 == 0) goto L21
            float r1 = r3.f16300O0O0oO0O0o
            r2 = -1082130432(0xffffffffbf800000, float:-1.0)
            int r2 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r2 == 0) goto L21
            float r2 = r3.f16302O0Oo0O0Oo0
            float r1 = r1 * r2
            goto L22
        L21:
            r1 = 0
        L22:
            if (r4 != 0) goto L2b
            float r4 = r3.f16301O0OOoO0OOo
            int r4 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r4 != 0) goto L2b
            goto L30
        L2b:
            r3.f16301O0OOoO0OOo = r1
            p184o00Oo00O.O0o00O0o00.C6171oOooOoOooO.m16259oOooOoOooO(r0, r1)
        L30:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p184o00Oo00O.O0o00O0o00.m16245O0ooO0oo(boolean):void");
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final void m16246oOOoooOOoo() {
        Surface surface;
        if (AbstractC6462OooOoOooOo.f17702oOooOoOooO < 30 || (surface = this.f16298O000oO000o) == null || this.f16303O0OooO0Ooo == Integer.MIN_VALUE || this.f16301O0OOoO0OOo == 0.0f) {
            return;
        }
        this.f16301O0OOoO0OOo = 0.0f;
        C6171oOooOoOooO.m16259oOooOoOooO(surface, 0.0f);
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public long m16247oOooooOooo(long j) {
        long j2;
        if (this.f16309O0oOoO0oOo == -1 || !this.f16313oOooOoOooO.m16169O000oO000o()) {
            j2 = j;
        } else {
            long jM16174oOooOoOooO = this.f16310O0oo0O0oo0 + ((long) ((this.f16313oOooOoOooO.m16174oOooOoOooO() * (this.f16306O0o0oO0o0o - this.f16309O0oOoO0oOo)) / this.f16302O0Oo0O0Oo0));
            if (m16232oOoOoOoO(j, jM16174oOooOoOooO)) {
                j2 = jM16174oOooOoOooO;
            } else {
                m16241O0oO0O0oO0();
                j2 = j;
            }
        }
        this.f16307O0oO0O0oO0 = this.f16306O0o0oO0o0o;
        this.f16308O0oOOO0oOO = j2;
        O000oO000o o000oO000o = this.f16312oOoOoOoO;
        if (o000oO000o != null && this.f16304O0o00O0o00 != -9223372036854775807L) {
            long j3 = o000oO000o.f16320oOOoooOOoo;
            if (j3 != -9223372036854775807L) {
                return m16230O000oO000o(j2, j3, this.f16304O0o00O0o00) - this.f16305O0o0OO0o0O;
            }
        }
        return j2;
    }

    /* renamed from: o00Oɝo00Oඉɝ.O0o00ŬO0o00̹Ŭ$oOoOŞoOoO๓Ş, reason: invalid class name */
    public static final class oOoOoOoO implements InterfaceC6172oOooooOooo {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final WindowManager f16323oOooOoOooO;

        public oOoOoOoO(WindowManager windowManager) {
            this.f16323oOooOoOooO = windowManager;
        }

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public static InterfaceC6172oOooooOooo m16258oOoOoOoO(Context context) {
            WindowManager windowManager = (WindowManager) context.getSystemService("window");
            if (windowManager != null) {
                return new oOoOoOoO(windowManager);
            }
            return null;
        }

        @Override // p184o00Oo00O.O0o00O0o00.InterfaceC6172oOooooOooo
        /* renamed from: oOoooĚoOoooюĚ */
        public void mo16257oOooooOooo(InterfaceC6172oOooooOooo.oOooOoOooO oooooooooo) {
            oooooooooo.mo16229oOooOoOooO(this.f16323oOooOoOooO.getDefaultDisplay());
        }

        @Override // p184o00Oo00O.O0o00O0o00.InterfaceC6172oOooooOooo
        /* renamed from: oOooOęoOooOၑę */
        public void mo16256oOooOoOooO() {
        }
    }

    /* renamed from: o00Oɝo00Oඉɝ.O0o00ŬO0o00̹Ŭ$oOOooşoOOooವş, reason: invalid class name */
    public static final class oOOoooOOoo implements InterfaceC6172oOooooOooo, DisplayManager.DisplayListener {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final DisplayManager f16321oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public InterfaceC6172oOooooOooo.oOooOoOooO f16322oOooooOooo;

        public oOOoooOOoo(DisplayManager displayManager) {
            this.f16321oOooOoOooO = displayManager;
        }

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public static InterfaceC6172oOooooOooo m16254oOOoooOOoo(Context context) {
            DisplayManager displayManager = (DisplayManager) context.getSystemService("display");
            if (displayManager != null) {
                return new oOOoooOOoo(displayManager);
            }
            return null;
        }

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public final Display m16255oOoOoOoO() {
            return this.f16321oOooOoOooO.getDisplay(0);
        }

        @Override // p184o00Oo00O.O0o00O0o00.InterfaceC6172oOooooOooo
        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public void mo16256oOooOoOooO() {
            this.f16321oOooOoOooO.unregisterDisplayListener(this);
            this.f16322oOooooOooo = null;
        }

        @Override // p184o00Oo00O.O0o00O0o00.InterfaceC6172oOooooOooo
        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public void mo16257oOooooOooo(InterfaceC6172oOooooOooo.oOooOoOooO oooooooooo) {
            this.f16322oOooooOooo = oooooooooo;
            this.f16321oOooOoOooO.registerDisplayListener(this, AbstractC6462OooOoOooOo.m17600OOo0OOo0());
            oooooooooo.mo16229oOooOoOooO(m16255oOoOoOoO());
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayChanged(int i) {
            InterfaceC6172oOooooOooo.oOooOoOooO oooooooooo = this.f16322oOooooOooo;
            if (oooooooooo == null || i != 0) {
                return;
            }
            oooooooooo.mo16229oOooOoOooO(m16255oOoOoOoO());
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayAdded(int i) {
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayRemoved(int i) {
        }
    }
}
