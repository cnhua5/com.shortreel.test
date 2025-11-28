package p196o0O0o0O0;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.crashlytics.internal.concurrency.CrashlyticsWorkers;
import java.util.Locale;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONObject;
import p153OooOOOooOO.C1411o000Oo000O;
import p153OooOOOooOO.EnumC1403OoOoOoOo;
import p153OooOOOooOO.O0Oo0O0Oo0;
import p153OooOOOooOO.OoO0OOoO0O;
import p153OooOOOooOO.OoOO0OoOO0;
import p153OooOOOooOO.Ooo00Ooo00;
import p191o00o00.C6330oOooooOooo;
import p196o0O0o0O0.O0O0oO0O0o;
import p303oo0ooo0o.O00ooO00oo;

/* renamed from: o0O0ʆo0O0ೃʆ.O0O0oŦO0O0oࢼŦ */
/* loaded from: classes5.dex */
public class O0O0oO0O0o implements InterfaceC6335O0OooO0Ooo {

    /* renamed from: O000oŠO000o͗Š */
    public final C6339oOooOoOooO f17043O000oO000o;

    /* renamed from: O00ooťO00ooӂť */
    public final InterfaceC6336O0o0OO0o0O f17044O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public final OoOO0OoOO0 f17045O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ */
    public final AtomicReference f17046O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public final AtomicReference f17047O0Oo0O0Oo0;

    /* renamed from: oOOooşoOOooವş */
    public final OoO0OOoO0O f17048oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş */
    public final O0OOoO0OOo f17049oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę */
    public final Context f17050oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ */
    public final O0o00O0o00 f17051oOooooOooo;

    /* renamed from: o0O0ʆo0O0ೃʆ.O0O0oŦO0O0oࢼŦ$oOooOęoOooOၑę */
    public class oOooOoOooO implements SuccessContinuation {

        /* renamed from: oOooOęoOooOၑę */
        public final /* synthetic */ CrashlyticsWorkers f17052oOooOoOooO;

        public oOooOoOooO(CrashlyticsWorkers crashlyticsWorkers) {
            this.f17052oOooOoOooO = crashlyticsWorkers;
        }

        @Override // com.google.android.gms.tasks.SuccessContinuation
        /* renamed from: oOoooĚoOoooюĚ */
        public Task then(Void r5) throws Throwable {
            JSONObject jSONObject = (JSONObject) this.f17052oOooOoOooO.network.m19021oOoOoOoO().submit(new Callable() { // from class: o0O0ʆo0O0ೃʆ.O00ooťO00ooӂť
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    O0O0oO0O0o.oOooOoOooO oooooooooo = this.f17042oOOoooOOoo;
                    return O0O0oO0O0o.this.f17044O00ooO00oo.mo16848oOooOoOooO(O0O0oO0O0o.this.f17051oOooooOooo, true);
                }
            }).get();
            if (jSONObject != null) {
                oOOoooOOoo ooooooooooM16846oOooooOooo = O0O0oO0O0o.this.f17049oOoOoOoO.m16846oOooooOooo(jSONObject);
                O0O0oO0O0o.this.f17043O000oO000o.m16860oOoOoOoO(ooooooooooM16846oOooooOooo.f17069oOoOoOoO, jSONObject);
                O0O0oO0O0o.this.m16839O0oo0O0oo0(jSONObject, "Loaded settings: ");
                O0O0oO0O0o o0O0oO0O0o = O0O0oO0O0o.this;
                o0O0oO0O0o.m16840O0ooO0oo(o0O0oO0O0o.f17051oOooooOooo.f17056O00ooO00oo);
                O0O0oO0O0o.this.f17046O0OOoO0OOo.set(ooooooooooM16846oOooooOooo);
                ((TaskCompletionSource) O0O0oO0O0o.this.f17047O0Oo0O0Oo0.get()).trySetResult(ooooooooooM16846oOooooOooo);
            }
            return Tasks.forResult(null);
        }
    }

    public O0O0oO0O0o(Context context, O0o00O0o00 o0o00O0o00, OoO0OOoO0O ooO0OOoO0O, O0OOoO0OOo o0OOoO0OOo, C6339oOooOoOooO c6339oOooOoOooO, InterfaceC6336O0o0OO0o0O interfaceC6336O0o0OO0o0O, OoOO0OoOO0 ooOO0OoOO0) {
        AtomicReference atomicReference = new AtomicReference();
        this.f17046O0OOoO0OOo = atomicReference;
        this.f17047O0Oo0O0Oo0 = new AtomicReference(new TaskCompletionSource());
        this.f17050oOooOoOooO = context;
        this.f17051oOooooOooo = o0o00O0o00;
        this.f17048oOOoooOOoo = ooO0OOoO0O;
        this.f17049oOoOoOoO = o0OOoO0OOo;
        this.f17043O000oO000o = c6339oOooOoOooO;
        this.f17044O00ooO00oo = interfaceC6336O0o0OO0o0O;
        this.f17045O0O0oO0O0o = ooOO0OoOO0;
        atomicReference.set(C6340oOooooOooo.m16863oOooooOooo(ooO0OOoO0O));
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ */
    public static O0O0oO0O0o m16831O0o0OO0o0O(Context context, String str, Ooo00Ooo00 ooo00Ooo00, C6330oOooooOooo c6330oOooooOooo, String str2, String str3, p185o00Oo00O.O0O0oO0O0o o0O0oO0O0o, OoOO0OoOO0 ooOO0OoOO0) {
        String strM3913O0O0oO0O0o = ooo00Ooo00.m3913O0O0oO0O0o();
        C1411o000Oo000O c1411o000Oo000O = new C1411o000Oo000O();
        return new O0O0oO0O0o(context, new O0o00O0o00(str, ooo00Ooo00.m3914O0OOoO0OOo(), ooo00Ooo00.m3915O0Oo0O0Oo0(), ooo00Ooo00.m3916O0OooO0Ooo(), ooo00Ooo00, O0Oo0O0Oo0.m3735O0OOoO0OOo(O0Oo0O0Oo0.m3740O0o0oO0o0o(context), str, str3, str2), str3, str2, EnumC1403OoOoOoOo.m3907oOooooOooo(strM3913O0O0oO0O0o).m3908oOoOoOoO()), c1411o000Oo000O, new O0OOoO0OOo(c1411o000Oo000O), new C6339oOooOoOooO(o0O0oO0O0o), new oOoOoOoO(String.format(Locale.US, "https://firebase-settings.crashlytics.com/spi/v2/platforms/android/gmp/%s/settings", str), c6330oOooooOooo), ooOO0OoOO0);
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ */
    public boolean m16834O0o00O0o00() {
        return !m16836O0oO0O0oO0().equals(this.f17051oOooooOooo.f17056O00ooO00oo);
    }

    /* renamed from: O0o0oůO0o0oͻů */
    public final oOOoooOOoo m16835O0o0oO0o0o(O000oO000o o000oO000o) throws Throwable {
        oOOoooOOoo oooooooooo = null;
        try {
            if (!O000oO000o.SKIP_CACHE_LOOKUP.equals(o000oO000o)) {
                JSONObject jSONObjectM16862oOooooOooo = this.f17043O000oO000o.m16862oOooooOooo();
                if (jSONObjectM16862oOooooOooo != null) {
                    oOOoooOOoo ooooooooooM16846oOooooOooo = this.f17049oOoOoOoO.m16846oOooooOooo(jSONObjectM16862oOooooOooo);
                    if (ooooooooooM16846oOooooOooo == null) {
                        O00ooO00oo.m18593O00ooO00oo().m18594O000oO000o("Failed to parse cached settings data.", null);
                        return null;
                    }
                    m16839O0oo0O0oo0(jSONObjectM16862oOooooOooo, "Loaded cached settings: ");
                    long jMo3883oOooOoOooO = this.f17048oOOoooOOoo.mo3883oOooOoOooO();
                    if (!O000oO000o.IGNORE_CACHE_EXPIRATION.equals(o000oO000o) && ooooooooooM16846oOooooOooo.m16852oOooOoOooO(jMo3883oOooOoOooO)) {
                        O00ooO00oo.m18593O00ooO00oo().m18597O0Oo0O0Oo0("Cached settings have expired.");
                        return null;
                    }
                    try {
                        O00ooO00oo.m18593O00ooO00oo().m18597O0Oo0O0Oo0("Returning cached settings.");
                        return ooooooooooM16846oOooooOooo;
                    } catch (Exception e) {
                        e = e;
                        oooooooooo = ooooooooooM16846oOooooOooo;
                        O00ooO00oo.m18593O00ooO00oo().m18594O000oO000o("Failed to get cached settings", e);
                        return oooooooooo;
                    }
                }
                O00ooO00oo.m18593O00ooO00oo().m18604oOooooOooo("No cached settings data found.");
            }
            return null;
        } catch (Exception e2) {
            e = e2;
        }
    }

    /* renamed from: O0oO0űO0oO0ƙű */
    public final String m16836O0oO0O0oO0() {
        return O0Oo0O0Oo0.m3744O0oo0O0oo0(this.f17050oOooOoOooO).getString("existing_instance_identifier", "");
    }

    /* renamed from: O0oOOŲO0oOOࢲŲ */
    public Task m16837O0oOOO0oOO(CrashlyticsWorkers crashlyticsWorkers) {
        return m16838O0oOoO0oOo(O000oO000o.USE_CACHE, crashlyticsWorkers);
    }

    /* renamed from: O0oOoųO0oOoৈų */
    public Task m16838O0oOoO0oOo(O000oO000o o000oO000o, CrashlyticsWorkers crashlyticsWorkers) throws Throwable {
        oOOoooOOoo ooooooooooM16835O0o0oO0o0o;
        if (!m16834O0o00O0o00() && (ooooooooooM16835O0o0oO0o0o = m16835O0o0oO0o0o(o000oO000o)) != null) {
            this.f17046O0OOoO0OOo.set(ooooooooooM16835O0o0oO0o0o);
            ((TaskCompletionSource) this.f17047O0Oo0O0Oo0.get()).trySetResult(ooooooooooM16835O0o0oO0o0o);
            return Tasks.forResult(null);
        }
        oOOoooOOoo ooooooooooM16835O0o0oO0o0o2 = m16835O0o0oO0o0o(O000oO000o.IGNORE_CACHE_EXPIRATION);
        if (ooooooooooM16835O0o0oO0o0o2 != null) {
            this.f17046O0OOoO0OOo.set(ooooooooooM16835O0o0oO0o0o2);
            ((TaskCompletionSource) this.f17047O0Oo0O0Oo0.get()).trySetResult(ooooooooooM16835O0o0oO0o0o2);
        }
        return this.f17045O0O0oO0O0o.m3894O0Oo0O0Oo0().onSuccessTask(crashlyticsWorkers.common, new oOooOoOooO(crashlyticsWorkers));
    }

    /* renamed from: O0oo0ŴO0oo0ဉŴ */
    public final void m16839O0oo0O0oo0(JSONObject jSONObject, String str) {
        O00ooO00oo.m18593O00ooO00oo().m18604oOooooOooo(str + jSONObject.toString());
    }

    /* renamed from: O0ooŵO0ooॷŵ */
    public final boolean m16840O0ooO0oo(String str) {
        SharedPreferences.Editor editorEdit = O0Oo0O0Oo0.m3744O0oo0O0oo0(this.f17050oOooOoOooO).edit();
        editorEdit.putString("existing_instance_identifier", str);
        editorEdit.apply();
        return true;
    }

    @Override // p196o0O0o0O0.InterfaceC6335O0OooO0Ooo
    /* renamed from: oOooOęoOooOၑę */
    public oOOoooOOoo mo16841oOooOoOooO() {
        return (oOOoooOOoo) this.f17046O0OOoO0OOo.get();
    }

    @Override // p196o0O0o0O0.InterfaceC6335O0OooO0Ooo
    /* renamed from: oOoooĚoOoooюĚ */
    public Task mo16842oOooooOooo() {
        return ((TaskCompletionSource) this.f17047O0Oo0O0Oo0.get()).getTask();
    }
}
