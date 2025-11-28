package p325ooo0ooo0;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p303oo0ooo0o.O00ooO00oo;

/* renamed from: ooo0ɴooo0นɴ.O0OooūO0Oooېū, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public class C6690O0OooO0Ooo {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final List f19183oOooOoOooO = new ArrayList();

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final int f19184oOooooOooo;

    public C6690O0OooO0Ooo(int i) {
        this.f19184oOooooOooo = i;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public synchronized boolean m19143oOoOoOoO(List list) {
        this.f19183oOooOoOooO.clear();
        if (list.size() <= this.f19184oOooooOooo) {
            return this.f19183oOooOoOooO.addAll(list);
        }
        O00ooO00oo.m18593O00ooO00oo().m18599O0o00O0o00("Ignored 0 entries when adding rollout assignments. Maximum allowable: " + this.f19184oOooooOooo);
        return this.f19183oOooOoOooO.addAll(list.subList(0, this.f19184oOooooOooo));
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public List m19144oOooOoOooO() {
        List listM19145oOooooOooo = m19145oOooooOooo();
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < listM19145oOooooOooo.size(); i++) {
            arrayList.add(((O0Oo0O0Oo0) listM19145oOooooOooo.get(i)).m19140O0OOoO0OOo());
        }
        return arrayList;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public synchronized List m19145oOooooOooo() {
        return Collections.unmodifiableList(new ArrayList(this.f19183oOooOoOooO));
    }
}
