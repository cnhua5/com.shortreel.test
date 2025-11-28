package p127OoO0oOoO0o;

import android.util.Log;
import androidx.core.util.Pools;
import com.bumptech.glide.load.engine.GlideException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import p118Oo0oOOo0oO.InterfaceC1193O0OooO0Ooo;
import p118Oo0oOOo0oO.O0OOoO0OOo;
import p162OooooOoooo.O000oO000o;
import p180o00OOo00OO.AbstractC6160O0OooO0Ooo;

/* renamed from: OoO0oƋOoO0oǯƋ.O0Oo0ũO0Oo0ಒũ, reason: invalid class name */
/* loaded from: classes3.dex */
public class O0Oo0O0Oo0 {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final String f3536O000oO000o;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final Pools.Pool f3537oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final O000oO000o f3538oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final Class f3539oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final List f3540oOooooOooo;

    /* renamed from: OoO0oƋOoO0oǯƋ.O0Oo0ũO0Oo0ಒũ$oOooOęoOooOၑę, reason: invalid class name */
    public interface oOooOoOooO {
        /* renamed from: oOooOęoOooOၑę */
        OOo0OOo0 mo2972oOooOoOooO(OOo0OOo0 oOo0OOo0);
    }

    public O0Oo0O0Oo0(Class cls, Class cls2, Class cls3, List list, O000oO000o o000oO000o, Pools.Pool pool) {
        this.f3539oOooOoOooO = cls;
        this.f3540oOooooOooo = list;
        this.f3538oOoOoOoO = o000oO000o;
        this.f3537oOOoooOOoo = pool;
        this.f3536O000oO000o = "Failed DecodePath{" + cls.getSimpleName() + "->" + cls2.getSimpleName() + "->" + cls3.getSimpleName() + "}";
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final OOo0OOo0 m2976oOoOoOoO(com.bumptech.glide.load.data.O000oO000o o000oO000o, int i, int i2, O0OOoO0OOo o0OOoO0OOo, List list) throws GlideException {
        int size = this.f3540oOooooOooo.size();
        OOo0OOo0 oOo0OOo0Mo2633oOooOoOooO = null;
        for (int i3 = 0; i3 < size; i3++) {
            InterfaceC1193O0OooO0Ooo interfaceC1193O0OooO0Ooo = (InterfaceC1193O0OooO0Ooo) this.f3540oOooooOooo.get(i3);
            try {
                if (interfaceC1193O0OooO0Ooo.mo2634oOooooOooo(o000oO000o.mo3676oOooOoOooO(), o0OOoO0OOo)) {
                    oOo0OOo0Mo2633oOooOoOooO = interfaceC1193O0OooO0Ooo.mo2633oOooOoOooO(o000oO000o.mo3676oOooOoOooO(), i, i2, o0OOoO0OOo);
                }
            } catch (IOException | OutOfMemoryError | RuntimeException e) {
                if (Log.isLoggable("DecodePath", 2)) {
                    Log.v("DecodePath", "Failed to decode data for " + interfaceC1193O0OooO0Ooo, e);
                }
                list.add(e);
            }
            if (oOo0OOo0Mo2633oOooOoOooO != null) {
                break;
            }
        }
        if (oOo0OOo0Mo2633oOooOoOooO != null) {
            return oOo0OOo0Mo2633oOooOoOooO;
        }
        throw new GlideException(this.f3536O000oO000o, new ArrayList(list));
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public OOo0OOo0 m2977oOooOoOooO(com.bumptech.glide.load.data.O000oO000o o000oO000o, int i, int i2, O0OOoO0OOo o0OOoO0OOo, oOooOoOooO oooooooooo) {
        return this.f3538oOoOoOoO.mo4072oOooOoOooO(oooooooooo.mo2972oOooOoOooO(m2978oOooooOooo(o000oO000o, i, i2, o0OOoO0OOo)), o0OOoO0OOo);
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final OOo0OOo0 m2978oOooooOooo(com.bumptech.glide.load.data.O000oO000o o000oO000o, int i, int i2, O0OOoO0OOo o0OOoO0OOo) {
        List list = (List) AbstractC6160O0OooO0Ooo.m16100O000oO000o((List) this.f3537oOOoooOOoo.acquire());
        try {
            return m2976oOoOoOoO(o000oO000o, i, i2, o0OOoO0OOo, list);
        } finally {
            this.f3537oOOoooOOoo.release(list);
        }
    }

    public String toString() {
        return "DecodePath{ dataClass=" + this.f3539oOooOoOooO + ", decoders=" + this.f3540oOooooOooo + ", transcoder=" + this.f3538oOoOoOoO + AbstractJsonLexerKt.END_OBJ;
    }
}
