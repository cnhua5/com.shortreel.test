package p313ooOOoooOOo;

import android.util.Base64;
import p313ooOOoooOOo.oOOoooOOoo;
import p317ooOo0ooOo0.O000oO000o;

/* renamed from: ooOOoȂooOOoྔȂ.O0oOoųO0oOoৈų, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC6650O0oOoO0oOo {

    /* renamed from: ooOOoȂooOOoྔȂ.O0oOoųO0oOoৈų$oOooOęoOooOၑę, reason: invalid class name */
    public static abstract class oOooOoOooO {
        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public abstract oOooOoOooO mo18844oOOoooOOoo(O000oO000o o000oO000o);

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public abstract oOooOoOooO mo18845oOoOoOoO(byte[] bArr);

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public abstract AbstractC6650O0oOoO0oOo mo18846oOooOoOooO();

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public abstract oOooOoOooO mo18847oOooooOooo(String str);
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static oOooOoOooO m18838oOooOoOooO() {
        return new oOOoooOOoo.C6654oOooooOooo().mo18844oOOoooOOoo(O000oO000o.DEFAULT);
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public boolean m18839O000oO000o() {
        return mo18842oOoOoOoO() != null;
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public AbstractC6650O0oOoO0oOo m18840O00ooO00oo(O000oO000o o000oO000o) {
        return m18838oOooOoOooO().mo18847oOooooOooo(mo18843oOooooOooo()).mo18844oOOoooOOoo(o000oO000o).mo18845oOoOoOoO(mo18842oOoOoOoO()).mo18846oOooOoOooO();
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public abstract O000oO000o mo18841oOOoooOOoo();

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public abstract byte[] mo18842oOoOoOoO();

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public abstract String mo18843oOooooOooo();

    public final String toString() {
        return String.format("TransportContext(%s, %s, %s)", mo18843oOooooOooo(), mo18841oOOoooOOoo(), mo18842oOoOoOoO() == null ? "" : Base64.encodeToString(mo18842oOoOoOoO(), 2));
    }
}
