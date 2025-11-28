package p024O0o00O0o00;

import java.util.ArrayList;
import java.util.List;
import p033O0oOoO0oOo.O0Oo0O0Oo0;

/* renamed from: O0o00ŬO0o00̹Ŭ.O0OOoŨO0OOoચŨ, reason: invalid class name */
/* loaded from: classes3.dex */
public class O0OOoO0OOo {

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final List f321oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final List f322oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final List f323oOooooOooo;

    public O0OOoO0OOo(List list) {
        this.f321oOoOoOoO = list;
        this.f322oOooOoOooO = new ArrayList(list.size());
        this.f323oOooooOooo = new ArrayList(list.size());
        for (int i = 0; i < list.size(); i++) {
            this.f322oOooOoOooO.add(((O0Oo0O0Oo0) list.get(i)).m604oOooooOooo().mo556oOooOoOooO());
            this.f323oOooooOooo.add(((O0Oo0O0Oo0) list.get(i)).m602oOoOoOoO().mo556oOooOoOooO());
        }
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public List m214oOoOoOoO() {
        return this.f323oOooooOooo;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public List m215oOooOoOooO() {
        return this.f322oOooOoOooO;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public List m216oOooooOooo() {
        return this.f321oOoOoOoO;
    }
}
