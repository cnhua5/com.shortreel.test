package p325ooo0ooo0;

import androidx.camera.view.AbstractC1783O0oooO0ooo;
import com.google.firebase.crashlytics.internal.concurrency.CrashlyticsWorkers;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicMarkableReference;
import java.util.concurrent.atomic.AtomicReference;
import p185o00Oo00O.O0O0oO0O0o;
import p303oo0ooo0o.O00ooO00oo;
import p325ooo0ooo0.C6692O0o0oO0o0o;

/* renamed from: ooo0ɴooo0นɴ.O0o0oůO0o0oͻů */
/* loaded from: classes5.dex */
public class C6692O0o0oO0o0o {

    /* renamed from: oOoOŞoOoO๓Ş */
    public String f19194oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę */
    public final O00ooO00oo f19195oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ */
    public final CrashlyticsWorkers f19196oOooooOooo;

    /* renamed from: oOOooşoOOooವş */
    public final oOooOoOooO f19193oOOoooOOoo = new oOooOoOooO(false);

    /* renamed from: O000oŠO000o͗Š */
    public final oOooOoOooO f19190O000oO000o = new oOooOoOooO(true);

    /* renamed from: O00ooťO00ooӂť */
    public final C6690O0OooO0Ooo f19191O00ooO00oo = new C6690O0OooO0Ooo(128);

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public final AtomicMarkableReference f19192O0O0oO0O0o = new AtomicMarkableReference(null, false);

    /* renamed from: ooo0ɴooo0นɴ.O0o0oůO0o0oͻů$oOooOęoOooOၑę */
    public class oOooOoOooO {

        /* renamed from: oOoOŞoOoO๓Ş */
        public final boolean f19198oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę */
        public final AtomicMarkableReference f19199oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ */
        public final AtomicReference f19200oOooooOooo = new AtomicReference(null);

        public oOooOoOooO(boolean z) {
            this.f19198oOoOoOoO = z;
            this.f19199oOooOoOooO = new AtomicMarkableReference(new oOOoooOOoo(64, z ? 8192 : 1024), false);
        }

        /* renamed from: oOooOęoOooOၑę */
        public static /* synthetic */ void m19159oOooOoOooO(oOooOoOooO oooooooooo) throws Throwable {
            oooooooooo.f19200oOooooOooo.set(null);
            oooooooooo.m19162oOOoooOOoo();
        }

        /* renamed from: O000oŠO000o͗Š */
        public boolean m19160O000oO000o(String str, String str2) {
            synchronized (this) {
                try {
                    if (!((oOOoooOOoo) this.f19199oOooOoOooO.getReference()).m19167oOOoooOOoo(str, str2)) {
                        return false;
                    }
                    AtomicMarkableReference atomicMarkableReference = this.f19199oOooOoOooO;
                    atomicMarkableReference.set((oOOoooOOoo) atomicMarkableReference.getReference(), true);
                    m19163oOoOoOoO();
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* renamed from: O00ooťO00ooӂť */
        public void m19161O00ooO00oo(Map map) {
            synchronized (this) {
                ((oOOoooOOoo) this.f19199oOooOoOooO.getReference()).m19166O000oO000o(map);
                AtomicMarkableReference atomicMarkableReference = this.f19199oOooOoOooO;
                atomicMarkableReference.set((oOOoooOOoo) atomicMarkableReference.getReference(), true);
            }
            m19163oOoOoOoO();
        }

        /* renamed from: oOOooşoOOooವş */
        public final void m19162oOOoooOOoo() throws Throwable {
            Map mapM19168oOooOoOooO;
            synchronized (this) {
                try {
                    if (this.f19199oOooOoOooO.isMarked()) {
                        mapM19168oOooOoOooO = ((oOOoooOOoo) this.f19199oOooOoOooO.getReference()).m19168oOooOoOooO();
                        AtomicMarkableReference atomicMarkableReference = this.f19199oOooOoOooO;
                        atomicMarkableReference.set((oOOoooOOoo) atomicMarkableReference.getReference(), false);
                    } else {
                        mapM19168oOooOoOooO = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (mapM19168oOooOoOooO != null) {
                C6692O0o0oO0o0o.this.f19195oOooOoOooO.m19098O0ooO0oo(C6692O0o0oO0o0o.this.f19194oOoOoOoO, mapM19168oOooOoOooO, this.f19198oOoOoOoO);
            }
        }

        /* renamed from: oOoOŞoOoO๓Ş */
        public final void m19163oOoOoOoO() {
            Runnable runnable = new Runnable() { // from class: ooo0ɴooo0นɴ.O0o0OŮO0o0OࢎŮ
                @Override // java.lang.Runnable
                public final void run() throws Throwable {
                    C6692O0o0oO0o0o.oOooOoOooO.m19159oOooOoOooO(this.f19189oOOoooOOoo);
                }
            };
            if (AbstractC1783O0oooO0ooo.m4742oOooOoOooO(this.f19200oOooooOooo, null, runnable)) {
                C6692O0o0oO0o0o.this.f19196oOooooOooo.diskWrite.m19020oOOoooOOoo(runnable);
            }
        }

        /* renamed from: oOoooĚoOoooюĚ */
        public Map m19164oOooooOooo() {
            return ((oOOoooOOoo) this.f19199oOooOoOooO.getReference()).m19168oOooOoOooO();
        }
    }

    public C6692O0o0oO0o0o(String str, O0O0oO0O0o o0O0oO0O0o, CrashlyticsWorkers crashlyticsWorkers) {
        this.f19194oOoOoOoO = str;
        this.f19195oOooOoOooO = new O00ooO00oo(o0O0oO0O0o);
        this.f19196oOooooOooo = crashlyticsWorkers;
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public static C6692O0o0oO0o0o m19146O0Oo0O0Oo0(String str, O0O0oO0O0o o0O0oO0O0o, CrashlyticsWorkers crashlyticsWorkers) {
        O00ooO00oo o00ooO00oo = new O00ooO00oo(o0O0oO0O0o);
        C6692O0o0oO0o0o c6692O0o0oO0o0o = new C6692O0o0oO0o0o(str, o0O0oO0O0o, crashlyticsWorkers);
        ((oOOoooOOoo) c6692O0o0oO0o0o.f19193oOOoooOOoo.f19199oOooOoOooO.getReference()).m19166O000oO000o(o00ooO00oo.m19093O0Oo0O0Oo0(str, false));
        ((oOOoooOOoo) c6692O0o0oO0o0o.f19190O000oO000o.f19199oOooOoOooO.getReference()).m19166O000oO000o(o00ooO00oo.m19093O0Oo0O0Oo0(str, true));
        c6692O0o0oO0o0o.f19192O0O0oO0O0o.set(o00ooO00oo.m19095O0o00O0o00(str), false);
        c6692O0o0oO0o0o.f19191O00ooO00oo.m19143oOoOoOoO(o00ooO00oo.m19094O0OooO0Ooo(str));
        return c6692O0o0oO0o0o;
    }

    /* renamed from: O0OooūO0Oooېū */
    public static String m19147O0OooO0Ooo(String str, O0O0oO0O0o o0O0oO0O0o) {
        return new O00ooO00oo(o0O0oO0O0o).m19095O0o00O0o00(str);
    }

    /* renamed from: oOooOęoOooOၑę */
    public static /* synthetic */ void m19150oOooOoOooO(C6692O0o0oO0o0o c6692O0o0oO0o0o, String str, Map map, List list) throws Throwable {
        if (c6692O0o0oO0o0o.m19155O0OOoO0OOo() != null) {
            c6692O0o0oO0o0o.f19195oOooOoOooO.m19099OOOoOOOo(str, c6692O0o0oO0o0o.m19155O0OOoO0OOo());
        }
        if (!map.isEmpty()) {
            c6692O0o0oO0o0o.f19195oOooOoOooO.m19096O0oo0O0oo0(str, map);
        }
        if (list.isEmpty()) {
            return;
        }
        c6692O0o0oO0o0o.f19195oOooOoOooO.m19097O0oooO0ooo(str, list);
    }

    /* renamed from: O000oŠO000o͗Š */
    public Map m19152O000oO000o(Map map) {
        if (map.isEmpty()) {
            return this.f19193oOOoooOOoo.m19164oOooooOooo();
        }
        HashMap map2 = new HashMap(this.f19193oOOoooOOoo.m19164oOooooOooo());
        int i = 0;
        for (Map.Entry entry : map.entrySet()) {
            String strM19165oOoOoOoO = oOOoooOOoo.m19165oOoOoOoO((String) entry.getKey(), 1024);
            if (map2.size() < 64 || map2.containsKey(strM19165oOoOoOoO)) {
                map2.put(strM19165oOoOoOoO, oOOoooOOoo.m19165oOoOoOoO((String) entry.getValue(), 1024));
            } else {
                i++;
            }
        }
        if (i > 0) {
            O00ooO00oo.m18593O00ooO00oo().m18599O0o00O0o00("Ignored " + i + " keys when adding event specific keys. Maximum allowable: 1024");
        }
        return Collections.unmodifiableMap(map2);
    }

    /* renamed from: O00ooťO00ooӂť */
    public Map m19153O00ooO00oo() {
        return this.f19190O000oO000o.m19164oOooooOooo();
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public List m19154O0O0oO0O0o() {
        return this.f19191O00ooO00oo.m19144oOooOoOooO();
    }

    /* renamed from: O0OOoŨO0OOoચŨ */
    public String m19155O0OOoO0OOo() {
        return (String) this.f19192O0O0oO0O0o.getReference();
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ */
    public void m19156O0o00O0o00(Map map) {
        this.f19193oOOoooOOoo.m19161O00ooO00oo(map);
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ */
    public boolean m19157O0o0OO0o0O(String str, String str2) {
        return this.f19190O000oO000o.m19160O000oO000o(str, str2);
    }

    /* renamed from: O0o0oůO0o0oͻů */
    public void m19158O0o0oO0o0o(final String str) {
        synchronized (this.f19194oOoOoOoO) {
            this.f19194oOoOoOoO = str;
            final Map mapM19164oOooooOooo = this.f19193oOOoooOOoo.m19164oOooooOooo();
            final List listM19145oOooooOooo = this.f19191O00ooO00oo.m19145oOooooOooo();
            this.f19196oOooooOooo.diskWrite.m19020oOOoooOOoo(new Runnable() { // from class: ooo0ɴooo0นɴ.O0o00ŬO0o00̹Ŭ
                @Override // java.lang.Runnable
                public final void run() throws Throwable {
                    C6692O0o0oO0o0o.m19150oOooOoOooO(this.f19188oOOoooOOoo, str, mapM19164oOooooOooo, listM19145oOooooOooo);
                }
            });
        }
    }
}
