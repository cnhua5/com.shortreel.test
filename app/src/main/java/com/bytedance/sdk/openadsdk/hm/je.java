package com.bytedance.sdk.openadsdk.hm;

import android.text.TextUtils;
import com.bytedance.sdk.component.utils.dx;
import com.bytedance.sdk.openadsdk.core.model.jz;
import com.thinkup.expressad.foundation.on.o;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class je implements com.bytedance.sdk.openadsdk.hm.hm.rb {
    private JSONObject bh;
    private String fxn;
    private Boolean gff;
    private Boolean hm;
    private jz kg;
    private Boolean rb;

    /* renamed from: sg */
    private JSONArray f20200sg;
    private JSONArray tw;

    /* renamed from: com.bytedance.sdk.openadsdk.hm.je$1 */
    public class AnonymousClass1 implements Runnable {
        public AnonymousClass1() {
        }

        @Override // java.lang.Runnable
        public void run() throws JSONException {
            long jCurrentTimeMillis = System.currentTimeMillis();
            JSONObject jSONObject = new JSONObject();
            je.this.fxn(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
            je jeVar = je.this;
            jeVar.fxn(jSONObject, "render_sequence", Integer.valueOf(jeVar.kg.bfa()));
            if (je.this.kg != null) {
                if (je.this.kg.hx() != null) {
                    if (je.this.kg.hx().mvp()) {
                        je.this.fxn(jSONObject, "webview_count", Integer.valueOf(com.bytedance.sdk.component.adexpress.rb.rb.fxn().hm()));
                        je.this.fxn(jSONObject, "available_cache_count", Integer.valueOf(com.bytedance.sdk.component.adexpress.rb.rb.fxn().hm()));
                    } else {
                        je.this.fxn(jSONObject, "webview_count", Integer.valueOf(com.bytedance.sdk.component.adexpress.rb.rb.fxn().gff()));
                        je.this.fxn(jSONObject, "available_cache_count", Integer.valueOf(com.bytedance.sdk.component.adexpress.rb.rb.fxn().gff()));
                    }
                } else if (je.this.kg.jt() != null) {
                    je.this.fxn(jSONObject, "webview_count", Integer.valueOf(com.bytedance.sdk.component.adexpress.rb.rb.fxn().hm()));
                    je.this.fxn(jSONObject, "available_cache_count", Integer.valueOf(com.bytedance.sdk.component.adexpress.rb.rb.fxn().hm()));
                }
            }
            je jeVar2 = je.this;
            jeVar2.fxn(jeVar2.bh, "render_start", jSONObject);
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.hm.je$10 */
    public class AnonymousClass10 implements Runnable {
        public AnonymousClass10() {
        }

        @Override // java.lang.Runnable
        public void run() throws JSONException {
            if (je.this.rmu()) {
                if (je.this.f20200sg != null && je.this.f20200sg.length() != 0) {
                    try {
                        je.this.bh.put("native_switchBackgroundAndForeground", je.this.f20200sg);
                    } catch (Exception unused) {
                    }
                }
                if (je.this.tw != null && je.this.tw.length() != 0) {
                    try {
                        je.this.bh.put("intercept_source", je.this.tw);
                    } catch (Exception unused2) {
                    }
                }
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("webview_time_track", je.this.bh);
                } catch (JSONException e) {
                    dx.fxn("WebviewTimeTrack", "trySendTrackInfo json error", e);
                }
                if (com.bytedance.sdk.openadsdk.core.jq.kg().rmu() && je.this.bh != null) {
                    JSONObject unused3 = je.this.bh;
                }
                gff.kg(je.this.kg, je.this.fxn, "webview_time_track", jSONObject);
            }
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.hm.je$11 */
    public class AnonymousClass11 implements Runnable {
        final /* synthetic */ String fxn;

        public AnonymousClass11(String str) {
            str = str;
        }

        @Override // java.lang.Runnable
        public void run() throws JSONException {
            long jCurrentTimeMillis = System.currentTimeMillis();
            JSONObject jSONObject = new JSONObject();
            je.this.fxn(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
            je jeVar = je.this;
            jeVar.fxn(jeVar.bh, str, jSONObject);
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.hm.je$12 */
    public class AnonymousClass12 implements Runnable {
        public AnonymousClass12() {
        }

        @Override // java.lang.Runnable
        public void run() throws JSONException {
            long jCurrentTimeMillis = System.currentTimeMillis();
            JSONObject jSONObject = new JSONObject();
            je.this.fxn(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
            je jeVar = je.this;
            jeVar.fxn(jeVar.bh, "render_success", jSONObject);
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.hm.je$13 */
    public class AnonymousClass13 implements Runnable {
        final /* synthetic */ int fxn;
        final /* synthetic */ String kg;

        public AnonymousClass13(int i, String str) {
            i = i;
            str = str;
        }

        @Override // java.lang.Runnable
        public void run() throws JSONException {
            long jCurrentTimeMillis = System.currentTimeMillis();
            JSONObject jSONObject = new JSONObject();
            je.this.fxn(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
            je.this.fxn(jSONObject, "code", Integer.valueOf(i));
            je jeVar = je.this;
            jeVar.fxn(jeVar.bh, str, jSONObject);
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.hm.je$14 */
    public class AnonymousClass14 implements Runnable {
        public AnonymousClass14() {
        }

        @Override // java.lang.Runnable
        public void run() throws JSONException {
            long jCurrentTimeMillis = System.currentTimeMillis();
            JSONObject jSONObject = new JSONObject();
            je.this.fxn(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
            je jeVar = je.this;
            jeVar.fxn(jeVar.bh, "native_render_end", jSONObject);
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            JSONObject jSONObject2 = new JSONObject();
            je.this.fxn(jSONObject2, "ts", Long.valueOf(jCurrentTimeMillis2));
            je jeVar2 = je.this;
            jeVar2.fxn(jeVar2.bh, "render_success", jSONObject2);
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.hm.je$15 */
    public class AnonymousClass15 implements Runnable {
        public AnonymousClass15() {
        }

        @Override // java.lang.Runnable
        public void run() throws JSONException {
            long jCurrentTimeMillis = System.currentTimeMillis();
            JSONObject jSONObject = new JSONObject();
            je.this.fxn(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
            je jeVar = je.this;
            jeVar.fxn(jeVar.bh, "no_native_render", jSONObject);
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.hm.je$16 */
    public class AnonymousClass16 implements Runnable {
        public AnonymousClass16() {
        }

        @Override // java.lang.Runnable
        public void run() throws JSONException {
            long jCurrentTimeMillis = System.currentTimeMillis();
            JSONObject jSONObject = new JSONObject();
            je.this.fxn(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
            je jeVar = je.this;
            jeVar.fxn(jeVar.bh, "render_failed", jSONObject);
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.hm.je$17 */
    public class AnonymousClass17 implements Runnable {
        public AnonymousClass17() {
        }

        @Override // java.lang.Runnable
        public void run() throws JSONException {
            long jCurrentTimeMillis = System.currentTimeMillis();
            JSONObject jSONObject = new JSONObject();
            je.this.fxn(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
            je jeVar = je.this;
            jeVar.fxn(jeVar.bh, "render_did_finish", jSONObject);
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.hm.je$18 */
    public class AnonymousClass18 implements Runnable {
        final /* synthetic */ String fxn;

        public AnonymousClass18(String str) {
            str = str;
        }

        @Override // java.lang.Runnable
        public void run() throws JSONException {
            long jCurrentTimeMillis = System.currentTimeMillis();
            JSONObject jSONObject = new JSONObject();
            je.this.fxn(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
            je jeVar = je.this;
            jeVar.fxn(jeVar.bh, str, jSONObject);
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.hm.je$19 */
    public class AnonymousClass19 implements Runnable {
        final /* synthetic */ boolean fxn;
        final /* synthetic */ String kg;

        public AnonymousClass19(boolean z, String str) {
            z = z;
            str = str;
        }

        @Override // java.lang.Runnable
        public void run() throws JSONException {
            long jCurrentTimeMillis = System.currentTimeMillis();
            JSONObject jSONObject = new JSONObject();
            je.this.fxn(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
            je.this.fxn(jSONObject, "isReuse", Integer.valueOf(z ? 1 : 0));
            je jeVar = je.this;
            jeVar.fxn(jeVar.bh, str, jSONObject);
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.hm.je$2 */
    public class AnonymousClass2 implements Runnable {
        public AnonymousClass2() {
        }

        @Override // java.lang.Runnable
        public void run() throws JSONException {
            long jCurrentTimeMillis = System.currentTimeMillis();
            JSONObject jSONObject = new JSONObject();
            je.this.fxn(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
            je jeVar = je.this;
            jeVar.fxn(jeVar.bh, "native_endcard_close", jSONObject);
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.hm.je$20 */
    public class AnonymousClass20 implements Runnable {
        final /* synthetic */ String fxn;

        public AnonymousClass20(String str) {
            str = str;
        }

        @Override // java.lang.Runnable
        public void run() throws JSONException {
            long jCurrentTimeMillis = System.currentTimeMillis();
            JSONObject jSONObject = new JSONObject();
            je.this.fxn(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
            je jeVar = je.this;
            jeVar.fxn(jeVar.bh, str, jSONObject);
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.hm.je$21 */
    public class AnonymousClass21 implements Runnable {
        final /* synthetic */ String fxn;

        public AnonymousClass21(String str) {
            str = str;
        }

        @Override // java.lang.Runnable
        public void run() throws JSONException {
            long jCurrentTimeMillis = System.currentTimeMillis();
            JSONObject jSONObject = new JSONObject();
            je.this.fxn(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
            je jeVar = je.this;
            jeVar.fxn(jeVar.bh, str, jSONObject);
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.hm.je$22 */
    public class AnonymousClass22 implements Runnable {
        final /* synthetic */ int fxn;
        final /* synthetic */ String kg;

        public AnonymousClass22(int i, String str) {
            i = i;
            str = str;
        }

        @Override // java.lang.Runnable
        public void run() throws JSONException {
            long jCurrentTimeMillis = System.currentTimeMillis();
            JSONObject jSONObject = new JSONObject();
            je.this.fxn(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
            je.this.fxn(jSONObject, "code", Integer.valueOf(i));
            je jeVar = je.this;
            jeVar.fxn(jeVar.bh, str, jSONObject);
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.hm.je$23 */
    public class AnonymousClass23 implements Runnable {
        final /* synthetic */ int fxn;
        final /* synthetic */ String kg;

        public AnonymousClass23(int i, String str) {
            i = i;
            str = str;
        }

        @Override // java.lang.Runnable
        public void run() throws JSONException {
            long jCurrentTimeMillis = System.currentTimeMillis();
            JSONObject jSONObject = new JSONObject();
            je.this.fxn(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
            je.this.fxn(jSONObject, "code", Integer.valueOf(i));
            String str = str;
            if (str != null) {
                je.this.fxn(jSONObject, "reason", str);
            }
            je jeVar = je.this;
            jeVar.fxn(jeVar.bh, "render_error", jSONObject);
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.hm.je$24 */
    public class AnonymousClass24 implements Runnable {
        final /* synthetic */ String fxn;

        public AnonymousClass24(String str) {
            str = str;
        }

        @Override // java.lang.Runnable
        public void run() throws JSONException {
            long jCurrentTimeMillis = System.currentTimeMillis();
            JSONObject jSONObject = new JSONObject();
            je.this.fxn(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
            je jeVar = je.this;
            jeVar.fxn(jeVar.bh, str, jSONObject);
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.hm.je$25 */
    public class AnonymousClass25 implements Runnable {
        final /* synthetic */ int fxn;

        public AnonymousClass25(int i) {
            i = i;
        }

        @Override // java.lang.Runnable
        public void run() throws JSONException {
            long jCurrentTimeMillis = System.currentTimeMillis();
            JSONObject jSONObject = new JSONObject();
            je.this.fxn(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
            je.this.fxn(jSONObject, "isWebViewCache", Integer.valueOf(i));
            if (je.this.kg != null) {
                if (je.this.kg.bmc()) {
                    je.this.fxn(jSONObject, "engine_version", o.mn);
                } else {
                    je.this.fxn(jSONObject, "engine_version", "v1");
                }
            }
            je jeVar = je.this;
            jeVar.fxn(jeVar.bh, "before_webview_request", jSONObject);
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.hm.je$26 */
    public class AnonymousClass26 implements Runnable {
        public AnonymousClass26() {
        }

        @Override // java.lang.Runnable
        public void run() throws JSONException {
            long jCurrentTimeMillis = System.currentTimeMillis();
            JSONObject jSONObject = new JSONObject();
            je.this.fxn(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
            je jeVar = je.this;
            jeVar.fxn(jeVar.bh, "native_render_start", jSONObject);
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.hm.je$27 */
    public class AnonymousClass27 implements Runnable {
        public AnonymousClass27() {
        }

        @Override // java.lang.Runnable
        public void run() throws JSONException {
            long jCurrentTimeMillis = System.currentTimeMillis();
            JSONObject jSONObject = new JSONObject();
            je.this.fxn(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
            je jeVar = je.this;
            jeVar.fxn(jeVar.bh, "native_render_end", jSONObject);
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.hm.je$28 */
    public class AnonymousClass28 implements Runnable {
        public AnonymousClass28() {
        }

        @Override // java.lang.Runnable
        public void run() throws JSONException {
            long jCurrentTimeMillis = System.currentTimeMillis();
            JSONObject jSONObject = new JSONObject();
            je.this.fxn(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
            je jeVar = je.this;
            jeVar.fxn(jeVar.bh, "webview_load_start", (Object) jSONObject, false);
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.hm.je$29 */
    public class AnonymousClass29 implements Runnable {
        public AnonymousClass29() {
        }

        @Override // java.lang.Runnable
        public void run() throws JSONException {
            long jCurrentTimeMillis = System.currentTimeMillis();
            JSONObject jSONObject = new JSONObject();
            je.this.fxn(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
            je jeVar = je.this;
            jeVar.fxn(jeVar.bh, "webview_load_success", jSONObject);
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.hm.je$3 */
    public class AnonymousClass3 implements Runnable {
        public AnonymousClass3() {
        }

        @Override // java.lang.Runnable
        public void run() throws JSONException {
            long jCurrentTimeMillis = System.currentTimeMillis();
            JSONObject jSONObject = new JSONObject();
            je.this.fxn(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
            je.this.fxn(jSONObject, "type", "native_enterBackground");
            je jeVar = je.this;
            jeVar.fxn(jeVar.f20200sg, jSONObject);
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.hm.je$30 */
    public class AnonymousClass30 implements Runnable {
        final /* synthetic */ JSONObject fxn;

        public AnonymousClass30(JSONObject jSONObject) {
            jSONObject = jSONObject;
        }

        @Override // java.lang.Runnable
        public void run() throws JSONException {
            JSONObject jSONObject = jSONObject;
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
            je.this.fxn(jSONObject, "ts", Long.valueOf(System.currentTimeMillis()));
            je jeVar = je.this;
            jeVar.fxn(jeVar.bh, "webview_load_error", jSONObject);
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.hm.je$31 */
    public class AnonymousClass31 implements Runnable {
        public AnonymousClass31() {
        }

        @Override // java.lang.Runnable
        public void run() throws JSONException {
            long jCurrentTimeMillis = System.currentTimeMillis();
            JSONObject jSONObject = new JSONObject();
            je.this.fxn(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
            je jeVar = je.this;
            jeVar.fxn(jeVar.bh, "native_endcard_show", jSONObject);
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.hm.je$4 */
    public class AnonymousClass4 implements Runnable {
        public AnonymousClass4() {
        }

        @Override // java.lang.Runnable
        public void run() throws JSONException {
            long jCurrentTimeMillis = System.currentTimeMillis();
            JSONObject jSONObject = new JSONObject();
            je.this.fxn(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
            je.this.fxn(jSONObject, "type", "native_enterForeground");
            je jeVar = je.this;
            jeVar.fxn(jeVar.f20200sg, jSONObject);
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.hm.je$5 */
    public class AnonymousClass5 implements Runnable {
        final /* synthetic */ String fxn;
        final /* synthetic */ long gff;
        final /* synthetic */ int hm;
        final /* synthetic */ long kg;

        public AnonymousClass5(String str, long j, long j2, int i) {
            str = str;
            j = j;
            j = j2;
            i = i;
        }

        @Override // java.lang.Runnable
        public void run() throws JSONException {
            if (TextUtils.isEmpty(str) || j < j) {
                return;
            }
            JSONObject jSONObject = new JSONObject();
            je.this.fxn(jSONObject, "start_ts", Long.valueOf(j));
            je.this.fxn(jSONObject, "end_ts", Long.valueOf(j));
            je.this.fxn(jSONObject, "intercept_type", Integer.valueOf(i));
            je.this.fxn(jSONObject, "type", "intercept_html");
            je.this.fxn(jSONObject, "url", str);
            je.this.fxn(jSONObject, "duration", Long.valueOf(j - j));
            je jeVar = je.this;
            jeVar.fxn(jeVar.tw, jSONObject);
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.hm.je$6 */
    public class AnonymousClass6 implements Runnable {
        final /* synthetic */ String fxn;
        final /* synthetic */ long gff;
        final /* synthetic */ int hm;
        final /* synthetic */ long kg;

        public AnonymousClass6(String str, long j, long j2, int i) {
            str = str;
            j = j;
            j = j2;
            i = i;
        }

        @Override // java.lang.Runnable
        public void run() throws JSONException {
            if (TextUtils.isEmpty(str) || j < j) {
                return;
            }
            JSONObject jSONObject = new JSONObject();
            je.this.fxn(jSONObject, "start_ts", Long.valueOf(j));
            je.this.fxn(jSONObject, "end_ts", Long.valueOf(j));
            je.this.fxn(jSONObject, "intercept_type", Integer.valueOf(i));
            je.this.fxn(jSONObject, "type", "intercept_js");
            je.this.fxn(jSONObject, "url", str);
            je.this.fxn(jSONObject, "duration", Long.valueOf(j - j));
            je jeVar = je.this;
            jeVar.fxn(jeVar.tw, jSONObject);
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.hm.je$7 */
    public class AnonymousClass7 implements Runnable {
        final /* synthetic */ String fxn;

        public AnonymousClass7(String str) {
            str = str;
        }

        @Override // java.lang.Runnable
        public void run() throws JSONException {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            JSONObject jSONObject = new JSONObject();
            je.this.fxn(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
            je.this.fxn(jSONObject, "jsb", str);
            je jeVar = je.this;
            jeVar.fxn(jeVar.bh, "webview_jsb_start", jSONObject);
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.hm.je$8 */
    public class AnonymousClass8 implements Runnable {
        final /* synthetic */ String fxn;

        public AnonymousClass8(String str) {
            str = str;
        }

        @Override // java.lang.Runnable
        public void run() throws JSONException {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            JSONObject jSONObject = new JSONObject();
            je.this.fxn(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
            je.this.fxn(jSONObject, "jsb", str);
            je jeVar = je.this;
            jeVar.fxn(jeVar.bh, "webview_jsb_end", jSONObject);
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.hm.je$9 */
    public class AnonymousClass9 implements Runnable {
        final /* synthetic */ JSONObject fxn;

        public AnonymousClass9(JSONObject jSONObject) {
            jSONObject = jSONObject;
        }

        @Override // java.lang.Runnable
        public void run() throws JSONException {
            JSONObject jSONObject;
            if (je.this.bh == null || (jSONObject = jSONObject) == null) {
                return;
            }
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                je jeVar = je.this;
                jeVar.fxn(jeVar.bh, next, jSONObject.opt(next));
            }
            je.this.hm = Boolean.TRUE;
            je.this.mvp();
        }
    }

    public je(int i, String str, jz jzVar) throws JSONException {
        Boolean bool = Boolean.FALSE;
        this.gff = bool;
        this.hm = bool;
        this.rb = bool;
        this.fxn = str;
        this.kg = jzVar;
        this.bh = new JSONObject();
        this.f20200sg = new JSONArray();
        this.tw = new JSONArray();
        fxn(this.bh, "webview_source", Integer.valueOf(i));
    }

    public boolean rmu() {
        if (this.rb.booleanValue()) {
            return true;
        }
        return this.hm.booleanValue() && this.gff.booleanValue();
    }

    @Override // com.bytedance.sdk.openadsdk.hm.hm.hm
    public void ckl() {
        com.bytedance.sdk.component.utils.jq.fxn().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.hm.je.16
            public AnonymousClass16() {
            }

            @Override // java.lang.Runnable
            public void run() throws JSONException {
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                je.this.fxn(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
                je jeVar = je.this;
                jeVar.fxn(jeVar.bh, "render_failed", jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.hm.hm.rb
    public void dgx() {
        this.gff = Boolean.TRUE;
    }

    @Override // com.bytedance.sdk.openadsdk.hm.hm.gff
    public void hie() {
        com.bytedance.sdk.component.utils.jq.fxn().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.hm.je.4
            public AnonymousClass4() {
            }

            @Override // java.lang.Runnable
            public void run() throws JSONException {
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                je.this.fxn(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
                je.this.fxn(jSONObject, "type", "native_enterForeground");
                je jeVar = je.this;
                jeVar.fxn(jeVar.f20200sg, jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.hm.hm.gff
    public void jq() {
        com.bytedance.sdk.component.utils.jq.fxn().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.hm.je.3
            public AnonymousClass3() {
            }

            @Override // java.lang.Runnable
            public void run() throws JSONException {
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                je.this.fxn(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
                je.this.fxn(jSONObject, "type", "native_enterBackground");
                je jeVar = je.this;
                jeVar.fxn(jeVar.f20200sg, jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.hm.hm.rb
    public void mvp() {
        com.bytedance.sdk.component.utils.jq.fxn().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.hm.je.10
            public AnonymousClass10() {
            }

            @Override // java.lang.Runnable
            public void run() throws JSONException {
                if (je.this.rmu()) {
                    if (je.this.f20200sg != null && je.this.f20200sg.length() != 0) {
                        try {
                            je.this.bh.put("native_switchBackgroundAndForeground", je.this.f20200sg);
                        } catch (Exception unused) {
                        }
                    }
                    if (je.this.tw != null && je.this.tw.length() != 0) {
                        try {
                            je.this.bh.put("intercept_source", je.this.tw);
                        } catch (Exception unused2) {
                        }
                    }
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("webview_time_track", je.this.bh);
                    } catch (JSONException e) {
                        dx.fxn("WebviewTimeTrack", "trySendTrackInfo json error", e);
                    }
                    if (com.bytedance.sdk.openadsdk.core.jq.kg().rmu() && je.this.bh != null) {
                        JSONObject unused3 = je.this.bh;
                    }
                    gff.kg(je.this.kg, je.this.fxn, "webview_time_track", jSONObject);
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.hm.hm.kg
    public void rlu() {
        com.bytedance.sdk.component.utils.jq.fxn().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.hm.je.14
            public AnonymousClass14() {
            }

            @Override // java.lang.Runnable
            public void run() throws JSONException {
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                je.this.fxn(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
                je jeVar = je.this;
                jeVar.fxn(jeVar.bh, "native_render_end", jSONObject);
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                JSONObject jSONObject2 = new JSONObject();
                je.this.fxn(jSONObject2, "ts", Long.valueOf(jCurrentTimeMillis2));
                je jeVar2 = je.this;
                jeVar2.fxn(jeVar2.bh, "render_success", jSONObject2);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.hm.hm.gff
    public void sg() {
        com.bytedance.sdk.component.utils.jq.fxn().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.hm.je.31
            public AnonymousClass31() {
            }

            @Override // java.lang.Runnable
            public void run() throws JSONException {
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                je.this.fxn(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
                je jeVar = je.this;
                jeVar.fxn(jeVar.bh, "native_endcard_show", jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.hm.hm.gff
    public void tw() {
        com.bytedance.sdk.component.utils.jq.fxn().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.hm.je.2
            public AnonymousClass2() {
            }

            @Override // java.lang.Runnable
            public void run() throws JSONException {
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                je.this.fxn(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
                je jeVar = je.this;
                jeVar.fxn(jeVar.bh, "native_endcard_close", jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.hm.hm.hm
    public void xdg() {
        try {
            com.bytedance.sdk.component.utils.jq.fxn().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.hm.je.17
                public AnonymousClass17() {
                }

                @Override // java.lang.Runnable
                public void run() throws JSONException {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    JSONObject jSONObject = new JSONObject();
                    je.this.fxn(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
                    je jeVar = je.this;
                    jeVar.fxn(jeVar.bh, "render_did_finish", jSONObject);
                }
            });
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.hm.hm.kg
    public void zu() {
        com.bytedance.sdk.component.utils.jq.fxn().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.hm.je.15
            public AnonymousClass15() {
            }

            @Override // java.lang.Runnable
            public void run() throws JSONException {
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                je.this.fxn(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
                je jeVar = je.this;
                jeVar.fxn(jeVar.bh, "no_native_render", jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.hm.hm.bh
    public void bh() {
        com.bytedance.sdk.component.utils.jq.fxn().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.hm.je.29
            public AnonymousClass29() {
            }

            @Override // java.lang.Runnable
            public void run() throws JSONException {
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                je.this.fxn(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
                je jeVar = je.this;
                jeVar.fxn(jeVar.bh, "webview_load_success", jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.hm.hm.kg
    public void gff() {
        com.bytedance.sdk.component.utils.jq.fxn().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.hm.je.26
            public AnonymousClass26() {
            }

            @Override // java.lang.Runnable
            public void run() throws JSONException {
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                je.this.fxn(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
                je jeVar = je.this;
                jeVar.fxn(jeVar.bh, "native_render_start", jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.hm.hm.gff
    public void hm() {
        com.bytedance.sdk.component.utils.jq.fxn().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.hm.je.27
            public AnonymousClass27() {
            }

            @Override // java.lang.Runnable
            public void run() throws JSONException {
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                je.this.fxn(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
                je jeVar = je.this;
                jeVar.fxn(jeVar.bh, "native_render_end", jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.hm.hm.hm
    public void kg() {
        com.bytedance.sdk.component.utils.jq.fxn().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.hm.je.12
            public AnonymousClass12() {
            }

            @Override // java.lang.Runnable
            public void run() throws JSONException {
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                je.this.fxn(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
                je jeVar = je.this;
                jeVar.fxn(jeVar.bh, "render_success", jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.hm.hm.bh
    public void rb() {
        com.bytedance.sdk.component.utils.jq.fxn().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.hm.je.28
            public AnonymousClass28() {
            }

            @Override // java.lang.Runnable
            public void run() throws JSONException {
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                je.this.fxn(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
                je jeVar = je.this;
                jeVar.fxn(jeVar.bh, "webview_load_start", (Object) jSONObject, false);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.hm.hm.fxn
    public void sg(String str) {
        com.bytedance.sdk.component.utils.jq.fxn().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.hm.je.24
            final /* synthetic */ String fxn;

            public AnonymousClass24(String str2) {
                str = str2;
            }

            @Override // java.lang.Runnable
            public void run() throws JSONException {
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                je.this.fxn(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
                je jeVar = je.this;
                jeVar.fxn(jeVar.bh, str, jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.hm.hm.fxn
    public void bh(String str) {
        try {
            com.bytedance.sdk.component.utils.jq.fxn().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.hm.je.21
                final /* synthetic */ String fxn;

                public AnonymousClass21(String str2) {
                    str = str2;
                }

                @Override // java.lang.Runnable
                public void run() throws JSONException {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    JSONObject jSONObject = new JSONObject();
                    je.this.fxn(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
                    je jeVar = je.this;
                    jeVar.fxn(jeVar.bh, str, jSONObject);
                }
            });
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.hm.hm.fxn
    public void gff(String str) {
        com.bytedance.sdk.component.utils.jq.fxn().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.hm.je.11
            final /* synthetic */ String fxn;

            public AnonymousClass11(String str2) {
                str = str2;
            }

            @Override // java.lang.Runnable
            public void run() throws JSONException {
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                je.this.fxn(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
                je jeVar = je.this;
                jeVar.fxn(jeVar.bh, str, jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.hm.hm.fxn
    public void hm(String str) {
        com.bytedance.sdk.component.utils.jq.fxn().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.hm.je.18
            final /* synthetic */ String fxn;

            public AnonymousClass18(String str2) {
                str = str2;
            }

            @Override // java.lang.Runnable
            public void run() throws JSONException {
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                je.this.fxn(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
                je jeVar = je.this;
                jeVar.fxn(jeVar.bh, str, jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.hm.hm.bh
    public void kg(String str, long j, long j2, int i) {
        com.bytedance.sdk.component.utils.jq.fxn().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.hm.je.6
            final /* synthetic */ String fxn;
            final /* synthetic */ long gff;
            final /* synthetic */ int hm;
            final /* synthetic */ long kg;

            public AnonymousClass6(String str2, long j22, long j3, int i2) {
                str = str2;
                j = j22;
                j = j3;
                i = i2;
            }

            @Override // java.lang.Runnable
            public void run() throws JSONException {
                if (TextUtils.isEmpty(str) || j < j) {
                    return;
                }
                JSONObject jSONObject = new JSONObject();
                je.this.fxn(jSONObject, "start_ts", Long.valueOf(j));
                je.this.fxn(jSONObject, "end_ts", Long.valueOf(j));
                je.this.fxn(jSONObject, "intercept_type", Integer.valueOf(i));
                je.this.fxn(jSONObject, "type", "intercept_js");
                je.this.fxn(jSONObject, "url", str);
                je.this.fxn(jSONObject, "duration", Long.valueOf(j - j));
                je jeVar = je.this;
                jeVar.fxn(jeVar.tw, jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.hm.hm.fxn
    public void rb(String str) {
        try {
            com.bytedance.sdk.component.utils.jq.fxn().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.hm.je.20
                final /* synthetic */ String fxn;

                public AnonymousClass20(String str2) {
                    str = str2;
                }

                @Override // java.lang.Runnable
                public void run() throws JSONException {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    JSONObject jSONObject = new JSONObject();
                    je.this.fxn(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
                    je jeVar = je.this;
                    jeVar.fxn(jeVar.bh, str, jSONObject);
                }
            });
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.hm.hm.fxn
    public void gff(int i, String str) {
        try {
            com.bytedance.sdk.component.utils.jq.fxn().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.hm.je.22
                final /* synthetic */ int fxn;
                final /* synthetic */ String kg;

                public AnonymousClass22(int i2, String str2) {
                    i = i2;
                    str = str2;
                }

                @Override // java.lang.Runnable
                public void run() throws JSONException {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    JSONObject jSONObject = new JSONObject();
                    je.this.fxn(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
                    je.this.fxn(jSONObject, "code", Integer.valueOf(i));
                    je jeVar = je.this;
                    jeVar.fxn(jeVar.bh, str, jSONObject);
                }
            });
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.hm.hm.bh
    public void kg(String str) {
        com.bytedance.sdk.component.utils.jq.fxn().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.hm.je.8
            final /* synthetic */ String fxn;

            public AnonymousClass8(String str2) {
                str = str2;
            }

            @Override // java.lang.Runnable
            public void run() throws JSONException {
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                je.this.fxn(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
                je.this.fxn(jSONObject, "jsb", str);
                je jeVar = je.this;
                jeVar.fxn(jeVar.bh, "webview_jsb_end", jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.hm.hm.bh
    public void kg(JSONObject jSONObject) {
        com.bytedance.sdk.component.utils.jq.fxn().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.hm.je.9
            final /* synthetic */ JSONObject fxn;

            public AnonymousClass9(JSONObject jSONObject2) {
                jSONObject = jSONObject2;
            }

            @Override // java.lang.Runnable
            public void run() throws JSONException {
                JSONObject jSONObject2;
                if (je.this.bh == null || (jSONObject2 = jSONObject) == null) {
                    return;
                }
                Iterator<String> itKeys = jSONObject2.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    je jeVar = je.this;
                    jeVar.fxn(jeVar.bh, next, jSONObject.opt(next));
                }
                je.this.hm = Boolean.TRUE;
                je.this.mvp();
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.hm.hm.hm
    public void fxn() {
        com.bytedance.sdk.component.utils.jq.fxn().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.hm.je.1
            public AnonymousClass1() {
            }

            @Override // java.lang.Runnable
            public void run() throws JSONException {
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                je.this.fxn(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
                je jeVar = je.this;
                jeVar.fxn(jSONObject, "render_sequence", Integer.valueOf(jeVar.kg.bfa()));
                if (je.this.kg != null) {
                    if (je.this.kg.hx() != null) {
                        if (je.this.kg.hx().mvp()) {
                            je.this.fxn(jSONObject, "webview_count", Integer.valueOf(com.bytedance.sdk.component.adexpress.rb.rb.fxn().hm()));
                            je.this.fxn(jSONObject, "available_cache_count", Integer.valueOf(com.bytedance.sdk.component.adexpress.rb.rb.fxn().hm()));
                        } else {
                            je.this.fxn(jSONObject, "webview_count", Integer.valueOf(com.bytedance.sdk.component.adexpress.rb.rb.fxn().gff()));
                            je.this.fxn(jSONObject, "available_cache_count", Integer.valueOf(com.bytedance.sdk.component.adexpress.rb.rb.fxn().gff()));
                        }
                    } else if (je.this.kg.jt() != null) {
                        je.this.fxn(jSONObject, "webview_count", Integer.valueOf(com.bytedance.sdk.component.adexpress.rb.rb.fxn().hm()));
                        je.this.fxn(jSONObject, "available_cache_count", Integer.valueOf(com.bytedance.sdk.component.adexpress.rb.rb.fxn().hm()));
                    }
                }
                je jeVar2 = je.this;
                jeVar2.fxn(jeVar2.bh, "render_start", jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.hm.hm.fxn
    public void kg(int i, String str) {
        com.bytedance.sdk.component.utils.jq.fxn().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.hm.je.13
            final /* synthetic */ int fxn;
            final /* synthetic */ String kg;

            public AnonymousClass13(int i2, String str2) {
                i = i2;
                str = str2;
            }

            @Override // java.lang.Runnable
            public void run() throws JSONException {
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                je.this.fxn(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
                je.this.fxn(jSONObject, "code", Integer.valueOf(i));
                je jeVar = je.this;
                jeVar.fxn(jeVar.bh, str, jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.hm.hm.hm
    public void fxn(int i, String str) {
        com.bytedance.sdk.component.utils.jq.fxn().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.hm.je.23
            final /* synthetic */ int fxn;
            final /* synthetic */ String kg;

            public AnonymousClass23(int i2, String str2) {
                i = i2;
                str = str2;
            }

            @Override // java.lang.Runnable
            public void run() throws JSONException {
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                je.this.fxn(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
                je.this.fxn(jSONObject, "code", Integer.valueOf(i));
                String str2 = str;
                if (str2 != null) {
                    je.this.fxn(jSONObject, "reason", str2);
                }
                je jeVar = je.this;
                jeVar.fxn(jeVar.bh, "render_error", jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.hm.hm.bh
    public void fxn(JSONObject jSONObject) {
        com.bytedance.sdk.component.utils.jq.fxn().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.hm.je.30
            final /* synthetic */ JSONObject fxn;

            public AnonymousClass30(JSONObject jSONObject2) {
                jSONObject = jSONObject2;
            }

            @Override // java.lang.Runnable
            public void run() throws JSONException {
                JSONObject jSONObject2 = jSONObject;
                if (jSONObject2 == null) {
                    jSONObject2 = new JSONObject();
                }
                je.this.fxn(jSONObject2, "ts", Long.valueOf(System.currentTimeMillis()));
                je jeVar = je.this;
                jeVar.fxn(jeVar.bh, "webview_load_error", jSONObject2);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.hm.hm.bh
    public void fxn(String str, long j, long j2, int i) {
        com.bytedance.sdk.component.utils.jq.fxn().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.hm.je.5
            final /* synthetic */ String fxn;
            final /* synthetic */ long gff;
            final /* synthetic */ int hm;
            final /* synthetic */ long kg;

            public AnonymousClass5(String str2, long j22, long j3, int i2) {
                str = str2;
                j = j22;
                j = j3;
                i = i2;
            }

            @Override // java.lang.Runnable
            public void run() throws JSONException {
                if (TextUtils.isEmpty(str) || j < j) {
                    return;
                }
                JSONObject jSONObject = new JSONObject();
                je.this.fxn(jSONObject, "start_ts", Long.valueOf(j));
                je.this.fxn(jSONObject, "end_ts", Long.valueOf(j));
                je.this.fxn(jSONObject, "intercept_type", Integer.valueOf(i));
                je.this.fxn(jSONObject, "type", "intercept_html");
                je.this.fxn(jSONObject, "url", str);
                je.this.fxn(jSONObject, "duration", Long.valueOf(j - j));
                je jeVar = je.this;
                jeVar.fxn(jeVar.tw, jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.hm.hm.bh
    public void fxn(String str) {
        com.bytedance.sdk.component.utils.jq.fxn().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.hm.je.7
            final /* synthetic */ String fxn;

            public AnonymousClass7(String str2) {
                str = str2;
            }

            @Override // java.lang.Runnable
            public void run() throws JSONException {
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                je.this.fxn(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
                je.this.fxn(jSONObject, "jsb", str);
                je jeVar = je.this;
                jeVar.fxn(jeVar.bh, "webview_jsb_start", jSONObject);
            }
        });
    }

    public je() {
        this.fxn = "embeded_ad";
        Boolean bool = Boolean.FALSE;
        this.gff = bool;
        this.hm = bool;
        this.rb = bool;
    }

    @Override // com.bytedance.sdk.openadsdk.hm.hm.rb
    public void fxn(boolean z) {
        this.rb = Boolean.valueOf(z);
    }

    public void fxn(JSONObject jSONObject, String str, Object obj, boolean z) throws JSONException {
        if (jSONObject == null || TextUtils.isEmpty(str)) {
            return;
        }
        if (!z) {
            try {
                if (jSONObject.has(str)) {
                    return;
                }
            } catch (Exception unused) {
                return;
            }
        }
        jSONObject.put(str, obj);
    }

    public void fxn(JSONObject jSONObject, String str, Object obj) throws JSONException {
        fxn(jSONObject, str, obj, true);
    }

    public void fxn(JSONArray jSONArray, Object obj) {
        if (jSONArray == null || jSONArray.length() >= 10) {
            return;
        }
        try {
            jSONArray.put(obj);
        } catch (Exception unused) {
        }
    }

    @Override // com.bytedance.sdk.openadsdk.hm.hm.fxn
    public void fxn(String str, boolean z) {
        try {
            com.bytedance.sdk.component.utils.jq.fxn().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.hm.je.19
                final /* synthetic */ boolean fxn;
                final /* synthetic */ String kg;

                public AnonymousClass19(boolean z2, String str2) {
                    z = z2;
                    str = str2;
                }

                @Override // java.lang.Runnable
                public void run() throws JSONException {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    JSONObject jSONObject = new JSONObject();
                    je.this.fxn(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
                    je.this.fxn(jSONObject, "isReuse", Integer.valueOf(z ? 1 : 0));
                    je jeVar = je.this;
                    jeVar.fxn(jeVar.bh, str, jSONObject);
                }
            });
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.hm.hm.bh
    public void fxn(int i) {
        com.bytedance.sdk.component.utils.jq.fxn().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.hm.je.25
            final /* synthetic */ int fxn;

            public AnonymousClass25(int i2) {
                i = i2;
            }

            @Override // java.lang.Runnable
            public void run() throws JSONException {
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                je.this.fxn(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
                je.this.fxn(jSONObject, "isWebViewCache", Integer.valueOf(i));
                if (je.this.kg != null) {
                    if (je.this.kg.bmc()) {
                        je.this.fxn(jSONObject, "engine_version", o.mn);
                    } else {
                        je.this.fxn(jSONObject, "engine_version", "v1");
                    }
                }
                je jeVar = je.this;
                jeVar.fxn(jeVar.bh, "before_webview_request", jSONObject);
            }
        });
    }
}
