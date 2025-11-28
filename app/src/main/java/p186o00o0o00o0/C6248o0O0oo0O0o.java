package p186o00o0o00o0;

import com.bytedance.applog.ISessionObserver;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import org.json.JSONObject;

/* renamed from: o00o0Ʃo00o0శƩ.o0O0oƲo0O0oၜƲ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C6248o0O0oo0O0o implements ISessionObserver {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final CopyOnWriteArraySet f16696oOooOoOooO = new CopyOnWriteArraySet();

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public void m16538oOooOoOooO(ISessionObserver iSessionObserver) {
        if (iSessionObserver != null) {
            this.f16696oOooOoOooO.add(iSessionObserver);
        }
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public void m16539oOooooOooo(ISessionObserver iSessionObserver) {
        if (iSessionObserver != null) {
            this.f16696oOooOoOooO.remove(iSessionObserver);
        }
    }

    @Override // com.bytedance.applog.ISessionObserver
    public void onSessionBatchEvent(long j, String str, JSONObject jSONObject) {
        Iterator it = this.f16696oOooOoOooO.iterator();
        while (it.hasNext()) {
            ((ISessionObserver) it.next()).onSessionBatchEvent(j, str, jSONObject);
        }
    }

    @Override // com.bytedance.applog.ISessionObserver
    public void onSessionStart(long j, String str) {
        Iterator it = this.f16696oOooOoOooO.iterator();
        while (it.hasNext()) {
            ((ISessionObserver) it.next()).onSessionStart(j, str);
        }
    }

    @Override // com.bytedance.applog.ISessionObserver
    public void onSessionTerminate(long j, String str, JSONObject jSONObject) {
        Iterator it = this.f16696oOooOoOooO.iterator();
        while (it.hasNext()) {
            ((ISessionObserver) it.next()).onSessionTerminate(j, str, jSONObject);
        }
    }
}
