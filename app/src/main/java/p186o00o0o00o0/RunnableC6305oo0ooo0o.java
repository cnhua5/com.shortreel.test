package p186o00o0o00o0;

import com.bytedance.applog.log.LoggerImpl;

/* renamed from: o00o0Ʃo00o0శƩ.oo0oǷoo0oӑǷ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class RunnableC6305oo0ooo0o implements Runnable {

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final /* synthetic */ C6310ooOOoooOOo f16854oOOoooOOoo;

    public RunnableC6305oo0ooo0o(C6310ooOOoooOOo c6310ooOOoooOOo) {
        this.f16854oOOoooOOoo = c6310ooOOoooOOo;
    }

    @Override // java.lang.Runnable
    public void run() {
        for (int i = 0; i < this.f16854oOOoooOOoo.f16865oOooOoOooO.size(); i++) {
            try {
                String[] strArr = {"openudid", "clientudid", "serial_number", "sim_serial_number", "udid", "device_id"};
                for (int i2 = 0; i2 < 6; i2++) {
                    String str = strArr[i2];
                    try {
                        C6310ooOOoooOOo c6310ooOOoooOOo = this.f16854oOOoooOOoo;
                        c6310ooOOoooOOo.m16678oOooOoOooO((String) c6310ooOOoooOOo.f16865oOooOoOooO.get(i), str);
                    } catch (Exception e) {
                        LoggerImpl.global().error("DeprecatedFileCleaner execute failed", e, new Object[0]);
                    }
                }
            } catch (Exception unused) {
                return;
            }
        }
    }
}
