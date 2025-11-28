package p186o00o0o00o0;

import com.bytedance.applog.IEventJsonObserver;
import com.bytedance.applog.IEventObserver;
import com.bytedance.applog.IPresetEventObserver;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import org.json.JSONObject;

/* renamed from: o00o0Ʃo00o0శƩ.o00o0Ʃo00o0శƩ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C6245o00o0o00o0 implements IEventObserver, IEventJsonObserver, IPresetEventObserver {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final CopyOnWriteArraySet f16689oOooOoOooO = new CopyOnWriteArraySet();

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final CopyOnWriteArraySet f16690oOooooOooo = new CopyOnWriteArraySet();

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final CopyOnWriteArraySet f16688oOoOoOoO = new CopyOnWriteArraySet();

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public void m16522O000oO000o(IEventJsonObserver iEventJsonObserver) {
        if (iEventJsonObserver != null) {
            this.f16690oOooooOooo.remove(iEventJsonObserver);
        }
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public void m16523O00ooO00oo(IEventObserver iEventObserver) {
        if (iEventObserver != null) {
            this.f16689oOooOoOooO.remove(iEventObserver);
        }
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public void m16524O0O0oO0O0o(IPresetEventObserver iPresetEventObserver) {
        if (iPresetEventObserver != null) {
            this.f16688oOoOoOoO.remove(iPresetEventObserver);
        }
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public boolean m16525O0OOoO0OOo() {
        return !this.f16688oOoOoOoO.isEmpty();
    }

    @Override // com.bytedance.applog.IEventJsonObserver
    public void eventJson(String str, JSONObject jSONObject) {
        Iterator it = this.f16690oOooooOooo.iterator();
        while (it.hasNext()) {
            ((IEventJsonObserver) it.next()).eventJson(str, jSONObject);
        }
    }

    @Override // com.bytedance.applog.IEventJsonObserver
    public void launchJson(JSONObject jSONObject) {
        Iterator it = this.f16690oOooooOooo.iterator();
        while (it.hasNext()) {
            ((IEventJsonObserver) it.next()).launchJson(jSONObject);
        }
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public boolean m16526oOOoooOOoo() {
        return !this.f16690oOooooOooo.isEmpty();
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public void m16527oOoOoOoO(IPresetEventObserver iPresetEventObserver) {
        if (iPresetEventObserver != null) {
            this.f16688oOoOoOoO.add(iPresetEventObserver);
        }
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public void m16528oOooOoOooO(IEventJsonObserver iEventJsonObserver) {
        if (iEventJsonObserver != null) {
            this.f16690oOooooOooo.add(iEventJsonObserver);
        }
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public void m16529oOooooOooo(IEventObserver iEventObserver) {
        if (iEventObserver != null) {
            this.f16689oOooOoOooO.add(iEventObserver);
        }
    }

    @Override // com.bytedance.applog.IEventObserver
    public void onEvent(String str, String str2, String str3, long j, long j2, String str4) {
        Iterator it = this.f16689oOooOoOooO.iterator();
        while (it.hasNext()) {
            ((IEventObserver) it.next()).onEvent(str, str2, str3, j, j2, str4);
        }
    }

    @Override // com.bytedance.applog.IEventObserver
    public void onEventV3(String str, JSONObject jSONObject) {
        Iterator it = this.f16689oOooOoOooO.iterator();
        while (it.hasNext()) {
            ((IEventObserver) it.next()).onEventV3(str, jSONObject);
        }
    }

    @Override // com.bytedance.applog.IPresetEventObserver
    public void onLaunch(JSONObject jSONObject) {
        Iterator it = this.f16688oOoOoOoO.iterator();
        while (it.hasNext()) {
            ((IPresetEventObserver) it.next()).onLaunch(jSONObject);
        }
    }

    @Override // com.bytedance.applog.IPresetEventObserver
    public void onPageEnter(JSONObject jSONObject) {
        Iterator it = this.f16688oOoOoOoO.iterator();
        while (it.hasNext()) {
            ((IPresetEventObserver) it.next()).onPageEnter(jSONObject);
        }
    }

    @Override // com.bytedance.applog.IPresetEventObserver
    public void onPageLeave(JSONObject jSONObject) {
        Iterator it = this.f16688oOoOoOoO.iterator();
        while (it.hasNext()) {
            ((IPresetEventObserver) it.next()).onPageLeave(jSONObject);
        }
    }

    @Override // com.bytedance.applog.IEventJsonObserver
    public void pageJson(JSONObject jSONObject, boolean z) {
        Iterator it = this.f16690oOooooOooo.iterator();
        while (it.hasNext()) {
            ((IEventJsonObserver) it.next()).pageJson(jSONObject, z);
        }
    }
}
