package p186o00o0o00o0;

import android.os.Handler;
import android.os.HandlerThread;
import android.text.TextUtils;
import com.bytedance.applog.log.EventBus;
import com.bytedance.applog.log.LogUtils;
import com.bytedance.bdtracker.C2763oOooooOooo;
import com.bytedance.bdtracker.oOoOoOoO;
import com.kuaishou.security.kste.logic.report.KVSecurityPerfReport;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: o00o0Ʃo00o0శƩ.oO000ǋoO000ٷǋ, reason: invalid class name */
/* loaded from: classes3.dex */
public class oO000oO000 implements Handler.Callback {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final Handler f16732O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final Map f16733O00ooO00oo = new HashMap();

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final Set f16734O0O0oO0O0o = new HashSet();

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public String f16735O0OOoO0OOo = "";

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final C2763oOooooOooo f16736oOOoooOOoo;

    /* renamed from: o00o0Ʃo00o0శƩ.oO000ǋoO000ٷǋ$oOooOęoOooOၑę, reason: invalid class name */
    public class oOooOoOooO implements EventBus.DataFetcher {

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public final /* synthetic */ boolean f16737oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final /* synthetic */ Set f16738oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final /* synthetic */ String f16739oOooooOooo;

        public oOooOoOooO(oO000oO000 oo000oo000, Set set, String str, boolean z) {
            this.f16738oOooOoOooO = set;
            this.f16739oOooooOooo = str;
            this.f16737oOoOoOoO = z;
        }

        @Override // com.bytedance.applog.log.EventBus.DataFetcher
        public Object fetch() throws JSONException {
            JSONObject jSONObject = new JSONObject();
            JSONArray jSONArray = new JSONArray();
            try {
                Iterator it = this.f16738oOooOoOooO.iterator();
                while (it.hasNext()) {
                    jSONArray.put((String) it.next());
                }
                jSONObject.put("$$APP_ID", this.f16739oOooooOooo);
                jSONObject.put("$$EVENT_LOCAL_ID_ARRAY", jSONArray);
                jSONObject.put("$$UPLOAD_STATUS", this.f16737oOoOoOoO ? "success" : "failed");
            } catch (JSONException unused) {
            }
            return jSONObject;
        }
    }

    /* renamed from: o00o0Ʃo00o0శƩ.oO000ǋoO000ٷǋ$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public static class C6267oOooooOooo {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public String f16740oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public JSONObject f16741oOooooOooo;

        public C6267oOooooOooo(String str, JSONObject jSONObject) {
            this.f16740oOooOoOooO = str;
            this.f16741oOooooOooo = jSONObject;
        }

        public String toString() {
            StringBuilder sbM16348oOooooOooo = O0O0oO0O0o.m16348oOooooOooo("ProfileDataWrapper{apiName='");
            sbM16348oOooooOooo.append(this.f16740oOooOoOooO);
            sbM16348oOooooOooo.append('\'');
            sbM16348oOooooOooo.append(", jsonObject=");
            sbM16348oOooooOooo.append(this.f16741oOooooOooo);
            sbM16348oOooooOooo.append(AbstractJsonLexerKt.END_OBJ);
            return sbM16348oOooooOooo.toString();
        }
    }

    public oO000oO000(C2763oOooooOooo c2763oOooooOooo) {
        this.f16736oOOoooOOoo = c2763oOooooOooo;
        StringBuilder sbM16348oOooooOooo = O0O0oO0O0o.m16348oOooooOooo("bd_tracker_profile:");
        sbM16348oOooooOooo.append(c2763oOooooOooo.f8292O0O0oO0O0o.f16547O0o0oO0o0o);
        HandlerThread handlerThread = new HandlerThread(sbM16348oOooooOooo.toString());
        handlerThread.start();
        this.f16732O000oO000o = new Handler(handlerThread.getLooper(), this);
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public void m16558O000oO000o(JSONObject jSONObject) {
        m16564oOooOoOooO(103, new C6267oOooooOooo("increment", jSONObject));
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public void m16559O00ooO00oo(JSONObject jSONObject) {
        m16564oOooOoOooO(100, new C6267oOooooOooo("set", jSONObject));
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public void m16560O0O0oO0O0o(JSONObject jSONObject) {
        m16564oOooOoOooO(102, new C6267oOooooOooo("set_once", jSONObject));
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public void m16561O0OOoO0OOo(JSONObject jSONObject) {
        m16564oOooOoOooO(104, new C6267oOooooOooo("unset", jSONObject));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0289  */
    @Override // android.os.Handler.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean handleMessage(android.os.Message r13) {
        /*
            Method dump skipped, instructions count: 696
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p186o00o0o00o0.oO000oO000.handleMessage(android.os.Message):boolean");
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public void m16562oOOoooOOoo(JSONObject jSONObject) {
        m16564oOooOoOooO(105, new C6267oOooooOooo(KVSecurityPerfReport.KWAI_LOGGER_KSGUARD_APPEND, jSONObject));
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final void m16563oOoOoOoO(C6267oOooooOooo c6267oOooooOooo) {
        if (this.f16736oOOoooOOoo == null) {
            return;
        }
        StringBuilder sbM16348oOooooOooo = O0O0oO0O0o.m16348oOooooOooo("__profile_");
        sbM16348oOooooOooo.append(c6267oOooooOooo.f16740oOooOoOooO);
        oOoOoOoO oooooooo = new oOoOoOoO(sbM16348oOooooOooo.toString(), c6267oOooooOooo.f16741oOooooOooo.toString());
        ArrayList arrayList = new ArrayList();
        if (TextUtils.isEmpty(this.f16736oOOoooOOoo.m6963O0oo0O0oo0())) {
            C2763oOooooOooo c2763oOooooOooo = this.f16736oOOoooOOoo;
            c2763oOooooOooo.f8302O0oo0O0oo0.m6939oOOoooOOoo(c2763oOooooOooo.f8292O0O0oO0O0o, oooooooo, arrayList);
        } else {
            C2763oOooooOooo c2763oOooooOooo2 = this.f16736oOOoooOOoo;
            c2763oOooooOooo2.f8302O0oo0O0oo0.m6940oOoOoOoO(c2763oOooooOooo2.f8292O0O0oO0O0o, oooooooo);
        }
        this.f16736oOOoooOOoo.m6959O0o0oO0o0o(oooooooo);
        arrayList.add(oooooooo);
        this.f16736oOOoooOOoo.m6961O0oOOO0oOO().f16442oOoOoOoO.m16367oOOoooOOoo(arrayList);
        this.f16732O000oO000o.sendMessageDelayed(this.f16732O000oO000o.obtainMessage(106), 500L);
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final void m16564oOooOoOooO(int i, C6267oOooooOooo c6267oOooooOooo) {
        if (this.f16736oOOoooOOoo.f8292O0O0oO0O0o.f16558Oo0OOOo0OO) {
            return;
        }
        Handler handler = this.f16732O000oO000o;
        handler.sendMessage(handler.obtainMessage(i, c6267oOooooOooo));
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final void m16565oOooooOooo(Set set, boolean z) {
        if (LogUtils.isDisabled() || set == null || set.isEmpty()) {
            return;
        }
        LogUtils.sendJsonFetcher("event_upload_eid", new oOooOoOooO(this, set, this.f16736oOOoooOOoo.f8292O0O0oO0O0o.f16547O0o0oO0o0o, z));
    }
}
