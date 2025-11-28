package p043O0ooO0oo;

import com.kuaishou.weapon.p0.d;

/* renamed from: O0ooŵO0ooॷŵ.oOoOŞoOoO๓Ş, reason: invalid class name */
/* loaded from: classes3.dex */
public enum oOoOoOoO {
    JSON(".json"),
    ZIP(".zip"),
    GZIP(d.b);

    public final String extension;

    oOoOoOoO(String str) {
        this.extension = str;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public String m938oOooooOooo() {
        return ".temp" + this.extension;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.extension;
    }
}
