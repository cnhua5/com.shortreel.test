package p020O0OooO0Ooo;

import android.graphics.Path;
import java.util.ArrayList;
import java.util.List;
import p081OOo0OOo0.AbstractC1103O0o0oO0o0o;

/* renamed from: O0OooūO0Oooېū.oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C0873oOooooOooo {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final List f275oOooOoOooO = new ArrayList();

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public void m179oOooOoOooO(OOo0OOo0 oOo0OOo0) {
        this.f275oOooOoOooO.add(oOo0OOo0);
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public void m180oOooooOooo(Path path) {
        for (int size = this.f275oOooOoOooO.size() - 1; size >= 0; size--) {
            AbstractC1103O0o0oO0o0o.m1701oOooooOooo(path, (OOo0OOo0) this.f275oOooOoOooO.get(size));
        }
    }
}
