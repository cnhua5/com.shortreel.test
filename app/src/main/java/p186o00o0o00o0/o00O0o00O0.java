package p186o00o0o00o0;

import com.bytedance.applog.IDataObserver;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import org.json.JSONObject;

/* renamed from: o00o0Ʃo00o0శƩ.o00O0ƥo00O0υƥ, reason: invalid class name */
/* loaded from: classes3.dex */
public class o00O0o00O0 implements IDataObserver {

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final CopyOnWriteArraySet f16678oOOoooOOoo = new CopyOnWriteArraySet();

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public void m16515oOooOoOooO(IDataObserver iDataObserver) {
        if (iDataObserver != null) {
            this.f16678oOOoooOOoo.add(iDataObserver);
        }
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public void m16516oOooooOooo(IDataObserver iDataObserver) {
        if (iDataObserver != null) {
            this.f16678oOOoooOOoo.remove(iDataObserver);
        }
    }

    @Override // com.bytedance.applog.IDataObserver
    public void onAbVidsChange(String str, String str2) {
        Iterator it = this.f16678oOOoooOOoo.iterator();
        while (it.hasNext()) {
            ((IDataObserver) it.next()).onAbVidsChange(str, str2);
        }
    }

    @Override // com.bytedance.applog.IDataObserver
    public void onIdLoaded(String str, String str2, String str3) {
        Iterator it = this.f16678oOOoooOOoo.iterator();
        while (it.hasNext()) {
            ((IDataObserver) it.next()).onIdLoaded(str, str2, str3);
        }
    }

    @Override // com.bytedance.applog.IDataObserver
    public void onRemoteAbConfigGet(boolean z, JSONObject jSONObject) {
        Iterator it = this.f16678oOOoooOOoo.iterator();
        while (it.hasNext()) {
            ((IDataObserver) it.next()).onRemoteAbConfigGet(z, jSONObject);
        }
    }

    @Override // com.bytedance.applog.IDataObserver
    public void onRemoteConfigGet(boolean z, JSONObject jSONObject) {
        Iterator it = this.f16678oOOoooOOoo.iterator();
        while (it.hasNext()) {
            ((IDataObserver) it.next()).onRemoteConfigGet(z, jSONObject);
        }
    }

    @Override // com.bytedance.applog.IDataObserver
    public void onRemoteIdGet(boolean z, String str, String str2, String str3, String str4, String str5, String str6) {
        Iterator it = this.f16678oOOoooOOoo.iterator();
        while (it.hasNext()) {
            ((IDataObserver) it.next()).onRemoteIdGet(z, str, str2, str3, str4, str5, str6);
        }
    }
}
