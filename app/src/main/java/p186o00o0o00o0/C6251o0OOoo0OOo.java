package p186o00o0o00o0;

import android.os.SystemClock;
import com.bytedance.applog.log.IAppLogLogger;

/* renamed from: o00o0Ʃo00o0శƩ.o0OOoƷo0OOoݡƷ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C6251o0OOoo0OOo {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final IAppLogLogger f16706oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final String f16707oOooooOooo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public long f16705oOoOoOoO = -1;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public long f16704oOOoooOOoo = 0;

    public C6251o0OOoo0OOo(IAppLogLogger iAppLogLogger, String str) {
        this.f16706oOooOoOooO = iAppLogLogger;
        this.f16707oOooooOooo = str;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public void m16542oOoOoOoO(long j) {
        this.f16705oOoOoOoO = j;
        IAppLogLogger iAppLogLogger = this.f16706oOooOoOooO;
        if (iAppLogLogger != null) {
            iAppLogLogger.debug(4, "[DurationEvent:{}] Start at:{}", this.f16707oOooooOooo, Long.valueOf(j));
        }
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public void m16543oOooOoOooO(long j) {
        if (j <= 0 || this.f16705oOoOoOoO <= 0) {
            return;
        }
        IAppLogLogger iAppLogLogger = this.f16706oOooOoOooO;
        if (iAppLogLogger != null) {
            iAppLogLogger.debug(4, "[DurationEvent:{}] Pause at:{}", this.f16707oOooooOooo, Long.valueOf(j));
        }
        long j2 = this.f16704oOOoooOOoo;
        if (j <= this.f16705oOoOoOoO) {
            j = SystemClock.elapsedRealtime();
        }
        this.f16704oOOoooOOoo = (j - this.f16705oOoOoOoO) + j2;
        this.f16705oOoOoOoO = -1L;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public void m16544oOooooOooo(long j) {
        if (j <= 0 || this.f16705oOoOoOoO >= 0) {
            return;
        }
        m16542oOoOoOoO(j);
        IAppLogLogger iAppLogLogger = this.f16706oOooOoOooO;
        if (iAppLogLogger != null) {
            iAppLogLogger.debug(4, "[DurationEvent:{}] Resume at:{}", this.f16707oOooooOooo, Long.valueOf(j));
        }
    }
}
