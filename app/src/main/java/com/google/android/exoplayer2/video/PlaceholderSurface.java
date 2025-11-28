package com.google.android.exoplayer2.video;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.view.Surface;
import androidx.annotation.RequiresApi;
import com.google.android.exoplayer2.util.GlUtil;
import p232o0ooo0oo.AbstractC6447O0oo0O0oo0;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;

@RequiresApi(17)
/* loaded from: classes4.dex */
public final class PlaceholderSurface extends Surface {

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public static int f12018O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public static boolean f12019O0OOoO0OOo;

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final HandlerThreadC4966oOooooOooo f12020O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public boolean f12021O00ooO00oo;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final boolean f12022oOOoooOOoo;

    /* renamed from: com.google.android.exoplayer2.video.PlaceholderSurface$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public static class HandlerThreadC4966oOooooOooo extends HandlerThread implements Handler.Callback {

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public Handler f12023O000oO000o;

        /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
        public Error f12024O00ooO00oo;

        /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
        public RuntimeException f12025O0O0oO0O0o;

        /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
        public PlaceholderSurface f12026O0OOoO0OOo;

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public com.google.android.exoplayer2.util.oOooOoOooO f12027oOOoooOOoo;

        public HandlerThreadC4966oOooooOooo() {
            super("ExoPlayer:PlaceholderSurface");
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i = message.what;
            try {
                if (i != 1) {
                    if (i != 2) {
                        return true;
                    }
                    try {
                        m10161oOOoooOOoo();
                    } finally {
                        try {
                            return true;
                        } finally {
                        }
                    }
                    return true;
                }
                try {
                    m10164oOooooOooo(message.arg1);
                    synchronized (this) {
                        notify();
                    }
                } catch (GlUtil.GlException e) {
                    AbstractC6447O0oo0O0oo0.m17412oOOoooOOoo("PlaceholderSurface", "Failed to initialize placeholder surface", e);
                    this.f12025O0O0oO0O0o = new IllegalStateException(e);
                    synchronized (this) {
                        notify();
                    }
                } catch (Error e2) {
                    AbstractC6447O0oo0O0oo0.m17412oOOoooOOoo("PlaceholderSurface", "Failed to initialize placeholder surface", e2);
                    this.f12024O00ooO00oo = e2;
                    synchronized (this) {
                        notify();
                    }
                } catch (RuntimeException e3) {
                    AbstractC6447O0oo0O0oo0.m17412oOOoooOOoo("PlaceholderSurface", "Failed to initialize placeholder surface", e3);
                    this.f12025O0O0oO0O0o = e3;
                    synchronized (this) {
                        notify();
                    }
                }
                return true;
            } catch (Throwable th) {
                synchronized (this) {
                    notify();
                    throw th;
                }
            }
        }

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final void m10161oOOoooOOoo() {
            AbstractC6466oOooOoOooO.m17693O000oO000o(this.f12027oOOoooOOoo);
            this.f12027oOOoooOOoo.m10144O0Oo0O0Oo0();
        }

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public void m10162oOoOoOoO() {
            AbstractC6466oOooOoOooO.m17693O000oO000o(this.f12023O000oO000o);
            this.f12023O000oO000o.sendEmptyMessage(2);
        }

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public PlaceholderSurface m10163oOooOoOooO(int i) {
            boolean z;
            start();
            this.f12023O000oO000o = new Handler(getLooper(), this);
            this.f12027oOOoooOOoo = new com.google.android.exoplayer2.util.oOooOoOooO(this.f12023O000oO000o);
            synchronized (this) {
                z = false;
                this.f12023O000oO000o.obtainMessage(1, i, 0).sendToTarget();
                while (this.f12026O0OOoO0OOo == null && this.f12025O0O0oO0O0o == null && this.f12024O00ooO00oo == null) {
                    try {
                        wait();
                    } catch (InterruptedException unused) {
                        z = true;
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
            RuntimeException runtimeException = this.f12025O0O0oO0O0o;
            if (runtimeException != null) {
                throw runtimeException;
            }
            Error error = this.f12024O00ooO00oo;
            if (error == null) {
                return (PlaceholderSurface) AbstractC6466oOooOoOooO.m17693O000oO000o(this.f12026O0OOoO0OOo);
            }
            throw error;
        }

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final void m10164oOooooOooo(int i) throws GlUtil.GlException {
            AbstractC6466oOooOoOooO.m17693O000oO000o(this.f12027oOOoooOOoo);
            this.f12027oOOoooOOoo.m10143O0OOoO0OOo(i);
            this.f12026O0OOoO0OOo = new PlaceholderSurface(this, this.f12027oOOoooOOoo.m10142O0O0oO0O0o(), i != 0);
        }
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static PlaceholderSurface m10158O000oO000o(Context context, boolean z) {
        AbstractC6466oOooOoOooO.m17695O0O0oO0O0o(!z || m10159oOoOoOoO(context));
        return new HandlerThreadC4966oOooooOooo().m10163oOooOoOooO(z ? f12018O0O0oO0O0o : 0);
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static synchronized boolean m10159oOoOoOoO(Context context) {
        try {
            if (!f12019O0OOoO0OOo) {
                f12018O0O0oO0O0o = m10160oOooOoOooO(context);
                f12019O0OOoO0OOo = true;
            }
        } catch (Throwable th) {
            throw th;
        }
        return f12018O0O0oO0O0o != 0;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static int m10160oOooOoOooO(Context context) {
        if (GlUtil.m10130O0OOoO0OOo(context)) {
            return GlUtil.m10131O0Oo0O0Oo0() ? 1 : 2;
        }
        return 0;
    }

    @Override // android.view.Surface
    public void release() {
        super.release();
        synchronized (this.f12020O000oO000o) {
            try {
                if (!this.f12021O00ooO00oo) {
                    this.f12020O000oO000o.m10162oOoOoOoO();
                    this.f12021O00ooO00oo = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public PlaceholderSurface(HandlerThreadC4966oOooooOooo handlerThreadC4966oOooooOooo, SurfaceTexture surfaceTexture, boolean z) {
        super(surfaceTexture);
        this.f12020O000oO000o = handlerThreadC4966oOooooOooo;
        this.f12022oOOoooOOoo = z;
    }
}
