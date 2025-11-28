package p186o00o0o00o0;

import android.os.Handler;
import android.text.TextUtils;

/* renamed from: o00o0Ʃo00o0శƩ.OOoOȺOOoO̺Ⱥ */
/* loaded from: classes3.dex */
public abstract class AbstractC6215OOoOOOoO {

    /* renamed from: oOooOęoOooOၑę */
    public AbstractC6215OOoOOOoO f16588oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ */
    public Handler f16589oOooooOooo;

    /* renamed from: o00o0Ʃo00o0శƩ.OOoOȺOOoO̺Ⱥ$oOOooşoOOooವş */
    public interface oOOoooOOoo {
        Object a();

        void a(Object obj);

        boolean a(Object obj, Object obj2);

        boolean b(Object obj);

        /* renamed from: oOooOęoOooOၑę */
        Object mo16481oOooOoOooO(Object obj, Object obj2, AbstractC6215OOoOOOoO abstractC6215OOoOOOoO);
    }

    /* renamed from: o00o0Ʃo00o0శƩ.OOoOȺOOoO̺Ⱥ$oOoOŞoOoO๓Ş */
    public class oOoOoOoO implements oOOoooOOoo {
        public oOoOoOoO() {
        }

        @Override // p186o00o0o00o0.AbstractC6215OOoOOOoO.oOOoooOOoo
        public Object a() {
            return AbstractC6215OOoOOOoO.this.mo16376O000oO000o("device_id");
        }

        @Override // p186o00o0o00o0.AbstractC6215OOoOOOoO.oOOoooOOoo
        public boolean b(Object obj) {
            return !TextUtils.isEmpty((String) obj);
        }

        @Override // p186o00o0o00o0.AbstractC6215OOoOOOoO.oOOoooOOoo
        /* renamed from: oOooOęoOooOၑę */
        public Object mo16481oOooOoOooO(Object obj, Object obj2, AbstractC6215OOoOOOoO abstractC6215OOoOOOoO) {
            String str = (String) obj;
            return abstractC6215OOoOOOoO == null ? str : abstractC6215OOoOOOoO.m16477O0O0oO0O0o(str, (String) obj2);
        }

        @Override // p186o00o0o00o0.AbstractC6215OOoOOOoO.oOOoooOOoo
        public boolean a(Object obj, Object obj2) {
            return AbstractC6307ooO0OooO0O.m16655O0ooO0oo((String) obj, (String) obj2);
        }

        @Override // p186o00o0o00o0.AbstractC6215OOoOOOoO.oOOoooOOoo
        public void a(Object obj) {
            AbstractC6215OOoOOOoO.this.mo16378oOOoooOOoo("device_id", (String) obj);
        }
    }

    /* renamed from: o00o0Ʃo00o0శƩ.OOoOȺOOoO̺Ⱥ$oOooOęoOooOၑę */
    public class C6216oOooOoOooO implements oOOoooOOoo {
        public C6216oOooOoOooO() {
        }

        @Override // p186o00o0o00o0.AbstractC6215OOoOOOoO.oOOoooOOoo
        public Object a() {
            return AbstractC6215OOoOOOoO.this.mo16376O000oO000o("openudid");
        }

        @Override // p186o00o0o00o0.AbstractC6215OOoOOOoO.oOOoooOOoo
        public boolean b(Object obj) {
            return AbstractC6307ooO0OooO0O.m16673Ooo0oOoo0o((String) obj);
        }

        @Override // p186o00o0o00o0.AbstractC6215OOoOOOoO.oOOoooOOoo
        /* renamed from: oOooOęoOooOၑę */
        public Object mo16481oOooOoOooO(Object obj, Object obj2, AbstractC6215OOoOOOoO abstractC6215OOoOOOoO) {
            String str = (String) obj;
            return abstractC6215OOoOOOoO == null ? str : abstractC6215OOoOOOoO.m16478O0OOoO0OOo(str, (String) obj2);
        }

        @Override // p186o00o0o00o0.AbstractC6215OOoOOOoO.oOOoooOOoo
        public boolean a(Object obj, Object obj2) {
            return AbstractC6307ooO0OooO0O.m16655O0ooO0oo((String) obj, (String) obj2);
        }

        @Override // p186o00o0o00o0.AbstractC6215OOoOOOoO.oOOoooOOoo
        public void a(Object obj) {
            AbstractC6215OOoOOOoO.this.mo16378oOOoooOOoo("openudid", (String) obj);
        }
    }

    /* renamed from: o00o0Ʃo00o0శƩ.OOoOȺOOoO̺Ⱥ$oOoooĚoOoooюĚ */
    public class C6217oOooooOooo implements oOOoooOOoo {
        public C6217oOooooOooo() {
        }

        @Override // p186o00o0o00o0.AbstractC6215OOoOOOoO.oOOoooOOoo
        public Object a() {
            return AbstractC6215OOoOOOoO.this.mo16376O000oO000o("clientudid");
        }

        @Override // p186o00o0o00o0.AbstractC6215OOoOOOoO.oOOoooOOoo
        public boolean b(Object obj) {
            return AbstractC6307ooO0OooO0O.m16673Ooo0oOoo0o((String) obj);
        }

        @Override // p186o00o0o00o0.AbstractC6215OOoOOOoO.oOOoooOOoo
        /* renamed from: oOooOęoOooOၑę */
        public Object mo16481oOooOoOooO(Object obj, Object obj2, AbstractC6215OOoOOOoO abstractC6215OOoOOOoO) {
            String str = (String) obj;
            return abstractC6215OOoOOOoO == null ? str : abstractC6215OOoOOOoO.m16476O00ooO00oo(str, (String) obj2);
        }

        @Override // p186o00o0o00o0.AbstractC6215OOoOOOoO.oOOoooOOoo
        public boolean a(Object obj, Object obj2) {
            return AbstractC6307ooO0OooO0O.m16655O0ooO0oo((String) obj, (String) obj2);
        }

        @Override // p186o00o0o00o0.AbstractC6215OOoOOOoO.oOOoooOOoo
        public void a(Object obj) {
            AbstractC6215OOoOOOoO.this.mo16378oOOoooOOoo("clientudid", (String) obj);
        }
    }

    /* renamed from: O000oŠO000o͗Š */
    public abstract String mo16376O000oO000o(String str);

    /* renamed from: O00ooťO00ooӂť */
    public String m16476O00ooO00oo(String str, String str2) {
        return (String) m16479oOooOoOooO(str, str2, new C6217oOooooOooo());
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public String m16477O0O0oO0O0o(String str, String str2) {
        return (String) m16479oOooOoOooO(str, str2, new oOoOoOoO());
    }

    /* renamed from: O0OOoŨO0OOoચŨ */
    public String m16478O0OOoO0OOo(String str, String str2) {
        return (String) m16479oOooOoOooO(str, str2, new C6216oOooOoOooO());
    }

    /* renamed from: oOOooşoOOooವş */
    public abstract void mo16378oOOoooOOoo(String str, String str2);

    /* renamed from: oOoOŞoOoO๓Ş */
    public void mo16379oOoOoOoO(String str) {
        AbstractC6215OOoOOOoO abstractC6215OOoOOOoO = this.f16588oOooOoOooO;
        if (abstractC6215OOoOOOoO != null) {
            abstractC6215OOoOOOoO.mo16379oOoOoOoO(str);
        }
    }

    /* renamed from: oOooOęoOooOၑę */
    public final Object m16479oOooOoOooO(Object obj, Object obj2, oOOoooOOoo oooooooooo) {
        boolean z;
        if (oooooooooo == null) {
            throw new IllegalArgumentException("agent == null");
        }
        AbstractC6215OOoOOOoO abstractC6215OOoOOOoO = this.f16588oOooOoOooO;
        Object objA = oooooooooo.a();
        boolean zB = oooooooooo.b(obj);
        boolean zB2 = oooooooooo.b(objA);
        if (!zB && zB2) {
            obj = objA;
        }
        if (abstractC6215OOoOOOoO != null) {
            Object objMo16481oOooOoOooO = oooooooooo.mo16481oOooOoOooO(obj, obj2, abstractC6215OOoOOOoO);
            if (!oooooooooo.a(objMo16481oOooOoOooO, objA)) {
                oooooooooo.a(objMo16481oOooOoOooO);
            }
            return objMo16481oOooOoOooO;
        }
        if (zB || zB2) {
            obj2 = obj;
            z = false;
        } else {
            z = true;
        }
        if ((z && oooooooooo.b(obj2)) || (zB && !oooooooooo.a(obj2, objA))) {
            oooooooooo.a(obj2);
        }
        return obj2;
    }

    /* renamed from: oOoooĚoOoooюĚ */
    public void m16480oOooooOooo(Handler handler) {
        AbstractC6215OOoOOOoO abstractC6215OOoOOOoO = this.f16588oOooOoOooO;
        if (abstractC6215OOoOOOoO != null) {
            abstractC6215OOoOOOoO.m16480oOooooOooo(handler);
        }
        this.f16589oOooooOooo = handler;
    }
}
