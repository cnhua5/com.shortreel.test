package p137OoOoOOoOoO;

import androidx.core.util.Pools;
import com.bumptech.glide.O0O0oO0O0o;
import com.bumptech.glide.load.data.oOOoooOOoo;
import com.bumptech.glide.load.engine.GlideException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import p118Oo0oOOo0oO.EnumC1195oOooOoOooO;
import p118Oo0oOOo0oO.O000oO000o;
import p118Oo0oOOo0oO.O0OOoO0OOo;
import p137OoOoOOoOoO.InterfaceC1288O0oO0O0oO0;
import p180o00OOo00OO.AbstractC6160O0OooO0Ooo;

/* renamed from: OoOoOƓOoOoOಢƓ.O0oo0ŴO0oo0ဉŴ */
/* loaded from: classes3.dex */
public class C1291O0oo0O0oo0 implements InterfaceC1288O0oO0O0oO0 {

    /* renamed from: oOooOęoOooOၑę */
    public final List f3939oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ */
    public final Pools.Pool f3940oOooooOooo;

    /* renamed from: OoOoOƓOoOoOಢƓ.O0oo0ŴO0oo0ဉŴ$oOooOęoOooOၑę */
    public static class oOooOoOooO implements oOOoooOOoo, oOOoooOOoo.oOooOoOooO {

        /* renamed from: O000oŠO000o͗Š */
        public final Pools.Pool f3941O000oO000o;

        /* renamed from: O00ooťO00ooӂť */
        public int f3942O00ooO00oo;

        /* renamed from: O0O0oŦO0O0oࢼŦ */
        public O0O0oO0O0o f3943O0O0oO0O0o;

        /* renamed from: O0OOoŨO0OOoચŨ */
        public oOOoooOOoo.oOooOoOooO f3944O0OOoO0OOo;

        /* renamed from: O0Oo0ũO0Oo0ಒũ */
        public List f3945O0Oo0O0Oo0;

        /* renamed from: O0OooūO0Oooېū */
        public boolean f3946O0OooO0Ooo;

        /* renamed from: oOOooşoOOooವş */
        public final List f3947oOOoooOOoo;

        public oOooOoOooO(List list, Pools.Pool pool) {
            this.f3941O000oO000o = pool;
            AbstractC6160O0OooO0Ooo.m16102oOOoooOOoo(list);
            this.f3947oOOoooOOoo = list;
            this.f3942O00ooO00oo = 0;
        }

        @Override // com.bumptech.glide.load.data.oOOoooOOoo.oOooOoOooO
        /* renamed from: O000oŠO000o͗Š */
        public void mo3040O000oO000o(Exception exc) {
            ((List) AbstractC6160O0OooO0Ooo.m16100O000oO000o(this.f3945O0Oo0O0Oo0)).add(exc);
            m3302O00ooO00oo();
        }

        /* renamed from: O00ooťO00ooӂť */
        public final void m3302O00ooO00oo() {
            if (this.f3946O0OooO0Ooo) {
                return;
            }
            if (this.f3942O00ooO00oo < this.f3947oOOoooOOoo.size() - 1) {
                this.f3942O00ooO00oo++;
                mo3067oOoOoOoO(this.f3943O0O0oO0O0o, this.f3944O0OOoO0OOo);
            } else {
                AbstractC6160O0OooO0Ooo.m16100O000oO000o(this.f3945O0Oo0O0Oo0);
                this.f3944O0OOoO0OOo.mo3040O000oO000o(new GlideException("Fetch failed", new ArrayList(this.f3945O0Oo0O0Oo0)));
            }
        }

        @Override // com.bumptech.glide.load.data.oOOoooOOoo
        public void cancel() {
            this.f3946O0OooO0Ooo = true;
            Iterator it = this.f3947oOOoooOOoo.iterator();
            while (it.hasNext()) {
                ((oOOoooOOoo) it.next()).cancel();
            }
        }

        @Override // com.bumptech.glide.load.data.oOOoooOOoo
        public EnumC1195oOooOoOooO getDataSource() {
            return ((oOOoooOOoo) this.f3947oOOoooOOoo.get(0)).getDataSource();
        }

        @Override // com.bumptech.glide.load.data.oOOoooOOoo.oOooOoOooO
        /* renamed from: oOOooşoOOooವş */
        public void mo3041oOOoooOOoo(Object obj) {
            if (obj != null) {
                this.f3944O0OOoO0OOo.mo3041oOOoooOOoo(obj);
            } else {
                m3302O00ooO00oo();
            }
        }

        @Override // com.bumptech.glide.load.data.oOOoooOOoo
        /* renamed from: oOoOŞoOoO๓Ş */
        public void mo3067oOoOoOoO(O0O0oO0O0o o0O0oO0O0o, oOOoooOOoo.oOooOoOooO oooooooooo) {
            this.f3943O0O0oO0O0o = o0O0oO0O0o;
            this.f3944O0OOoO0OOo = oooooooooo;
            this.f3945O0Oo0O0Oo0 = (List) this.f3941O000oO000o.acquire();
            ((oOOoooOOoo) this.f3947oOOoooOOoo.get(this.f3942O00ooO00oo)).mo3067oOoOoOoO(o0O0oO0O0o, this);
            if (this.f3946O0OooO0Ooo) {
                cancel();
            }
        }

        @Override // com.bumptech.glide.load.data.oOOoooOOoo
        /* renamed from: oOooOęoOooOၑę */
        public Class mo3068oOooOoOooO() {
            return ((oOOoooOOoo) this.f3947oOOoooOOoo.get(0)).mo3068oOooOoOooO();
        }

        @Override // com.bumptech.glide.load.data.oOOoooOOoo
        /* renamed from: oOoooĚoOoooюĚ */
        public void mo3069oOooooOooo() {
            List list = this.f3945O0Oo0O0Oo0;
            if (list != null) {
                this.f3941O000oO000o.release(list);
            }
            this.f3945O0Oo0O0Oo0 = null;
            Iterator it = this.f3947oOOoooOOoo.iterator();
            while (it.hasNext()) {
                ((oOOoooOOoo) it.next()).mo3069oOooooOooo();
            }
        }
    }

    public C1291O0oo0O0oo0(List list, Pools.Pool pool) {
        this.f3939oOooOoOooO = list;
        this.f3940oOooooOooo = pool;
    }

    @Override // p137OoOoOOoOoO.InterfaceC1288O0oO0O0oO0
    /* renamed from: oOooOęoOooOၑę */
    public InterfaceC1288O0oO0O0oO0.oOooOoOooO mo3243oOooOoOooO(Object obj, int i, int i2, O0OOoO0OOo o0OOoO0OOo) {
        InterfaceC1288O0oO0O0oO0.oOooOoOooO ooooooooooMo3243oOooOoOooO;
        int size = this.f3939oOooOoOooO.size();
        ArrayList arrayList = new ArrayList(size);
        O000oO000o o000oO000o = null;
        for (int i3 = 0; i3 < size; i3++) {
            InterfaceC1288O0oO0O0oO0 interfaceC1288O0oO0O0oO0 = (InterfaceC1288O0oO0O0oO0) this.f3939oOooOoOooO.get(i3);
            if (interfaceC1288O0oO0O0oO0.mo3244oOooooOooo(obj) && (ooooooooooMo3243oOooOoOooO = interfaceC1288O0oO0O0oO0.mo3243oOooOoOooO(obj, i, i2, o0OOoO0OOo)) != null) {
                o000oO000o = ooooooooooMo3243oOooOoOooO.f3933oOooOoOooO;
                arrayList.add(ooooooooooMo3243oOooOoOooO.f3932oOoOoOoO);
            }
        }
        if (arrayList.isEmpty() || o000oO000o == null) {
            return null;
        }
        return new InterfaceC1288O0oO0O0oO0.oOooOoOooO(o000oO000o, new oOooOoOooO(arrayList, this.f3940oOooooOooo));
    }

    @Override // p137OoOoOOoOoO.InterfaceC1288O0oO0O0oO0
    /* renamed from: oOoooĚoOoooюĚ */
    public boolean mo3244oOooooOooo(Object obj) {
        Iterator it = this.f3939oOooOoOooO.iterator();
        while (it.hasNext()) {
            if (((InterfaceC1288O0oO0O0oO0) it.next()).mo3244oOooooOooo(obj)) {
                return true;
            }
        }
        return false;
    }

    public String toString() {
        return "MultiModelLoader{modelLoaders=" + Arrays.toString(this.f3939oOooOoOooO.toArray()) + AbstractJsonLexerKt.END_OBJ;
    }
}
