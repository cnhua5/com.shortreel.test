package p134OoOOOoOO;

import android.text.TextUtils;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import p001O000O000.oOOoooOOoo;
import p035O0oOO0oO.C0964oOooooOooo;
import p035O0oOO0oO.oOooOoOooO;

/* renamed from: OoOOʝOoOOǹʝ.O0oO0űO0oO0ƙű, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C1271O0oO0O0oO0 {

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static C1271O0oO0O0oO0 f3845oOOoooOOoo;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final oOooOoOooO f3848oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static final long f3847oOooooOooo = TimeUnit.HOURS.toSeconds(1);

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static final Pattern f3846oOoOoOoO = Pattern.compile("\\AA[\\w-]{38}\\z");

    public C1271O0oO0O0oO0(oOooOoOooO oooooooooo) {
        this.f3848oOooOoOooO = oooooooooo;
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public static boolean m3221O0O0oO0O0o(String str) {
        return f3846oOoOoOoO.matcher(str).matches();
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public static boolean m3222O0OOoO0OOo(String str) {
        return str.contains(":");
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static C1271O0oO0O0oO0 m3223oOOoooOOoo(oOooOoOooO oooooooooo) {
        if (f3845oOOoooOOoo == null) {
            f3845oOOoooOOoo = new C1271O0oO0O0oO0(oooooooooo);
        }
        return f3845oOOoooOOoo;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static C1271O0oO0O0oO0 m3224oOoOoOoO() {
        return m3223oOOoooOOoo(C0964oOooooOooo.m693oOooOoOooO());
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public long m3225O000oO000o() {
        return (long) (Math.random() * 1000.0d);
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public boolean m3226O00ooO00oo(oOOoooOOoo oooooooooo) {
        return TextUtils.isEmpty(oooooooooo.mo20oOooooOooo()) || oooooooooo.mo5O0OOoO0OOo() + oooooooooo.mo19oOoOoOoO() < m3228oOooooOooo() + f3847oOooooOooo;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public long m3227oOooOoOooO() {
        return this.f3848oOooOoOooO.currentTimeMillis();
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public long m3228oOooooOooo() {
        return TimeUnit.MILLISECONDS.toSeconds(m3227oOooOoOooO());
    }
}
