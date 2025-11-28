package p127OoO0oOoO0o;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* renamed from: OoO0oƋOoO0oǯƋ.Oo0OOƂOo0OOஐƂ, reason: invalid class name */
/* loaded from: classes3.dex */
public class Oo0OOOo0OO {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public boolean f3651oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final Handler f3652oOooooOooo = new Handler(Looper.getMainLooper(), new oOooOoOooO());

    /* renamed from: OoO0oƋOoO0oǯƋ.Oo0OOƂOo0OOஐƂ$oOooOęoOooOၑę, reason: invalid class name */
    public static final class oOooOoOooO implements Handler.Callback {
        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 1) {
                return false;
            }
            ((OOo0OOo0) message.obj).recycle();
            return true;
        }
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public synchronized void m3043oOooOoOooO(OOo0OOo0 oOo0OOo0, boolean z) {
        try {
            if (this.f3651oOooOoOooO || z) {
                this.f3652oOooooOooo.obtainMessage(1, oOo0OOo0).sendToTarget();
            } else {
                this.f3651oOooOoOooO = true;
                oOo0OOo0.recycle();
                this.f3651oOooOoOooO = false;
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
