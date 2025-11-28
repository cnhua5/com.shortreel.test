package p186o00o0o00o0;

import com.bytedance.applog.log.EventBus;
import com.bytedance.applog.log.LogUtils;
import com.bytedance.bdtracker.C2763oOooooOooo;
import java.util.Iterator;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: o00o0Ʃo00o0శƩ.o00Ooƨo00Oo٨ƨ */
/* loaded from: classes3.dex */
public class C6243o00Ooo00Oo extends AbstractC6194O0oOOO0oOO {

    /* renamed from: O0OOoŨO0OOoચŨ */
    public static final long[] f16682O0OOoO0OOo = {10000};

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public final Ooo00Ooo00 f16683O0O0oO0O0o;

    /* renamed from: o00o0Ʃo00o0శƩ.o00Ooƨo00Oo٨ƨ$oOooOęoOooOၑę */
    public class oOooOoOooO implements EventBus.DataFetcher {

        /* renamed from: oOooOęoOooOၑę */
        public final /* synthetic */ Set f16685oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ */
        public final /* synthetic */ boolean f16686oOooooOooo;

        public oOooOoOooO(Set set, boolean z) {
            this.f16685oOooOoOooO = set;
            this.f16686oOooooOooo = z;
        }

        @Override // com.bytedance.applog.log.EventBus.DataFetcher
        public Object fetch() throws JSONException {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("$$APP_ID", C6243o00Ooo00Oo.this.f16428O00ooO00oo.f16547O0o0oO0o0o);
                JSONArray jSONArray = new JSONArray();
                Iterator it = this.f16685oOooOoOooO.iterator();
                while (it.hasNext()) {
                    jSONArray.put((String) it.next());
                }
                jSONObject.put("$$EVENT_LOCAL_ID_ARRAY", jSONArray);
                jSONObject.put("$$UPLOAD_STATUS", this.f16686oOooooOooo ? "success" : "failed");
            } catch (JSONException unused) {
            }
            return jSONObject;
        }
    }

    public C6243o00Ooo00Oo(C2763oOooooOooo c2763oOooooOooo) {
        super(c2763oOooooOooo);
        this.f16683O0O0oO0O0o = new Ooo00Ooo00("sender_", c2763oOooooOooo.f8293O0OOoO0OOo);
    }

    @Override // p186o00o0o00o0.AbstractC6194O0oOOO0oOO
    /* renamed from: O000oŠO000o͗Š */
    public long[] mo16360O000oO000o() {
        return f16682O0OOoO0OOo;
    }

    @Override // p186o00o0o00o0.AbstractC6194O0oOOO0oOO
    /* renamed from: O00ooťO00ooӂť */
    public boolean mo16361O00ooO00oo() {
        return true;
    }

    @Override // p186o00o0o00o0.AbstractC6194O0oOOO0oOO
    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public long mo16362O0O0oO0O0o() {
        C6322oooooooo c6322oooooooo = this.f16427O000oO000o.f8293O0OOoO0OOo;
        return c6322oooooooo.m16691O000oO000o(c6322oooooooo.f16913O0oOoO0oOo) ? c6322oooooooo.f16913O0oOoO0oOo : c6322oooooooo.f16903O00ooO00oo.getLong("batch_event_interval", 60000L);
    }

    /* renamed from: O0OOoŨO0OOoચŨ */
    public final void m16520O0OOoO0OOo(Set set, boolean z) {
        if (LogUtils.isDisabled() || set == null || set.isEmpty()) {
            return;
        }
        LogUtils.sendJsonFetcher("event_upload_eid", new oOooOoOooO(set, z));
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public boolean m16521O0Oo0O0Oo0(C6233Ooo0OOoo0O c6233Ooo0OOoo0O) {
        boolean z;
        C6318oooO0oooO0 c6318oooO0oooO0 = this.f16428O00ooO00oo.f16544O0OooO0Ooo;
        C2763oOooooOooo c2763oOooooOooo = this.f16427O000oO000o;
        String[] strArrM16680oOOoooOOoo = c6318oooO0oooO0.m16680oOOoooOOoo(c2763oOooooOooo, c2763oOooooOooo.f8297O0o0OO0o0O.m16427Oo00oOo00o(), c6233Ooo0OOoo0O.f16485O0oOOO0oOO);
        try {
            JSONObject jSONObject = new JSONObject(new String(c6233Ooo0OOoo0O.f16644OoO0oOoO0o));
            jSONObject.put("local_time", System.currentTimeMillis() / 1000);
            int iM16637oOooOoOooO = this.f16428O00ooO00oo.f16545O0o00O0o00.m16637oOooOoOooO(strArrM16680oOOoooOOoo, jSONObject, this.f16427O000oO000o.f8293O0OOoO0OOo);
            z = true;
            if (iM16637oOooOoOooO == 200) {
                this.f16683O0O0oO0O0o.m16502oOoOoOoO();
                c6233Ooo0OOoo0O.f16643OoO0OOoO0O = 0;
                try {
                    m16520O0OOoO0OOo(c6233Ooo0OOoo0O.m16507Oo0OOOo0OO(), true);
                    this.f16427O000oO000o.m6961O0oOOO0oOO().m16387O0o0OO0o0O(jSONObject);
                    return true;
                } catch (Throwable th) {
                    th = th;
                    this.f16427O000oO000o.f8292O0O0oO0O0o.f16562OoO0OOoO0O.error(4, "Send pack failed", th, new Object[0]);
                    m16520O0OOoO0OOo(c6233Ooo0OOoo0O.m16507Oo0OOOo0OO(), false);
                    return z;
                }
            }
            if (iM16637oOooOoOooO >= 500 && iM16637oOooOoOooO < 600) {
                this.f16683O0O0oO0O0o.m16504oOooooOooo();
            }
            C2763oOooooOooo c2763oOooooOooo2 = this.f16427O000oO000o;
            AbstractC6279oOO0oOO0.m16585oOooOoOooO(c2763oOooooOooo2.f8305OOOoOOOo, 13L, c2763oOooooOooo2.m6963O0oo0O0oo0(), iM16637oOooOoOooO);
            this.f16427O000oO000o.f8292O0O0oO0O0o.f16562OoO0OOoO0O.error(4, "Send pack failed:{}", Integer.valueOf(iM16637oOooOoOooO));
            c6233Ooo0OOoo0O.f16643OoO0OOoO0O++;
            m16520O0OOoO0OOo(c6233Ooo0OOoo0O.m16507Oo0OOOo0OO(), false);
            return false;
        } catch (Throwable th2) {
            th = th2;
            z = false;
        }
    }

    @Override // p186o00o0o00o0.AbstractC6194O0oOOO0oOO
    /* renamed from: oOOooşoOOooವş */
    public String mo16363oOOoooOOoo() {
        return "sender";
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x00db A[Catch: all -> 0x00ed, LOOP:2: B:118:0x00db->B:120:0x00e1, LOOP_START, TRY_ENTER, TryCatch #1 {all -> 0x00ed, blocks: (B:115:0x00c5, B:118:0x00db, B:120:0x00e1), top: B:154:0x00c5 }] */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0131  */
    @Override // p186o00o0o00o0.AbstractC6194O0oOOO0oOO
    /* renamed from: oOoOŞoOoO๓Ş */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean mo16364oOoOoOoO() {
        /*
            Method dump skipped, instructions count: 416
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p186o00o0o00o0.C6243o00Ooo00Oo.mo16364oOoOoOoO():boolean");
    }
}
