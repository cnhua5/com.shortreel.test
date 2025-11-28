package p226o0oOoo0oOo;

import android.content.Context;
import android.util.Base64OutputStream;
import androidx.core.os.UserManagerCompat;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.thinkup.core.common.n0.m.on;
import java.io.ByteArrayOutputStream;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.zip.GZIPOutputStream;
import org.json.JSONArray;
import org.json.JSONObject;
import p011O00oO00o.O0Oo0O0Oo0;
import p233o0ooo0oo.InterfaceC6468oOooooOooo;
import p256oOO0oOO0.O000oO000o;
import p280oOoOoOoO.InterfaceC6538oOooOoOooO;
import p286oOoooOoo.C6553O0oo0O0oo0;
import p286oOoooOoo.C6557Oo0oOOo0oO;
import p286oOoooOoo.C6559oOoOoOoO;
import p286oOoooOoo.O0O0oO0O0o;
import p286oOoooOoo.OOOoOOOo;
import p286oOoooOoo.oOOoooOOoo;

/* renamed from: o0oOoʚo0oOoຯʚ.O00ooťO00ooӂť */
/* loaded from: classes5.dex */
public class O00ooO00oo implements O0Oo0O0Oo0, InterfaceC6426O0OooO0Ooo {

    /* renamed from: O000oŠO000o͗Š */
    public final Executor f17522O000oO000o;

    /* renamed from: oOOooşoOOooವş */
    public final Set f17523oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş */
    public final InterfaceC6468oOooooOooo f17524oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę */
    public final InterfaceC6468oOooooOooo f17525oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ */
    public final Context f17526oOooooOooo;

    public O00ooO00oo(final Context context, final String str, Set set, InterfaceC6468oOooooOooo interfaceC6468oOooooOooo, Executor executor) {
        this(new OOOoOOOo(new InterfaceC6468oOooooOooo() { // from class: o0oOoʚo0oOoຯʚ.oOoOŞoOoO๓Ş
            @Override // p233o0ooo0oo.InterfaceC6468oOooooOooo
            public final Object get() {
                return O00ooO00oo.m17295oOoOoOoO(context, str);
            }
        }), set, executor, interfaceC6468oOooooOooo, context);
    }

    /* renamed from: O000oŠO000o͗Š */
    public static /* synthetic */ Void m17292O000oO000o(O00ooO00oo o00ooO00oo) {
        synchronized (o00ooO00oo) {
            ((C6430O0oOOO0oOO) o00ooO00oo.f17525oOooOoOooO.get()).m17309O0OooO0Ooo(System.currentTimeMillis(), ((O0Oo0O0Oo0) o00ooO00oo.f17524oOoOoOoO.get()).getUserAgent());
        }
        return null;
    }

    /* renamed from: O00ooťO00ooӂť */
    public static C6559oOoOoOoO m17293O00ooO00oo() {
        final C6557Oo0oOOo0oO c6557Oo0oOOo0oOM18289oOooOoOooO = C6557Oo0oOOo0oO.m18289oOooOoOooO(InterfaceC6538oOooOoOooO.class, Executor.class);
        return C6559oOoOoOoO.m18302oOOoooOOoo(O00ooO00oo.class, O0Oo0O0Oo0.class, InterfaceC6426O0OooO0Ooo.class).m18323oOooooOooo(C6553O0oo0O0oo0.m18259O0Oo0O0Oo0(Context.class)).m18323oOooooOooo(C6553O0oo0O0oo0.m18259O0Oo0O0Oo0(O000oO000o.class)).m18323oOooooOooo(C6553O0oo0O0oo0.m18263O0o0oO0o0o(O0O0oO0O0o.class)).m18323oOooooOooo(C6553O0oo0O0oo0.m18261O0o00O0o00(O0Oo0O0Oo0.class)).m18323oOooooOooo(C6553O0oo0O0oo0.m18260O0OooO0Ooo(c6557Oo0oOOo0oOM18289oOooOoOooO)).m18316O000oO000o(new O0O0oO0O0o() { // from class: o0oOoʚo0oOoຯʚ.oOoooĚoOoooюĚ
            @Override // p286oOoooOoo.O0O0oO0O0o
            /* renamed from: oOooOęoOooOၑę */
            public final Object mo85oOooOoOooO(oOOoooOOoo oooooooooo) {
                return O00ooO00oo.m17294oOOoooOOoo(c6557Oo0oOOo0oOM18289oOooOoOooO, oooooooooo);
            }
        }).m18322oOoOoOoO();
    }

    /* renamed from: oOOooşoOOooವş */
    public static /* synthetic */ O00ooO00oo m17294oOOoooOOoo(C6557Oo0oOOo0oO c6557Oo0oOOo0oO, oOOoooOOoo oooooooooo) {
        return new O00ooO00oo((Context) oooooooooo.mo18295oOooOoOooO(Context.class), ((O000oO000o) oooooooooo.mo18295oOooOoOooO(O000oO000o.class)).m18031O0oo0O0oo0(), oooooooooo.m18296oOooooOooo(O0O0oO0O0o.class), oooooooooo.mo18294oOOoooOOoo(O0Oo0O0Oo0.class), (Executor) oooooooooo.mo18291O000oO000o(c6557Oo0oOOo0oO));
    }

    /* renamed from: oOoOŞoOoO๓Ş */
    public static /* synthetic */ C6430O0oOOO0oOO m17295oOoOoOoO(Context context, String str) {
        return new C6430O0oOOO0oOO(context, str);
    }

    /* renamed from: oOoooĚoOoooюĚ */
    public static /* synthetic */ String m17296oOooooOooo(O00ooO00oo o00ooO00oo) {
        String string;
        synchronized (o00ooO00oo) {
            try {
                C6430O0oOOO0oOO c6430O0oOOO0oOO = (C6430O0oOOO0oOO) o00ooO00oo.f17525oOooOoOooO.get();
                List listM17305O00ooO00oo = c6430O0oOOO0oOO.m17305O00ooO00oo();
                c6430O0oOOO0oOO.m17304O000oO000o();
                JSONArray jSONArray = new JSONArray();
                for (int i = 0; i < listM17305O00ooO00oo.size(); i++) {
                    AbstractC6431O0oOoO0oOo abstractC6431O0oOoO0oOo = (AbstractC6431O0oOoO0oOo) listM17305O00ooO00oo.get(i);
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(on.m0, abstractC6431O0oOoO0oOo.mo17314oOoOoOoO());
                    jSONObject.put("dates", new JSONArray((Collection) abstractC6431O0oOoO0oOo.mo17315oOooooOooo()));
                    jSONArray.put(jSONObject);
                }
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("heartbeats", jSONArray);
                jSONObject2.put("version", "2");
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                Base64OutputStream base64OutputStream = new Base64OutputStream(byteArrayOutputStream, 11);
                try {
                    GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(base64OutputStream);
                    try {
                        gZIPOutputStream.write(jSONObject2.toString().getBytes("UTF-8"));
                        gZIPOutputStream.close();
                        base64OutputStream.close();
                        string = byteArrayOutputStream.toString("UTF-8");
                    } finally {
                    }
                } finally {
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return string;
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public Task m17297O0O0oO0O0o() {
        return this.f17523oOOoooOOoo.size() <= 0 ? Tasks.forResult(null) : !UserManagerCompat.isUserUnlocked(this.f17526oOooooOooo) ? Tasks.forResult(null) : Tasks.call(this.f17522O000oO000o, new Callable() { // from class: o0oOoʚo0oOoຯʚ.O000oŠO000o͗Š
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return O00ooO00oo.m17292O000oO000o(this.f17521oOOoooOOoo);
            }
        });
    }

    @Override // p226o0oOoo0oOo.O0Oo0O0Oo0
    /* renamed from: oOooOęoOooOၑę */
    public Task mo17298oOooOoOooO() {
        return !UserManagerCompat.isUserUnlocked(this.f17526oOooooOooo) ? Tasks.forResult("") : Tasks.call(this.f17522O000oO000o, new Callable() { // from class: o0oOoʚo0oOoຯʚ.oOOooşoOOooವş
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return O00ooO00oo.m17296oOooooOooo(this.f17537oOOoooOOoo);
            }
        });
    }

    public O00ooO00oo(InterfaceC6468oOooooOooo interfaceC6468oOooooOooo, Set set, Executor executor, InterfaceC6468oOooooOooo interfaceC6468oOooooOooo2, Context context) {
        this.f17525oOooOoOooO = interfaceC6468oOooooOooo;
        this.f17523oOOoooOOoo = set;
        this.f17522O000oO000o = executor;
        this.f17524oOoOoOoO = interfaceC6468oOooooOooo2;
        this.f17526oOooooOooo = context;
    }
}
