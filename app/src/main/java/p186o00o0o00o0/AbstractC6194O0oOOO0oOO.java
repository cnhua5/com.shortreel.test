package p186o00o0o00o0;

import com.bytedance.bdtracker.C2763oOooooOooo;
import com.bytedance.bdtracker.O00ooO00oo;

/* renamed from: o00o0Ʃo00o0శƩ.O0oOOŲO0oOOࢲŲ */
/* loaded from: classes3.dex */
public abstract class AbstractC6194O0oOOO0oOO {

    /* renamed from: O000oŠO000o͗Š */
    public final C2763oOooooOooo f16427O000oO000o;

    /* renamed from: O00ooťO00ooӂť */
    public final C6210OOo0OOo0 f16428O00ooO00oo;

    /* renamed from: oOOooşoOOooವş */
    public volatile boolean f16429oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş */
    public long f16430oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę */
    public int f16431oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ */
    public volatile boolean f16432oOooooOooo;

    public AbstractC6194O0oOOO0oOO(C2763oOooooOooo c2763oOooooOooo) {
        this.f16427O000oO000o = c2763oOooooOooo;
        this.f16428O00ooO00oo = c2763oOooooOooo.f8292O0O0oO0O0o;
    }

    /* renamed from: O000oŠO000o͗Š */
    public abstract long[] mo16360O000oO000o();

    /* renamed from: O00ooťO00ooӂť */
    public abstract boolean mo16361O00ooO00oo();

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public abstract long mo16362O0O0oO0O0o();

    /* renamed from: oOOooşoOOooವş */
    public abstract String mo16363oOOoooOOoo();

    /* renamed from: oOoOŞoOoO๓Ş */
    public abstract boolean mo16364oOoOoOoO();

    /* renamed from: oOooOęoOooOၑę */
    public final long m16374oOooOoOooO() {
        String str;
        str = "failed";
        long jM16375oOooooOooo = m16375oOooooOooo();
        if (jM16375oOooooOooo > System.currentTimeMillis()) {
            return jM16375oOooooOooo;
        }
        this.f16427O000oO000o.f8292O0O0oO0O0o.f16562OoO0OOoO0O.debug("The worker:{} start to work...", mo16363oOOoooOOoo());
        try {
            boolean zMo16364oOoOoOoO = mo16364oOoOoOoO();
            this.f16430oOoOoOoO = System.currentTimeMillis();
            this.f16431oOooOoOooO = zMo16364oOoOoOoO ? 0 : this.f16431oOooOoOooO + 1;
            this.f16427O000oO000o.f8292O0O0oO0O0o.f16562OoO0OOoO0O.debug("The worker:{} worked:{}.", mo16363oOOoooOOoo(), zMo16364oOoOoOoO ? "success" : "failed");
        } catch (Throwable th) {
            try {
                this.f16427O000oO000o.f8292O0O0oO0O0o.f16562OoO0OOoO0O.error("Work do failed.", th, new Object[0]);
            } finally {
                this.f16430oOoOoOoO = System.currentTimeMillis();
                this.f16431oOooOoOooO++;
                this.f16427O000oO000o.f8292O0O0oO0O0o.f16562OoO0OOoO0O.debug("The worker:{} worked:{}.", mo16363oOOoooOOoo(), "failed");
            }
        }
        return m16375oOooooOooo();
    }

    /* renamed from: oOoooĚoOoooюĚ */
    public final long m16375oOooooOooo() {
        long jMo16362O0O0oO0O0o;
        long jCurrentTimeMillis;
        if (!mo16361O00ooO00oo() || O00ooO00oo.m6918oOoOoOoO(this.f16427O000oO000o.m6957O0o00O0o00(), this.f16427O000oO000o.f8302O0oo0O0oo0.m6938O00ooO00oo()).m6921oOooOoOooO()) {
            if (this.f16432oOooooOooo) {
                jMo16362O0O0oO0O0o = 0;
                this.f16430oOoOoOoO = 0L;
                this.f16432oOooooOooo = false;
            } else {
                int i = this.f16431oOooOoOooO;
                if (i > 0) {
                    long[] jArrMo16360O000oO000o = mo16360O000oO000o();
                    jMo16362O0O0oO0O0o = jArrMo16360O000oO000o[(i - 1) % jArrMo16360O000oO000o.length];
                } else {
                    jMo16362O0O0oO0O0o = mo16362O0O0oO0O0o();
                }
            }
            jCurrentTimeMillis = this.f16430oOoOoOoO;
        } else {
            this.f16427O000oO000o.f8292O0O0oO0O0o.f16562OoO0OOoO0O.debug("Check work time is not net available.", new Object[0]);
            jCurrentTimeMillis = System.currentTimeMillis();
            jMo16362O0O0oO0O0o = 5000;
        }
        return jCurrentTimeMillis + jMo16362O0O0oO0O0o;
    }

    public AbstractC6194O0oOOO0oOO(C2763oOooooOooo c2763oOooooOooo, long j) {
        this.f16427O000oO000o = c2763oOooooOooo;
        this.f16428O00ooO00oo = c2763oOooooOooo.f8292O0O0oO0O0o;
        this.f16430oOoOoOoO = j;
    }
}
