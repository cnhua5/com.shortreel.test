package p212o0Ooo0Oo;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import org.greenrobot.eventbus.EventBusException;

/* renamed from: o0OoΥo0OoࢍΥ.O000oŠO000o͗Š */
/* loaded from: classes8.dex */
public class O000oO000o extends Handler implements O0o00O0o00 {

    /* renamed from: O000oŠO000o͗Š */
    public final int f17246O000oO000o;

    /* renamed from: O00ooťO00ooӂť */
    public final oOoOoOoO f17247O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public boolean f17248O0O0oO0O0o;

    /* renamed from: oOOooşoOOooವş */
    public final C6378O0OooO0Ooo f17249oOOoooOOoo;

    public O000oO000o(oOoOoOoO oooooooo, Looper looper, int i) {
        super(looper);
        this.f17247O00ooO00oo = oooooooo;
        this.f17246O000oO000o = i;
        this.f17249oOOoooOOoo = new C6378O0OooO0Ooo();
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        try {
            long jUptimeMillis = SystemClock.uptimeMillis();
            do {
                O0Oo0O0Oo0 o0Oo0O0Oo0M16972oOooooOooo = this.f17249oOOoooOOoo.m16972oOooooOooo();
                if (o0Oo0O0Oo0M16972oOooooOooo == null) {
                    synchronized (this) {
                        o0Oo0O0Oo0M16972oOooooOooo = this.f17249oOOoooOOoo.m16972oOooooOooo();
                        if (o0Oo0O0Oo0M16972oOooooOooo == null) {
                            this.f17248O0O0oO0O0o = false;
                            return;
                        }
                    }
                }
                this.f17247O00ooO00oo.m16993O0O0oO0O0o(o0Oo0O0Oo0M16972oOooooOooo);
            } while (SystemClock.uptimeMillis() - jUptimeMillis < this.f17246O000oO000o);
            if (!sendMessage(obtainMessage())) {
                throw new EventBusException("Could not send handler message");
            }
            this.f17248O0O0oO0O0o = true;
        } catch (Throwable th) {
            this.f17248O0O0oO0O0o = false;
            throw th;
        }
    }

    @Override // p212o0Ooo0Oo.O0o00O0o00
    /* renamed from: oOooOęoOooOၑę */
    public void mo16962oOooOoOooO(C6383O0oOoO0oOo c6383O0oOoO0oOo, Object obj) {
        O0Oo0O0Oo0 o0Oo0O0Oo0M16968oOooOoOooO = O0Oo0O0Oo0.m16968oOooOoOooO(c6383O0oOoO0oOo, obj);
        synchronized (this) {
            try {
                this.f17249oOOoooOOoo.m16971oOooOoOooO(o0Oo0O0Oo0M16968oOooOoOooO);
                if (!this.f17248O0O0oO0O0o) {
                    this.f17248O0O0oO0O0o = true;
                    if (!sendMessage(obtainMessage())) {
                        throw new EventBusException("Could not send handler message");
                    }
                }
            } finally {
            }
        }
    }
}
