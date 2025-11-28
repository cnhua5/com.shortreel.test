package p253oOO00oOO00;

import android.os.Handler;
import android.os.Message;
import android.view.WindowManager;

/* renamed from: oOO00ʮoOO00ࢣʮ.O0O0oŦO0O0oࢼŦ, reason: invalid class name */
/* loaded from: classes4.dex */
public final class O0O0oO0O0o extends Handler {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final Handler f18039oOooOoOooO;

    public O0O0oO0O0o(Handler handler) {
        this.f18039oOooOoOooO = handler;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        try {
            this.f18039oOooOoOooO.handleMessage(message);
        } catch (WindowManager.BadTokenException | IllegalStateException e) {
            e.printStackTrace();
        }
    }
}
