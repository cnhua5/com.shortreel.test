package p223o0oO0o0oO0;

import com.google.firebase.encoders.EncodingException;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.HashMap;
import java.util.Map;
import p209o0Oooo0Ooo.O000oO000o;
import p209o0Oooo0Ooo.oOOoooOOoo;
import p218o0o0o0o0.InterfaceC6398oOooooOooo;
import p223o0oO0o0oO0.O0OOoO0OOo;

/* renamed from: o0oO0ʗo0oO0ȩʗ.O0OOoŨO0OOoચŨ, reason: invalid class name */
/* loaded from: classes5.dex */
public class O0OOoO0OOo {

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final oOOoooOOoo f17481oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final Map f17482oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final Map f17483oOooooOooo;

    /* renamed from: o0oO0ʗo0oO0ȩʗ.O0OOoŨO0OOoચŨ$oOooOęoOooOၑę, reason: invalid class name */
    public static final class oOooOoOooO implements InterfaceC6398oOooooOooo {

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public static final oOOoooOOoo f17484oOOoooOOoo = new oOOoooOOoo() { // from class: o0oO0ʗo0oO0ȩʗ.O0O0oŦO0O0oࢼŦ
            @Override // p209o0Oooo0Ooo.InterfaceC6360oOooooOooo
            /* renamed from: oOooOęoOooOၑę */
            public final void mo11630oOooOoOooO(Object obj, Object obj2) {
                O0OOoO0OOo.oOooOoOooO.m17278oOooooOooo(obj, (O000oO000o) obj2);
            }
        };

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final Map f17486oOooOoOooO = new HashMap();

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final Map f17487oOooooOooo = new HashMap();

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public oOOoooOOoo f17485oOoOoOoO = f17484oOOoooOOoo;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public static /* synthetic */ void m17278oOooooOooo(Object obj, O000oO000o o000oO000o) {
            throw new EncodingException("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
        }

        @Override // p218o0o0o0o0.InterfaceC6398oOooooOooo
        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public oOooOoOooO mo17071oOooOoOooO(Class cls, oOOoooOOoo oooooooooo) {
            this.f17486oOooOoOooO.put(cls, oooooooooo);
            this.f17487oOooooOooo.remove(cls);
            return this;
        }

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public oOooOoOooO m17280oOOoooOOoo(p218o0o0o0o0.oOooOoOooO oooooooooo) {
            oooooooooo.mo11629oOooOoOooO(this);
            return this;
        }

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public O0OOoO0OOo m17281oOoOoOoO() {
            return new O0OOoO0OOo(new HashMap(this.f17486oOooOoOooO), new HashMap(this.f17487oOooooOooo), this.f17485oOoOoOoO);
        }
    }

    public O0OOoO0OOo(Map map, Map map2, oOOoooOOoo oooooooooo) {
        this.f17482oOooOoOooO = map;
        this.f17483oOooooOooo = map2;
        this.f17481oOoOoOoO = oooooooooo;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static oOooOoOooO m17275oOooOoOooO() {
        return new oOooOoOooO();
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public byte[] m17276oOoOoOoO(Object obj) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            m17277oOooooOooo(obj, byteArrayOutputStream);
        } catch (IOException unused) {
        }
        return byteArrayOutputStream.toByteArray();
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public void m17277oOooooOooo(Object obj, OutputStream outputStream) {
        new O00ooO00oo(outputStream, this.f17482oOooOoOooO, this.f17483oOooooOooo, this.f17481oOoOoOoO).m17272OOOoOOOo(obj);
    }
}
