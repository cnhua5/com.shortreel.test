package p153OooOOOooOO;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.crashlytics.internal.common.FirebaseInstallationId;
import com.google.firebase.crashlytics.internal.concurrency.CrashlyticsWorkers;
import java.util.Locale;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import p134OoOOOoOO.O0O0oO0O0o;
import p134OoOOOoOO.O0o00O0o00;
import p153OooOOOooOO.InterfaceC1404Ooo0OOoo0O;
import p303oo0ooo0o.O00ooO00oo;

/* renamed from: OooOOɲOooOOҍɲ.Ooo00ƕOoo00ชƕ, reason: invalid class name */
/* loaded from: classes5.dex */
public class Ooo00Ooo00 implements InterfaceC1404Ooo0OOoo0O {

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public static final Pattern f4566O0O0oO0O0o = Pattern.compile("[^\\p{Alnum}]");

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public static final String f4567O0OOoO0OOo = Pattern.quote("/");

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final OoOO0OoOO0 f4568O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public InterfaceC1404Ooo0OOoo0O.oOooOoOooO f4569O00ooO00oo;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final O0O0oO0O0o f4570oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final String f4571oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final C1405Ooo0oOoo0o f4572oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final Context f4573oOooooOooo;

    public Ooo00Ooo00(Context context, String str, O0O0oO0O0o o0O0oO0O0o, OoOO0OoOO0 ooOO0OoOO0) {
        if (context == null) {
            throw new IllegalArgumentException("appContext must not be null");
        }
        if (str == null) {
            throw new IllegalArgumentException("appIdentifier must not be null");
        }
        this.f4573oOooooOooo = context;
        this.f4571oOoOoOoO = str;
        this.f4570oOOoooOOoo = o0O0oO0O0o;
        this.f4568O000oO000o = ooOO0OoOO0;
        this.f4572oOooOoOooO = new C1405Ooo0oOoo0o();
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static String m3909O000oO000o(String str) {
        return f4566O0O0oO0O0o.matcher(str).replaceAll("").toLowerCase(Locale.US);
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public static boolean m3910O0o00O0o00(String str) {
        return str != null && str.startsWith("SYN_");
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static String m3911oOoOoOoO() {
        return "SYN_" + UUID.randomUUID().toString();
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public String m3912O00ooO00oo() {
        return this.f4571oOoOoOoO;
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public String m3913O0O0oO0O0o() {
        return this.f4572oOooOoOooO.m3929oOooOoOooO(this.f4573oOooooOooo);
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public String m3914O0OOoO0OOo() {
        return String.format(Locale.US, "%s/%s", m3918O0o0oO0o0o(Build.MANUFACTURER), m3918O0o0oO0o0o(Build.MODEL));
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public String m3915O0Oo0O0Oo0() {
        return m3918O0o0oO0o0o(Build.VERSION.INCREMENTAL);
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public String m3916O0OooO0Ooo() {
        return m3918O0o0oO0o0o(Build.VERSION.RELEASE);
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public final String m3917O0o0OO0o0O(SharedPreferences sharedPreferences) {
        return sharedPreferences.getString("crashlytics.installation.id", null);
    }

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public final String m3918O0o0oO0o0o(String str) {
        return str.replaceAll(f4567O0OOoO0OOo, "");
    }

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public final boolean m3919O0oO0O0oO0() {
        InterfaceC1404Ooo0OOoo0O.oOooOoOooO oooooooooo = this.f4569O00ooO00oo;
        if (oooooooooo != null) {
            return oooooooooo.mo3925O000oO000o() == null && this.f4568O000oO000o.m3895oOOoooOOoo();
        }
        return true;
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public FirebaseInstallationId m3920oOOoooOOoo(boolean z) {
        String strMo3213oOooooOooo;
        CrashlyticsWorkers.m11361O000oO000o();
        String str = null;
        if (z) {
            try {
                strMo3213oOooooOooo = ((O0o00O0o00) Tasks.await(this.f4570oOOoooOOoo.mo3207oOooOoOooO(false), 10000L, TimeUnit.MILLISECONDS)).mo3213oOooooOooo();
            } catch (Exception e) {
                O00ooO00oo.m18593O00ooO00oo().m18600O0o0OO0o0O("Error getting Firebase authentication token.", e);
            }
        } else {
            strMo3213oOooooOooo = null;
        }
        try {
            str = (String) Tasks.await(this.f4570oOOoooOOoo.getId(), 10000L, TimeUnit.MILLISECONDS);
        } catch (Exception e2) {
            O00ooO00oo.m18593O00ooO00oo().m18600O0o0OO0o0O("Error getting Firebase installation id.", e2);
        }
        return new FirebaseInstallationId(str, strMo3213oOooooOooo);
    }

    @Override // p153OooOOOooOO.InterfaceC1404Ooo0OOoo0O
    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public synchronized InterfaceC1404Ooo0OOoo0O.oOooOoOooO mo3921oOooOoOooO() {
        if (!m3919O0oO0O0oO0()) {
            return this.f4569O00ooO00oo;
        }
        O00ooO00oo.m18593O00ooO00oo().m18597O0Oo0O0Oo0("Determining Crashlytics installation ID...");
        SharedPreferences sharedPreferencesM3744O0oo0O0oo0 = O0Oo0O0Oo0.m3744O0oo0O0oo0(this.f4573oOooooOooo);
        String string = sharedPreferencesM3744O0oo0O0oo0.getString("firebase.installation.id", null);
        O00ooO00oo.m18593O00ooO00oo().m18597O0Oo0O0Oo0("Cached Firebase Installation ID: " + string);
        if (this.f4568O000oO000o.m3895oOOoooOOoo()) {
            FirebaseInstallationId firebaseInstallationIdM3920oOOoooOOoo = m3920oOOoooOOoo(false);
            O00ooO00oo.m18593O00ooO00oo().m18597O0Oo0O0Oo0("Fetched Firebase Installation ID: " + firebaseInstallationIdM3920oOOoooOOoo.getFid());
            if (firebaseInstallationIdM3920oOOoooOOoo.getFid() == null) {
                firebaseInstallationIdM3920oOOoooOOoo = new FirebaseInstallationId(string == null ? m3911oOoOoOoO() : string, null);
            }
            if (Objects.equals(firebaseInstallationIdM3920oOOoooOOoo.getFid(), string)) {
                this.f4569O00ooO00oo = InterfaceC1404Ooo0OOoo0O.oOooOoOooO.m3923oOooOoOooO(m3917O0o0OO0o0O(sharedPreferencesM3744O0oo0O0oo0), firebaseInstallationIdM3920oOOoooOOoo);
            } else {
                this.f4569O00ooO00oo = InterfaceC1404Ooo0OOoo0O.oOooOoOooO.m3923oOooOoOooO(m3922oOooooOooo(firebaseInstallationIdM3920oOOoooOOoo.getFid(), sharedPreferencesM3744O0oo0O0oo0), firebaseInstallationIdM3920oOOoooOOoo);
            }
        } else if (m3910O0o00O0o00(string)) {
            this.f4569O00ooO00oo = InterfaceC1404Ooo0OOoo0O.oOooOoOooO.m3924oOooooOooo(m3917O0o0OO0o0O(sharedPreferencesM3744O0oo0O0oo0));
        } else {
            this.f4569O00ooO00oo = InterfaceC1404Ooo0OOoo0O.oOooOoOooO.m3924oOooooOooo(m3922oOooooOooo(m3911oOoOoOoO(), sharedPreferencesM3744O0oo0O0oo0));
        }
        O00ooO00oo.m18593O00ooO00oo().m18597O0Oo0O0Oo0("Install IDs: " + this.f4569O00ooO00oo);
        return this.f4569O00ooO00oo;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final synchronized String m3922oOooooOooo(String str, SharedPreferences sharedPreferences) {
        String strM3909O000oO000o;
        strM3909O000oO000o = m3909O000oO000o(UUID.randomUUID().toString());
        O00ooO00oo.m18593O00ooO00oo().m18597O0Oo0O0Oo0("Created new Crashlytics installation ID: " + strM3909O000oO000o + " for FID: " + str);
        sharedPreferences.edit().putString("crashlytics.installation.id", strM3909O000oO000o).putString("firebase.installation.id", str).apply();
        return strM3909O000oO000o;
    }
}
