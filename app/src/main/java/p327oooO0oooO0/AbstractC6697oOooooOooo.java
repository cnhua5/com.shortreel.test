package p327oooO0oooO0;

/* renamed from: oooO0ȊoooO0ຼȊ.oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC6697oOooooOooo {
    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static Object m19177oOooOoOooO(int i, Object obj, oOooOoOooO oooooooooo, oOoOoOoO oooooooo) {
        Object objApply;
        if (i < 1) {
            return oooooooooo.apply(obj);
        }
        do {
            objApply = oooooooooo.apply(obj);
            obj = oooooooo.mo18886oOooOoOooO(obj, objApply);
            if (obj == null) {
                break;
            }
            i--;
        } while (i >= 1);
        return objApply;
    }
}
