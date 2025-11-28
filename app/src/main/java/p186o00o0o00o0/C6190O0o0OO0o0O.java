package p186o00o0o00o0;

import android.text.TextUtils;
import com.bytedance.applog.event.EventBasicData;
import com.bytedance.applog.event.EventPolicy;
import com.bytedance.applog.event.IEventHandler;
import com.bytedance.bdtracker.C2762oOooOoOooO;
import com.bytedance.bdtracker.C2763oOooooOooo;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* renamed from: o00o0Ʃo00o0శƩ.O0o0OŮO0o0OࢎŮ */
/* loaded from: classes3.dex */
public class C6190O0o0OO0o0O {

    /* renamed from: oOooOęoOooOၑę */
    public final C2763oOooooOooo f16422oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ */
    public final O000oO000o f16423oOooooOooo;

    public C6190O0o0OO0o0O(C2763oOooooOooo c2763oOooooOooo, O000oO000o o000oO000o) {
        this.f16422oOooOoOooO = c2763oOooooOooo;
        this.f16423oOooooOooo = o000oO000o;
    }

    /* JADX WARN: Removed duplicated region for block: B:250:0x0183 A[Catch: all -> 0x01ac, TryCatch #4 {all -> 0x01ac, blocks: (B:247:0x0179, B:248:0x017d, B:250:0x0183, B:252:0x0191, B:254:0x019d, B:257:0x01ae, B:259:0x01ba, B:260:0x01c6, B:262:0x01d2, B:264:0x01e2, B:266:0x01ee), top: B:294:0x0179 }] */
    /* JADX WARN: Removed duplicated region for block: B:272:0x0213 A[Catch: all -> 0x0240, TryCatch #0 {all -> 0x0240, blocks: (B:269:0x0209, B:270:0x020d, B:272:0x0213, B:274:0x0232, B:277:0x0242, B:279:0x024e), top: B:286:0x0209 }] */
    /* renamed from: oOOooşoOOooವş */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m16367oOOoooOOoo(java.util.List r17) {
        /*
            Method dump skipped, instructions count: 623
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p186o00o0o00o0.C6190O0o0OO0o0O.m16367oOOoooOOoo(java.util.List):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0078 A[RETURN] */
    /* renamed from: oOoOŞoOoO๓Ş */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean m16368oOoOoOoO(com.bytedance.applog.event.IEventHandler r9, p186o00o0o00o0.OO0OOO0O r10, boolean r11) {
        /*
            r8 = this;
            r0 = 1
            if (r10 == 0) goto L7a
            if (r9 == 0) goto L24
            int r1 = r9.acceptType()
            boolean r2 = r10 instanceof p186o00o0o00o0.C6206OO0oOO0o
            if (r2 == 0) goto L26
            r2 = 8
            boolean r1 = com.bytedance.applog.event.EventType.a(r1, r2)
            if (r1 == 0) goto L24
            org.json.JSONObject r7 = r10.f16489O0ooO0oo
            r4 = 8
            java.lang.String r5 = "bav2b_click"
            r2 = r8
            r3 = r9
            r6 = r10
            com.bytedance.applog.event.EventPolicy r9 = r2.m16369oOooOoOooO(r3, r4, r5, r6, r7)
            r5 = r6
            goto L69
        L24:
            r5 = r10
            goto L68
        L26:
            r2 = r9
            r5 = r10
            boolean r9 = r5 instanceof com.bytedance.bdtracker.C2762oOooOoOooO
            if (r9 == 0) goto L39
            boolean r9 = com.bytedance.applog.event.EventType.a(r1, r0)
            if (r9 == 0) goto L68
            r10 = r5
            com.bytedance.bdtracker.oOooOęoOooOၑę r10 = (com.bytedance.bdtracker.C2762oOooOoOooO) r10
            java.lang.String r9 = r10.f8289Oo0OOOo0OO
            r3 = r0
            goto L61
        L39:
            boolean r9 = r5 instanceof p186o00o0o00o0.o0000o0000
            if (r9 == 0) goto L4f
            r9 = 4
            boolean r9 = com.bytedance.applog.event.EventType.a(r1, r9)
            if (r9 == 0) goto L68
            org.json.JSONObject r6 = r5.f16489O0ooO0oo
            r3 = 4
            java.lang.String r4 = "bav2b_page"
        L49:
            r1 = r8
            com.bytedance.applog.event.EventPolicy r9 = r1.m16369oOooOoOooO(r2, r3, r4, r5, r6)
            goto L69
        L4f:
            boolean r9 = r5 instanceof com.bytedance.bdtracker.oOoOoOoO
            if (r9 == 0) goto L68
            r9 = 2
            boolean r10 = com.bytedance.applog.event.EventType.a(r1, r9)
            if (r10 == 0) goto L68
            r10 = r5
            com.bytedance.bdtracker.oOoOŞoOoO๓Ş r10 = (com.bytedance.bdtracker.oOoOoOoO) r10
            java.lang.String r10 = r10.f8286Oo00oOo00o
            r3 = r9
            r9 = r10
        L61:
            java.lang.String r4 = p186o00o0o00o0.AbstractC6307ooO0OooO0O.m16675oOoOoOoO(r9)
            org.json.JSONObject r6 = r5.f16489O0ooO0oo
            goto L49
        L68:
            r9 = 0
        L69:
            boolean r10 = r5 instanceof p186o00o0o00o0.C6227OoO0oOoO0o
            if (r10 == 0) goto L74
            if (r11 == 0) goto L72
            com.bytedance.applog.event.EventPolicy r9 = com.bytedance.applog.event.EventPolicy.ACCEPT
            goto L74
        L72:
            com.bytedance.applog.event.EventPolicy r9 = com.bytedance.applog.event.EventPolicy.DENY
        L74:
            com.bytedance.applog.event.EventPolicy r10 = com.bytedance.applog.event.EventPolicy.DENY
            if (r9 != r10) goto L7a
            r9 = 0
            return r9
        L7a:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p186o00o0o00o0.C6190O0o0OO0o0O.m16368oOoOoOoO(com.bytedance.applog.event.IEventHandler, o00o0Ʃo00o0శƩ.OO0OȲOO0OൊȲ, boolean):boolean");
    }

    /* renamed from: oOooOęoOooOၑę */
    public final EventPolicy m16369oOooOoOooO(IEventHandler iEventHandler, int i, String str, OO0OOO0O oo0ooo0o, JSONObject jSONObject) {
        oo0ooo0o.m16457O0oooO0ooo();
        String strMo6948O0oOoO0oOo = oo0ooo0o.mo6948O0oOoO0oOo();
        JSONObject jSONObject2 = new JSONObject();
        if (!TextUtils.isEmpty(strMo6948O0oOoO0oOo)) {
            try {
                jSONObject2 = new JSONObject(strMo6948O0oOoO0oOo);
            } catch (Throwable unused) {
                this.f16422oOooOoOooO.f8292O0O0oO0O0o.f16562OoO0OOoO0O.error(5, "Param:[{}] is not a json string", strMo6948O0oOoO0oOo);
            }
        }
        if (jSONObject != null) {
            AbstractC6307ooO0OooO0O.m16667OoOO0OoOO0(jSONObject, jSONObject2);
        }
        EventPolicy eventPolicyOnReceive = iEventHandler.onReceive(i, str, jSONObject2, new EventBasicData(oo0ooo0o));
        oo0ooo0o.f16489O0ooO0oo = jSONObject2;
        return eventPolicyOnReceive;
    }

    /* renamed from: oOoooĚoOoooюĚ */
    public void m16370oOooooOooo(List list) {
        try {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                OO0OOO0O oo0ooo0o = (OO0OOO0O) it.next();
                if ("eventv3".equals(oo0ooo0o.mo6915O0oo0O0oo0())) {
                    C2762oOooOoOooO c2762oOooOoOooO = (C2762oOooOoOooO) oo0ooo0o;
                    C6245o00o0o00o0 c6245o00o0o00o0 = this.f16422oOooOoOooO.f8292O0O0oO0O0o.f16572oOoOoOoO;
                    String str = c2762oOooOoOooO.f8289Oo0OOOo0OO;
                    String str2 = c2762oOooOoOooO.f8287OOoOOOoO;
                    c6245o00o0o00o0.onEventV3(str, str2 != null ? new JSONObject(str2) : null);
                    if (this.f16422oOooOoOooO.f8292O0O0oO0O0o.f16572oOoOoOoO.m16526oOOoooOOoo()) {
                        this.f16422oOooOoOooO.f8292O0O0oO0O0o.f16572oOoOoOoO.eventJson(c2762oOooOoOooO.f8289Oo0OOOo0OO, c2762oOooOoOooO.m16457O0oooO0ooo());
                    }
                }
            }
        } catch (Throwable th) {
            this.f16422oOooOoOooO.f8292O0O0oO0O0o.f16562OoO0OOoO0O.debug(5, "Notify event observer failed", th);
        }
    }
}
