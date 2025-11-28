package p127OoO0oOoO0o;

import androidx.core.util.Pools;
import com.bumptech.glide.load.data.O000oO000o;
import com.bumptech.glide.load.engine.GlideException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import p118Oo0oOOo0oO.O0OOoO0OOo;
import p127OoO0oOoO0o.O0Oo0O0Oo0;
import p180o00OOo00OO.AbstractC6160O0OooO0Ooo;

/* renamed from: OoO0oƋOoO0oǯƋ.O0oooŷO0oooـŷ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C1249O0oooO0ooo {

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final String f3621oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final List f3622oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final Class f3623oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final Pools.Pool f3624oOooooOooo;

    public C1249O0oooO0ooo(Class cls, Class cls2, Class cls3, List list, Pools.Pool pool) {
        this.f3623oOooOoOooO = cls;
        this.f3624oOooooOooo = pool;
        this.f3622oOoOoOoO = (List) AbstractC6160O0OooO0Ooo.m16102oOOoooOOoo(list);
        this.f3621oOOoooOOoo = "Failed LoadPath{" + cls.getSimpleName() + "->" + cls2.getSimpleName() + "->" + cls3.getSimpleName() + "}";
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public OOo0OOo0 m3028oOooOoOooO(O000oO000o o000oO000o, O0OOoO0OOo o0OOoO0OOo, int i, int i2, O0Oo0O0Oo0.oOooOoOooO oooooooooo) {
        List list = (List) AbstractC6160O0OooO0Ooo.m16100O000oO000o((List) this.f3624oOooooOooo.acquire());
        try {
            return m3029oOooooOooo(o000oO000o, o0OOoO0OOo, i, i2, oooooooooo, list);
        } finally {
            this.f3624oOooooOooo.release(list);
        }
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final OOo0OOo0 m3029oOooooOooo(O000oO000o o000oO000o, O0OOoO0OOo o0OOoO0OOo, int i, int i2, O0Oo0O0Oo0.oOooOoOooO oooooooooo, List list) throws GlideException {
        int size = this.f3622oOoOoOoO.size();
        OOo0OOo0 oOo0OOo0M2977oOooOoOooO = null;
        for (int i3 = 0; i3 < size; i3++) {
            try {
                oOo0OOo0M2977oOooOoOooO = ((O0Oo0O0Oo0) this.f3622oOoOoOoO.get(i3)).m2977oOooOoOooO(o000oO000o, i, i2, o0OOoO0OOo, oooooooooo);
            } catch (GlideException e) {
                list.add(e);
            }
            if (oOo0OOo0M2977oOooOoOooO != null) {
                break;
            }
        }
        if (oOo0OOo0M2977oOooOoOooO != null) {
            return oOo0OOo0M2977oOooOoOooO;
        }
        throw new GlideException(this.f3621oOOoooOOoo, new ArrayList(list));
    }

    public String toString() {
        return "LoadPath{decodePaths=" + Arrays.toString(this.f3622oOoOoOoO.toArray()) + AbstractJsonLexerKt.END_OBJ;
    }
}
