package p216o0o0Oo0o0O;

import com.google.firebase.encoders.EncodingException;
import j$.util.DesugarTimeZone;
import java.io.IOException;
import java.io.StringWriter;
import java.io.Writer;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import p209o0Oooo0Ooo.InterfaceC6359oOooOoOooO;
import p209o0Oooo0Ooo.O000oO000o;
import p209o0Oooo0Ooo.O00ooO00oo;
import p209o0Oooo0Ooo.O0O0oO0O0o;
import p218o0o0o0o0.InterfaceC6398oOooooOooo;

/* renamed from: o0o0Oʕo0o0Oஶʕ.oOOooşoOOooವş */
/* loaded from: classes5.dex */
public final class oOOoooOOoo implements InterfaceC6398oOooooOooo {

    /* renamed from: O000oŠO000o͗Š */
    public static final p209o0Oooo0Ooo.oOOoooOOoo f17354O000oO000o = new p209o0Oooo0Ooo.oOOoooOOoo() { // from class: o0o0Oʕo0o0Oஶʕ.oOooOęoOooOၑę
        @Override // p209o0Oooo0Ooo.InterfaceC6360oOooooOooo
        /* renamed from: oOooOęoOooOၑę */
        public final void mo11630oOooOoOooO(Object obj, Object obj2) {
            oOOoooOOoo.m17064oOoOoOoO(obj, (O000oO000o) obj2);
        }
    };

    /* renamed from: O00ooťO00ooӂť */
    public static final O00ooO00oo f17355O00ooO00oo = new O00ooO00oo() { // from class: o0o0Oʕo0o0Oஶʕ.oOoooĚoOoooюĚ
        @Override // p209o0Oooo0Ooo.InterfaceC6360oOooooOooo
        /* renamed from: oOooOęoOooOၑę */
        public final void mo11630oOooOoOooO(Object obj, Object obj2) {
            ((O0O0oO0O0o) obj2).mo16887oOooooOooo((String) obj);
        }
    };

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public static final O00ooO00oo f17356O0O0oO0O0o = new O00ooO00oo() { // from class: o0o0Oʕo0o0Oஶʕ.oOoOŞoOoO๓Ş
        @Override // p209o0Oooo0Ooo.InterfaceC6360oOooooOooo
        /* renamed from: oOooOęoOooOၑę */
        public final void mo11630oOooOoOooO(Object obj, Object obj2) {
            ((O0O0oO0O0o) obj2).mo16886O0O0oO0O0o(((Boolean) obj).booleanValue());
        }
    };

    /* renamed from: O0OOoŨO0OOoચŨ */
    public static final C6394oOooooOooo f17357O0OOoO0OOo = new C6394oOooooOooo(null);

    /* renamed from: oOooOęoOooOၑę */
    public final Map f17360oOooOoOooO = new HashMap();

    /* renamed from: oOoooĚoOoooюĚ */
    public final Map f17361oOooooOooo = new HashMap();

    /* renamed from: oOoOŞoOoO๓Ş */
    public p209o0Oooo0Ooo.oOOoooOOoo f17359oOoOoOoO = f17354O000oO000o;

    /* renamed from: oOOooşoOOooವş */
    public boolean f17358oOOoooOOoo = false;

    /* renamed from: o0o0Oʕo0o0Oஶʕ.oOOooşoOOooವş$oOooOęoOooOၑę */
    public class oOooOoOooO implements InterfaceC6359oOooOoOooO {
        public oOooOoOooO() {
        }

        @Override // p209o0Oooo0Ooo.InterfaceC6359oOooOoOooO
        /* renamed from: oOooOęoOooOၑę */
        public void mo16894oOooOoOooO(Object obj, Writer writer) {
            O000oO000o o000oO000o = new O000oO000o(writer, oOOoooOOoo.this.f17360oOooOoOooO, oOOoooOOoo.this.f17361oOooooOooo, oOOoooOOoo.this.f17359oOoOoOoO, oOOoooOOoo.this.f17358oOOoooOOoo);
            o000oO000o.m17044O0o00O0o00(obj, false);
            o000oO000o.m17054OOo0OOo0();
        }

        @Override // p209o0Oooo0Ooo.InterfaceC6359oOooOoOooO
        /* renamed from: oOoooĚoOoooюĚ */
        public String mo16895oOooooOooo(Object obj) {
            StringWriter stringWriter = new StringWriter();
            try {
                mo16894oOooOoOooO(obj, stringWriter);
            } catch (IOException unused) {
            }
            return stringWriter.toString();
        }
    }

    /* renamed from: o0o0Oʕo0o0Oஶʕ.oOOooşoOOooವş$oOoooĚoOoooюĚ */
    public static final class C6394oOooooOooo implements O00ooO00oo {

        /* renamed from: oOooOęoOooOၑę */
        public static final DateFormat f17363oOooOoOooO;

        static {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.US);
            f17363oOooOoOooO = simpleDateFormat;
            simpleDateFormat.setTimeZone(DesugarTimeZone.getTimeZone("UTC"));
        }

        public C6394oOooooOooo() {
        }

        @Override // p209o0Oooo0Ooo.InterfaceC6360oOooooOooo
        /* renamed from: oOoooĚoOoooюĚ */
        public void mo11630oOooOoOooO(Date date, O0O0oO0O0o o0O0oO0O0o) {
            o0O0oO0O0o.mo16887oOooooOooo(f17363oOooOoOooO.format(date));
        }

        public /* synthetic */ C6394oOooooOooo(oOooOoOooO oooooooooo) {
            this();
        }
    }

    public oOOoooOOoo() {
        m17070O0o0oO0o0o(String.class, f17355O00ooO00oo);
        m17070O0o0oO0o0o(Boolean.class, f17356O0O0oO0O0o);
        m17070O0o0oO0o0o(Date.class, f17357O0OOoO0OOo);
    }

    /* renamed from: oOoOŞoOoO๓Ş */
    public static /* synthetic */ void m17064oOoOoOoO(Object obj, O000oO000o o000oO000o) {
        throw new EncodingException("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public InterfaceC6359oOooOoOooO m17066O0Oo0O0Oo0() {
        return new oOooOoOooO();
    }

    /* renamed from: O0OooūO0Oooېū */
    public oOOoooOOoo m17067O0OooO0Ooo(p218o0o0o0o0.oOooOoOooO oooooooooo) {
        oooooooooo.mo11629oOooOoOooO(this);
        return this;
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ */
    public oOOoooOOoo m17068O0o00O0o00(boolean z) {
        this.f17358oOOoooOOoo = z;
        return this;
    }

    @Override // p218o0o0o0o0.InterfaceC6398oOooooOooo
    /* renamed from: O0o0OŮO0o0OࢎŮ */
    public oOOoooOOoo mo17071oOooOoOooO(Class cls, p209o0Oooo0Ooo.oOOoooOOoo oooooooooo) {
        this.f17360oOooOoOooO.put(cls, oooooooooo);
        this.f17361oOooooOooo.remove(cls);
        return this;
    }

    /* renamed from: O0o0oůO0o0oͻů */
    public oOOoooOOoo m17070O0o0oO0o0o(Class cls, O00ooO00oo o00ooO00oo) {
        this.f17361oOooooOooo.put(cls, o00ooO00oo);
        this.f17360oOooOoOooO.remove(cls);
        return this;
    }
}
