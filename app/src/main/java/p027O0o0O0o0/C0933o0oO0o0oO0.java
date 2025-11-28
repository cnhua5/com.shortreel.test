package p027O0o0O0o0;

import android.media.metrics.LogSessionId;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;

/* renamed from: O0o0ȢO0o0ၭȢ.o0oO0ǁo0oO0Ҋǁ */
/* loaded from: classes4.dex */
public final class C0933o0oO0o0oO0 {

    /* renamed from: oOoooĚoOoooюĚ */
    public static final C0933o0oO0o0oO0 f586oOooooOooo;

    /* renamed from: oOooOęoOooOၑę */
    public final oOooOoOooO f587oOooOoOooO;

    /* renamed from: O0o0ȢO0o0ၭȢ.o0oO0ǁo0oO0Ҋǁ$oOooOęoOooOၑę */
    public static final class oOooOoOooO {

        /* renamed from: oOoooĚoOoooюĚ */
        public static final oOooOoOooO f588oOooooOooo = new oOooOoOooO(LogSessionId.LOG_SESSION_ID_NONE);

        /* renamed from: oOooOęoOooOၑę */
        public final LogSessionId f589oOooOoOooO;

        public oOooOoOooO(LogSessionId logSessionId) {
            this.f589oOooOoOooO = logSessionId;
        }
    }

    static {
        f586oOooooOooo = AbstractC6462OooOoOooOo.f17702oOooOoOooO < 31 ? new C0933o0oO0o0oO0() : new C0933o0oO0o0oO0(oOooOoOooO.f588oOooooOooo);
    }

    public C0933o0oO0o0oO0() {
        this((oOooOoOooO) null);
        AbstractC6466oOooOoOooO.m17695O0O0oO0O0o(AbstractC6462OooOoOooOo.f17702oOooOoOooO < 31);
    }

    /* renamed from: oOooOęoOooOၑę */
    public LogSessionId m453oOooOoOooO() {
        return ((oOooOoOooO) AbstractC6466oOooOoOooO.m17693O000oO000o(this.f587oOooOoOooO)).f589oOooOoOooO;
    }

    public C0933o0oO0o0oO0(LogSessionId logSessionId) {
        this(new oOooOoOooO(logSessionId));
    }

    public C0933o0oO0o0oO0(oOooOoOooO oooooooooo) {
        this.f587oOooOoOooO = oooooooooo;
    }
}
