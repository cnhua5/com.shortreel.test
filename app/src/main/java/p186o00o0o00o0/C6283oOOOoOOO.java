package p186o00o0o00o0;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import com.bytedance.applog.IOaidObserver;
import com.bytedance.applog.log.LoggerImpl;
import com.bytedance.bdtracker.C2763oOooooOooo;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONObject;
import p187o00ooo00oo.AbstractC6323oOooooOooo;
import p187o00ooo00oo.oOooOoOooO;
import p193o0O0Oo0O0O.C6333oOooooOooo;

/* renamed from: o00o0Ʃo00o0శƩ.oOOOǠoOOOྺǠ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C6283oOOOoOOO {

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public static final String f16775O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public static final String f16776O0Oo0O0Oo0;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public static final List f16777O0OooO0Ooo;

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public static InterfaceC6240o000Oo000O f16778O0o00O0o00;

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public static String f16779O0o0OO0o0O;

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public static Map f16780O0o0oO0o0o;

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final Context f16781O000oO000o;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public Long f16783O0O0oO0O0o;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final C6297oo00ooo00o f16784oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final boolean f16785oOoOoOoO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final p187o00ooo00oo.oOooOoOooO f16787oOooooOooo;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final ReentrantLock f16786oOooOoOooO = new ReentrantLock();

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final AtomicBoolean f16782O00ooO00oo = new AtomicBoolean(false);

    /* renamed from: o00o0Ʃo00o0శƩ.oOOOǠoOOOྺǠ$oOooOęoOooOၑę, reason: invalid class name */
    public class oOooOoOooO implements Runnable {
        public oOooOoOooO() {
        }

        @Override // java.lang.Runnable
        public void run() {
            LoggerImpl.global().debug(1, "Oaid#init switch thread", new Object[0]);
            C6283oOOOoOOO.this.m16599O0O0oO0O0o();
        }
    }

    static {
        String str = C6283oOOOoOOO.class.getSimpleName() + "#";
        f16775O0OOoO0OOo = str;
        f16776O0Oo0O0Oo0 = str;
        f16777O0OooO0Ooo = new ArrayList();
    }

    public C6283oOOOoOOO(Context context) {
        this.f16781O000oO000o = context.getApplicationContext();
        p187o00ooo00oo.oOooOoOooO ooooooooooM16711oOooOoOooO = AbstractC6323oOooooOooo.m16711oOooOoOooO(context);
        this.f16787oOooooOooo = ooooooooooM16711oOooOoOooO;
        if (ooooooooooM16711oOooOoOooO != null) {
            this.f16785oOoOoOoO = ooooooooooM16711oOooOoOooO.mo16710oOooooOooo(context);
        } else {
            this.f16785oOoOoOoO = false;
        }
        this.f16784oOOoooOOoo = new C6297oo00ooo00o(context);
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static void m16593O00ooO00oo(JSONObject jSONObject, String str, Object obj) {
        if (TextUtils.isEmpty(str) || obj == null) {
            return;
        }
        try {
            jSONObject.put(str, obj);
        } catch (Throwable th) {
            LoggerImpl.global().error(1, "Oaid#JSON put failed", th, new Object[0]);
        }
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public static void m16594O0OOoO0OOo(IOaidObserver iOaidObserver) {
        List list = f16777O0OooO0Ooo;
        synchronized (list) {
            list.remove(iOaidObserver);
        }
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public static Object[] m16595O0Oo0O0Oo0() {
        Object[] array;
        List list = f16777O0OooO0Ooo;
        synchronized (list) {
            try {
                array = list.size() > 0 ? list.toArray() : null;
            } catch (Throwable th) {
                throw th;
            }
        }
        return array;
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static void m16596oOOoooOOoo(Map map, Object obj, Object obj2) {
        if (obj == null || obj2 == null) {
            return;
        }
        map.put(obj, obj2);
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static void m16597oOoOoOoO(IOaidObserver iOaidObserver) {
        InterfaceC6240o000Oo000O interfaceC6240o000Oo000O;
        List list = f16777O0OooO0Ooo;
        synchronized (list) {
            list.add(iOaidObserver);
        }
        String str = f16779O0o0OO0o0O;
        if (str != null) {
            m16598oOooooOooo(new IOaidObserver.Oaid(str), new Object[]{iOaidObserver});
        }
        Map map = f16780O0o0oO0o0o;
        if (map == null || (interfaceC6240o000Oo000O = f16778O0o00O0o00) == null) {
            return;
        }
        ((C2763oOooooOooo.C0145oOooooOooo) interfaceC6240o000Oo000O).m6976oOooOoOooO(map);
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static void m16598oOooooOooo(IOaidObserver.Oaid oaid, Object[] objArr) {
        if (oaid == null || objArr == null) {
            return;
        }
        for (Object obj : objArr) {
            ((IOaidObserver) obj).onOaidLoaded(oaid);
        }
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final void m16599O0O0oO0O0o() {
        String str;
        Boolean boolValueOf;
        int iIntValue;
        oOooOoOooO.C0684oOooOoOooO c0684oOooOoOooOMo16709oOooOoOooO;
        LoggerImpl.global().debug(1, "Oaid#initOaid", new Object[0]);
        try {
            this.f16786oOooOoOooO.lock();
            LoggerImpl.global().debug(1, "Oaid#initOaid exec", new Object[0]);
            C6288oOo0OoOo0O c6288oOo0OoOo0OM16620oOooOoOooO = this.f16784oOOoooOOoo.m16620oOooOoOooO();
            LoggerImpl.global().debug(1, "Oaid#initOaid fetch={}", c6288oOo0OoOo0OM16620oOooOoOooO);
            if (c6288oOo0OoOo0OM16620oOooOoOooO != null) {
                f16779O0o0OO0o0O = c6288oOo0OoOo0OM16620oOooOoOooO.f16797oOooOoOooO;
                f16780O0o0oO0o0o = c6288oOo0OoOo0OM16620oOooOoOooO.m16603oOooOoOooO();
            }
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            Context context = this.f16781O000oO000o;
            p187o00ooo00oo.oOooOoOooO oooooooooo = this.f16787oOooooOooo;
            C6288oOo0OoOo0O c6288oOo0OoOo0O = null;
            String string = null;
            if (oooooooooo == null || (c0684oOooOoOooOMo16709oOooOoOooO = oooooooooo.mo16709oOooOoOooO(context)) == null) {
                str = null;
                boolValueOf = null;
            } else {
                str = c0684oOooOoOooOMo16709oOooOoOooO.f16922oOooOoOooO;
                boolValueOf = Boolean.valueOf(c0684oOooOoOooOMo16709oOooOoOooO.f16923oOooooOooo);
                if (c0684oOooOoOooOMo16709oOooOoOooO instanceof C6333oOooooOooo.oOooOoOooO) {
                    this.f16783O0O0oO0O0o = Long.valueOf(((C6333oOooooOooo.oOooOoOooO) c0684oOooOoOooOMo16709oOooOoOooO).f17028oOoOoOoO);
                }
            }
            Pair pair = new Pair(str, boolValueOf);
            long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
            if (pair.first != null) {
                if (c6288oOo0OoOo0OM16620oOooOoOooO != null) {
                    string = c6288oOo0OoOo0OM16620oOooOoOooO.f16798oOooooOooo;
                    iIntValue = c6288oOo0OoOo0OM16620oOooOoOooO.f16793O00ooO00oo.intValue() + 1;
                } else {
                    iIntValue = -1;
                }
                if (TextUtils.isEmpty(string)) {
                    string = UUID.randomUUID().toString();
                }
                if (iIntValue <= 0) {
                    iIntValue = 1;
                }
                C6288oOo0OoOo0O c6288oOo0OoOo0O2 = new C6288oOo0OoOo0O((String) pair.first, string, (Boolean) pair.second, Long.valueOf(jElapsedRealtime2), Long.valueOf(System.currentTimeMillis()), Integer.valueOf(iIntValue), this.f16783O0O0oO0O0o);
                this.f16784oOOoooOOoo.m16621oOooooOooo(c6288oOo0OoOo0O2);
                c6288oOo0OoOo0O = c6288oOo0OoOo0O2;
            }
            if (c6288oOo0OoOo0O != null) {
                f16779O0o0OO0o0O = c6288oOo0OoOo0O.f16797oOooOoOooO;
                f16780O0o0oO0o0o = c6288oOo0OoOo0O.m16603oOooOoOooO();
            }
            LoggerImpl.global().debug(1, "Oaid#initOaid oaidModel={}", c6288oOo0OoOo0O);
            this.f16786oOooOoOooO.unlock();
            m16598oOooooOooo(new IOaidObserver.Oaid(f16779O0o0OO0o0O), m16595O0Oo0O0Oo0());
            InterfaceC6240o000Oo000O interfaceC6240o000Oo000O = f16778O0o00O0o00;
            if (interfaceC6240o000Oo000O != null) {
                ((C2763oOooooOooo.C0145oOooooOooo) interfaceC6240o000Oo000O).m6976oOooOoOooO(f16780O0o0oO0o0o);
            }
        } catch (Throwable th) {
            this.f16786oOooOoOooO.unlock();
            m16598oOooooOooo(new IOaidObserver.Oaid(f16779O0o0OO0o0O), m16595O0Oo0O0Oo0());
            InterfaceC6240o000Oo000O interfaceC6240o000Oo000O2 = f16778O0o00O0o00;
            if (interfaceC6240o000Oo000O2 != null) {
                ((C2763oOooooOooo.C0145oOooooOooo) interfaceC6240o000Oo000O2).m6976oOooOoOooO(f16780O0o0oO0o0o);
            }
            throw th;
        }
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public void m16600oOooOoOooO() {
        LoggerImpl.global().debug(1, "Oaid#init", new Object[0]);
        if (this.f16782O00ooO00oo.compareAndSet(false, true)) {
            oOooOoOooO oooooooooo = new oOooOoOooO();
            String str = f16776O0Oo0O0Oo0 + "-query";
            if (TextUtils.isEmpty(str)) {
                str = "TrackerDr";
            }
            new Thread(new RunnableC6274oO0oOoO0oO(oooooooooo, str), str).start();
        }
    }
}
